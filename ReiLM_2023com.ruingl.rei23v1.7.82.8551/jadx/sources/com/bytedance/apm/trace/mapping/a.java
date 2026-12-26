package com.bytedance.apm.trace.mapping;

import java.util.HashMap;

/* compiled from: ApmPageLoadMappingTool.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap<String, Integer> f1158a = new HashMap<>();

    static {
        a();
    }

    public static void put(String str, int i) {
        f1158a.put(str, Integer.valueOf(i));
    }

    private static void a() {
        put("xx", 12334);
    }

    public static HashMap<String, Integer> getsPageViewIdMap() {
        return f1158a;
    }

    public static Integer queryViewId(String str) {
        return f1158a.get(str);
    }
}
