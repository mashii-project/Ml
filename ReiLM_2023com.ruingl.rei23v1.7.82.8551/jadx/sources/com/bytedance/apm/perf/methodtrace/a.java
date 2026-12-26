package com.bytedance.apm.perf.methodtrace;

import android.os.Process;
import android.os.SystemClock;
import android.util.Base64;
import com.bytedance.crash.Constants;
import com.bytedance.librarian.c;
import com.bytedance.monitor.util.thread.d;
import com.bytedance.monitor.util.thread.e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MethodTraceManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int f999a = 0;

    /* renamed from: b, reason: collision with root package name */
    private static final int f1000b = 1;

    /* renamed from: c, reason: collision with root package name */
    private static final int f1001c = 8192;
    private static final int d = 255;
    private static volatile a p;
    private long e;
    private byte[] f;

    /* renamed from: g, reason: collision with root package name */
    private int f1002g;
    private Map<Long, C0051a> h;
    private Set<Long> i;
    private HashMap<StackTraceElement, Integer> j;
    private List<Thread> k;
    private int l;
    private JSONObject n;
    private volatile boolean m = false;
    private e q = new e() { // from class: com.bytedance.apm.perf.methodtrace.a.1
        @Override // com.bytedance.monitor.util.thread.e
        public String getTaskName() {
            return "TraceWrapper-Sampling";
        }

        @Override // com.bytedance.monitor.util.thread.e
        public com.bytedance.monitor.util.thread.b getTaskType() {
            return com.bytedance.monitor.util.thread.b.TIME_SENSITIVE;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.m) {
                try {
                    a.b(a.this);
                    if (a.this.l == 0) {
                        a.this.c();
                    } else {
                        a.this.a();
                        if (a.this.o != null) {
                            a.this.o.postDelayed(this, 5L);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    };
    private d o = com.bytedance.monitor.util.thread.c.getAsyncTaskManagerInstance();

    private static byte a(int i, int i2) {
        return (byte) ((i >> i2) & 255);
    }

    private static byte a(long j, int i) {
        return (byte) ((j >> i) & 255);
    }

    static /* synthetic */ int b(a aVar) {
        int i = aVar.l;
        aVar.l = i - 1;
        return i;
    }

    public static a getInstance() {
        if (p == null) {
            synchronized (a.class) {
                if (p == null) {
                    p = new a();
                }
            }
        }
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        C0051a c0051a;
        HashSet hashSet = new HashSet();
        for (Thread thread : this.k) {
            if (thread != null && thread.isAlive()) {
                long id = thread.getId();
                C0051a c0051a2 = this.h.get(Long.valueOf(id));
                if (c0051a2 == null) {
                    C0051a c0051a3 = new C0051a(thread.getName(), SystemClock.uptimeMillis() * 1000, null);
                    this.h.put(Long.valueOf(thread.getId()), c0051a3);
                    c0051a = c0051a3;
                } else {
                    c0051a = c0051a2;
                }
                a(id, c0051a, thread.getStackTrace(), SystemClock.uptimeMillis() * 1000);
                this.i.remove(Long.valueOf(id));
                hashSet.add(Long.valueOf(id));
            }
        }
        Iterator<Long> it = this.i.iterator();
        while (it.hasNext()) {
            a(it.next().longValue());
        }
        this.i = hashSet;
    }

    public void start(List<Thread> list, JSONObject jSONObject) {
        if (this.m) {
            return;
        }
        this.k = list;
        this.n = jSONObject;
        this.h = new HashMap();
        this.e = SystemClock.uptimeMillis() * 1000;
        this.j = new HashMap<>();
        this.i = new HashSet();
        this.m = true;
        b();
        this.l = 200;
        d dVar = this.o;
        if (dVar != null) {
            dVar.post(this.q);
        }
    }

    public void stopTrace() {
        d dVar;
        if (!this.m || (dVar = this.o) == null) {
            return;
        }
        dVar.post(com.bytedance.monitor.util.thread.c.wrapTimeSensitiveTask("stop-trace", new Runnable() { // from class: com.bytedance.apm.perf.methodtrace.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
            }
        }));
    }

    private void b() {
        this.f = new byte[8192];
        this.f1002g = 0;
        b(1464814675);
        a(3);
        a(18);
        b(this.e);
        a(14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.m) {
            this.m = false;
            d dVar = this.o;
            if (dVar != null) {
                dVar.removeTask(this.q);
            }
            Iterator<Long> it = this.i.iterator();
            while (it.hasNext()) {
                a(it.next().longValue());
            }
            if (this.f1002g > 18) {
                a(d());
            }
        }
    }

    private void a(String str) {
        try {
            this.n.put("trace_data", str);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("cpu_trace", this.n));
        } catch (JSONException unused) {
        }
    }

    private void a(long j, C0051a c0051a, StackTraceElement[] stackTraceElementArr, long j2) {
        int i = (int) (j2 - this.e);
        int i2 = (int) (j2 - c0051a.f1006b);
        if (c0051a.f1007c == null || c0051a.f1007c.length == 0) {
            for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
                a(j, i2, i, stackTraceElementArr[length], 0);
            }
            c0051a.f1007c = stackTraceElementArr;
            this.h.put(Long.valueOf(j), c0051a);
            return;
        }
        int length2 = c0051a.f1007c.length - 1;
        int length3 = stackTraceElementArr.length - 1;
        while (length2 >= 0 && length3 >= 0 && c0051a.f1007c[length2].equals(stackTraceElementArr[length3])) {
            length2--;
            length3--;
        }
        for (int i3 = 0; i3 <= length2; i3++) {
            a(j, i2, i, c0051a.f1007c[i3], 1);
        }
        while (length3 >= 0) {
            a(j, i2, i, stackTraceElementArr[length3], 0);
            length3--;
        }
        c0051a.f1007c = stackTraceElementArr;
        this.h.put(Long.valueOf(j), c0051a);
    }

    private void a(long j) {
        C0051a c0051a = this.h.get(Long.valueOf(j));
        if (c0051a == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis() * 1000;
        int i = (int) (uptimeMillis - this.e);
        int i2 = (int) (uptimeMillis - c0051a.f1006b);
        for (int i3 = 0; i3 < c0051a.f1007c.length; i3++) {
            a(j, i2, i, c0051a.f1007c[i3], 1);
        }
        c0051a.f1007c = null;
    }

    private void a(long j, int i, int i2, StackTraceElement stackTraceElement, int i3) {
        int i4 = this.f1002g;
        int i5 = i4 + 14;
        byte[] bArr = this.f;
        if (i5 >= bArr.length) {
            byte[] bArr2 = new byte[bArr.length + 8192];
            System.arraycopy(bArr, 0, bArr2, 0, i4);
            this.f = bArr2;
        }
        a((int) j);
        b((a(stackTraceElement) << 2) | i3);
        b(i);
        b(i2);
    }

    private int a(StackTraceElement stackTraceElement) {
        Integer num = this.j.get(stackTraceElement);
        if (num == null) {
            num = Integer.valueOf(this.j.size());
            HashMap<StackTraceElement, Integer> hashMap = this.j;
            hashMap.put(stackTraceElement, Integer.valueOf(hashMap.size()));
        }
        return num.intValue();
    }

    private void a(int i) {
        byte[] bArr = this.f;
        int i2 = this.f1002g;
        this.f1002g = i2 + 1;
        bArr[i2] = a(i, 0);
        byte[] bArr2 = this.f;
        int i3 = this.f1002g;
        this.f1002g = i3 + 1;
        bArr2[i3] = a(i, 8);
    }

    private void b(int i) {
        a(i);
        byte[] bArr = this.f;
        int i2 = this.f1002g;
        this.f1002g = i2 + 1;
        bArr[i2] = a(i, 16);
        byte[] bArr2 = this.f;
        int i3 = this.f1002g;
        this.f1002g = i3 + 1;
        bArr2[i3] = a(i, 24);
    }

    private void b(long j) {
        b((int) j);
        byte[] bArr = this.f;
        int i = this.f1002g;
        this.f1002g = i + 1;
        bArr[i] = a(j, 32);
        byte[] bArr2 = this.f;
        int i2 = this.f1002g;
        this.f1002g = i2 + 1;
        bArr2[i2] = a(j, 40);
        byte[] bArr3 = this.f;
        int i3 = this.f1002g;
        this.f1002g = i3 + 1;
        bArr3[i3] = a(j, 48);
        byte[] bArr4 = this.f;
        int i4 = this.f1002g;
        this.f1002g = i4 + 1;
        bArr4[i4] = a(j, 56);
    }

    private String d() {
        StringBuilder sb = new StringBuilder(400);
        sb.append("*version\n");
        sb.append("3\n");
        sb.append("data-file-overflow=false\n");
        sb.append("clock=dual\n");
        sb.append("elapsed-time-usec=");
        sb.append((SystemClock.uptimeMillis() * 1000) - this.e);
        sb.append("\n");
        sb.append("num-method-calls=");
        sb.append(this.j.size());
        sb.append("\n");
        sb.append("clock-call-overhead-nsec=");
        sb.append("zzz");
        sb.append("\n");
        sb.append("vm=art\n");
        sb.append("pid=");
        sb.append(Process.myPid());
        sb.append("\n");
        sb.append("*threads\n");
        for (Map.Entry<Long, C0051a> entry : this.h.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.Split.TAB);
            sb.append(entry.getValue().f1005a);
            sb.append("\n");
        }
        sb.append("*methods\n");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (Map.Entry<StackTraceElement, Integer> entry2 : this.j.entrySet()) {
            StackTraceElement key = entry2.getKey();
            Integer value = entry2.getValue();
            sb2.append("\t0x");
            sb2.append(Integer.toHexString(value.intValue() << 2));
            sb3.append("\tat ");
            sb3.append(key.getClassName());
            sb3.append(c.a.DOT);
            sb3.append(key.getMethodName());
            sb3.append("(");
            sb3.append(key.getFileName());
            sb3.append(":");
            sb3.append(key.getLineNumber());
            sb3.append(")\n");
        }
        sb.append((CharSequence) sb2);
        sb.append("\n");
        sb.append((CharSequence) sb3);
        sb.append("*end\n");
        sb.append(Base64.encodeToString(this.f, 0, this.f1002g, 2));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MethodTraceManager.java */
    /* renamed from: com.bytedance.apm.perf.methodtrace.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0051a {

        /* renamed from: a, reason: collision with root package name */
        String f1005a;

        /* renamed from: b, reason: collision with root package name */
        long f1006b;

        /* renamed from: c, reason: collision with root package name */
        StackTraceElement[] f1007c;

        C0051a(String str, long j, StackTraceElement[] stackTraceElementArr) {
            this.f1005a = str;
            this.f1006b = j;
            this.f1007c = stackTraceElementArr;
        }
    }
}
