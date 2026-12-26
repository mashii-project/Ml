package com.bytedance.apm;

import android.util.Log;
import com.bytedance.monitor.util.thread.d;
import java.util.HashSet;
import java.util.Map;

/* compiled from: MonitorCoreExceptionManager.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static final String f869a = "apm_";

    /* renamed from: b, reason: collision with root package name */
    private a f870b;

    /* renamed from: c, reason: collision with root package name */
    private HashSet<String> f871c;

    /* compiled from: MonitorCoreExceptionManager.java */
    /* loaded from: classes.dex */
    public interface a {
        void directReportError(StackTraceElement stackTraceElement, String str, String str2);

        void directReportError(Throwable th, String str);

        void ensureNotReachHere(String str);

        void ensureNotReachHere(Throwable th, String str);

        void ensureNotReachHere(Throwable th, String str, Map<String, String> map);
    }

    private l() {
        this.f871c = new HashSet<>();
    }

    /* compiled from: MonitorCoreExceptionManager.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final l f873a = new l();

        private b() {
        }
    }

    public static l getInstance() {
        return b.f873a;
    }

    public void setExceptionCallback(a aVar) {
        this.f870b = aVar;
        a();
    }

    private void a() {
        com.bytedance.monitor.util.thread.c.getAsyncTaskManagerInstance().setExceptionListener(new d.a() { // from class: com.bytedance.apm.l.1
            @Override // com.bytedance.monitor.util.thread.d.a
            public void directReportError(Throwable th, String str) {
                if (l.this.f870b != null) {
                    l.this.f870b.directReportError(th, str);
                }
            }
        });
    }

    public void ensureNotReachHere(Throwable th, String str) {
        if (this.f870b != null && !this.f871c.contains(str)) {
            this.f871c.add(str);
            this.f870b.ensureNotReachHere(th, f869a + str);
        }
        if (c.isDebugMode()) {
            th.printStackTrace();
        }
    }

    public void directReportError(Throwable th, String str) {
        try {
            a aVar = this.f870b;
            if (aVar != null) {
                aVar.directReportError(th, str);
            }
        } catch (Throwable unused) {
        }
        if (c.isDebugMode() || c.isLocalChannel()) {
            throw new RuntimeException(th);
        }
    }

    public void ensureNotReachHere(String str) {
        if (this.f870b != null && !this.f871c.contains(str)) {
            this.f871c.add(str);
            this.f870b.ensureNotReachHere(f869a + str);
        }
        if (c.isDebugMode()) {
            Log.e(f869a, "ensureNotReachHere", new RuntimeException(str));
            System.exit(1);
        }
    }

    public void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
        if (this.f870b == null || this.f871c.contains(str)) {
            return;
        }
        this.f871c.add(str);
        this.f870b.ensureNotReachHere(th, f869a + str, map);
    }
}
