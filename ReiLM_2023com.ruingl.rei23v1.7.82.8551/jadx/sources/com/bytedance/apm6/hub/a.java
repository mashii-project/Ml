package com.bytedance.apm6.hub;

import com.bytedance.apm.config.h;
import com.bytedance.apm.launch.g;
import com.bytedance.apm6.consumer.slardar.f;
import com.bytedance.apm6.service.d;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.e;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Apm.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1477a = "APM-Hub";

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f1478b;

    public static synchronized void init(final b bVar) {
        synchronized (a.class) {
            if (f1478b) {
                return;
            }
            f1478b = true;
            com.bytedance.apm6.foundation.context.a.setApmContextAdapter(bVar);
            com.bytedance.apm6.foundation.context.a.setStartId(System.currentTimeMillis());
            com.bytedance.apm6.foundation.context.a.setInitTimeStamp(System.currentTimeMillis());
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                com.bytedance.apm6.util.log.b.d(f1477a, "APM init start in process " + bVar.getProcessName());
            }
            com.bytedance.apm6.util.log.b.setLoggerImpl(new com.bytedance.apm6.foundation.safety.c());
            d.registerService(IHttpService.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<IHttpService>() { // from class: com.bytedance.apm6.hub.a.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public IHttpService create() {
                    return b.this.a();
                }
            });
            d.registerService(com.bytedance.apm6.consumer.slardar.config.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.consumer.slardar.config.b>() { // from class: com.bytedance.apm6.hub.a.11
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.consumer.slardar.config.b create() {
                    return b.this.i();
                }
            });
            d.registerService(com.bytedance.apm6.commonevent.config.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.commonevent.config.b>() { // from class: com.bytedance.apm6.hub.a.12
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.commonevent.config.b create() {
                    return b.this.j();
                }
            });
            d.registerService(com.bytedance.apm6.cpu.config.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.cpu.config.b>() { // from class: com.bytedance.apm6.hub.a.13
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.cpu.config.b create() {
                    return b.this.k();
                }
            });
            d.registerService(h.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<h>() { // from class: com.bytedance.apm6.hub.a.14
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public h create() {
                    return b.this.l();
                }
            });
            d.registerService(com.bytedance.apm6.service.lifecycle.a.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.service.lifecycle.a>() { // from class: com.bytedance.apm6.hub.a.15
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.service.lifecycle.a create() {
                    return new com.bytedance.apm6.foundation.a();
                }
            });
            d.registerService(e.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<e>() { // from class: com.bytedance.apm6.hub.a.16
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public e create() {
                    return b.this.b();
                }
            });
            d.registerService(com.bytedance.apm6.service.encrypt.a.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.service.encrypt.a>() { // from class: com.bytedance.apm6.hub.a.17
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.service.encrypt.a create() {
                    return b.this.c();
                }
            });
            d.registerService(com.bytedance.apm6.service.perf.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.service.perf.b>() { // from class: com.bytedance.apm6.hub.a.18
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.service.perf.b create() {
                    return com.bytedance.apm6.perf.base.e.getInstance();
                }
            });
            new com.bytedance.apm6.foundation.a();
            d.registerService(com.bytedance.apm6.memory.config.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.memory.config.b>() { // from class: com.bytedance.apm6.hub.a.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.memory.config.b create() {
                    return b.this.e();
                }
            });
            d.registerService(com.bytedance.apm6.memory.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.memory.b>() { // from class: com.bytedance.apm6.hub.a.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.memory.b create() {
                    return b.this.f();
                }
            });
            d.registerService(com.bytedance.apm6.service.device.a.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.service.device.a>() { // from class: com.bytedance.apm6.hub.a.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.service.device.a create() {
                    return b.this.g();
                }
            });
            d.registerService(com.bytedance.apm6.disk.config.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.disk.config.b>() { // from class: com.bytedance.apm6.hub.a.5
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.disk.config.b create() {
                    return new com.bytedance.apm6.hub.config.c();
                }
            });
            d.registerService(com.bytedance.apm6.service.perf.a.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.service.perf.a>() { // from class: com.bytedance.apm6.hub.a.6
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.service.perf.a create() {
                    return com.bytedance.apm6.cpu.service.a.getInstance();
                }
            });
            d.registerService(com.bytedance.apm6.consumer.slardar.h.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.consumer.slardar.h>() { // from class: com.bytedance.apm6.hub.a.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.consumer.slardar.h create() {
                    return b.this.d();
                }
            });
            d.registerService(com.bytedance.apm6.fd.config.b.class, (com.bytedance.apm6.service.b) new com.bytedance.apm6.service.b<com.bytedance.apm6.fd.config.b>() { // from class: com.bytedance.apm6.hub.a.8
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bytedance.apm6.service.b
                public com.bytedance.apm6.fd.config.b create() {
                    return new com.bytedance.apm6.hub.config.d();
                }
            });
            com.bytedance.apm6.hub.config.internal.b.getInstance().init();
            com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(new com.bytedance.apm6.util.timetask.a(bVar.h()) { // from class: com.bytedance.apm6.hub.a.9
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.apm6.monitor.b.registerHandler(f.getInstance());
                    com.bytedance.apm6.memory.c.getInstance().init();
                    if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
                        com.bytedance.apm6.disk.c.getInstance().init();
                    }
                    com.bytedance.apm6.cpu.collect.b.getInstance().init();
                    com.bytedance.apm.h.getInstance().init();
                    if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
                        g.init();
                        com.bytedance.apm.c.setAppLaunchStartTimestamp(com.bytedance.apm.trace.b.getTraceStartTime());
                    }
                    if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
                        com.bytedance.apm6.fd.c.getInstance().init();
                    }
                }
            });
            a();
        }
    }

    private static void a() {
        com.bytedance.apm6.consumer.slardar.weedout.c.getInstance().register(new com.bytedance.apm6.consumer.slardar.weedout.b() { // from class: com.bytedance.apm6.hub.a.10
            @Override // com.bytedance.apm6.consumer.slardar.weedout.b
            public void onWeedOut(List<com.bytedance.apm6.consumer.slardar.weedout.a> list) {
                if (com.bytedance.apm6.util.g.isEmpty(list)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                for (com.bytedance.apm6.consumer.slardar.weedout.a aVar : list) {
                    try {
                        jSONObject.put("before_size_" + aVar.getName(), aVar.getBeforeSize());
                        jSONObject.put("after_size_" + aVar.getName(), aVar.getAfterSize());
                    } catch (Exception unused) {
                    }
                }
                com.bytedance.apm6.commonevent.b.monitorEvent("apm_db_size", null, jSONObject, null);
            }
        });
    }
}
