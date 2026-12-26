package com.bytedance.crash.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: DateUtils.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static DateFormat f2236a;

    /* renamed from: b, reason: collision with root package name */
    private static DateFormat f2237b;

    /* renamed from: c, reason: collision with root package name */
    private static DateFormat f2238c;
    private static DateFormat d;

    public static DateFormat getDateInstance() {
        if (f2236a == null) {
            f2236a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        }
        return f2236a;
    }

    public static DateFormat getDateMsInstance() {
        if (f2237b == null) {
            f2237b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        }
        return f2237b;
    }

    public static DateFormat getFileDateInstance() {
        if (f2238c == null) {
            f2238c = new SimpleDateFormat("yyyy-MM-dd@HH-mm-ss", Locale.getDefault());
        }
        return f2238c;
    }

    public static DateFormat a() {
        if (d == null) {
            d = new SimpleDateFormat("yyyy-MM-dd@HH-mm-ss.SSS", Locale.getDefault());
        }
        return d;
    }
}
