package com.bytedance.article.common.monitor.stack;

import com.bytedance.apm.internal.ApmDelegate;
import java.util.LinkedList;

/* compiled from: CacheExceptionLog.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static final int f1647b = 40;

    /* renamed from: a, reason: collision with root package name */
    private final LinkedList<h> f1648a = new LinkedList<>();

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f1649c = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        if (this.f1649c) {
            return;
        }
        synchronized (this.f1648a) {
            if (this.f1648a.size() > 40) {
                this.f1648a.poll();
            }
            this.f1648a.add(new h(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.f1649c) {
            return;
        }
        if (ApmDelegate.getInstance().isConfigReady()) {
            this.f1649c = true;
        }
        com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.article.common.monitor.stack.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (ApmDelegate.getInstance().isConfigReady()) {
                        LinkedList linkedList = new LinkedList();
                        synchronized (a.this.f1648a) {
                            linkedList.addAll(a.this.f1648a);
                            a.this.f1648a.clear();
                        }
                        while (!linkedList.isEmpty()) {
                            h hVar = (h) linkedList.poll();
                            if (hVar != null) {
                                c.getInstance().enqueue(hVar.type, hVar.value, null, false);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }
}
