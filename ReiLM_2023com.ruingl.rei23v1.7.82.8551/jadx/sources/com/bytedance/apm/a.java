package com.bytedance.apm;

import android.content.Context;
import com.bytedance.apm.config.e;
import com.bytedance.apm.internal.ApmDelegate;

/* compiled from: Apm.java */
/* loaded from: classes.dex */
public class a {
    public static a getInstance() {
        return C0040a.f367a;
    }

    @Deprecated
    public a traceConfig(com.bytedance.apm.trace.e eVar) {
        ApmDelegate.getInstance().setTraceConfig(eVar);
        return this;
    }

    @Deprecated
    public a traceListener(com.bytedance.apm.trace.a aVar) {
        ApmDelegate.getInstance().setTraceListener(aVar);
        return this;
    }

    public void init(Context context) {
        ApmDelegate.getInstance().init(context);
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.a.1
                @Override // java.lang.Runnable
                public void run() {
                    b.storeLogBypass("Apm#init", "Apm init");
                }
            });
        }
    }

    public void init(Context context, com.bytedance.apm.config.c cVar) {
        ApmDelegate.getInstance().init(context, cVar);
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.a.2
                @Override // java.lang.Runnable
                public void run() {
                    b.storeLogBypass("Apm#init", "Apm init");
                }
            });
        }
    }

    public void start(com.bytedance.apm.config.e eVar) {
        ApmDelegate.getInstance().start(eVar);
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.a.3
                @Override // java.lang.Runnable
                public void run() {
                    b.storeLogBypass("Apm#start", "Apm start");
                }
            });
        }
    }

    public void pause() {
        ApmDelegate.getInstance().pause();
    }

    public void resume() {
        ApmDelegate.getInstance().resume();
    }

    public void stop() {
        ApmDelegate.getInstance().stop();
    }

    public static void setReportMode(com.bytedance.apm.config.d dVar) {
        ApmDelegate.getInstance().setReportConfig(dVar);
    }

    public e.a newStartConfigBuilder() {
        return ApmDelegate.getInstance().newStartConfigBuilder();
    }

    public void restart(com.bytedance.apm.config.e eVar) {
        ApmDelegate.getInstance().restart(eVar);
    }

    public void clearBufferLog() {
        ApmDelegate.getInstance().clearBufferLog();
    }

    public void clearAllLogSync() {
        ApmDelegate.getInstance().clearBufferLogSync();
        ApmDelegate.getInstance().clearLegacyLogSync(-1L);
    }

    public void clearLegacyLog(long j) {
        ApmDelegate.getInstance().clearLegacyLog(j);
    }

    public void startAllPlugins() {
        ApmDelegate.getInstance().startAllPlugins();
    }

    public void stopAllPlugins() {
        ApmDelegate.getInstance().stopAllPlugins();
    }

    public void destroyAllPlugins() {
        ApmDelegate.getInstance().destroyAllPlugins();
    }

    /* compiled from: Apm.java */
    /* renamed from: com.bytedance.apm.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0040a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f367a = new a();

        private C0040a() {
        }
    }

    private a() {
    }
}
