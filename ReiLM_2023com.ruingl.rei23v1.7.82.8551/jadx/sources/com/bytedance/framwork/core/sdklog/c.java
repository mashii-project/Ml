package com.bytedance.framwork.core.sdklog;

import android.content.Context;
import java.io.UnsupportedEncodingException;

/* compiled from: LogLib.java */
/* loaded from: classes.dex */
public final class c {
    public static final String CHARSET_NAME = "UTF-8";

    /* renamed from: a, reason: collision with root package name */
    private static b f2345a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2346b;

    /* compiled from: LogLib.java */
    /* loaded from: classes.dex */
    public static class a implements b {
        @Override // com.bytedance.framwork.core.sdklog.c.b
        public boolean isNetworkAvailable(Context context) {
            return false;
        }
    }

    /* compiled from: LogLib.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean isNetworkAvailable(Context context);
    }

    public static void init(b bVar) {
        if (f2346b) {
            return;
        }
        if (bVar != null) {
            f2345a = bVar;
        }
        f2346b = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        return f2345a.isNetworkAvailable(context);
    }

    public static byte[] safeGetBytes(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return str.getBytes("UTF-8");
                }
            } catch (UnsupportedEncodingException unused) {
                return str.getBytes();
            }
        }
        return null;
    }
}
