package com.bytedance.android.alog;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: FileManager.java */
/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f347a = "time interval is invalid";

    /* renamed from: b, reason: collision with root package name */
    private static final String f348b = "log dir not exists";

    /* renamed from: c, reason: collision with root package name */
    private static final String f349c = "log file not found";
    private static final String d = ".alog.hot";
    private static final int e = 9;
    private static long f;

    /* renamed from: g, reason: collision with root package name */
    private static long f350g;
    private static ArrayList<String> h;
    private static String i;

    a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File[] a(String str, String str2, String str3, final long j, final long j2) {
        f = j;
        f350g = j2;
        i = null;
        h = null;
        if (j > j2) {
            i = f347a;
            return new File[0];
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            i = f348b;
            return new File[0];
        }
        if (!TextUtils.isEmpty(str2)) {
            str2 = str2.replace(':', '-');
        }
        StringBuilder sb = new StringBuilder();
        sb.append("^\\d{4}_\\d{2}_\\d{2}_(\\d+)__");
        sb.append(TextUtils.isEmpty(str2) ? "\\S+" : Pattern.quote(str2));
        sb.append("__");
        sb.append(TextUtils.isEmpty(str3) ? "\\S+" : Pattern.quote(str3));
        sb.append("\\.alog\\.hot$");
        final Pattern compile = Pattern.compile(sb.toString());
        final ArrayList<String> arrayList = new ArrayList<>();
        File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.bytedance.android.alog.a.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str4) {
                String group;
                arrayList.add(str4);
                Matcher matcher = compile.matcher(str4);
                if (!matcher.find() || matcher.groupCount() != 1 || (group = matcher.group(1)) == null) {
                    return false;
                }
                long parseLong = Long.parseLong(group);
                if (parseLong > 0 && parseLong <= j2) {
                    long lastModified = new File(file2, str4).lastModified();
                    if (lastModified > 0 && lastModified >= j) {
                        return true;
                    }
                }
                return false;
            }
        });
        if (listFiles == null || listFiles.length == 0) {
            i = f349c;
            h = arrayList;
        }
        return listFiles == null ? new File[0] : listFiles;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("start", Long.toString(f));
        hashMap.put("end", Long.toString(f350g));
        hashMap.put("reason", i);
        if (h != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = h.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.endsWith(d)) {
                    next = next.substring(0, next.length() - e);
                }
                sb.append(next);
                sb.append(";");
            }
            hashMap.put("file", sb.toString());
        }
        i = null;
        h = null;
        return hashMap;
    }
}
