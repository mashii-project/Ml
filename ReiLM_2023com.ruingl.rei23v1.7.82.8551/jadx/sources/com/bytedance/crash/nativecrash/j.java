package com.bytedance.crash.nativecrash;

import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.p;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.y;
import com.bytedance.librarian.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Tombstone.java */
/* loaded from: classes.dex */
public class j {
    private static final Pattern k = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static final Pattern l = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");
    private static final Pattern m = Pattern.compile("^Abort message: (.*)$");
    private static final Pattern n = Pattern.compile("^Crash message: (.*)$");
    private static final Pattern o = Pattern.compile("^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");

    /* renamed from: a, reason: collision with root package name */
    private String f1999a;

    /* renamed from: b, reason: collision with root package name */
    private String f2000b;

    /* renamed from: c, reason: collision with root package name */
    private String f2001c;
    private String d;
    private String e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private String f2002g;
    private boolean h = false;
    private final Map<String, String> i = new HashMap();
    private final Map<String, String> p = new HashMap();
    private final Set<String> j = new HashSet();

    public String getPid() {
        return this.f1999a;
    }

    public String getTid() {
        return this.f2000b;
    }

    public String getProcessName() {
        return this.f2001c;
    }

    public String getThreadName() {
        return this.d;
    }

    public boolean isEnsureComplete() {
        return this.h;
    }

    public String getSignal() {
        return this.e;
    }

    public String getBacktrace() {
        return this.f2002g;
    }

    public String getCrashMessage() {
        return this.f;
    }

    public Map<String, String> a() {
        return this.p;
    }

    public Map<String, String> getLibraryBuildIDs() {
        return this.i;
    }

    public String getCrashContent() {
        StringBuilder sb = new StringBuilder();
        String str = this.e;
        if (str != null) {
            sb.append(str);
        }
        String str2 = this.f;
        if (str2 != null) {
            sb.append(str2);
        }
        String str3 = this.f2002g;
        if (str3 != null) {
            sb.append(str3);
        }
        return sb.toString();
    }

    public void rebuild(File file) {
        File nativeCrashTombstoneFile = u.getNativeCrashTombstoneFile(file);
        if (nativeCrashTombstoneFile.exists()) {
            nativeCrashTombstoneFile.renameTo(new File(nativeCrashTombstoneFile.getAbsoluteFile() + ".old"));
        }
        NativeImpl.rebuildTombstone(file);
        a(u.getNativeCrashTombstoneFile(file));
    }

    public void rebuildText(File file) {
        a(u.getNativeCrashTombstoneFile(file));
    }

    private void a(File file) {
        if (!file.exists() || file.length() == 0) {
            return;
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null || i2 >= 64) {
                        break;
                    }
                    if (this.f1999a == null && readLine.startsWith("pid: ")) {
                        Matcher matcher = k.matcher(readLine);
                        if (matcher.find() && matcher.groupCount() == 4) {
                            this.f1999a = matcher.group(1);
                            this.f2000b = matcher.group(2);
                            this.d = matcher.group(3);
                            this.f2001c = matcher.group(4);
                        }
                    } else if (this.e == null && readLine.startsWith("signal ")) {
                        Matcher matcher2 = l.matcher(readLine);
                        if (matcher2.find() && matcher2.groupCount() == 3) {
                            String replace = matcher2.group(1).replace(" ", "");
                            String replace2 = matcher2.group(2).replace(" ", "");
                            int indexOf = replace2.indexOf("frompid");
                            if (indexOf > 0) {
                                replace2 = replace2.substring(0, indexOf) + ")";
                            }
                            this.e = "Signal " + replace + ", Code " + replace2 + "\n";
                        }
                    } else if (this.f == null && readLine.startsWith("Abort ")) {
                        Matcher matcher3 = m.matcher(readLine);
                        if (matcher3.find() && matcher3.groupCount() == 1) {
                            this.f = "abort message: " + matcher3.group(1) + "\n";
                        }
                    } else if (this.f == null && readLine.startsWith("Crash ")) {
                        Matcher matcher4 = n.matcher(readLine);
                        if (matcher4.find() && matcher4.groupCount() == 1) {
                            this.f = "crash message: " + matcher4.group(1) + "\n";
                        }
                    } else if (this.f2002g == null && readLine.startsWith("backtrace:")) {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 == null || !readLine2.startsWith("    #")) {
                                break;
                            }
                            String substring = readLine2.substring(4);
                            sb.append(substring);
                            sb.append('\n');
                            String[] a2 = a(substring);
                            if (a2 != null) {
                                this.j.add(a2[1]);
                            }
                        }
                        i2++;
                        this.f2002g = sb.toString();
                    } else if (this.i.isEmpty() && readLine.startsWith("build id:")) {
                        while (true) {
                            String readLine3 = bufferedReader2.readLine();
                            if (readLine3 == null) {
                                break;
                            }
                            if (!readLine3.contains("BuildId:")) {
                                while (true) {
                                    if (i >= 10 || readLine3 == null) {
                                        break;
                                    }
                                    if (readLine3.startsWith("stack:")) {
                                        this.h = true;
                                        break;
                                    } else {
                                        readLine3 = bufferedReader2.readLine();
                                        i++;
                                    }
                                }
                            } else {
                                Matcher matcher5 = o.matcher(readLine3);
                                if (matcher5.find()) {
                                    this.i.put(matcher5.group(2), matcher5.group(3));
                                }
                            }
                        }
                        y.i("check complete end buildIds");
                    }
                    i2++;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                        return;
                    } finally {
                        p.close(bufferedReader);
                    }
                }
            }
            y.i("check complete end");
            p.close(bufferedReader2);
            b(file);
            p.close(bufferedReader2);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void b(File file) {
        ArrayList arrayList = new ArrayList();
        for (String str : this.j) {
            if (!TextUtils.isEmpty(str)) {
                String name = new File(str).getName();
                if (!this.i.containsKey(name)) {
                    String buildID = NativeTools.get().getBuildID(str);
                    if (!TextUtils.isEmpty(buildID)) {
                        this.i.put(name, buildID);
                        arrayList.add("    " + str + " (BuildId: " + buildID + ")");
                        StringBuilder sb = new StringBuilder();
                        sb.append("getBuildId nextStart: ");
                        sb.append(str);
                        sb.append(" : ");
                        sb.append(this.i.get(name));
                        y.i(sb.toString());
                    } else if (this.p.containsKey(name)) {
                        String str2 = this.p.get(name);
                        if (!TextUtils.isEmpty(str2)) {
                            this.i.put(name, str2);
                            arrayList.add("    " + str + " (BuildId: " + str2 + ")");
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            m.a(file.getAbsolutePath(), "build id:", (String[]) arrayList.toArray(new String[arrayList.size()]));
        }
    }

    public static String[] a(String str) {
        String[] split = str.split("\\s+");
        String[] strArr = {"", ""};
        if (split.length >= 4) {
            String str2 = null;
            for (String str3 : split) {
                if (str3.endsWith(c.a.SO_SUFFIX)) {
                    str2 = str3;
                }
            }
            if (!TextUtils.isEmpty(str2) && str2.endsWith(c.a.SO_SUFFIX) && !str2.contains("/system/lib")) {
                int lastIndexOf = str2.lastIndexOf(47);
                if (lastIndexOf == -1) {
                    strArr[0] = str2;
                    strArr[1] = str2;
                    return strArr;
                }
                if (lastIndexOf != -1) {
                    int i = lastIndexOf + 1;
                    String substring = str2.substring(i);
                    if (substring.contains(".apk!")) {
                        substring = substring.substring(substring.indexOf(".apk!") + 5);
                    }
                    String str4 = str2.substring(0, i) + substring;
                    strArr[0] = substring;
                    strArr[1] = str4;
                    return strArr;
                }
            }
        }
        return null;
    }

    public j(File file) {
        File nativeCrashTombstoneFile = u.getNativeCrashTombstoneFile(file);
        c(file);
        a(nativeCrashTombstoneFile);
    }

    private void c(File file) {
        File file2 = new File(file, "custom_lib_uuid.txt");
        if (file2.exists()) {
            try {
                JSONArray jSONArray = new JSONArray(m.readFile(file2));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        this.p.put(next, optJSONObject.optString(next));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean isUsable() {
        return (this.f1999a == null || this.e == null) ? false : true;
    }
}
