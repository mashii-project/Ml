package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.play.core.internal.bh;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final c f3292a;

    public a(c cVar) {
        this.f3292a = cVar;
    }

    public static final int c(AssetManager assetManager, File file) {
        int intValue = ((Integer) bh.a(assetManager, "addAssetPath", Integer.class, String.class, file.getPath())).intValue();
        StringBuilder sb = new StringBuilder(39);
        sb.append("addAssetPath completed with ");
        sb.append(intValue);
        Log.d("SplitCompat", sb.toString());
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[Catch: all -> 0x0043, Exception -> 0x0045, LOOP:0: B:9:0x0022->B:11:0x0028, LOOP_END, TryCatch #3 {Exception -> 0x0045, blocks: (B:8:0x0019, B:9:0x0022, B:11:0x0028, B:13:0x0038), top: B:7:0x0019, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[Catch: all -> 0x000e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:6:0x0005, B:15:0x003d, B:24:0x005a, B:25:0x0057, B:29:0x004f, B:33:0x0012, B:8:0x0019, B:9:0x0022, B:11:0x0028, B:13:0x0038, B:27:0x0046), top: B:2:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean a(Context context, Set<String> set) {
        StrictMode.ThreadPolicy threadPolicy;
        boolean z;
        Iterator<String> it;
        try {
            threadPolicy = StrictMode.getThreadPolicy();
        } catch (Exception e) {
            e = e;
            threadPolicy = null;
        }
        try {
            StrictMode.allowThreadDiskReads();
            StrictMode.allowThreadDiskWrites();
        } catch (Exception e2) {
            e = e2;
            Log.i("SplitCompat", "Unable to set up strict mode.", e);
            try {
                HashSet hashSet = new HashSet();
                it = set.iterator();
                while (it.hasNext()) {
                }
                b(context, hashSet);
                if (threadPolicy != null) {
                }
                z = true;
                return z;
            } catch (Throwable th) {
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                throw th;
            }
        }
        try {
            HashSet hashSet2 = new HashSet();
            it = set.iterator();
            while (it.hasNext()) {
                hashSet2.add(this.f3292a.c(it.next()));
            }
            b(context, hashSet2);
            if (threadPolicy != null) {
                StrictMode.setThreadPolicy(threadPolicy);
            }
            z = true;
        } catch (Exception e3) {
            Log.e("SplitCompat", "Error installing additional splits", e3);
            if (threadPolicy != null) {
                StrictMode.setThreadPolicy(threadPolicy);
            }
            z = false;
        }
        return z;
    }

    public final synchronized void b(Context context, Set<File> set) {
        AssetManager assets = context.getAssets();
        Iterator<File> it = set.iterator();
        while (it.hasNext()) {
            c(assets, it.next());
        }
    }
}
