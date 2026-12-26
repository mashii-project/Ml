package com.bytedance.crash.nativecrash;

import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.util.k;
import com.bytedance.crash.util.p;
import com.bytedance.librarian.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FDLeakTagger.java */
/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1960a = "unknown";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1961b = "socket";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1962c = "pipe";
    private static final String d = "dev-ashmem";
    private static final String e = "anon_inode-eventpoll";
    private static final String f = "anon_inode-dmabuf";

    /* renamed from: g, reason: collision with root package name */
    private static final String f1963g = "anon_inode-eventfd";
    private static final String h = "anon_inode-inotify";
    private static final String i = "anon_inode-sync_fence";
    private static final String j = "anon_inode-timerfd";
    private static final String k = "anon_inode-malitl";
    private static final String l = "mmkv";
    private static final String m = "dataloader";
    private static final String n = "app_indicators";
    private static final String o = "db";
    private static final String p = "apk";
    private static final String q = "storage";

    d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(File file, Map<String, String> map) {
        try {
            b(file, map);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0053 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:9:0x001d, B:12:0x0024, B:14:0x002a, B:17:0x0034, B:39:0x003d, B:27:0x0046, B:29:0x0053, B:30:0x0057, B:36:0x0063, B:33:0x0070, B:20:0x0042), top: B:8:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(File file, Map<String, String> map) {
        BufferedReader bufferedReader;
        String str;
        Integer num;
        if (file.exists()) {
            HashMap hashMap = new HashMap();
            int i2 = 0;
            String str2 = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                } catch (Throwable th) {
                    th = th;
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                    p.close(bufferedReader);
                    if (hashMap.isEmpty()) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
            if (bufferedReader.readLine() == null) {
                return;
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split("\\s++");
                if (split.length != 0) {
                    if (split[0].length() == 0) {
                        if (split.length >= 3) {
                            str = split[split.length - 1];
                            if (str.startsWith(k.REMOTE_ADDR_PREFIX)) {
                                str = split[split.length - 2];
                            }
                            String a2 = a(str);
                            num = (Integer) hashMap.get(a2);
                            if (num == null) {
                                hashMap.put(a2, Integer.valueOf(num.intValue() + 1));
                            } else {
                                hashMap.put(a2, 1);
                            }
                        }
                    } else if (split.length >= 2) {
                        str = split[split.length - 1];
                        if (str.startsWith(k.REMOTE_ADDR_PREFIX)) {
                        }
                        String a22 = a(str);
                        num = (Integer) hashMap.get(a22);
                        if (num == null) {
                        }
                    }
                }
            }
            p.close(bufferedReader);
            if (hashMap.isEmpty()) {
                for (String str3 : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(str3)).intValue();
                    if (i2 < intValue) {
                        str2 = str3;
                        i2 = intValue;
                    }
                }
                map.put(com.bytedance.crash.entity.b.FD_LEAK_REASON, str2);
            }
        }
    }

    private static String a(String str) {
        if (str.startsWith("socket:")) {
            return f1961b;
        }
        if (str.startsWith("pipe:")) {
            return f1962c;
        }
        if (str.equals("/dev/ashmem")) {
            return d;
        }
        if (str.startsWith("anon_inode:")) {
            if (str.contains("eventpoll")) {
                return e;
            }
            if (str.contains("dmabuf")) {
                return f;
            }
            if (str.contains("eventfd")) {
                return f1963g;
            }
            if (str.contains("inotify")) {
                return h;
            }
            if (str.contains("sync_fence")) {
                return i;
            }
            if (str.contains("timerfd")) {
                return j;
            }
            if (str.contains("malitl")) {
                return k;
            }
        }
        if (str.contains("/mmkv/")) {
            return l;
        }
        if (str.contains("/dataloader/")) {
            return m;
        }
        if (str.contains("/app_indicators/")) {
            return n;
        }
        String[] split = str.split(c.a.SEPARATOR);
        if (split.length > 0) {
            String str2 = split[split.length - 1];
            if (str2.contains(".db")) {
                return "db";
            }
            if (str2.endsWith(".apk")) {
                return p;
            }
        }
        return str.startsWith("/storage") ? "storage" : "unknown";
    }
}
