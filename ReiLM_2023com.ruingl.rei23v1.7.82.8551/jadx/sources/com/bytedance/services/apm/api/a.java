package com.bytedance.services.apm.api;

import org.json.JSONObject;

/* compiled from: ApmAgentService.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    protected static IApmAgent f2651a = null;

    /* renamed from: b, reason: collision with root package name */
    protected static volatile boolean f2652b = false;

    protected a() {
    }

    public static void setApmAgentService(IApmAgent iApmAgent) {
        f2651a = iApmAgent;
    }

    public static void monitorEventSafely(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IApmAgent iApmAgent = f2651a;
        if (iApmAgent == null) {
            if (f2652b) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void monitorLogSafely(String str, JSONObject jSONObject) {
        IApmAgent iApmAgent = f2651a;
        if (iApmAgent == null) {
            if (f2652b) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorLog(str, jSONObject);
        }
    }

    @Deprecated
    public static void monitorStatusRateSafely(String str, int i, JSONObject jSONObject) {
        IApmAgent iApmAgent = f2651a;
        if (iApmAgent == null) {
            if (f2652b) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorStatusRate(str, i, jSONObject);
        }
    }

    @Deprecated
    public static void monitorDurationSafely(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        IApmAgent iApmAgent = f2651a;
        if (iApmAgent == null) {
            if (f2652b) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorDuration(str, jSONObject, jSONObject2);
        }
    }

    @Deprecated
    public static void monitorStatusAndDurationSafely(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        IApmAgent iApmAgent = f2651a;
        if (iApmAgent == null) {
            if (f2652b) {
                throw new RuntimeException("implement IApmAgent and set sInstance first");
            }
        } else {
            iApmAgent.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
        }
    }

    public static boolean isImplInjected() {
        return f2651a != null;
    }

    public static boolean isIsStrictMode() {
        return f2652b;
    }

    public static void setIsStrictMode(boolean z) {
        f2652b = z;
    }
}
