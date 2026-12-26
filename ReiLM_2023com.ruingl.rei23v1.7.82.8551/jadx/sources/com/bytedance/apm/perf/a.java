package com.bytedance.apm.perf;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.thread.b;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.bytedance.services.slardar.config.IConfigManager;
import org.json.JSONObject;

/* compiled from: AbstractPerfCollector.java */
/* loaded from: classes.dex */
public abstract class a implements b.InterfaceC0053b, IActivityLifeObserver, com.bytedance.services.slardar.config.a {

    /* renamed from: c, reason: collision with root package name */
    private static final String f942c = "AbstractPerfCollector";

    /* renamed from: a, reason: collision with root package name */
    protected String f943a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f944b = false;
    private boolean d;
    private boolean e;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f945g;
    private long h;

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(JSONObject jSONObject) {
    }

    protected abstract boolean a();

    protected abstract long b();

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
    }

    protected void d() {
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
    public void onChange(Activity activity, Fragment fragment) {
    }

    protected void onInit() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onStart() {
    }

    public final void init() {
        if (this.f) {
            return;
        }
        if (TextUtils.isEmpty(this.f943a)) {
            throw new IllegalStateException("Must set collector Setting key, before init");
        }
        this.f = true;
        ActivityLifeObserver.getInstance().register(this);
        this.e = !ActivityLifeObserver.getInstance().isForeground();
        onInit();
        ((IConfigManager) com.bytedance.news.common.service.manager.e.getService(IConfigManager.class)).registerConfigListener(this);
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.d(f942c, "perf init: " + this.f943a);
        }
    }

    private final void g() {
        if (!this.f945g) {
            this.f945g = true;
            if (a()) {
                com.bytedance.apm.thread.b.getInstance().addTimeTask(this);
            }
        }
        onStart();
        this.h = System.currentTimeMillis();
    }

    public final void stop() {
        if (this.f945g) {
            this.f945g = false;
            if (a()) {
                com.bytedance.apm.thread.b.getInstance().removeTimeTask(this);
            }
        }
        c();
    }

    public final void destroy() {
        ActivityLifeObserver.getInstance().unregister(this);
        ((IConfigManager) com.bytedance.news.common.service.manager.e.getService(IConfigManager.class)).unregisterConfigListener(this);
        d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean e() {
        return this.d;
    }

    @Override // com.bytedance.apm.thread.b.InterfaceC0053b
    public final void onTimeEvent(long j) {
        long b2 = b();
        if (b2 <= 0 || j - this.h <= b2 || !this.d) {
            return;
        }
        onStart();
        this.h = System.currentTimeMillis();
    }

    @Override // com.bytedance.services.slardar.config.a
    public void onRefresh(JSONObject jSONObject, boolean z) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("performance_modules");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(this.f943a)) == null) {
            return;
        }
        this.f944b = optJSONObject.optInt("enable_upload", 0) == 1;
        a(optJSONObject);
    }

    public void onReady() {
        this.d = true;
        g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean f() {
        return this.e;
    }

    public void onFront(Activity activity) {
        this.e = false;
        if (com.bytedance.apm.c.isStopWhenBackground() && this.d) {
            g();
        }
    }

    public void onBackground(Activity activity) {
        this.e = true;
        if (com.bytedance.apm.c.isStopWhenBackground()) {
            stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(com.bytedance.apm.data.type.f fVar) {
        b.wrapPerfStatus(fVar);
        b.wrapFilters(fVar, fVar.isAddDeviceInfo());
        com.bytedance.apm.data.pipeline.a.getInstance().handle(fVar);
    }
}
