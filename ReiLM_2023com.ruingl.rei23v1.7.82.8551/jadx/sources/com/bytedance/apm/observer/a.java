package com.bytedance.apm.observer;

import com.bytedance.apm.c;
import com.bytedance.apm6.util.log.b;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* compiled from: LogObserver.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static final String f936b = "LogObserver";

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f937c;

    /* renamed from: a, reason: collision with root package name */
    CopyOnWriteArraySet<com.bytedance.apm.listener.a> f938a = new CopyOnWriteArraySet<>();

    private a() {
    }

    public static a getInstance() {
        if (f937c == null) {
            synchronized (a.class) {
                if (f937c == null) {
                    f937c = new a();
                }
            }
        }
        return f937c;
    }

    public void notifyObservers(final String str, final String str2, final JSONObject jSONObject) {
        if (c.isDebugMode()) {
            b.d(f936b, "logObserverList:" + this.f938a.size());
        }
        if (this.f938a.size() == 0) {
            return;
        }
        com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.apm.observer.a.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator<com.bytedance.apm.listener.a> it = a.this.f938a.iterator();
                while (it.hasNext()) {
                    it.next().onLog(str, str2, jSONObject);
                }
            }
        });
    }

    public void addLogObserver(com.bytedance.apm.listener.a aVar) {
        if (aVar != null) {
            try {
                this.f938a.add(aVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void removeLogObserver(com.bytedance.apm.listener.a aVar) {
        if (aVar != null) {
            try {
                this.f938a.remove(aVar);
            } catch (Throwable unused) {
            }
        }
    }
}
