package com.bytedance.crash.util;

import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.facebook.appevents.UserDataStore;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: FDsFileModifier.java */
/* loaded from: classes.dex */
public class k {
    public static final String REMOTE_ADDR_PREFIX = "remote_addr:";

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f A[Catch: all -> 0x00cf, TryCatch #3 {all -> 0x00cf, blocks: (B:10:0x005c, B:14:0x0066, B:20:0x0076, B:27:0x0089, B:29:0x008f, B:32:0x0097, B:35:0x00a2, B:39:0x00a8, B:42:0x00b2, B:45:0x00bd, B:48:0x00c7), top: B:9:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(File file, Map<Long, String> map) {
        BufferedReader bufferedReader;
        String a2;
        if (!file.exists()) {
            return;
        }
        int[] iArr = {1, 2, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        String[] strArr = {"sl", "local_address", UserDataStore.STATE, "tx_queue", "rx_queue", gsdk.impl.webview.isolate.ae.A, "tm->when", "retrnsmt", "uid", "timeout", "inode"};
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        } catch (Throwable th) {
            th = th;
        }
        try {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                p.close(bufferedReader);
                return;
            }
            String[] split = readLine.split("\\s+");
            if (split.length <= iArr[10]) {
                p.close(bufferedReader);
                return;
            }
            for (int i = 0; i < 11; i++) {
                if (!split[iArr[i]].equals(strArr[i])) {
                    p.close(bufferedReader);
                    return;
                }
            }
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    String[] split2 = readLine2.split("\\s+");
                    if (split2.length != 0) {
                        int i2 = split2[0].length() != 0 ? -1 : 0;
                        int i3 = i2 + 10;
                        if (split2.length > i3) {
                            try {
                                Long valueOf = Long.valueOf(Long.parseLong(split2[i3]));
                                if (valueOf.longValue() != 0 && (a2 = a(split2[i2 + 3])) != null) {
                                    map.put(valueOf, a2);
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                        String readLine22 = bufferedReader.readLine();
                        if (readLine22 == null) {
                            p.close(bufferedReader);
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            try {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            } finally {
                p.close(bufferedReader2);
            }
        }
    }

    private static String a(String str) {
        String c2;
        String[] split = str.split(":");
        if (split.length != 2) {
            return null;
        }
        try {
            long parseLong = Long.parseLong(split[1], 16);
            String str2 = split[0];
            if (str2.length() == 8) {
                String c3 = c(str2);
                if (c3 == null) {
                    return null;
                }
                return c3 + ":" + parseLong;
            }
            if (str2.length() != 32 || (c2 = c(str2.substring(24))) == null) {
                return null;
            }
            return b(str2.substring(0, 24)) + c2 + ":" + parseLong;
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    private static String b(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= 16; i += 8) {
            for (int i2 = 6; i2 >= 0; i2 -= 2) {
                int i3 = i + i2;
                sb.append(str.substring(i3, i3 + 2));
            }
            sb.append(':');
        }
        return sb.toString();
    }

    private static String c(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 6; i >= 0; i -= 2) {
            try {
                sb.append(Integer.parseInt(str.substring(i, i + 2), 16));
                if (i != 0) {
                    sb.append('.');
                }
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(File file, File file2) {
        BufferedReader bufferedReader;
        String readLine;
        if (!file2.exists()) {
            return;
        }
        HashMap hashMap = new HashMap();
        String[] strArr = {u.NATIVE_CRASH_NET_TCP, u.NATIVE_CRASH_NET_TCP6, u.NATIVE_CRASH_NET_UDP, u.NATIVE_CRASH_NET_UDP6};
        for (int i = 0; i < 4; i++) {
            a(new File(file, strArr[i]), hashMap);
        }
        ArrayList arrayList = new ArrayList();
        BufferedWriter bufferedWriter = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
            try {
                readLine = bufferedReader.readLine();
            } catch (Throwable th) {
                th = th;
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                p.close(bufferedReader);
                if (file2.delete()) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        if (readLine == null) {
            return;
        }
        arrayList.add(readLine);
        while (true) {
            String readLine2 = bufferedReader.readLine();
            if (readLine2 == null) {
                break;
            }
            String[] split = readLine2.split("\\s++");
            if (split.length != 0) {
                int i2 = split[0].length() != 0 ? -1 : 0;
                if (split.length < i2 + 3) {
                    arrayList.add(readLine2);
                } else {
                    int i3 = i2 + 2;
                    try {
                        long parseLong = Long.parseLong(split[i3]);
                        int i4 = i2 + 1;
                        int indexOf = readLine2.indexOf(split[i4]) + split[i4].length();
                        String str = readLine2.substring(0, indexOf) + readLine2.substring(indexOf).replaceFirst(split[i3], "");
                        String str2 = (String) hashMap.get(Long.valueOf(parseLong));
                        if (str2 != null) {
                            str = str + "   remote_addr:" + str2;
                        }
                        arrayList.add(str);
                    } catch (NumberFormatException unused) {
                        arrayList.add(readLine2);
                    }
                }
            }
        }
        p.close(bufferedReader);
        if (file2.delete()) {
            return;
        }
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2)));
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bufferedWriter2.write(((String) it.next()) + "\n");
                }
                p.close(bufferedWriter2);
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = bufferedWriter2;
                try {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                } finally {
                    p.close(bufferedWriter);
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void changeContentOfFDsFile(File file, File file2) {
        try {
            a(file, file2);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }
}
