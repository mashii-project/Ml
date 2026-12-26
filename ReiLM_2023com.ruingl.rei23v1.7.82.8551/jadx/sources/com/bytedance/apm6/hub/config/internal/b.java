package com.bytedance.apm6.hub.config.internal;

import android.text.TextUtils;
import com.bytedance.apm6.util.f;
import com.bytedance.news.common.service.manager.e;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: ConfigManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f1520a;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f1521b = false;

    /* renamed from: c, reason: collision with root package name */
    private List<c> f1522c;
    private volatile JSONObject d;
    private boolean e;
    private volatile boolean f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.apm6.util.timetask.a f1523g;
    private IConfigManager h;
    private com.bytedance.apm6.util.timetask.a i;

    private b() {
    }

    public static b getInstance() {
        if (f1520a == null) {
            synchronized (b.class) {
                if (f1520a == null) {
                    f1520a = new b();
                }
            }
        }
        return f1520a;
    }

    public synchronized void init() {
        if (this.f1521b) {
            return;
        }
        this.f1521b = true;
        if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
            this.f1523g = new com.bytedance.apm6.util.timetask.a(500L, 1000L) { // from class: com.bytedance.apm6.hub.config.internal.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!TextUtils.isEmpty(com.bytedance.apm6.foundation.context.a.getDeviceId())) {
                        if (b.this.d == null) {
                            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                                com.bytedance.apm6.util.log.b.d(a.LOG_TAG, "DeviceId ready. initConfig with device_id=" + com.bytedance.apm6.foundation.context.a.getDeviceId());
                            }
                            b.this.a();
                        } else if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                            com.bytedance.apm6.util.log.b.d(a.LOG_TAG, "config is ready");
                        }
                        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).removeTask(b.this.f1523g);
                        return;
                    }
                    com.bytedance.apm6.util.log.b.d(a.LOG_TAG, "DeviceId not ready. try again later.");
                }
            };
            com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(this.f1523g);
        }
        IConfigManager iConfigManager = (IConfigManager) e.getService(IConfigManager.class);
        this.h = iConfigManager;
        iConfigManager.registerConfigListener(new com.bytedance.services.slardar.config.a() { // from class: com.bytedance.apm6.hub.config.internal.b.2
            @Override // com.bytedance.services.slardar.config.a
            public void onReady() {
            }

            @Override // com.bytedance.services.slardar.config.a
            public void onRefresh(JSONObject jSONObject, final boolean z) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                        com.bytedance.apm6.util.log.b.d(a.LOG_TAG, "onRefresh:" + z + " " + jSONObject);
                    }
                    if (com.bytedance.apm6.foundation.context.a.isMainProcess() && b.this.d != null && z) {
                        return;
                    }
                    final JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                    b.this.i = new com.bytedance.apm6.util.timetask.a() { // from class: com.bytedance.apm6.hub.config.internal.b.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).removeTask(b.this.i);
                                b.this.i = null;
                                b.this.a(jSONObject2, z);
                                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                                    com.bytedance.apm6.util.log.b.d(a.LOG_TAG, "updateCurrentConfig:" + jSONObject2);
                                }
                            } catch (Exception e) {
                                com.bytedance.apm6.util.log.b.e(a.LOG_TAG, "onConfigChanged", e);
                            }
                        }
                    };
                    com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(b.this.i);
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.h == null) {
            this.h = (IConfigManager) e.getService(IConfigManager.class);
        }
        IConfigManager iConfigManager = this.h;
        if (iConfigManager == null) {
            return;
        }
        String queryConfig = iConfigManager.queryConfig();
        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
            com.bytedance.apm6.util.log.b.d(a.LOG_TAG, "initConfig:" + queryConfig);
        }
        try {
            if (TextUtils.isEmpty(queryConfig)) {
                return;
            }
            a(new JSONObject(queryConfig), true);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, boolean z) {
        if (f.isEmpty(jSONObject)) {
            return;
        }
        this.d = jSONObject;
        this.e = z;
        b(jSONObject, z);
    }

    public void registerConfigListener(c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.f1522c == null) {
            this.f1522c = new CopyOnWriteArrayList();
        }
        if (!this.f1522c.contains(cVar)) {
            this.f1522c.add(cVar);
        }
        if (this.f) {
            cVar.onConfigChanged(this.d, this.e);
        }
    }

    public void removeConfigListener(c cVar) {
        List<c> list;
        if (cVar == null || (list = this.f1522c) == null) {
            return;
        }
        list.remove(cVar);
    }

    private void b(JSONObject jSONObject, boolean z) {
        this.f = true;
        List<c> list = this.f1522c;
        if (list != null) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onConfigChanged(jSONObject, z);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
