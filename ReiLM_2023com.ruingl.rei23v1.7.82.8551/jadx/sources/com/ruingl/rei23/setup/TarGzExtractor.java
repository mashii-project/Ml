package com.ruingl.rei23.setup;

import com.bytedance.apm.constant.i;
import com.bytedance.librarian.c;
import com.facebook.internal.AnalyticsEvents;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.apache.http.message.TokenParser;

/* loaded from: classes4.dex */
public final class TarGzExtractor {
    private static final int BLOCK_SIZE = 512;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final Charset US_ASCII = Charset.forName("US-ASCII");

    /* loaded from: classes4.dex */
    public interface ExtractListener {
        void onEntryExtracted(long j, long j2, String str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x025c, code lost:
    
        throw new java.io.EOFException("Unexpected EOF extracting " + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0071, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0074, code lost:
    
        if (r33 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0076, code lost:
    
        r33.onEntryExtracted(r18, r20, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0087, code lost:
    
        return new long[]{r18, r20};
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long[] extract(InputStream inputStream, File file, AtomicBoolean atomicBoolean, ExtractListener extractListener) throws IOException {
        byte[] bArr;
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("Cannot create destination directory: " + file.getAbsolutePath());
        }
        String str = file.getCanonicalPath() + File.separator;
        int i = 512;
        byte[] bArr2 = new byte[512];
        byte[] bArr3 = new byte[131072];
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream, 262144);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        String str2 = null;
        String str3 = null;
        long j4 = -1;
        loop0: while (true) {
            try {
                checkCancelled(atomicBoolean);
                int readFullyOrEof = readFullyOrEof(gZIPInputStream, bArr2, 0, i);
                if (readFullyOrEof == 0) {
                    break;
                }
                if (readFullyOrEof < i) {
                    throw new EOFException("Truncated tar header block (" + readFullyOrEof + " bytes)");
                }
                if (isAllZero(bArr2)) {
                    drain(gZIPInputStream, bArr3, atomicBoolean);
                    break;
                }
                int i2 = 148;
                long parseOctal = parseOctal(bArr2, 148, 8);
                long j5 = j;
                long j6 = 0;
                long j7 = 0;
                int i3 = 0;
                while (i3 < i) {
                    j6 += r5 & UByte.MAX_VALUE;
                    j7 += (i3 < i2 || i3 >= 156) ? bArr2[i3] : (byte) 32;
                    i3++;
                    bArr3 = bArr3;
                    bArr2 = bArr2;
                    i = 512;
                    i2 = 148;
                }
                byte[] bArr4 = bArr2;
                byte[] bArr5 = bArr3;
                long j8 = j6;
                if (parseOctal != j8 && parseOctal != j7) {
                    throw new IOException("Invalid tar header checksum: expected " + parseOctal + ", got " + j8);
                }
                byte b2 = bArr4[156];
                bArr2 = bArr4;
                long parseSize = parseSize(bArr2, 124, 12);
                if (b2 != 120 && b2 != 103) {
                    if (b2 == 76) {
                        byte[] readExactBytes = readExactBytes(gZIPInputStream, parseSize, atomicBoolean);
                        skipPadding(gZIPInputStream, parseSize, atomicBoolean);
                        int length = readExactBytes.length;
                        while (length > 0 && readExactBytes[length - 1] == 0) {
                            length--;
                        }
                        str3 = new String(readExactBytes, 0, length, UTF_8);
                        j = j5;
                        bArr3 = bArr5;
                    } else {
                        if (str2 == null) {
                            if (str3 != null) {
                                str2 = str3;
                            } else {
                                str2 = readString(bArr2, 0, 100);
                                String readString = readString(bArr2, 345, 155);
                                if (!readString.isEmpty()) {
                                    str2 = readString + c.a.SEPARATOR + str2;
                                }
                            }
                        }
                        if (j4 < 0) {
                            j4 = parseSize;
                        }
                        String replace = str2.replace(TokenParser.ESCAPE, '/');
                        while (replace.startsWith("./")) {
                            replace = replace.substring(2);
                        }
                        String str4 = replace;
                        while (str4.startsWith(c.a.SEPARATOR)) {
                            str4 = str4.substring(1);
                        }
                        if (str4.isEmpty()) {
                            skipFully(gZIPInputStream, j4, atomicBoolean);
                            skipPadding(gZIPInputStream, j4, atomicBoolean);
                            j = j5;
                            bArr3 = bArr5;
                        } else {
                            File file2 = new File(file, str4);
                            String canonicalPath = file2.getCanonicalPath();
                            if (!canonicalPath.startsWith(str) && !canonicalPath.equals(file.getCanonicalPath())) {
                                throw new IOException("Blocked path traversal entry: " + str4);
                            }
                            if (b2 != 53 && !str4.endsWith(c.a.SEPARATOR)) {
                                if (b2 != 48 && b2 != 0) {
                                    skipFully(gZIPInputStream, j4, atomicBoolean);
                                    skipPadding(gZIPInputStream, j4, atomicBoolean);
                                    bArr = bArr5;
                                    j = j5;
                                    bArr3 = bArr;
                                }
                                File parentFile = file2.getParentFile();
                                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                                    throw new IOException("Cannot create parent dir: " + parentFile.getAbsolutePath());
                                }
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2), 65536);
                                long j9 = j4;
                                while (j9 > 0) {
                                    try {
                                        checkCancelled(atomicBoolean);
                                        byte[] bArr6 = bArr5;
                                        int read = gZIPInputStream.read(bArr6, 0, (int) Math.min(131072, j9));
                                        if (read < 0) {
                                            break loop0;
                                        }
                                        bufferedOutputStream.write(bArr6, 0, read);
                                        long j10 = read;
                                        j9 -= j10;
                                        j3 += j10;
                                        bArr5 = bArr6;
                                    } finally {
                                    }
                                }
                                bArr = bArr5;
                                bufferedOutputStream.close();
                                skipPadding(gZIPInputStream, j4, atomicBoolean);
                                j2++;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (extractListener != null && currentTimeMillis - j5 >= 250) {
                                    extractListener.onEntryExtracted(j2, j3, str4);
                                    j = currentTimeMillis;
                                    bArr3 = bArr;
                                }
                                j = j5;
                                bArr3 = bArr;
                            }
                            bArr = bArr5;
                            if (!file2.exists() && !file2.mkdirs()) {
                                throw new IOException("Cannot create directory: " + file2.getAbsolutePath());
                            }
                            if (j4 > 0) {
                                skipFully(gZIPInputStream, j4, atomicBoolean);
                                skipPadding(gZIPInputStream, j4, atomicBoolean);
                            }
                            j = j5;
                            bArr3 = bArr;
                        }
                        str2 = null;
                        str3 = null;
                        j4 = -1;
                    }
                    i = 512;
                }
                byte[] readExactBytes2 = readExactBytes(gZIPInputStream, parseSize, atomicBoolean);
                skipPadding(gZIPInputStream, parseSize, atomicBoolean);
                if (b2 == 120) {
                    String[] parsePax = parsePax(readExactBytes2);
                    String str5 = parsePax[0];
                    if (str5 != null) {
                        str2 = str5;
                    }
                    String str6 = parsePax[1];
                    if (str6 != null) {
                        try {
                            j4 = Long.parseLong(str6);
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                bArr3 = bArr5;
                j = j5;
                i = 512;
            } finally {
            }
        }
    }

    private static String[] parsePax(byte[] bArr) {
        int length = bArr.length;
        String str = null;
        String str2 = null;
        int i = 0;
        while (i < length) {
            int i2 = i;
            while (i2 < length && bArr[i2] != 32) {
                i2++;
            }
            if (i2 < length) {
                try {
                    int parseInt = Integer.parseInt(new String(bArr, i, i2 - i, US_ASCII));
                    if (parseInt <= 0 || (i = i + parseInt) > length) {
                        break;
                    }
                    int i3 = i2 + 1;
                    String str3 = new String(bArr, i3, ((i <= i3 || bArr[i + (-1)] != 10) ? i : i - 1) - i3, UTF_8);
                    int indexOf = str3.indexOf(61);
                    if (indexOf > 0) {
                        String substring = str3.substring(0, indexOf);
                        String substring2 = str3.substring(indexOf + 1);
                        if ("path".equals(substring)) {
                            str = substring2;
                        } else if (i.PERF_DISK_FILE_SIZE.equals(substring)) {
                            str2 = substring2;
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return new String[]{str, str2};
    }

    private static boolean isAllZero(byte[] bArr) {
        for (byte b2 : bArr) {
            if (b2 != 0) {
                return false;
            }
        }
        return true;
    }

    private static String readString(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        int i4 = i;
        while (i4 < i3 && bArr[i4] != 0) {
            i4++;
        }
        return new String(bArr, i, i4 - i, UTF_8);
    }

    private static long parseOctal(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            byte b2 = bArr[i];
            if (b2 != 32 && b2 != 0) {
                break;
            }
            i++;
        }
        long j = 0;
        while (i < i3) {
            byte b3 = bArr[i];
            if (b3 < 48 || b3 > 55) {
                break;
            }
            j = (j << 3) + (b3 - 48);
            i++;
        }
        return j;
    }

    private static long parseSize(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i];
        if ((b2 & ByteCompanionObject.MIN_VALUE) == 0) {
            return parseOctal(bArr, i, i2);
        }
        long j = b2 & ByteCompanionObject.MAX_VALUE;
        for (int i3 = 1; i3 < i2; i3++) {
            j = (j << 8) | (bArr[i + i3] & UByte.MAX_VALUE);
        }
        return j;
    }

    private static int readFullyOrEof(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i + i3, i2 - i3);
            if (read < 0) {
                return i3;
            }
            i3 += read;
        }
        return i3;
    }

    private static byte[] readExactBytes(InputStream inputStream, long j, AtomicBoolean atomicBoolean) throws IOException {
        if (j > 4194304) {
            throw new IOException("Tar metadata block too large: " + j);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) j);
        byte[] bArr = new byte[4096];
        while (j > 0) {
            checkCancelled(atomicBoolean);
            int read = inputStream.read(bArr, 0, (int) Math.min(4096, j));
            if (read < 0) {
                throw new EOFException("Unexpected EOF in tar metadata");
            }
            byteArrayOutputStream.write(bArr, 0, read);
            j -= read;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static void skipPadding(InputStream inputStream, long j, AtomicBoolean atomicBoolean) throws IOException {
        long j2 = j % 512;
        if (j2 != 0) {
            skipFully(inputStream, 512 - j2, atomicBoolean);
        }
    }

    private static void skipFully(InputStream inputStream, long j, AtomicBoolean atomicBoolean) throws IOException {
        byte[] bArr = new byte[8192];
        while (j > 0) {
            checkCancelled(atomicBoolean);
            int read = inputStream.read(bArr, 0, (int) Math.min(8192, j));
            if (read < 0) {
                throw new EOFException("Unexpected EOF while skipping tar bytes");
            }
            j -= read;
        }
    }

    private static void drain(InputStream inputStream, byte[] bArr, AtomicBoolean atomicBoolean) throws IOException {
        do {
            checkCancelled(atomicBoolean);
        } while (inputStream.read(bArr) >= 0);
    }

    private static void checkCancelled(AtomicBoolean atomicBoolean) throws IOException {
        if (atomicBoolean != null && atomicBoolean.get()) {
            throw new IOException(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED);
        }
    }

    private TarGzExtractor() {
    }
}
