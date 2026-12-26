package com.bytedance.crash.runtime;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.y;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.message.TokenParser;

/* compiled from: ProcessTrack.java */
/* loaded from: classes.dex */
public class p {
    public static final String PROC_HISTORY_PATH = "procHistory.txt";

    /* renamed from: a, reason: collision with root package name */
    private static final int f2085a = 5;

    /* renamed from: b, reason: collision with root package name */
    private static File f2086b = null;

    /* renamed from: c, reason: collision with root package name */
    private static final int f2087c = 10;
    private static final int d = 5242880;
    private static String e;

    public static void addPidFile(File file, long j) {
        String str;
        try {
            str = com.bytedance.crash.util.m.readFile(new File(file, "cmd"));
        } catch (Throwable unused) {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = NpthBus.getApplicationContext().getPackageName();
        }
        com.bytedance.crash.util.m.copyDir(file, new File(getDayTrackDir(j), str.replace(':', '_') + "_" + com.bytedance.crash.util.e.getFileDateInstance().format(new Date(j)) + "_" + file.getName()));
        com.bytedance.crash.util.m.copyAppend(new File(file, PROC_HISTORY_PATH), processTrackFile(str, j));
    }

    public static void addEvent(String str, String str2) {
        try {
            File a2 = a();
            if (a2 != null) {
                com.bytedance.crash.util.m.writeFile(a2, e + TokenParser.SP + str + TokenParser.SP + str2 + TokenParser.SP + com.bytedance.crash.util.e.a().format(new Date(System.currentTimeMillis())) + '\n', true);
            }
        } catch (Throwable unused) {
        }
    }

    public static void addEvent(String str, String str2, long j) {
        try {
            File a2 = a();
            if (a2 != null) {
                com.bytedance.crash.util.m.writeFile(a2, e + TokenParser.SP + str + TokenParser.SP + str2 + TokenParser.SP + com.bytedance.crash.util.e.a().format(new Date(j)) + '\n', true);
            }
        } catch (Throwable unused) {
        }
    }

    private static File a() {
        if (f2086b == null) {
            if (com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()) == null) {
                return null;
            }
            e = String.valueOf(Process.myPid());
            f2086b = new File(com.bytedance.crash.nativecrash.i.getProcDir(), PROC_HISTORY_PATH);
            n.getDefaultHandler().postDelayed(new Runnable() { // from class: com.bytedance.crash.runtime.p.1
                @Override // java.lang.Runnable
                public void run() {
                    p.clearIfNeed();
                }
            }, com.bytedance.apm.constant.r.APP_START_MAX_LIMIT_MS);
        }
        return f2086b;
    }

    public static File getDayTrackDir(long j) {
        return new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.PROCESS_TRACK_PATH + ((j - (j % 86400000)) / 86400000));
    }

    public static File processTrackFile(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            str = NpthBus.getApplicationContext().getPackageName();
        }
        return new File(getDayTrackDir(j), str.replace(':', '_') + ".txt");
    }

    public static m.b processTrackFiles(long j) {
        File[] listFiles = getDayTrackDir(j).listFiles(new FilenameFilter() { // from class: com.bytedance.crash.runtime.p.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.endsWith(".txt");
            }
        });
        if (listFiles == null || listFiles.length == 0) {
            return null;
        }
        return new m.b(listFiles, true);
    }

    public static void clearIfNeed() {
        File file;
        String[] list;
        if (com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext()) && (list = (file = new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.PROCESS_TRACK_PATH)).list()) != null) {
            if (list.length > 5) {
                Arrays.sort(list);
                for (int i = 0; i < list.length - 5; i++) {
                    com.bytedance.crash.util.m.deleteFile(new File(file, list[i]));
                }
            }
            String[] list2 = file.list();
            if (list2 == null) {
                return;
            }
            for (String str : list2) {
                try {
                    File file2 = new File(file, str);
                    String[] list3 = file2.list();
                    if (list3 != null && list3.length > 10) {
                        Arrays.sort(list3, new Comparator<String>() { // from class: com.bytedance.crash.runtime.p.3
                            @Override // java.util.Comparator
                            /* renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(String str2, String str3) {
                                return str3.compareTo(str2);
                            }
                        });
                        HashMap hashMap = new HashMap();
                        for (int i2 = 0; i2 < list3.length; i2++) {
                            File file3 = new File(file2, list3[i2]);
                            if (file3.isDirectory()) {
                                String a2 = a(list3[i2]);
                                if (a2.equals("")) {
                                    y.d("process name is null, delete:" + file3.getAbsolutePath());
                                    com.bytedance.crash.util.m.deleteFile(file3);
                                } else if (hashMap.containsKey(a2)) {
                                    if (((Integer) hashMap.get(a2)).intValue() >= 10) {
                                        y.d("dir number overflow, delete:" + file3.getAbsolutePath());
                                        com.bytedance.crash.util.m.deleteFile(file3);
                                    } else {
                                        hashMap.put(a2, Integer.valueOf(((Integer) hashMap.get(a2)).intValue() + 1));
                                    }
                                } else {
                                    hashMap.put(a2, 1);
                                }
                            } else if (file3.length() > 5242880) {
                                y.d("file size overflow, delete:" + file3.getAbsolutePath());
                                com.bytedance.crash.util.m.deleteFile(file3);
                            }
                        }
                    }
                } catch (Throwable th) {
                    y.e(th);
                    return;
                }
            }
        }
    }

    public static String a(String str) {
        String str2 = "";
        try {
            Matcher matcher = Pattern.compile("([\\s\\S]*)_\\d{4}-\\d{2}-\\d{2}@[\\s\\S]*").matcher(str);
            if (matcher.find()) {
                str2 = matcher.group(1);
            } else {
                y.d("NO MATCH");
            }
        } catch (Throwable th) {
            y.e(th);
        }
        return str2;
    }

    public static File findPidFile(int i, long j) {
        File dayTrackDir = getDayTrackDir(j);
        final String str = com.bytedance.crash.util.e.getFileDateInstance().format(new Date(j)) + "_" + i;
        String[] list = dayTrackDir.list(new FilenameFilter() { // from class: com.bytedance.crash.runtime.p.4
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return str2.equals(str);
            }
        });
        if (list == null || list.length == 0) {
            return null;
        }
        return new File(dayTrackDir, list[0]);
    }
}
