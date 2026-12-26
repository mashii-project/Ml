package com.bytedance.librarian;

import android.content.Context;
import android.util.Log;
import com.bytedance.librarian.c;

/* compiled from: Librarian.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    static Context f2460a;

    /* renamed from: b, reason: collision with root package name */
    static volatile String f2461b;

    /* renamed from: c, reason: collision with root package name */
    static d f2462c;
    private static final Object d = new Object();

    public static void init(Context context, String str, d dVar) {
        synchronized (d) {
            if (f2461b != null) {
                Log.w(c.a.TAG, "already set init, just skip...");
            } else {
                if (context == null || str == null) {
                    throw new IllegalStateException("context or version is null in init");
                }
                f2460a = context;
                f2461b = str;
                f2462c = dVar;
            }
        }
    }

    public static void loadLibrary(String str) {
        a(str, false, false, null);
    }

    public static void loadLibraryForModule(String str, Context context) {
        a(str, false, true, context);
    }

    public static void loadLibraryRecursively(String str) {
        a(str, true, false, null);
    }

    public static void loadLibraryForModuleRecursively(String str, Context context) {
        a(str, true, true, context);
    }

    private static void a(String str, boolean z, boolean z2, Context context) {
        if (z2 && f2460a == null) {
            f2460a = context;
        }
        c cVar = c.f2463a;
        if (cVar != null) {
            cVar.a(str, z);
            return;
        }
        d dVar = f2462c;
        if (dVar != null) {
            dVar.d(str);
        } else {
            System.loadLibrary(str);
        }
    }

    public static UnsatisfiedLinkError[] getErrors() {
        return e.a();
    }

    public static String getInnerInfo() {
        c cVar = c.f2463a;
        if (cVar != null) {
            return f2461b + cVar.a();
        }
        return f2461b;
    }
}
