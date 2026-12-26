package com.bytedance.apm.block;

import com.bytedance.apm.util.m;
import java.util.ConcurrentModificationException;
import java.util.HashSet;

/* compiled from: FluencySceneManager.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static HashSet<String> f645a = new HashSet<>();

    /* renamed from: b, reason: collision with root package name */
    private static String f646b = "";

    /* renamed from: c, reason: collision with root package name */
    private static boolean f647c = true;

    public static String getInjectScene() {
        if (f647c) {
            try {
                f646b = m.listToString(f645a, ",");
                f647c = false;
            } catch (ConcurrentModificationException unused) {
            }
        }
        return f646b;
    }

    public static void addScene(String str) {
        f647c = true;
        f645a.add(str);
    }

    public static void removeScene(String str) {
        f647c = true;
        f645a.remove(str);
    }
}
