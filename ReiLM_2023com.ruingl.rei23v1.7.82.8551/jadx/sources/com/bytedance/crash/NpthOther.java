package com.bytedance.crash;

import android.os.SystemClock;
import com.bytedance.crash.anr.c;
import com.bytedance.crash.anr.m;
import com.bytedance.crash.util.l;
import com.bytedance.news.common.service.manager.e;
import com.bytedance.services.apm.api.IFdCheck;
import com.bytedance.services.apm.api.h;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NpthOther {
    public static final boolean ENABLE_ALOG = true;

    public static void init() {
        try {
            e.registerService((Class<IFdCheck>) IFdCheck.class, new IFdCheck() { // from class: com.bytedance.crash.NpthOther.1
                @Override // com.bytedance.services.apm.api.IFdCheck
                public List<String> getFdList() {
                    return l.collect();
                }
            });
        } catch (Throwable unused) {
        }
        try {
            e.registerService((Class<h>) h.class, new h() { // from class: com.bytedance.crash.NpthOther.2
                @Override // com.bytedance.services.apm.api.h
                public JSONArray dumpHistoryMessages() {
                    return m.dumpMsgAsJson();
                }

                @Override // com.bytedance.services.apm.api.h
                public JSONArray dumpPendingMessages() {
                    return m.dumpPendingMessagesAsJson(50, SystemClock.uptimeMillis());
                }

                @Override // com.bytedance.services.apm.api.h
                public JSONObject dumpDispatchingMessage() {
                    return m.dumpDispatchingMessageAsJson();
                }

                @Override // com.bytedance.services.apm.api.h
                public JSONObject dumpMessages() {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    JSONArray dumpMsgAsJson = m.dumpMsgAsJson();
                    JSONObject dumpDispatchingMessageAsJson = m.dumpDispatchingMessageAsJson();
                    JSONArray dumpPendingMessagesAsJson = m.dumpPendingMessagesAsJson(100, uptimeMillis);
                    try {
                        jSONObject.put(c.HISTORY_MESSAGE, dumpMsgAsJson);
                        jSONObject.put(c.CURRENT_MESSAGE, dumpDispatchingMessageAsJson);
                        jSONObject.put(c.PENDING_MESSAGES, dumpPendingMessagesAsJson);
                    } catch (JSONException unused2) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused2) {
        }
    }
}
