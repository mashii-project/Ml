package com.bytedance.crash;

import com.bytedance.crash.upload.i;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes.dex */
public class Ensure {
    public static final String ENSURE_FALSE = "EnsureFalse";
    public static final String ENSURE_NOT_EMPTY = "EnsureNotEmpty";
    public static final String ENSURE_NOT_NULL = "EnsureNotNull";
    public static final String ENSURE_NOT_REACH_HERE = "EnsureNotReachHere";
    public static final String ENSURE_TRUE = "EnsureTrue";

    /* renamed from: a, reason: collision with root package name */
    private static final EnsureImpl f1797a = new EnsureImpl();

    public static EnsureImpl getInstance() {
        return f1797a;
    }

    public static boolean ensureTrue(boolean z) {
        return f1797a.ensureTrue(z);
    }

    public static boolean ensureTrue(boolean z, String str) {
        return f1797a.ensureTrue(z, str);
    }

    public static boolean ensureTrue(boolean z, String str, Map<String, String> map) {
        return f1797a.ensureTrue(z, str, map);
    }

    public static boolean ensureFalse(boolean z) {
        return f1797a.ensureFalse(z);
    }

    public static boolean ensureFalse(boolean z, String str) {
        return f1797a.ensureFalse(z, str);
    }

    public static boolean ensureFalse(boolean z, String str, Map<String, String> map) {
        return f1797a.ensureFalse(z, str, map);
    }

    public static void ensureNotReachHere() {
        f1797a.ensureNotReachHere();
    }

    public static void ensureNotReachHere(String str) {
        f1797a.ensureNotReachHere(str);
    }

    public static void ensureNotReachHere(String str, Map<String, String> map) {
        f1797a.ensureNotReachHere(str, map);
    }

    public static void ensureNotReachHere(Throwable th) {
        f1797a.ensureNotReachHere(th);
    }

    public static void ensureNativeStack(String str, String str2, String str3, String str4, Map<String, String> map) {
        i.reportNativeException(null, str, str2, str3, str4, map);
    }

    public static void ensureNotReachHere(Throwable th, String str) {
        f1797a.ensureNotReachHere(th, str);
    }

    public static void a(Thread thread, Throwable th) {
        f1797a.a(thread, th);
    }

    public static void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
        f1797a.ensureNotReachHere(th, str, map);
    }

    public static boolean ensureNotEmpty(Collection collection) {
        return f1797a.ensureNotEmpty(collection);
    }

    public static boolean ensureNotNull(Object obj) {
        return f1797a.ensureNotNull(obj);
    }

    public static boolean ensureNotNull(Object obj, String str) {
        return f1797a.ensureNotNull(obj, str);
    }

    public static void ensureNotReachHereWithLogType(String str, Throwable th, String str2) {
        f1797a.ensureNotReachHere(th, str2, str);
    }
}
