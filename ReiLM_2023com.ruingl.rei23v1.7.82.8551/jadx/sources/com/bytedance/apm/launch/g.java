package com.bytedance.apm.launch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.services.apm.api.IActivityLifeObserver;

/* compiled from: LaunchModeTrigger.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f913a = false;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f914b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f915c = false;
    private static String d = "";
    private static String e = "";
    private static Intent f;

    /* renamed from: g, reason: collision with root package name */
    private static long f916g;
    private static long h;
    private static a i;

    public static void init() {
        f = i.getFirstActivityIntent();
        ActivityLifeObserver.getInstance().register(new IActivityLifeObserver() { // from class: com.bytedance.apm.launch.g.1
            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onActivityResume(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onChange(Activity activity, Fragment fragment) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onFront(Activity activity) {
                String unused = g.d = activity.getComponentName().getClassName();
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onBackground(Activity activity) {
                boolean unused = g.f913a = true;
                boolean unused2 = g.f915c = false;
                String unused3 = g.d = "";
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onActivityCreated(Activity activity, Bundle bundle) {
                long unused = g.f916g = System.currentTimeMillis();
                boolean unused2 = g.f914b = bundle != null;
                boolean unused3 = g.f915c = true;
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onActivityPause(Activity activity) {
                String unused = g.e = activity.getComponentName().getClassName();
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onActivityStarted(Activity activity) {
                long unused = g.h = System.currentTimeMillis();
            }
        });
    }

    public static Pair<a, Long> getLaunchMode(String str) {
        if (i == null) {
            if (f != null) {
                i = a.CLOD_LAUNCH;
                return new Pair<>(i, Long.valueOf(com.bytedance.apm.trace.b.getTraceStartTime()));
            }
            if (!str.equals(e)) {
                i = a.UNKNOWN_LAUNCH;
                return new Pair<>(i, 0L);
            }
            if (!str.equals(d)) {
                i = a.UNKNOWN_LAUNCH;
                return new Pair<>(i, 0L);
            }
            i = a.WARM_LAUNCH;
            return new Pair<>(i, Long.valueOf(f916g));
        }
        if (f913a) {
            f913a = false;
            if (!str.equals(e)) {
                i = a.UNKNOWN_LAUNCH;
                return new Pair<>(i, 0L);
            }
            if (!str.equals(d)) {
                i = a.UNKNOWN_LAUNCH;
                return new Pair<>(i, 0L);
            }
            boolean z = f915c;
            if (z && !f914b) {
                i = a.WARM_LAUNCH;
                return new Pair<>(i, Long.valueOf(f916g));
            }
            if (!z) {
                i = a.HOT_LAUNCH;
                return new Pair<>(i, Long.valueOf(h));
            }
        }
        i = a.UNKNOWN_LAUNCH;
        return new Pair<>(i, 0L);
    }
}
