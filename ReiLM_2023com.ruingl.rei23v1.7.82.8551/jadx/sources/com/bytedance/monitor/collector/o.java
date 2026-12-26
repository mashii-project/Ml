package com.bytedance.monitor.collector;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.monitor.collector.BinderMonitor;
import com.bytedance.monitor.collector.f;
import com.bytedance.monitor.collector.i;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: PerfMonitorManager.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    static volatile boolean f2543a;

    /* renamed from: c, reason: collision with root package name */
    private static a f2544c;
    private static volatile o d;

    /* renamed from: b, reason: collision with root package name */
    protected com.bytedance.apm.thread.d f2545b;
    private BinderMonitor n;
    private p o;
    private c p;
    private i q;
    private f r;
    private g s;
    private volatile boolean f = false;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f2546g = false;
    private volatile boolean h = false;
    private volatile boolean i = false;
    private volatile boolean j = false;
    private volatile boolean k = false;
    private volatile boolean l = false;
    private boolean m = false;
    private final List<com.bytedance.monitor.collector.b> e = new CopyOnWriteArrayList();

    /* compiled from: PerfMonitorManager.java */
    /* loaded from: classes.dex */
    public interface a {
        void loadLibrary(String str);
    }

    /* compiled from: PerfMonitorManager.java */
    /* loaded from: classes.dex */
    public interface b {
        void onData(List<String> list);
    }

    public static o getInstance() {
        if (d == null) {
            synchronized (o.class) {
                if (d == null) {
                    d = new o();
                }
            }
        }
        return d;
    }

    public static boolean isSoLoaded() {
        return f2543a;
    }

    public static synchronized boolean loadLibrary(Context context) {
        boolean z;
        synchronized (o.class) {
            if (!f2543a) {
                a aVar = f2544c;
                if (aVar != null) {
                    aVar.loadLibrary("monitorcollector-lib");
                    f2543a = true;
                } else {
                    f2543a = com.bytedance.monitor.util.jni.b.loadLibrary(context, "monitorcollector-lib");
                }
                ByteHook.init();
            }
            z = f2543a;
        }
        return z;
    }

    public void init(Context context, m mVar) {
        if (this.f) {
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            boolean loadLibrary = loadLibrary(context);
            this.k = mVar.isEnableStackSampling();
            g gVar = this.s;
            if (gVar != null) {
                gVar.enableEvilMethodCollect(!this.j && this.k);
            }
            if (loadLibrary) {
                p.init();
                this.o = new p(mVar.getRunMode());
                if (mVar.isEnableBinder()) {
                    BinderMonitor binderMonitor = new BinderMonitor(mVar.getRunMode());
                    this.n = binderMonitor;
                    binderMonitor.c();
                }
                if (mVar.isEnableAtrace()) {
                    c cVar = new c(mVar.getRunMode());
                    this.p = cVar;
                    cVar.enableAtrace(mVar.getAtraceTag());
                    if (mVar.isEnableLock()) {
                        this.p.enableLock();
                    }
                }
            }
            if (mVar.isEnableLooperMonitor()) {
                this.q = new i(mVar.getRunMode(), false);
            }
            this.f = true;
        }
    }

    public void refreshMonitorConfig(int i) {
        if (this.i) {
            for (com.bytedance.monitor.collector.b bVar : this.e) {
                if (bVar != null) {
                    bVar.refreshConfig(i);
                }
            }
        }
    }

    public static void setSoLoader(a aVar) {
        f2544c = aVar;
    }

    public void onReady() {
        this.i = true;
    }

    private o() {
        ActivityLifeObserver.getInstance().register(new IActivityLifeObserver() { // from class: com.bytedance.monitor.collector.o.1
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

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onFront(Activity activity) {
                o.this.startStackSampling();
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public void onBackground(Activity activity) {
                o.this.stopStackSampling();
            }
        });
    }

    public void addCollector(com.bytedance.monitor.collector.b bVar) {
        if (bVar == null || this.e.contains(bVar)) {
            return;
        }
        this.e.add(bVar);
        if (this.f2546g) {
            bVar.start();
        }
    }

    public f.a getLogInstance() {
        f fVar = this.r;
        if (fVar == null) {
            return null;
        }
        return fVar.getLogInstance();
    }

    public void setHyperMonitor(f fVar) {
        this.r = fVar;
    }

    void a(g gVar) {
        this.s = gVar;
        if (gVar != null) {
            gVar.enableEvilMethodCollect(!this.j && this.k);
        }
    }

    public void startStackSampling() {
        if (this.s == null || !this.k) {
            return;
        }
        this.s.start();
    }

    public void stopStackSampling() {
        if (this.s == null || !this.k) {
            return;
        }
        this.s.stop();
    }

    public void setEvilMethodEnable(boolean z) {
        this.j = z;
    }

    public void removeCollector(com.bytedance.monitor.collector.b bVar) {
        if (bVar != null) {
            this.e.remove(bVar);
            bVar.destroy();
        }
    }

    public void start() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).start();
        }
        this.f2546g = true;
    }

    public void stop() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).stop();
        }
        this.f2546g = false;
    }

    public synchronized void initALogInstance() {
        this.l = true;
        MonitorJni.setAlogInstance(this.r.getLogInstance().getNativeReference());
    }

    void a() {
        if (this.r == null || this.s == null || this.j) {
            return;
        }
        this.s.init(com.bytedance.apm.c.getContext(), this.r.getLogInstance().getNativeReference());
        startStackSampling();
        if (this.l) {
            MonitorJni.setAlogInstance(this.r.getLogInstance().getNativeReference());
        }
    }

    public com.bytedance.apm.thread.d getThreadWithHandler() {
        return this.f2545b;
    }

    synchronized void b() {
        if (this.r == null) {
            return;
        }
        if (this.h) {
            return;
        }
        MonitorJni.setAlogInstance(this.r.getLogInstance().getNativeReference());
        if (this.f2545b == null) {
            com.bytedance.apm.thread.d dVar = new com.bytedance.apm.thread.d("hyper_mode");
            this.f2545b = dVar;
            dVar.start();
        }
        if (this.s != null && !this.j) {
            this.s.start();
        }
        MonitorJni.startHyperMonitor();
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).a();
        }
        this.h = true;
    }

    synchronized void c() {
        if (this.h) {
            MonitorJni.stopHyperMonitor();
            g gVar = this.s;
            if (gVar != null) {
                gVar.stop();
            }
            for (int i = 0; i < this.e.size(); i++) {
                this.e.get(i).b();
            }
            this.h = false;
        }
    }

    public void destory() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).destroy();
        }
        this.e.clear();
    }

    public synchronized void openLockStackFetch() {
        if (this.m) {
            return;
        }
        this.m = true;
        LockMonitorManager.setOpenFetchStack(true);
        if (f2543a) {
            try {
                MonitorJni.doOpenLockStackTrace();
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized void closeLockStackFetch() {
        if (this.m) {
            this.m = false;
            LockMonitorManager.setOpenFetchStack(false);
            if (f2543a) {
                try {
                    MonitorJni.doCloseLockStackTrace();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void dumpLockInfo(final b bVar) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.monitor.collector.o.2
            @Override // java.lang.Runnable
            public void run() {
                b bVar2;
                try {
                    if (o.f2543a && (bVar2 = bVar) != null) {
                        bVar2.onData(LockMonitorManager.dumpLockInfo());
                    } else {
                        bVar.onData(null);
                    }
                } catch (Throwable unused) {
                    bVar.onData(null);
                }
            }
        });
    }

    public List<BinderMonitor.a> dumpBinderInfo() {
        BinderMonitor binderMonitor = this.n;
        if (binderMonitor != null) {
            return binderMonitor.getBinderInfoListCopy();
        }
        return null;
    }

    public JSONObject dumpInfos() {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.e.size(); i++) {
            try {
                Pair<String, ?> dumpInfo = this.e.get(i).dumpInfo();
                jSONObject.put((String) dumpInfo.first, dumpInfo.second);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    public JSONObject dumpInfos(long j, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.e.size(); i++) {
            try {
                com.bytedance.monitor.collector.b bVar = this.e.get(i);
                if (!z || !(bVar instanceof i)) {
                    Pair<String, ?> dumpInfosRange = bVar.dumpInfosRange(j, j2);
                    jSONObject.put((String) dumpInfosRange.first, dumpInfosRange.second);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public JSONObject dumpInfos(long j, long j2) {
        return dumpInfos(j, j2, false);
    }

    public String dumpStackTrace(long j, long j2) {
        if (this.s == null || this.j) {
            return null;
        }
        return this.s.dumpStack(j, j2);
    }

    public String dumpSortedStackTrace(long j, long j2) {
        if (this.s == null || this.j) {
            return null;
        }
        return q.getStackString(this.s.dumpStack(j, j2));
    }

    public void dumpInfoToALog(long j, long j2, long j3) {
        if (this.h) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            try {
                com.bytedance.monitor.collector.b bVar = this.e.get(i);
                if (!(bVar instanceof i)) {
                    bVar.a(j, j2, j3);
                }
            } catch (Exception unused) {
            }
        }
    }

    public Map<String, String> dumpInfosAsMap() {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < this.e.size(); i++) {
            try {
                Pair<String, ?> dumpInfo = this.e.get(i).dumpInfo();
                hashMap.put(dumpInfo.first, String.valueOf(dumpInfo.second));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return hashMap;
    }

    public void setProcALogMode(boolean z) {
        p pVar = this.o;
        if (pVar != null) {
            pVar.setALogCollectMode(z);
        }
    }

    public i.c getFrameCallback() {
        i iVar = this.q;
        if (iVar == null) {
            return null;
        }
        return iVar.f;
    }

    public i.e getLastMessageItem() {
        i iVar = this.q;
        if (iVar == null) {
            return null;
        }
        return iVar.getLastItem();
    }

    public i getLooperDispatchMonitor() {
        return this.q;
    }
}
