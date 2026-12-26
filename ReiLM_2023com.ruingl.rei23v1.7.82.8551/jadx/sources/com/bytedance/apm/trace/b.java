package com.bytedance.apm.trace;

import android.content.Context;
import android.util.Pair;
import com.bytedance.apm.block.evil.EvilMethodSwitcher;
import com.bytedance.apm.constant.r;
import com.bytedance.apm.launch.g;

/* compiled from: LaunchTrace.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1093a = "AppStartStats";

    /* renamed from: b, reason: collision with root package name */
    private static f f1094b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1095c;

    @Deprecated
    public static void endTask(String str) {
    }

    @Deprecated
    public static void startAndEndTask(String str, long j, long j2) {
    }

    @Deprecated
    public static void startTask(String str) {
    }

    private b() {
    }

    public static void startTrace() {
        f fVar = new f("start_trace", r.START_STATS_NAME);
        f1094b = fVar;
        fVar.startTrace();
        if (com.bytedance.apm.c.isMainProcessSimple()) {
            boolean isOpenLaunchEvilMethod = EvilMethodSwitcher.isOpenLaunchEvilMethod();
            f1095c = isOpenLaunchEvilMethod;
            if (isOpenLaunchEvilMethod) {
                com.bytedance.apm.launch.evil.b.startMonitorEvilMethod();
            }
        }
    }

    public static void startSpan(String str, String str2) {
        f fVar = f1094b;
        if (fVar != null) {
            fVar.startSpan(str, str2);
        }
    }

    public static void startSpan(String str, String str2, boolean z) {
        f fVar = f1094b;
        if (fVar != null) {
            fVar.startSpan(str, str2, z);
        }
    }

    public static void endSpan(String str, String str2) {
        f fVar = f1094b;
        if (fVar != null) {
            fVar.endSpan(str, str2);
        }
    }

    public static void recordSpan(String str, String str2, long j) {
        f fVar = f1094b;
        if (fVar != null) {
            fVar.recordSpan(str, str2, j);
        }
    }

    public static void endTrace(int i, String str, long j) {
        endTrace(i, str, j, 0L);
    }

    public static void endTrace(int i, String str, long j, long j2) {
        if (f1095c) {
            com.bytedance.apm.launch.evil.b.stopMonitorEvilMethod();
        }
        f fVar = f1094b;
        if (fVar != null) {
            fVar.endTrace(i, str, j, j2);
        }
    }

    public static void endTrace(String str, String str2, long j) {
        endTrace(str, str2, j, 0L);
    }

    public static void endTrace(String str, String str2, long j, long j2) {
        if (f1095c) {
            com.bytedance.apm.launch.evil.b.stopMonitorEvilMethod();
        }
        f fVar = f1094b;
        if (fVar != null) {
            fVar.endTrace(str, str2, j, j2);
        }
    }

    public static void cancelTrace() {
        if (f1095c) {
            com.bytedance.apm.launch.evil.b.stopMonitorEvilMethod();
        }
        f fVar = f1094b;
        if (fVar != null) {
            fVar.cancelTrace();
            f1094b = null;
        }
    }

    public static void startDetect(Context context, a aVar) {
        if (com.bytedance.apm.c.isMainProcessSimple()) {
            com.bytedance.apm.launch.d.startDetect(context, aVar);
        }
    }

    public static Pair<com.bytedance.apm.launch.a, Long> getDefaultLaunchMode(String str) {
        return g.getLaunchMode(str);
    }

    /* compiled from: LaunchTrace.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1096a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f1097b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1098c;
        private boolean d;

        private a(C0054a c0054a) {
            this.f1096a = c0054a.f1099a;
            this.f1097b = c0054a.f1100b;
            this.f1098c = c0054a.f1101c;
            this.d = c0054a.d;
        }

        public boolean isDetectLongSleep() {
            return this.f1096a;
        }

        public boolean isDetectLock() {
            return this.f1097b;
        }

        public boolean isDetectBinder() {
            return this.f1098c;
        }

        public boolean isDetectOneMinLock() {
            return this.d;
        }

        /* compiled from: LaunchTrace.java */
        /* renamed from: com.bytedance.apm.trace.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0054a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f1099a;

            /* renamed from: b, reason: collision with root package name */
            private boolean f1100b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f1101c;
            private boolean d;

            public C0054a detectLongSleep() {
                this.f1099a = true;
                return this;
            }

            public C0054a detectLock() {
                this.f1100b = true;
                return this;
            }

            public C0054a detectOneMinLock() {
                this.d = true;
                return this;
            }

            public C0054a detectBinder() {
                this.f1101c = true;
                return this;
            }

            public a build() {
                return new a(this);
            }
        }
    }

    public static long getTraceStartTime() {
        f fVar = f1094b;
        if (fVar == null) {
            return 0L;
        }
        return fVar.getTraceBeginTimestamp();
    }

    @Deprecated
    public static void setLaunchCollectExtraInfoTimeMs(long j) {
        com.bytedance.apm.data.pipeline.d.setLaunchCollectExtraInfoTimeMs(j);
    }

    @Deprecated
    public static void setLaunchCollectExtraInfoFlag(int i) {
        boolean z = true;
        if ((i & 1) != 0 && !com.bytedance.apm.launch.b.getInstance().getConfig().isNeedCollectNetData()) {
            z = false;
        }
        com.bytedance.apm.data.pipeline.d.setLaunchCollectExtraInfoFlag(z);
    }
}
