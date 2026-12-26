package com.ruingl.rei23.setup;

import com.bytedance.librarian.c;
import com.facebook.internal.AnalyticsEvents;
import com.ruingl.rei23.setup.SetupConfig;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte;
import org.apache.http.HttpHeaders;
import org.apache.http.protocol.HTTP;

/* loaded from: classes4.dex */
public final class PartStreamingInputStream extends InputStream {
    private static final int CONNECT_TIMEOUT_MS = 30000;
    private static final int MAX_REDIRECTS = 10;
    private static final int MAX_RETRIES = 6;
    private static final int READ_TIMEOUT_MS = 45000;
    private final AtomicBoolean cancelled;
    private File currentFile;
    private int currentIdx;
    private InputStream currentIn;
    private long currentPartRead;
    private final PartFetcher fetcher;
    private boolean finished;
    private long lastProgressAt;
    private final Listener listener;
    private long overallFedBytes;
    private final SetupConfig.Part[] parts;
    private final File tmpDir;

    /* loaded from: classes4.dex */
    public interface DownloadCallback {
        void onProgress(long j, long j2, long j3);
    }

    /* loaded from: classes4.dex */
    public interface Listener {
        void onPartDeleted(int i, int i2);

        void onPartDownloadProgress(int i, int i2, long j, long j2, long j3, long j4);

        void onPartExtractProgress(int i, int i2, long j, long j2, long j3);

        void onPartExtractStart(int i, int i2, long j);

        void onPartVerifying(int i, int i2);
    }

    /* loaded from: classes4.dex */
    public interface PartFetcher {
        void fetch(SetupConfig.Part part, File file, AtomicBoolean atomicBoolean, DownloadCallback downloadCallback) throws IOException;
    }

    public PartStreamingInputStream(SetupConfig.Part[] partArr, File file, AtomicBoolean atomicBoolean, Listener listener) {
        this(partArr, file, atomicBoolean, listener, new HttpPartFetcher());
    }

    public PartStreamingInputStream(SetupConfig.Part[] partArr, File file, AtomicBoolean atomicBoolean, Listener listener, PartFetcher partFetcher) {
        this.currentIdx = 0;
        this.currentFile = null;
        this.currentIn = null;
        this.currentPartRead = 0L;
        this.overallFedBytes = 0L;
        this.lastProgressAt = 0L;
        this.finished = false;
        this.parts = partArr;
        this.tmpDir = file;
        this.cancelled = atomicBoolean;
        this.listener = listener;
        this.fetcher = partFetcher;
    }

    public int getCurrentPartNumber() {
        return Math.min(this.currentIdx + 1, this.parts.length);
    }

    public long getOverallFedBytes() {
        return this.overallFedBytes;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        while (true) {
            checkCancelled();
            if (this.finished) {
                return -1;
            }
            if (this.currentIn == null) {
                if (this.currentIdx >= this.parts.length) {
                    this.finished = true;
                    return -1;
                }
                openNextPart();
            }
            int read = this.currentIn.read(bArr, i, i2);
            if (read > 0) {
                long j = read;
                this.currentPartRead += j;
                this.overallFedBytes += j;
                long currentTimeMillis = System.currentTimeMillis();
                Listener listener = this.listener;
                if (listener != null && currentTimeMillis - this.lastProgressAt >= 200) {
                    this.lastProgressAt = currentTimeMillis;
                    int i3 = this.parts[this.currentIdx].index;
                    SetupConfig.Part[] partArr = this.parts;
                    listener.onPartExtractProgress(i3, partArr.length, this.currentPartRead, partArr[this.currentIdx].expectedBytes, this.overallFedBytes);
                }
                return read;
            }
            closeAndDeleteCurrentPart(true);
            this.currentIdx++;
        }
    }

    private void openNextPart() throws IOException {
        SetupConfig.Part part = this.parts[this.currentIdx];
        if (!this.tmpDir.exists() && !this.tmpDir.mkdirs()) {
            throw new IOException("Cannot create temp folder: " + this.tmpDir.getAbsolutePath());
        }
        File[] listFiles = this.tmpDir.listFiles();
        String str = part.fileName + ".part";
        if (listFiles != null) {
            for (File file : listFiles) {
                if (!file.getName().equals(str)) {
                    file.delete();
                }
            }
        }
        File file2 = new File(this.tmpDir, str);
        downloadAndVerifyWithRetries(part, file2);
        this.currentFile = file2;
        this.currentPartRead = 0L;
        this.currentIn = new BufferedInputStream(new FileInputStream(file2), 262144);
        this.lastProgressAt = 0L;
        Listener listener = this.listener;
        if (listener != null) {
            listener.onPartExtractStart(part.index, this.parts.length, part.expectedBytes);
        }
    }

    private void downloadAndVerifyWithRetries(final SetupConfig.Part part, File file) throws IOException {
        IOException e = null;
        for (int i = 1; i <= 6; i++) {
            checkCancelled();
            try {
                if (!file.isFile() || file.length() != part.expectedBytes) {
                    this.fetcher.fetch(part, file, this.cancelled, new DownloadCallback() { // from class: com.ruingl.rei23.setup.PartStreamingInputStream.1
                        @Override // com.ruingl.rei23.setup.PartStreamingInputStream.DownloadCallback
                        public void onProgress(long j, long j2, long j3) {
                            if (PartStreamingInputStream.this.listener != null) {
                                PartStreamingInputStream.this.listener.onPartDownloadProgress(part.index, PartStreamingInputStream.this.parts.length, j, j2, j3, PartStreamingInputStream.this.overallFedBytes);
                            }
                        }
                    });
                }
                checkCancelled();
                if (file.length() != part.expectedBytes) {
                    file.delete();
                    throw new IOException("Part " + part.index + " size mismatch: got " + file.length() + ", expected " + part.expectedBytes);
                }
                if (part.sha256 == null || part.sha256.length() <= 0) {
                    return;
                }
                Listener listener = this.listener;
                if (listener != null) {
                    listener.onPartVerifying(part.index, this.parts.length);
                }
                String sha256File = sha256File(file, this.cancelled);
                if (part.sha256.equalsIgnoreCase(sha256File)) {
                    return;
                }
                file.delete();
                throw new IOException("Part " + part.index + " checksum mismatch (got " + sha256File.substring(0, Math.min(12, sha256File.length())) + ")");
            } catch (IOException e2) {
                e = e2;
                checkCancelled();
                if (i < 6) {
                    try {
                        Thread.sleep(Math.min(i * 2000, 10000L));
                    } catch (InterruptedException e3) {
                        Thread.currentThread().interrupt();
                        throw new IOException("Interrupted during retry backoff", e3);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Failed to download part ");
        sb.append(part.index);
        sb.append(c.a.SEPARATOR);
        sb.append(this.parts.length);
        sb.append(" after 6 attempts: ");
        sb.append(e != null ? e.getMessage() : "unknown error");
        throw new IOException(sb.toString(), e);
    }

    private void closeAndDeleteCurrentPart(boolean z) {
        Listener listener;
        InputStream inputStream = this.currentIn;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            this.currentIn = null;
        }
        File file = this.currentFile;
        if (file != null) {
            file.delete();
            this.currentFile = null;
            if (!z || (listener = this.listener) == null) {
                return;
            }
            int i = this.currentIdx;
            SetupConfig.Part[] partArr = this.parts;
            if (i < partArr.length) {
                listener.onPartDeleted(partArr[i].index, this.parts.length);
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        closeAndDeleteCurrentPart(false);
        this.finished = true;
    }

    private void checkCancelled() throws IOException {
        AtomicBoolean atomicBoolean = this.cancelled;
        if (atomicBoolean != null && atomicBoolean.get()) {
            throw new IOException(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        throw new java.io.IOException(com.facebook.internal.AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String sha256File(File file, AtomicBoolean atomicBoolean) throws IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[262144];
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        if (atomicBoolean != null && atomicBoolean.get()) {
                            break;
                        }
                        messageDigest.update(bArr, 0, read);
                    } else {
                        fileInputStream.close();
                        byte[] digest = messageDigest.digest();
                        char[] cArr = new char[digest.length * 2];
                        char[] charArray = "0123456789abcdef".toCharArray();
                        for (int i = 0; i < digest.length; i++) {
                            byte b2 = digest[i];
                            int i2 = i * 2;
                            cArr[i2] = charArray[(b2 & UByte.MAX_VALUE) >>> 4];
                            cArr[i2 + 1] = charArray[b2 & 15];
                        }
                        return new String(cArr);
                    }
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            }
        } catch (NoSuchAlgorithmException e) {
            throw new IOException("SHA-256 unavailable", e);
        }
    }

    /* loaded from: classes4.dex */
    public static final class HttpPartFetcher implements PartFetcher {
        /* JADX WARN: Code restructure failed: missing block: B:84:0x005d, code lost:
        
            if (r5 != 206) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x007b, code lost:
        
            throw new java.io.IOException("HTTP " + r5 + " for " + r27.fileName);
         */
        @Override // com.ruingl.rei23.setup.PartStreamingInputStream.PartFetcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void fetch(SetupConfig.Part part, File file, AtomicBoolean atomicBoolean, DownloadCallback downloadCallback) throws IOException {
            long j;
            long j2;
            long j3;
            long length = file.isFile() ? file.length() : 0L;
            if (length > part.expectedBytes) {
                file.delete();
                length = 0;
            }
            if (length == part.expectedBytes) {
                return;
            }
            HttpURLConnection openWithRedirects = openWithRedirects(part.url, length);
            try {
                int responseCode = openWithRedirects.getResponseCode();
                if (length > 0 && responseCode == 200) {
                    length = 0;
                } else if (length > 0 && responseCode == 416) {
                    file.delete();
                    throw new IOException("HTTP 416 range invalid for " + part.fileName);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(openWithRedirects.getInputStream(), 262144);
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        randomAccessFile.seek(length);
                        if (length == 0) {
                            randomAccessFile.setLength(0L);
                        }
                        byte[] bArr = new byte[131072];
                        long j4 = 0;
                        long j5 = 0;
                        long j6 = 0;
                        long j7 = length;
                        long currentTimeMillis = System.currentTimeMillis();
                        while (true) {
                            int read = bufferedInputStream.read(bArr);
                            if (read != -1) {
                                if (atomicBoolean != null && atomicBoolean.get()) {
                                    throw new IOException(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED);
                                }
                                randomAccessFile.write(bArr, 0, read);
                                long j8 = read;
                                long j9 = j7 + j8;
                                long j10 = j5 + j8;
                                long currentTimeMillis2 = System.currentTimeMillis();
                                long j11 = currentTimeMillis2 - currentTimeMillis;
                                if (j11 >= 800) {
                                    j = (j10 * 1000) / j11;
                                    j3 = currentTimeMillis2;
                                    j2 = 0;
                                } else {
                                    j = j4;
                                    j2 = j10;
                                    j3 = currentTimeMillis;
                                }
                                if (downloadCallback != null && (currentTimeMillis2 - j6 >= 200 || j9 >= part.expectedBytes)) {
                                    downloadCallback.onProgress(j9, part.expectedBytes, j);
                                    j6 = currentTimeMillis2;
                                }
                                currentTimeMillis = j3;
                                j7 = j9;
                                j4 = j;
                                j5 = j2;
                            } else {
                                if (downloadCallback != null) {
                                    downloadCallback.onProgress(j7, part.expectedBytes, j4);
                                }
                                randomAccessFile.close();
                                bufferedInputStream.close();
                                return;
                            }
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
                openWithRedirects.disconnect();
            }
        }

        private static HttpURLConnection openWithRedirects(String str, long j) throws IOException {
            String str2 = str;
            for (int i = 0; i < 10; i++) {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(PartStreamingInputStream.READ_TIMEOUT_MS);
                httpURLConnection.setRequestProperty("User-Agent", "ReiLM23-Setup/1.0");
                httpURLConnection.setRequestProperty("Accept-Encoding", HTTP.IDENTITY_CODING);
                if (j > 0) {
                    httpURLConnection.setRequestProperty(HttpHeaders.RANGE, "bytes=" + j + "-");
                }
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                    return httpURLConnection;
                }
                String headerField = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                if (headerField == null || headerField.isEmpty()) {
                    throw new IOException("Empty redirect Location from " + str2);
                }
                str2 = new URL(new URL(str2), headerField).toString();
            }
            throw new IOException("Too many HTTP redirects for " + str);
        }
    }
}
