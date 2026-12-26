package com.bytedance.apm.block.trace;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* compiled from: AbsTracer.java */
/* loaded from: classes.dex */
public abstract class a extends com.bytedance.apm.block.a implements d {

    /* renamed from: b, reason: collision with root package name */
    private static final String f666b = "Matrix.AbsTracer";

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f667a = false;

    protected void a() {
    }

    protected void b() {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onChange(Activity activity, Fragment fragment) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
    }

    @Override // com.bytedance.apm.block.trace.d
    public final synchronized void onStartTrace() {
        if (!this.f667a) {
            this.f667a = true;
            a();
        }
    }

    @Override // com.bytedance.apm.block.trace.d
    public final synchronized void onCloseTrace() {
        if (this.f667a) {
            this.f667a = false;
            b();
        }
    }

    @Override // com.bytedance.apm.block.trace.d
    public boolean isAlive() {
        return this.f667a;
    }

    public boolean isForeground() {
        return ((com.bytedance.apm6.foundation.a) com.bytedance.apm6.service.d.getService(com.bytedance.apm6.foundation.a.class)).isForeground();
    }
}
