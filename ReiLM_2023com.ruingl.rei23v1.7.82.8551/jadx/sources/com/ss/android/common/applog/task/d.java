package com.ss.android.common.applog.task;

import android.text.TextUtils;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TaskSessionDao;
import com.ss.android.common.applog.TeaUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TaskSession.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private long f3669a;

    /* renamed from: b, reason: collision with root package name */
    private String f3670b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3671c;
    private String d;
    private boolean e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private long f3672g;
    private long h;
    private long i;

    public boolean hasFrontSession() {
        return !TextUtils.isEmpty(this.d);
    }

    public boolean hasEndSession() {
        return !TextUtils.isEmpty(this.f);
    }

    public boolean isFrontContinuous() {
        return this.f3671c;
    }

    public String getFrontSessionId() {
        return this.d;
    }

    public boolean isEndContinuous() {
        return this.e;
    }

    public String getEndSessionId() {
        return this.f;
    }

    public static d copyOf(d dVar) {
        if (dVar == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.f3669a = dVar.f3669a;
        dVar2.f3670b = dVar.f3670b;
        dVar2.f3671c = dVar.f3671c;
        dVar2.d = dVar.d;
        dVar2.e = dVar.e;
        dVar2.f = dVar.f;
        dVar2.f3672g = dVar.f3672g;
        dVar2.h = dVar.h;
        dVar2.i = dVar.i;
        return dVar2;
    }

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("start_time", this.f3669a);
            jSONObject.put("session_id", this.f3670b);
            jSONObject.put("is_front_continuous", this.f3671c);
            jSONObject.put("front_session_id", this.d);
            jSONObject.put("is_end_continuous", this.e);
            jSONObject.put("end_session_id", this.f);
            jSONObject.put("latest_end_time", this.f3672g);
            jSONObject.put("non_task_time", this.h);
            jSONObject.put(AppLog.KEY_EVENT_INDEX, this.i);
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static d fromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("session_id", "");
            d dVar = new d();
            dVar.f3670b = optString;
            dVar.f3669a = TeaUtils.optLong(jSONObject, "start_time");
            dVar.f3671c = jSONObject.optBoolean("is_front_continuous", false);
            dVar.d = jSONObject.optString("front_session_id", "");
            dVar.e = jSONObject.optBoolean("is_end_continuous", false);
            dVar.f = jSONObject.optString("end_session_id", "");
            dVar.f3672g = TeaUtils.optLong(jSONObject, "latest_end_time");
            dVar.h = TeaUtils.optLong(jSONObject, "non_task_time");
            dVar.i = TeaUtils.optLong(jSONObject, AppLog.KEY_EVENT_INDEX);
            return dVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private d() {
        this.f3671c = false;
        this.d = null;
        this.e = false;
        this.f = null;
        this.h = 0L;
        this.i = 0L;
    }

    public d(long j) {
        this.f3671c = false;
        this.d = null;
        this.e = false;
        this.f = null;
        this.h = 0L;
        this.i = 0L;
        this.f3669a = j;
        this.f3670b = TaskSessionDao.genSessionId();
        this.i = TaskSessionDao.genTeaEventIndex();
    }

    public String getSessionId() {
        return this.f3670b;
    }

    public int getSessionType() {
        boolean z = this.f3671c;
        boolean z2 = this.e;
        if (!z && !z2) {
            return 1;
        }
        if (!z || z2) {
            return (z || !z2) ? 4 : 3;
        }
        return 2;
    }

    public void setFrontSessionId(String str) {
        this.f3671c = true;
        this.d = str;
    }

    public void setEndSessionId(String str) {
        this.e = true;
        this.f = str;
    }

    public void setLatestEndTime(long j) {
        this.f3672g = j;
    }

    public long getLatestEndTime() {
        return this.f3672g;
    }

    public void addNonTaskTime(long j) {
        this.h += j;
    }

    public long getDuration() {
        return Math.max(0L, (this.f3672g - this.f3669a) - this.h);
    }

    public long getDurationInSecond() {
        return Math.max(1L, getDuration() / 1000);
    }

    public String toString() {
        return toJsonString();
    }

    public long getStartTime() {
        return this.f3669a;
    }

    public long getEventIndex() {
        return this.i;
    }
}
