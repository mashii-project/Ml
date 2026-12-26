package com.muf.sdk.gsdk.crash;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes2.dex */
public class ActivityTracer implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "ActivityTracer";
    private Alog logger;

    /* JADX INFO: Access modifiers changed from: protected */
    public ActivityTracer(Alog alog) {
        this.logger = alog;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.logger.I(TAG, String.format("%s,onActivityCreated", activity.getClass().getCanonicalName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.logger.I(TAG, String.format("%s,onActivityStarted", activity.getClass().getCanonicalName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.logger.I(TAG, String.format("%s,onActivityResumed", activity.getClass().getCanonicalName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.logger.I(TAG, String.format("%s,onActivityPaused", activity.getClass().getCanonicalName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.logger.I(TAG, String.format("%s,onActivityStopped", activity.getClass().getCanonicalName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.logger.I(TAG, String.format("%s,onActivitySaveInstanceState", activity.getClass().getCanonicalName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.logger.I(TAG, String.format("%s,onActivityDestroyed", activity.getClass().getCanonicalName()));
    }
}
