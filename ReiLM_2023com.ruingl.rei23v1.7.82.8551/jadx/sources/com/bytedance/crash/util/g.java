package com.bytedance.crash.util;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Device.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2240a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f2241b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f2242c = Pattern.compile("^0-([\\d]+)$");

    private g() {
    }

    public static boolean isEmui(String str) {
        if (TextUtils.isEmpty(str)) {
            str = getEmuiInfo();
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (TextUtils.isEmpty(str) || !(lowerCase.startsWith("emotionui") || lowerCase.startsWith("magicui"))) {
            return isHWDevice();
        }
        return true;
    }

    public static String getEmuiInfo() {
        return a("ro.build.version.emui");
    }

    public static boolean isHWDevice() {
        try {
            if (TextUtils.isEmpty(Build.BRAND) || !Build.BRAND.toLowerCase(Locale.getDefault()).startsWith("hua")) {
                if (TextUtils.isEmpty(Build.MANUFACTURER)) {
                    return false;
                }
                if (!Build.MANUFACTURER.toLowerCase(Locale.getDefault()).startsWith("hua")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isMiui() {
        if (!f2240a) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    com.bytedance.crash.upload.g.sIsMiui = true;
                    f2240a = true;
                    return com.bytedance.crash.upload.g.sIsMiui;
                }
            } catch (Exception unused) {
            }
            f2240a = true;
        }
        return com.bytedance.crash.upload.g.sIsMiui;
    }

    public static boolean isFlyme() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    private static String a(String str) {
        return ab.getSystemProperty(str);
    }

    public static int getCpuCoreNumbers() {
        int i = f2241b;
        if (i > 0) {
            return i;
        }
        int b2 = b("/sys/devices/system/cpu/possible");
        if (b2 <= 0) {
            b2 = b("/sys/devices/system/cpu/present");
        }
        if (b2 <= 0) {
            b2 = d("/sys/devices/system/cpu/");
        }
        if (b2 <= 0) {
            b2 = Runtime.getRuntime().availableProcessors();
        }
        if (b2 <= 0) {
            b2 = 1;
        }
        f2241b = b2;
        return b2;
    }

    private static int b(String str) {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
            try {
                String readLine = bufferedReader2.readLine();
                if (readLine == null) {
                    p.close(bufferedReader2);
                    return -1;
                }
                int c2 = c(readLine);
                p.close(bufferedReader2);
                return c2;
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                p.close(bufferedReader);
                return -1;
            }
        } catch (Throwable unused2) {
        }
    }

    private static int c(String str) {
        Matcher matcher = f2242c.matcher(str);
        if (matcher.matches()) {
            try {
                return Integer.parseInt(matcher.group(1)) + 1;
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    private static int d(String str) {
        try {
            File[] listFiles = new File(str).listFiles(new FilenameFilter() { // from class: com.bytedance.crash.util.g.1

                /* renamed from: a, reason: collision with root package name */
                private final Pattern f2243a = Pattern.compile("^cpu[\\d]+$");

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return this.f2243a.matcher(str2).matches();
                }
            });
            if (listFiles == null || listFiles.length <= 0) {
                return -1;
            }
            return listFiles.length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
