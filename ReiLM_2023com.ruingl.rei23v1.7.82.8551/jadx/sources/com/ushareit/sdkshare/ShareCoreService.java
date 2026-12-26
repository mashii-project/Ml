package com.ushareit.sdkshare;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import c.c;
import c.d;
import com.bytedance.librarian.c;
import com.muf.sdk.shareit.share.ShareItShareHelp;
import com.ushareit.sdkshare.IShareConnection;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class ShareCoreService extends Service {

    /* renamed from: a, reason: collision with root package name */
    public b f4010a;

    /* renamed from: b, reason: collision with root package name */
    public Context f4011b;

    /* loaded from: classes3.dex */
    public class a extends b {
        public a(ShareCoreService shareCoreService) {
            super();
        }

        @Override // com.ushareit.sdkshare.ShareCoreService.b, com.ushareit.sdkshare.IShareConnection
        public List<ShareFolderInfo> getShareFolderList(int i) {
            return null;
        }

        @Override // com.ushareit.sdkshare.ShareCoreService.b, com.ushareit.sdkshare.IShareConnection
        public boolean isForbidImport() {
            return true;
        }

        @Override // com.ushareit.sdkshare.ShareCoreService.b, com.ushareit.sdkshare.IShareConnection
        public boolean isMatch(Device device) {
            return false;
        }

        @Override // com.ushareit.sdkshare.ShareCoreService.b, com.ushareit.sdkshare.IShareConnection
        public List<ShareFolderInfo> writeReceivedFolder(List<ShareFolderInfo> list, int i) {
            return null;
        }
    }

    /* loaded from: classes3.dex */
    public class b extends IShareConnection.Stub {

        /* loaded from: classes3.dex */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public String f4013a;

            /* renamed from: b, reason: collision with root package name */
            public String f4014b;

            /* renamed from: c, reason: collision with root package name */
            public Uri f4015c;
            public AtomicBoolean d;
            public CountDownLatch e;

            public a(String str, Uri uri, String str2, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean) {
                this.f4013a = str;
                this.f4015c = uri;
                this.f4014b = str2;
                this.e = countDownLatch;
                this.d = atomicBoolean;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                } finally {
                    try {
                    } finally {
                    }
                }
                if (this.d.get()) {
                    return;
                }
                b.this.a(this.f4013a, this.f4015c, this.f4014b);
            }
        }

        public b() {
        }

        public final int a(String str) {
            try {
                Bundle call = ShareCoreService.this.getContentResolver().call(Uri.parse("content://" + str + ".GameResourceContentProvider/"), ShareResourceContentProvider.METHOD_CHECK_CALLER_INFO, (String) null, (Bundle) null);
                if (call == null) {
                    return 1;
                }
                return call.getInt(ShareResourceContentProvider.EXTRA_SHARE_FOLDER_INFO_VER, 1);
            } catch (Exception e) {
                c.a("ShareCoreService", "", e);
                return 1;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v7, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r10v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(String str, Uri uri, String str2) {
            Uri uri2;
            String str3;
            FileOutputStream fileOutputStream;
            FileOutputStream fileOutputStream2;
            InputStream inputStream;
            ReadableByteChannel readableByteChannel;
            InputStream inputStream2;
            ?? r10;
            FileOutputStream fileOutputStream3;
            File file;
            FileChannel channel;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str2.startsWith(c.a.SEPARATOR) ? "" : c.a.SEPARATOR);
            sb.append(str2);
            String sb2 = sb.toString();
            if (TextUtils.isEmpty(sb2)) {
                throw new IOException("path is empty!");
            }
            if (b.a.a().isForbidImport()) {
                throw new IOException("forbid import, exit and delete all resources!");
            }
            File file2 = new File(sb2);
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (str2.startsWith(c.a.SEPARATOR)) {
                str3 = str2.substring(1);
                uri2 = uri;
            } else {
                uri2 = uri;
                str3 = str2;
            }
            Uri withAppendedPath = Uri.withAppendedPath(uri2, str3);
            FileOutputStream fileOutputStream4 = null;
            if (file2.exists()) {
                c.c.b("ShareCoreService", "file exist already, " + file2);
                try {
                    ShareCoreService.this.getContentResolver().delete(withAppendedPath, null, null);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            try {
                inputStream2 = ShareCoreService.this.getContentResolver().openInputStream(withAppendedPath);
                try {
                    readableByteChannel = Channels.newChannel(inputStream2);
                    try {
                        try {
                            file = new File(parentFile, file2.getName() + ".sitmp");
                            try {
                                if (file.exists()) {
                                    file.delete();
                                }
                                fileOutputStream3 = new FileOutputStream(file);
                                try {
                                    channel = fileOutputStream3.getChannel();
                                } catch (IOException e) {
                                    e = e;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                fileOutputStream = null;
                                fileOutputStream2 = null;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            fileOutputStream = null;
                            fileOutputStream2 = fileOutputStream;
                            r10 = fileOutputStream2;
                            if (r10 != 0) {
                                try {
                                    if (r10.exists()) {
                                        r10.delete();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    inputStream = inputStream2;
                                    inputStream2 = inputStream;
                                    fileOutputStream4 = fileOutputStream2;
                                    fileOutputStream3 = fileOutputStream;
                                    c.a.a(inputStream2);
                                    c.a.a(readableByteChannel);
                                    c.a.a(fileOutputStream3);
                                    c.a.a(fileOutputStream4);
                                    throw th;
                                }
                            }
                            c.c.a("ShareCoreService", "writeReceivedFolder " + withAppendedPath, e);
                            throw e;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        fileOutputStream2 = null;
                        inputStream = inputStream2;
                        inputStream2 = inputStream;
                        fileOutputStream4 = fileOutputStream2;
                        fileOutputStream3 = fileOutputStream;
                        c.a.a(inputStream2);
                        c.a.a(readableByteChannel);
                        c.a.a(fileOutputStream3);
                        c.a.a(fileOutputStream4);
                        throw th;
                    }
                    try {
                        ByteBuffer allocate = ByteBuffer.allocate(4096);
                        while (readableByteChannel.read(allocate) != -1) {
                            allocate.flip();
                            while (allocate.hasRemaining()) {
                                channel.write(allocate);
                            }
                            allocate.clear();
                        }
                        if (b.a.a().isForbidImport()) {
                            throw new IOException("forbid import, exit and delete all resources!");
                        }
                        if (!file.exists()) {
                            throw new IOException("copy to temp file failed! tempFile : " + file);
                        }
                        if (!file.renameTo(file2)) {
                            throw new IOException("rename temp file to target file failed! tempFile : " + file.getAbsolutePath() + " target file : " + file2.getAbsolutePath());
                        }
                        File file3 = new File(new File(ShareCoreService.this.getExternalFilesDir(""), "/shareit_import/" + new File(str).getName()), str2);
                        if (file3.exists()) {
                            file3.delete();
                        }
                        ShareCoreService.this.getContentResolver().delete(withAppendedPath, null, null);
                        c.a.a(inputStream2);
                        c.a.a(readableByteChannel);
                        c.a.a(fileOutputStream3);
                        c.a.a(channel);
                    } catch (IOException e4) {
                        e = e4;
                        fileOutputStream4 = channel;
                        fileOutputStream = fileOutputStream3;
                        fileOutputStream2 = fileOutputStream4;
                        r10 = file;
                        if (r10 != 0) {
                        }
                        c.c.a("ShareCoreService", "writeReceivedFolder " + withAppendedPath, e);
                        throw e;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream4 = channel;
                        c.a.a(inputStream2);
                        c.a.a(readableByteChannel);
                        c.a.a(fileOutputStream3);
                        c.a.a(fileOutputStream4);
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    fileOutputStream = null;
                    readableByteChannel = null;
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                    fileOutputStream2 = null;
                    readableByteChannel = null;
                }
            } catch (IOException e6) {
                e = e6;
                fileOutputStream = null;
                inputStream2 = null;
                readableByteChannel = null;
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
                fileOutputStream2 = null;
                inputStream = null;
                readableByteChannel = null;
                inputStream2 = inputStream;
                fileOutputStream4 = fileOutputStream2;
                fileOutputStream3 = fileOutputStream;
                c.a.a(inputStream2);
                c.a.a(readableByteChannel);
                c.a.a(fileOutputStream3);
                c.a.a(fileOutputStream4);
                throw th;
            }
        }

        public final void a(Collection<String> collection, List<ShareFolderInfo> list, int i) {
            List<String> a2;
            if (collection == null || collection.size() <= 0) {
                return;
            }
            for (String str : collection) {
                ArrayList arrayList = new ArrayList();
                File file = new File(str);
                if (file.isDirectory() && (a2 = c.b.a(file, null)) != null && a2.size() != 0) {
                    arrayList.addAll(a2);
                }
                if (arrayList.size() > 0) {
                    list.add(new ShareFolderInfo(str, 0L, arrayList.size(), arrayList, FileProvider.getUriForFile(ShareCoreService.this.f4011b, ShareCoreService.this.f4011b.getPackageName() + ".SDKShare", file).toString(), i));
                }
            }
        }

        @Override // com.ushareit.sdkshare.IShareConnection
        public ShareAppInfo getShareAppInfo() {
            String packageName = ShareCoreService.this.f4011b.getPackageName();
            String str = "";
            int i = 0;
            try {
                PackageInfo packageInfo = ShareCoreService.this.getPackageManager().getPackageInfo(packageName, 0);
                if (packageInfo != null) {
                    str = packageInfo.versionName;
                    i = packageInfo.versionCode;
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
            return new ShareAppInfo(packageName, "1.0.2", 2L, str, i);
        }

        public List<ShareFolderInfo> getShareFolderList(int i) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 21) {
                c.c.a("ShareCoreService", "SDKShare support to sdk version 21, current sdk version is " + i2);
                return null;
            }
            String a2 = c.a.a(ShareCoreService.this.f4011b);
            if (!b.b.a(ShareCoreService.this.f4011b, a2)) {
                c.c.a("ShareCoreService", "Calling package " + a2 + " signature verification fail");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int a3 = a(a2);
            a(d.a(ShareCoreService.this.f4011b), arrayList, a3);
            a(b.a.a().onPrepareShareFiles(), arrayList, a3);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ShareCoreService.this.f4011b.grantUriPermission(a2, Uri.parse(((ShareFolderInfo) it.next()).getBaseUri()), 193);
            }
            return arrayList;
        }

        @Override // com.ushareit.sdkshare.IShareConnection
        public boolean grantReadPermission(List<String> list) {
            int i = Build.VERSION.SDK_INT;
            boolean z = false;
            if (i < 21) {
                c.c.a("ShareCoreService", "SDKShare support to sdk version 21, current sdk version is " + i);
                return false;
            }
            String a2 = c.a.a(ShareCoreService.this.f4011b);
            if (!b.b.a(ShareCoreService.this.f4011b, a2)) {
                c.c.a("ShareCoreService", "Calling package " + a2 + " signature verification fail");
                return false;
            }
            Collection<String> a3 = d.a(ShareCoreService.this.f4011b);
            List<String> onPrepareShareFiles = b.a.a().onPrepareShareFiles();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(a3);
            arrayList.addAll(onPrepareShareFiles);
            if (list == null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Log.d("ShareCoreService", "grantUriPermission all : " + str);
                    Context context = ShareCoreService.this.f4011b;
                    context.grantUriPermission(a2, FileProvider.getUriForFile(context, ShareCoreService.this.f4011b.getPackageName() + ".SDKShare", new File(str)), 129);
                    z = true;
                }
            } else {
                for (String str2 : list) {
                    if (arrayList.contains(str2)) {
                        Log.d("ShareCoreService", "grantUriPermission : " + str2);
                        Context context2 = ShareCoreService.this.f4011b;
                        context2.grantUriPermission(a2, FileProvider.getUriForFile(context2, ShareCoreService.this.f4011b.getPackageName() + ".SDKShare", new File(str2)), 129);
                        z = true;
                    }
                }
            }
            return z;
        }

        public boolean isForbidImport() {
            String a2 = c.a.a(ShareCoreService.this.f4011b);
            if (b.b.a(ShareCoreService.this.f4011b, a2)) {
                return b.a.a().isForbidImport();
            }
            c.c.a("ShareCoreService", "Calling package " + a2 + " signature verification fail");
            return false;
        }

        public boolean isMatch(Device device) {
            String a2 = c.a.a(ShareCoreService.this.f4011b);
            if (b.b.a(ShareCoreService.this.f4011b, a2)) {
                return b.a.a().isMatch(device);
            }
            c.c.a("ShareCoreService", "Calling package " + a2 + " signature verification fail");
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:112:0x01c6, code lost:
        
            if (r1 != null) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x01dd, code lost:
        
            r3 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x01da, code lost:
        
            r1.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:139:0x01d8, code lost:
        
            if (r1 == null) goto L59;
         */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0390  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x03d8 A[EDGE_INSN: B:74:0x03d8->B:75:0x03d8 BREAK  A[LOOP:0: B:17:0x0093->B:35:0x023c], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<ShareFolderInfo> writeReceivedFolder(List<ShareFolderInfo> list, int i) {
            String str;
            String str2;
            ArrayList arrayList;
            String str3;
            String str4;
            String str5;
            String str6;
            AtomicBoolean atomicBoolean;
            Cursor cursor;
            ArrayList arrayList2;
            Cursor cursor2;
            long j;
            AtomicBoolean atomicBoolean2;
            String str7;
            String str8;
            String str9;
            String str10;
            String str11;
            String str12;
            String str13;
            String str14 = "_display_name";
            String str15 = " count : ";
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 21) {
                c.c.a("ShareCoreService", "SDKShare support to sdk version 21, current sdk version is " + i2);
                return null;
            }
            String a2 = c.a.a(ShareCoreService.this.f4011b);
            if (!b.b.a(ShareCoreService.this.f4011b, a2)) {
                c.c.a("ShareCoreService", "Calling package " + a2 + " signature verification fail");
                return null;
            }
            ShareItShareHelp.setAsRecipient(ShareCoreService.this.f4011b);
            String str16 = "";
            String str17 = " ";
            String str18 = "Android/data";
            String str19 = "content://";
            if (a(a2) > 1) {
                c.c.b("ShareCoreService", "writeReceivedFolder  called! flags : " + i);
                ArrayList arrayList3 = new ArrayList();
                AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
                if (list != null && !list.isEmpty()) {
                    for (ShareFolderInfo shareFolderInfo : list) {
                        String folderPath = shareFolderInfo.getFolderPath();
                        if (!TextUtils.isEmpty(folderPath) && folderPath.contains(str18)) {
                            ShareCoreService.this.getExternalFilesDir(str16);
                        }
                        File file = new File(folderPath);
                        if (!file.exists()) {
                            c.c.b("ShareCoreService", "writeReceivedFolder : " + folderPath + str17 + file.mkdirs());
                        }
                        if (shareFolderInfo.getFileCount() <= 0) {
                            Log.w("ShareCoreService", "SDKShare fileInfo is null or empty.");
                            str4 = folderPath;
                            atomicBoolean = atomicBoolean3;
                            arrayList2 = arrayList3;
                            str3 = str19;
                            str5 = str16;
                            str6 = str17;
                        } else {
                            str3 = str19;
                            long fileCount = shareFolderInfo.getFileCount();
                            str4 = folderPath;
                            str5 = str16;
                            str6 = str17;
                            long j2 = 0;
                            while (true) {
                                atomicBoolean = atomicBoolean3;
                                try {
                                    String str20 = "limit " + Math.min(1000L, fileCount - j2) + " offset " + j2;
                                    cursor2 = ShareCoreService.this.getContentResolver().query(Uri.parse(str3 + a2 + ".GameResourceContentProvider/"), new String[]{str14}, null, new String[]{shareFolderInfo.getFolderPath()}, str20);
                                } catch (Exception e) {
                                    e = e;
                                    arrayList2 = arrayList3;
                                    cursor2 = null;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = null;
                                }
                                if (cursor2 != null) {
                                    try {
                                        try {
                                        } catch (Exception e2) {
                                            e = e2;
                                            arrayList2 = arrayList3;
                                        }
                                        if (cursor2.moveToFirst()) {
                                            long currentTimeMillis = System.currentTimeMillis();
                                            do {
                                                shareFolderInfo.getFileList().add(cursor2.getString(cursor2.getColumnIndex(str14)));
                                            } while (cursor2.moveToNext());
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(shareFolderInfo.getFolderPath());
                                            sb.append(str15);
                                            sb.append(cursor2.getCount());
                                            sb.append(" duration : ");
                                            arrayList2 = arrayList3;
                                            try {
                                                sb.append(System.currentTimeMillis() - currentTimeMillis);
                                                Log.d("ShareCoreService", sb.toString());
                                                j = cursor2.getCount();
                                                cursor2.close();
                                            } catch (Exception e3) {
                                                e = e3;
                                                c.c.a("ShareCoreService", "query content from provider failed!", e);
                                            }
                                            if (j == -1) {
                                                break;
                                            }
                                            j2 += j;
                                            Log.d("ShareCoreService", "readFileListFromProvider completed, " + j2 + str15 + j);
                                            if (j2 == fileCount) {
                                                break;
                                            }
                                            arrayList3 = arrayList2;
                                            atomicBoolean3 = atomicBoolean;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursor2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                }
                                arrayList2 = arrayList3;
                                Log.w("ShareCoreService", "no data read from cursor!");
                            }
                            Log.d("ShareCoreService", "readFileListFromProvider completed, " + j2 + " totalCount : " + fileCount);
                        }
                        Uri parse = Uri.parse(shareFolderInfo.getBaseUri());
                        if (shareFolderInfo.getFileList() == null) {
                            arrayList3 = arrayList2;
                        } else if (shareFolderInfo.getFileList().isEmpty()) {
                            arrayList3 = arrayList2;
                            arrayList3.add(new ShareFolderInfo(shareFolderInfo.getFolderPath(), new ArrayList(), shareFolderInfo.getBaseUri(), shareFolderInfo.getVersion()));
                        } else {
                            ArrayList arrayList4 = arrayList2;
                            long fileCount2 = shareFolderInfo.getFileCount();
                            long min = fileCount2 <= 10 ? 1L : Math.min((fileCount2 / 10) + 1, 5L);
                            c.c.b("ShareCoreService", "writeReceivedFolder threadCount : " + min);
                            if (min <= 1) {
                                List<String> fileList = shareFolderInfo.getFileList();
                                if (fileList != null && !fileList.isEmpty()) {
                                    for (String str21 : fileList) {
                                        try {
                                        } catch (IOException unused) {
                                            str13 = str4;
                                        }
                                        if (atomicBoolean.get()) {
                                            break;
                                        }
                                        str13 = str4;
                                        try {
                                            a(str13, parse, str21);
                                        } catch (IOException unused2) {
                                            AtomicBoolean atomicBoolean4 = atomicBoolean;
                                            atomicBoolean4.set(true);
                                            atomicBoolean = atomicBoolean4;
                                            str4 = str13;
                                        }
                                        str4 = str13;
                                    }
                                }
                                str7 = str14;
                                str8 = str15;
                                str9 = str3;
                                atomicBoolean2 = atomicBoolean;
                                str11 = str4;
                                arrayList = arrayList4;
                                str10 = a2;
                            } else {
                                String str22 = str4;
                                AtomicBoolean atomicBoolean5 = atomicBoolean;
                                List<String> fileList2 = shareFolderInfo.getFileList();
                                c.c.b("ShareCoreService", "Calling doCopyFileFixThread()");
                                if (fileList2 == null || fileList2.isEmpty()) {
                                    atomicBoolean2 = atomicBoolean5;
                                    str7 = str14;
                                    str8 = str15;
                                    str9 = str3;
                                    str10 = a2;
                                    arrayList = arrayList4;
                                    str11 = str22;
                                } else {
                                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(5);
                                    CountDownLatch countDownLatch = new CountDownLatch(fileList2.size());
                                    for (String str23 : fileList2) {
                                        if (atomicBoolean5.get()) {
                                            countDownLatch.countDown();
                                        } else {
                                            AtomicBoolean atomicBoolean6 = atomicBoolean5;
                                            newFixedThreadPool.execute(new a(str22, parse, str23, countDownLatch, atomicBoolean6));
                                            arrayList4 = arrayList4;
                                            str22 = str22;
                                            str18 = str18;
                                            a2 = a2;
                                            str14 = str14;
                                            atomicBoolean5 = atomicBoolean6;
                                            str15 = str15;
                                            str3 = str3;
                                        }
                                    }
                                    atomicBoolean2 = atomicBoolean5;
                                    str7 = str14;
                                    str8 = str15;
                                    str9 = str3;
                                    str10 = a2;
                                    arrayList = arrayList4;
                                    str11 = str22;
                                    str12 = str18;
                                    newFixedThreadPool.shutdown();
                                    try {
                                        countDownLatch.await();
                                    } catch (InterruptedException unused3) {
                                    }
                                    c.c.b("ShareCoreService", "Calling doCopyFileByThread() end");
                                    if (!atomicBoolean2.get()) {
                                        break;
                                    }
                                    c.c.b("ShareCoreService", "writeReceivedFolder  end : " + str11);
                                    arrayList.add(new ShareFolderInfo(shareFolderInfo.getFolderPath(), new ArrayList(), shareFolderInfo.getBaseUri(), shareFolderInfo.getVersion()));
                                    arrayList3 = arrayList;
                                    str18 = str12;
                                    str16 = str5;
                                    a2 = str10;
                                    str14 = str7;
                                    str17 = str6;
                                    atomicBoolean3 = atomicBoolean2;
                                    str15 = str8;
                                    str19 = str9;
                                }
                            }
                            str12 = str18;
                            if (!atomicBoolean2.get()) {
                            }
                        }
                        str19 = str3;
                        str16 = str5;
                        atomicBoolean3 = atomicBoolean;
                        str17 = str6;
                    }
                }
                arrayList = arrayList3;
                if (arrayList.isEmpty()) {
                    return null;
                }
                return arrayList;
            }
            String str24 = "";
            String str25 = " ";
            c.c.b("ShareCoreService", "writeReceivedFolderOld  called!");
            if (list != null && !list.isEmpty()) {
                for (ShareFolderInfo shareFolderInfo2 : list) {
                    String folderPath2 = shareFolderInfo2.getFolderPath();
                    if (TextUtils.isEmpty(folderPath2) || !folderPath2.contains("Android/data")) {
                        str = str24;
                    } else {
                        str = str24;
                        ShareCoreService.this.getExternalFilesDir(str);
                    }
                    File file2 = new File(folderPath2);
                    if (file2.exists()) {
                        str2 = str25;
                    } else {
                        boolean mkdirs = file2.mkdirs();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("writeReceivedFolder22 : ");
                        sb2.append(folderPath2);
                        str2 = str25;
                        sb2.append(str2);
                        sb2.append(mkdirs);
                        c.c.b("ShareCoreService", sb2.toString());
                    }
                    if (shareFolderInfo2.getFileList() != null && !shareFolderInfo2.getFileList().isEmpty()) {
                        Iterator<String> it = shareFolderInfo2.getFileList().iterator();
                        while (it.hasNext()) {
                            String str26 = folderPath2 + it.next();
                            if (!TextUtils.isEmpty(str26)) {
                                File file3 = new File(str26);
                                if (file3.exists()) {
                                    file3.delete();
                                }
                                File parentFile = file3.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                try {
                                    file3.createNewFile();
                                } catch (IOException e4) {
                                    Log.w("ShareCoreService", "writeReceivedFolder", e4);
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                    str24 = str;
                    str25 = str2;
                }
            }
            ShareCoreService.this.f4011b.grantUriPermission(a2, Uri.parse("content://" + (ShareCoreService.this.f4011b.getPackageName() + ".SDKShare") + "/sdkshare"), 130);
            return list;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4010a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f4011b = this;
        if (a.b.f71a == null) {
            if (!getSharedPreferences("mufsdk_shareit", 0).getBoolean("share_enable", true)) {
                a.b.f71a = null;
                b.a.f164b = null;
            } else {
                String string = getSharedPreferences("mufsdk_shareit", 0).getString("share_keywords", "");
                if (!TextUtils.isEmpty(string)) {
                    String[] split = string.split(",");
                    LinkedList<String> linkedList = a.b.f73c;
                    linkedList.clear();
                    linkedList.addAll(Arrays.asList(split));
                }
                a.a aVar = new a.a(this);
                a.b.f71a = aVar;
                b.a.f164b = aVar;
            }
        }
        this.f4010a = getSharedPreferences("mufsdk_shareit", 0).getBoolean("share_enable", true) ? new b() : new a(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.d("ShareCoreService", "onDestroy");
        String a2 = c.a.a(this.f4011b);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        Collection<String> a3 = d.a(this.f4011b);
        List<String> onPrepareShareFiles = b.a.a().onPrepareShareFiles();
        ArrayList arrayList = new ArrayList();
        if (a3 != null) {
            arrayList.addAll(a3);
        }
        if (onPrepareShareFiles != null) {
            arrayList.addAll(onPrepareShareFiles);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (Build.VERSION.SDK_INT >= 26) {
                Context context = this.f4011b;
                context.revokeUriPermission(a2, FileProvider.getUriForFile(context, this.f4011b.getPackageName() + ".SDKShare", new File(str)), 1);
            } else {
                Context context2 = this.f4011b;
                context2.revokeUriPermission(FileProvider.getUriForFile(context2, this.f4011b.getPackageName() + ".SDKShare", new File(str)), 1);
            }
        }
    }
}
