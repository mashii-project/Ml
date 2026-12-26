package com.ss.android.agilelogger.formatter.border;

/* compiled from: DefaultBorderFormatter.java */
/* loaded from: classes3.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private static final char f3624a = 9553;

    /* renamed from: b, reason: collision with root package name */
    private static final String f3625b = "╔═══════════════════════════════════════════════════════════════════════════════════════════════════";

    /* renamed from: c, reason: collision with root package name */
    private static final String f3626c = "╟───────────────────────────────────────────────────────────────────────────────────────────────────";
    private static final String d = "╚═══════════════════════════════════════════════════════════════════════════════════════════════════";

    @Override // com.ss.android.agilelogger.formatter.b
    public String format(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        String[] strArr2 = new String[strArr.length];
        int i = 0;
        for (String str : strArr) {
            if (str != null) {
                strArr2[i] = str;
                i++;
            }
        }
        if (i == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f3625b);
        sb.append("\n");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(a(strArr2[i2]));
            if (i2 != i - 1) {
                sb.append("\n");
                sb.append(f3626c);
                sb.append("\n");
            } else {
                sb.append("\n");
                sb.append(d);
            }
        }
        return sb.toString();
    }

    private static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 10);
        String[] split = str.split("\n");
        int length = split.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append("\n");
            }
            String str2 = split[i];
            sb.append(f3624a);
            sb.append(str2);
        }
        return sb.toString();
    }
}
