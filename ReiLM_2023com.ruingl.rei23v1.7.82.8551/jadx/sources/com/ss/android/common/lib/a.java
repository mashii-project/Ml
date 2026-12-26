package com.ss.android.common.lib;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.common.applog.AppLog;
import org.json.JSONObject;

/* compiled from: MobClickCombiner.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static InterfaceC0135a f3679a;

    /* compiled from: MobClickCombiner.java */
    /* renamed from: com.ss.android.common.lib.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0135a {
        void init(Context context);

        void onEvent(Context context, String str);

        void onEvent(Context context, String str, String str2);

        void onPause(Context context);

        void onResume(Context context);

        void setAgentChannel(String str);

        void setCustomVersion(String str);

        void setCustomVersionCode(int i);
    }

    public static void setAgent(InterfaceC0135a interfaceC0135a) {
        f3679a = interfaceC0135a;
    }

    public static synchronized void init(Context context) {
        synchronized (a.class) {
            InterfaceC0135a interfaceC0135a = f3679a;
            if (interfaceC0135a != null) {
                interfaceC0135a.init(context);
            }
        }
    }

    public static void onEventWithoutAgent(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        AppLog.onEvent(context, str);
    }

    public static void onEvent(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context != null) {
            AppLog.onEvent(context, str);
        }
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            interfaceC0135a.onEvent(context, str);
        }
    }

    public static void onEventCount(Context context, String str, String str2, int i) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        AppLog.onEvent(context, "event_v1", str, str2, i, 0L);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, long j, long j2) {
        onEventWithoutAgent(context, "event_v1", str, str2, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2) {
        onEvent(context, "event_v1", str, str2, j, j2, null);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, String str3, long j, long j2) {
        onEventWithoutAgent(context, str, str2, str3, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, j, j2, null);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, long j, long j2, JSONObject jSONObject) {
        onEventWithoutAgent(context, "event_v1", str, str2, j, j2, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2, JSONObject jSONObject) {
        onEvent(context, "event_v1", str, str2, j, j2, jSONObject);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String str4 = TextUtils.isEmpty(str) ? "event_v1" : str;
        if (context != null) {
            AppLog.onEvent(context, str4, str2, str3, j, j2, jSONObject);
        }
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        InterfaceC0135a interfaceC0135a;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String str4 = TextUtils.isEmpty(str) ? "event_v1" : str;
        if (context != null) {
            AppLog.onEvent(context, str4, str2, str3, j, j2, jSONObject);
            if ("event_v1".equals(str4) && (interfaceC0135a = f3679a) != null && "event_v1".equals(str4)) {
                if (TextUtils.isEmpty(str3)) {
                    interfaceC0135a.onEvent(context, str2);
                } else {
                    interfaceC0135a.onEvent(context, str2, str3);
                }
            }
        }
    }

    public static void onEventWithoutAgent(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        AppLog.onEvent(context, str, str2);
    }

    public static void onEvent(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        AppLog.onEvent(context, str, str2);
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            if (TextUtils.isEmpty(str2)) {
                interfaceC0135a.onEvent(context, str);
            } else {
                interfaceC0135a.onEvent(context, str, str2);
            }
        }
    }

    public static void onResumeWithoutAgent(Context context) {
        AppLog.onResume(context);
    }

    public static void onResume(Context context) {
        AppLog.onResume(context);
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            interfaceC0135a.onResume(context);
        }
    }

    public static void onPauseWithoutAgent(Context context) {
        AppLog.onPause(context);
    }

    public static void onPause(Context context) {
        AppLog.onPause(context);
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            interfaceC0135a.onPause(context);
        }
    }

    public static void setVersionInfo(String str, int i) {
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            interfaceC0135a.setCustomVersion(str);
            interfaceC0135a.setCustomVersionCode(i);
        }
    }

    public static void setCustomVersion(String str) {
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            interfaceC0135a.setCustomVersion(str);
        }
    }

    public static void setAgentChannel(String str) {
        InterfaceC0135a interfaceC0135a = f3679a;
        if (interfaceC0135a != null) {
            interfaceC0135a.setAgentChannel(str);
        }
    }
}
