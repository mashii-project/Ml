package com.bytedance.apm6.hub.config;

import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: CommonEventConfigManager.java */
/* loaded from: classes.dex */
public class a implements com.bytedance.apm6.commonevent.config.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1490a = "allow_service_name";

    /* renamed from: b, reason: collision with root package name */
    private volatile com.bytedance.apm6.commonevent.config.a f1491b;

    public a() {
        com.bytedance.apm6.hub.config.internal.b.getInstance().init();
        com.bytedance.apm6.hub.config.internal.b.getInstance().registerConfigListener(new com.bytedance.apm6.hub.config.internal.c() { // from class: com.bytedance.apm6.hub.config.a.1
            @Override // com.bytedance.apm6.hub.config.internal.c
            public void onConfigChanged(JSONObject jSONObject, boolean z) {
                a.this.a(jSONObject, z);
            }
        });
    }

    @Override // com.bytedance.apm6.commonevent.config.b
    public com.bytedance.apm6.commonevent.config.a getConfig() {
        return this.f1491b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, boolean z) {
        JSONObject optJSONObject = jSONObject.optJSONObject("custom_event_settings");
        if (optJSONObject != null) {
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("allow_service_name");
            HashSet hashSet = new HashSet();
            if (optJSONObject2 != null) {
                Iterator<String> keys = optJSONObject2.keys();
                while (keys.hasNext()) {
                    hashSet.add(keys.next());
                }
            }
            HashSet hashSet2 = new HashSet();
            JSONObject optJSONObject3 = optJSONObject.optJSONObject("allow_log_type");
            if (optJSONObject3 != null) {
                Iterator<String> keys2 = optJSONObject3.keys();
                while (keys2.hasNext()) {
                    String next = keys2.next();
                    if (optJSONObject3.optInt(next) == 1) {
                        hashSet2.add(next);
                    }
                }
            }
            this.f1491b = new com.bytedance.apm6.commonevent.config.a(hashSet, hashSet2);
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.hub.config.internal.a.LOG_TAG, "received customEventSettings=" + optJSONObject);
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.hub.config.internal.a.LOG_TAG, "parsed CommonEventConfig=" + this.f1491b);
            }
            com.bytedance.apm6.commonevent.b.updateConfig(getConfig());
        }
    }
}
