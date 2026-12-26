package com.bytedance.framwork.core.sdklib.net;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: MonitorLogSender.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, c> f2312a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<String, b> f2313b = new ConcurrentHashMap<>();

    public static void setISendLog(String str, c cVar) {
        f2312a.put(str, cVar);
    }

    public static c getISendLog(String str) {
        return f2312a.get(str);
    }

    public static void setImpl(String str, b bVar) {
        f2313b.put(str, bVar);
    }

    public static b getImpl(String str) {
        return f2313b.get(str);
    }

    public static boolean send(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return f2313b.get(str).send(str2);
    }
}
