package com.moba.unityplugin;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
public class MobaApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Utile.checkAppReplacingState(this, true);
        registerActivityLifecycleCallbacks(new ActivityLifecycleAdapter() { // from class: com.moba.unityplugin.MobaApplication.1
            @Override // com.moba.unityplugin.ActivityLifecycleAdapter, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                MobaApplication.this.RequestedOrientation(activity);
            }

            @Override // com.moba.unityplugin.ActivityLifecycleAdapter, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                MobaApplication.this.RequestedOrientation(activity);
            }
        });
    }

    protected void RequestedOrientation(Activity activity) {
        try {
            if (((activity instanceof MobaGameUnityActivity) || (activity instanceof MobaGameMainActivity) || (activity instanceof MobaGameMainActivityWithExtractor)) && activity.getRequestedOrientation() != 6) {
                activity.setRequestedOrientation(6);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
