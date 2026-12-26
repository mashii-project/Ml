package com.bytedance.monitor.collector;

import android.util.Log;
import android.util.Pair;
import com.bytedance.monitor.collector.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class BinderMonitor extends b {
    private static final int f = 200;

    /* renamed from: g, reason: collision with root package name */
    private static final List<a> f2476g = new ArrayList(200);
    private static final Object h = new Object();
    private static volatile int i = 0;

    @Override // com.bytedance.monitor.collector.b
    protected void a(int i2) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BinderMonitor(int i2) {
        super(i2, n.BINDER_MONITOR);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        MonitorJni.enableBinderHook();
    }

    void d() {
        MonitorJni.disableBinderHook();
    }

    @Override // com.bytedance.monitor.collector.b
    public Pair<String, String> dumpInfo() {
        try {
            return new Pair<>(this.f2486a, f2476g.toString());
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.b
    public Pair<String, String> dumpInfosRange(long j, long j2) {
        try {
            return new Pair<>(this.f2486a, a(j, j2));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.monitor.collector.b
    public void a(long j, long j2, long j3) {
        f.a logInstance = o.getInstance().getLogInstance();
        if (logInstance != null) {
            String str = "perf" + this.f2486a;
            logInstance.i(str, "begin");
            logInstance.i(str, a(j - j3, j2));
            logInstance.i(str, "end");
        }
    }

    private String a(long j, long j2) {
        List<a> binderInfoListCopy = getBinderInfoListCopy();
        ArrayList arrayList = new ArrayList();
        for (int size = binderInfoListCopy.size() - 1; size >= 0; size--) {
            a aVar = binderInfoListCopy.get(size);
            if (aVar.f2477a > j2 || aVar.f2478b > j) {
                arrayList.add(aVar);
            }
            if (aVar.f2478b < j) {
                break;
            }
        }
        return arrayList.toString();
    }

    public List<a> getBinderInfoListCopy() {
        ArrayList arrayList = new ArrayList();
        synchronized (h) {
            for (int i2 = 0; i2 < 200; i2++) {
                int i3 = ((i - 1) + i2) % 200;
                List<a> list = f2476g;
                if (i3 >= list.size()) {
                    break;
                }
                arrayList.add(list.get(((i - 1) + i2) % 200));
            }
        }
        return arrayList;
    }

    public static void saveBinderInfo(long j, long j2, long j3) {
        a(j, j2, j3, Thread.currentThread().getStackTrace());
    }

    private static String getStacktrace() {
        return Log.getStackTraceString(new Exception());
    }

    private static void a(long j, long j2, long j3, StackTraceElement[] stackTraceElementArr) {
        synchronized (h) {
            List<a> list = f2476g;
            if (list.size() == 200) {
                a aVar = list.get(i % 200);
                aVar.f2477a = j;
                aVar.f2478b = j2;
                aVar.f2479c = j3;
                aVar.d = stackTraceElementArr;
            } else {
                a aVar2 = new a();
                aVar2.f2477a = j;
                aVar2.f2478b = j2;
                aVar2.f2479c = j3;
                aVar2.d = stackTraceElementArr;
                list.add(aVar2);
            }
            i++;
        }
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f2477a;

        /* renamed from: b, reason: collision with root package name */
        long f2478b;

        /* renamed from: c, reason: collision with root package name */
        long f2479c;
        StackTraceElement[] d;

        public long getBegin() {
            return this.f2477a;
        }

        public long getEnd() {
            return this.f2478b;
        }

        public StackTraceElement[] getElements() {
            return this.d;
        }

        public String toString() {
            return "{\"start\":" + this.f2477a + ",\"end\":" + this.f2478b + ",\"parcel_size\":" + this.f2479c + ",\"cost_millis\":" + (this.f2478b - this.f2477a) + ",\"java_stack\":\"" + s.stackToStringWithESC(BinderMonitor.b(this.d)) + "\"}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static StackTraceElement[] b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return stackTraceElementArr;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= stackTraceElementArr.length) {
                break;
            }
            if ("saveBinderInfo".equals(stackTraceElementArr[i3].getMethodName())) {
                i2 = i3;
                break;
            }
            i3++;
        }
        int i4 = i2 + 1;
        return i4 <= stackTraceElementArr.length ? (StackTraceElement[]) Arrays.copyOfRange(stackTraceElementArr, i4, stackTraceElementArr.length) : stackTraceElementArr;
    }
}
