package com.bytedance.apm6.cpu.exception.normal;

import android.os.Looper;
import android.os.Process;
import com.bytedance.apm6.cpu.a;
import com.bytedance.apm6.cpu.exception.i;
import com.bytedance.apm6.cpu.exception.j;
import com.bytedance.apm6.service.perf.a;
import com.bytedance.librarian.c;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: NormalThreadDetectState.java */
/* loaded from: classes.dex */
class h extends com.bytedance.apm6.cpu.exception.a {

    /* renamed from: c, reason: collision with root package name */
    private static final long f1423c = 1000;
    private static final int d = 30000;
    private static final int e = 40;
    private List<Double> f;

    /* renamed from: g, reason: collision with root package name */
    private List<j> f1424g;
    private List<j> h;
    private com.bytedance.apm6.util.timetask.a i;
    private com.bytedance.apm6.cpu.config.c j;
    private long k;
    private boolean l;

    private long b() {
        return 30000L;
    }

    public h(com.bytedance.apm6.cpu.exception.d dVar) {
        super(dVar);
        this.k = 0L;
        this.f = new CopyOnWriteArrayList();
        this.h = new CopyOnWriteArrayList();
        this.f1424g = new CopyOnWriteArrayList();
        this.i = new com.bytedance.apm6.util.timetask.a(0L, 1000L) { // from class: com.bytedance.apm6.cpu.exception.normal.h.1
            @Override // java.lang.Runnable
            public void run() {
                h.this.a();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (com.bytedance.apm6.cpu.exception.b.isNeedSkipJudge()) {
            f();
            this.f1393a.onProcessDetect();
            return;
        }
        boolean e2 = e();
        if (System.currentTimeMillis() - this.k >= b()) {
            d();
        } else if (!e2) {
            a("not over process threshold");
            this.f1424g.clear();
        } else {
            c();
        }
    }

    private void c() {
        if (this.f1424g.isEmpty()) {
            i.getThreadInfo(Process.myPid(), this.f1424g);
            a("over process threshold, first collect thread info, list size: " + this.f1424g.size());
            return;
        }
        i.filterThreads(Process.myPid(), this.f1424g, this.j.getMaxThreadCpuRate());
        a("over process threshold, second collect thread info, list size after filter is: " + this.f1424g.size());
        if (this.f1424g.isEmpty()) {
            return;
        }
        if (this.f1424g.size() > 10) {
            this.f1424g.clear();
            return;
        }
        if (com.bytedance.apm6.cpu.exception.c.getInstance().needFetchStack()) {
            ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
            int activeCount = threadGroup.activeCount();
            int i = activeCount + (activeCount / 2);
            Thread[] threadArr = new Thread[i];
            threadGroup.enumerate(threadArr);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < i; i2++) {
                Thread thread = threadArr[i2];
                if (thread == null) {
                    break;
                }
                if (thread != Thread.currentThread()) {
                    ListIterator<j> listIterator = this.f1424g.listIterator();
                    while (listIterator.hasNext()) {
                        j next = listIterator.next();
                        if (next != null && (next.getThreadName().equals(thread.getName()) || (thread.getName().length() > 15 && next.getThreadName().equals(thread.getName().substring(0, 15))))) {
                            if (next.getThreadId() != Process.myPid() || this.j.isCollectMainThread()) {
                                int i3 = 0;
                                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                                    i3++;
                                    sb.append("\tat ");
                                    sb.append(stackTraceElement.getClassName());
                                    sb.append(c.a.DOT);
                                    sb.append(stackTraceElement.getMethodName());
                                    sb.append("(");
                                    sb.append(stackTraceElement.getFileName());
                                    sb.append(":");
                                    sb.append(stackTraceElement.getLineNumber());
                                    sb.append(")\n");
                                    if (i3 > 40) {
                                        break;
                                    }
                                }
                                next.setStack(sb.toString());
                                next.setWeight(String.format("%.2f", Double.valueOf(next.getCpuUsage() / this.j.getMaxThreadCpuRate())));
                                this.h.add(next);
                                sb.setLength(0);
                            }
                        }
                    }
                }
            }
        }
        Collections.sort(this.f1424g, new Comparator<j>() { // from class: com.bytedance.apm6.cpu.exception.normal.h.2
            @Override // java.util.Comparator
            public int compare(j jVar, j jVar2) {
                return (int) ((jVar2.getCpuUsage() * 100.0d) - (jVar.getCpuUsage() * 100.0d));
            }
        });
        LinkedList<a.C0064a> linkedList = new LinkedList<>();
        for (j jVar : this.f1424g) {
            linkedList.add(new a.C0064a(jVar.getThreadName(), jVar.getCpuUsage(), jVar.getThreadId()));
        }
        com.bytedance.apm6.cpu.service.a.getInstance().refreshExceptionTopThreadData(linkedList);
        this.f1424g.clear();
    }

    private void d() {
        String arrayToString;
        String str;
        if (this.f.isEmpty() || this.h.isEmpty()) {
            a("finish collect, but no exception thread is found");
            f();
            this.f1393a.onProcessDetect();
            return;
        }
        Iterator<Double> it = this.f.iterator();
        double d2 = 0.0d;
        double d3 = 0.0d;
        while (it.hasNext()) {
            double doubleValue = it.next().doubleValue();
            if (d3 < doubleValue) {
                d3 = doubleValue;
            }
            d2 += doubleValue;
        }
        a("report exception data, exception thread size is: " + this.h.size());
        double size = (double) this.f.size();
        Double.isNaN(size);
        double d4 = d2 / size;
        LinkedList linkedList = new LinkedList();
        String[] split = com.bytedance.apm6.cpu.exception.b.getCacheScene().split("#");
        int i = 0;
        if (this.l) {
            if (!this.j.getBackSceneMaxSpeedMap().isEmpty()) {
                int length = split.length;
                while (i < length) {
                    String str2 = split[i];
                    if (this.j.getBackSceneMaxSpeedMap().containsKey(str2)) {
                        double doubleValue2 = this.j.getBackSceneMaxSpeedMap().get(str2).doubleValue();
                        if (doubleValue2 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 > doubleValue2) {
                            linkedList.add(str2);
                        }
                    }
                    i++;
                }
            }
        } else if (!this.j.getForeSceneMaxSpeedMap().isEmpty()) {
            int length2 = split.length;
            while (i < length2) {
                String str3 = split[i];
                if (this.j.getForeSceneMaxSpeedMap().containsKey(str3)) {
                    double doubleValue3 = this.j.getForeSceneMaxSpeedMap().get(str3).doubleValue();
                    if (doubleValue3 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 > doubleValue3) {
                        linkedList.add(str3);
                    }
                }
                i++;
            }
        }
        if (com.bytedance.apm6.cpu.exception.c.getInstance().needFetchStack() && (!linkedList.isEmpty() || ((this.l && d4 > this.j.getMaxProcessBackCpuSpeed()) || (!this.l && d4 > this.j.getMaxProcessForeCpuSpeed())))) {
            com.bytedance.apm6.cpu.exception.c.getInstance().setLastExceptionTimestamp(System.currentTimeMillis());
            a.c exceptionListener = com.bytedance.apm6.cpu.exception.c.getInstance().getExceptionListener();
            if (exceptionListener != null) {
                exceptionListener.onException(d4);
            }
            if (linkedList.isEmpty()) {
                if (this.l && d4 > this.j.getMaxProcessBackCpuSpeed()) {
                    str = b.KEY_MAX_BACKGROUND;
                } else if (this.l || d4 <= this.j.getMaxProcessForeCpuSpeed()) {
                    arrayToString = "";
                } else {
                    str = b.KEY_MAX_FOREGROUND;
                }
                com.bytedance.apm6.monitor.b.record(new b(d4, d3, this.h, str, this.l));
            } else {
                arrayToString = com.bytedance.apm6.util.g.arrayToString(linkedList.toArray(), "#");
                if (this.l && d4 > this.j.getMaxProcessBackCpuSpeed()) {
                    arrayToString = arrayToString + "#" + b.KEY_MAX_BACKGROUND;
                } else if (!this.l && d4 > this.j.getMaxProcessForeCpuSpeed()) {
                    arrayToString = arrayToString + "#" + b.KEY_MAX_FOREGROUND;
                }
            }
            str = arrayToString;
            com.bytedance.apm6.monitor.b.record(new b(d4, d3, this.h, str, this.l));
        }
        f();
        this.f1393a.onCoolDown();
    }

    private boolean e() {
        double collectSpeed = com.bytedance.apm6.cpu.exception.e.collectSpeed();
        this.f.add(Double.valueOf(collectSpeed));
        return com.bytedance.apm6.cpu.exception.b.judge(this.j, collectSpeed, this.l);
    }

    private void f() {
        this.f.clear();
        this.h.clear();
        this.f1424g.clear();
        this.k = 0L;
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.IO).removeTask(this.i);
    }

    @Override // com.bytedance.apm6.cpu.exception.a, com.bytedance.apm6.cpu.exception.g
    public void onEnterThisState(com.bytedance.apm6.cpu.config.c cVar, boolean z) {
        super.onEnterThisState(cVar, z);
        this.j = cVar;
        this.k = System.currentTimeMillis();
        this.l = z;
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.IO).sendTask(this.i);
    }

    @Override // com.bytedance.apm6.cpu.exception.a, com.bytedance.apm6.cpu.exception.g
    public void onStopDetect() {
        super.onStopDetect();
        f();
    }

    @Override // com.bytedance.apm6.cpu.exception.a, com.bytedance.apm6.cpu.exception.g
    public void onLifeCycleChange(boolean z) {
        super.onLifeCycleChange(z);
        f();
        this.f1393a.onIdle();
    }

    @Override // com.bytedance.apm6.cpu.exception.g
    public com.bytedance.apm6.cpu.exception.h provideType() {
        return com.bytedance.apm6.cpu.exception.h.THREAD_DETECT;
    }
}
