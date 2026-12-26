package com.bytedance.apm.launch;

import android.util.Log;
import com.bytedance.apm.launch.f;
import com.bytedance.apm.trace.b;

/* compiled from: LaunchAnalysisContext.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f875a = "LaunchAnalysis";

    /* renamed from: b, reason: collision with root package name */
    private f f876b;

    /* renamed from: c, reason: collision with root package name */
    private b.a f877c;

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LaunchAnalysisContext.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f878a = new b();

        private a() {
        }
    }

    public static b getInstance() {
        return a.f878a;
    }

    public synchronized void setConfig(f fVar) {
        this.f876b = fVar;
    }

    public synchronized f getConfig() {
        if (this.f876b == null) {
            this.f876b = new f.a().build();
        }
        return this.f876b;
    }

    public synchronized void setMonitorConfig(b.a aVar) {
        this.f877c = aVar;
    }

    public synchronized b.a getMonitorConfig() {
        if (this.f877c == null) {
            this.f877c = new b.a.C0054a().build();
        }
        return this.f877c;
    }

    public void logE(String str) {
        Log.e(f875a, "notice!!!+ " + str);
    }

    public void logI(String str) {
        Log.i(f875a, str);
    }

    public void logD(String str) {
        if (com.bytedance.apm.c.isDebugMode()) {
            Log.d(f875a, str);
        }
    }
}
