package com.bytedance.apm6.cpu;

import android.os.Process;
import com.bytedance.librarian.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* compiled from: CgroupFetcher.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1350a = ":cpuset:";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1351b = ":cpu:";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1352c = "/bg_non_interactive";
    private static final String d = "/background";
    private static final String e = "/";
    private static final String f = "/top-app";

    /* renamed from: g, reason: collision with root package name */
    private static final String f1353g = "/foreground";
    private static final String h = "/background";
    private static final String i = "/";

    /* compiled from: CgroupFetcher.java */
    /* loaded from: classes.dex */
    public enum a {
        TOP_APP,
        FOREGROUND,
        BACKGROUND,
        UNKNOWN
    }

    public static a getGroupLevel() {
        String str;
        String str2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cgroup").getPath()), 100);
            str = "";
            str2 = "";
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.contains(f1350a)) {
                    str = readLine;
                    break;
                }
                if (readLine.contains(f1351b)) {
                    str2 = readLine;
                }
            }
            bufferedReader.close();
        } catch (Throwable unused) {
        }
        if (str2.isEmpty() && str.isEmpty()) {
            return a.UNKNOWN;
        }
        if (!str.isEmpty()) {
            if (str.endsWith(f)) {
                return a.TOP_APP;
            }
            if (str.endsWith(f1353g)) {
                return a.FOREGROUND;
            }
            if (!str.endsWith("/background") && !str.endsWith(c.a.SEPARATOR)) {
                return a.UNKNOWN;
            }
            return a.BACKGROUND;
        }
        if (!str2.isEmpty()) {
            if (str2.endsWith(c.a.SEPARATOR)) {
                return a.FOREGROUND;
            }
            if (str2.endsWith(f1352c) || str2.endsWith("/background")) {
                return a.BACKGROUND;
            }
        }
        return a.UNKNOWN;
    }
}
