package com.bytedance.crash.nativecrash;

import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.p;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AsanReport.java */
/* loaded from: classes.dex */
public class a {
    public static final String LOG_TAG = "AsanReport";
    private static final Pattern l = Pattern.compile("(?<===).*?(?===ERROR)");
    private static final Pattern m = Pattern.compile("(?<=AddressSanitizer:).*?(?=on)");
    private static final Pattern n = Pattern.compile("(?<=asan/).*?(?=/asan_report)");
    private static final Pattern o = Pattern.compile("__asan_handle_no_return");
    private static final Pattern p = Pattern.compile("(?<=\\().*?(?=\\+)");

    /* renamed from: a, reason: collision with root package name */
    private String f1950a;

    /* renamed from: b, reason: collision with root package name */
    private String f1951b;

    /* renamed from: c, reason: collision with root package name */
    private String f1952c;
    private String d;
    private String e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private String f1953g;
    private long h;
    private String i;
    private final boolean j = true;
    private final Map<String, String> k = new HashMap();

    public boolean getAsanExceptionFlag() {
        return true;
    }

    public String getAsanPid() {
        return this.f1950a;
    }

    public String getAsanTid() {
        return this.f1951b;
    }

    public String getAsanProcessName() {
        return this.f1952c;
    }

    public String getAsanThreadName() {
        return this.d;
    }

    public String getAsanMessage() {
        return this.e;
    }

    public long getAsanFileTime() {
        return this.h;
    }

    public String getAsanData() {
        return this.f;
    }

    public Map<String, String> getAsanBuildIDs() {
        return this.k;
    }

    public String getAsanContent() {
        StringBuilder sb = new StringBuilder();
        String str = this.i;
        if (str != null) {
            sb.append(str);
        }
        String str2 = this.e;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f1953g;
        if (str3 != null) {
            sb.append(str3);
        }
        return sb.toString();
    }

    public a(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        File file = new File(str);
        if (!file.exists() || file.length() == 0) {
            return;
        }
        this.h = new Date(file.lastModified()).getTime();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (readLine.startsWith("    #")) {
                        Matcher matcher = p.matcher(readLine);
                        if (matcher.find() && matcher.group(0) != null) {
                            String str2 = matcher.group(0) + "\n";
                            if (str2.startsWith("/data/")) {
                                String name = new File(str2.trim()).getName();
                                String buildID = NativeTools.get().getBuildID(name);
                                if (buildID != null) {
                                    this.k.put(name, buildID);
                                } else {
                                    String buildID2 = NativeTools.get().getBuildID(str2);
                                    if (buildID2 != null) {
                                        this.k.put(name, buildID2);
                                    }
                                }
                            }
                        }
                    }
                    sb.append(readLine + "\n");
                }
                this.f = sb.toString();
            } catch (Throwable th2) {
                th = th2;
                try {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                } finally {
                    p.close(bufferedReader);
                }
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }
}
