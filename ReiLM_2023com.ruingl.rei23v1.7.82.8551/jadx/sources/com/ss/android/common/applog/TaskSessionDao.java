package com.ss.android.common.applog;

import android.content.Context;
import android.util.Pair;
import com.bytedance.crash.entity.b;
import com.ss.android.common.applog.task.d;
import com.ss.android.common.util.c;
import java.util.ConcurrentModificationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TaskSessionDao {
    private static volatile TaskSessionDao inst;
    private Context context;

    private TaskSessionDao(Context context) {
        this.context = context.getApplicationContext();
    }

    public static TaskSessionDao inst(Context context) {
        if (inst == null) {
            synchronized (TaskSessionDao.class) {
                if (inst == null) {
                    inst = new TaskSessionDao(context);
                }
            }
        }
        return inst;
    }

    public void saveTaskSession(d dVar) {
        d copyOf = d.copyOf(dVar);
        if (copyOf != null) {
            LogQueueSaveAndSendTaskSession logQueueSaveAndSendTaskSession = new LogQueueSaveAndSendTaskSession();
            logQueueSaveAndSendTaskSession.taskSession = copyOf;
            AppLog appLog = AppLog.getInstance(this.context);
            if (appLog != null) {
                appLog.enqueue(logQueueSaveAndSendTaskSession);
            }
        }
    }

    public Pair<Long, String> saveTaskSession(d dVar, JSONObject jSONObject) {
        String jSONObject2;
        if (dVar == null) {
            return null;
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("magic_tag", "ss_app_log");
            jSONObject3.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(AppLog.KEY_DATETIME, AppLog.formatDate(dVar.getStartTime()));
            jSONObject4.put(AppLog.KEY_LOCAL_TIME_MS, System.currentTimeMillis());
            jSONObject4.put("session_id", dVar.getSessionId());
            jSONObject4.put("bg_session", 1);
            if (dVar.hasFrontSession()) {
                jSONObject4.put("from_session", dVar.getFrontSessionId());
            }
            if (dVar.hasEndSession()) {
                jSONObject4.put("to_session", dVar.getEndSessionId());
            }
            jSONObject4.put(AppLog.KEY_DURATION, dVar.getDurationInSecond());
            jSONObject4.put("session_type", dVar.getSessionType());
            jSONObject4.put(b.IS_BACKGROUND, false);
            AppLog.tryPutEventIndex(jSONObject4);
            jSONArray.put(jSONObject4);
            jSONObject3.put(EventVerify.TYPE_TERMINATE, jSONArray);
            c.a.d("save task session to db : " + dVar.toString());
            try {
                jSONObject2 = jSONObject3.toString();
            } catch (ConcurrentModificationException unused) {
                jSONObject2 = jSONObject3.toString();
            }
            return Pair.create(Long.valueOf(DBHelper.getInstance(this.context).insertLog(jSONObject2, 0)), jSONObject2);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String genSessionId() {
        return AppLog.genSession();
    }

    public static long genTeaEventIndex() {
        return AppLog.genEventIndex();
    }
}
