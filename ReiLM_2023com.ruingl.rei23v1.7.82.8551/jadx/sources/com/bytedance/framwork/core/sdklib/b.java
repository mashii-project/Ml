package com.bytedance.framwork.core.sdklib;

import android.content.Context;
import com.bytedance.apm.constant.l;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LogReportManager.java */
/* loaded from: classes.dex */
public class b implements com.bytedance.framwork.core.sdklib.thread.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2288a = "LogReportManager";
    private c e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private Context f2291g;
    private JSONObject h;
    private long k;
    private long l;

    /* renamed from: b, reason: collision with root package name */
    private long f2289b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f2290c = 120;
    private int d = 100;
    private volatile boolean i = true;
    private volatile boolean j = false;

    @Override // com.bytedance.framwork.core.sdklib.thread.b
    public void onTimeEvent(long j) {
        long j2 = this.l;
        if (j2 > 0 && j - this.k > j2) {
            restoreCollectDelay();
        }
        packAndSendLog(false);
    }

    public b(Context context, String str) {
        this.f2291g = context;
        this.e = c.getInstance(context);
        this.f = str;
    }

    public void init() {
        com.bytedance.framwork.core.sdklib.thread.c.getInstance().addTimeTask(this);
        String str = this.f;
        com.bytedance.framwork.core.sdklib.net.d.setImpl(str, new com.bytedance.framwork.core.sdklib.net.a(this.f2291g, str));
    }

    private List<com.bytedance.framwork.core.sdklib.model.a> a(int i) {
        return this.e.getLogsLimit(Integer.parseInt(this.f), i);
    }

    private long a() {
        return this.e.getLogCount(this.f);
    }

    public boolean packAndSendLog(boolean z) {
        if (!this.i || this.j) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long a2 = a();
        if (a2 <= 0) {
            return true;
        }
        if (!z && a2 <= this.d && (currentTimeMillis - this.f2289b) / 1000 <= this.f2290c) {
            return false;
        }
        this.f2289b = currentTimeMillis;
        return reportOneAidLog();
    }

    private int a(long j) {
        return this.e.deleteLogs(this.f, j);
    }

    public int deleteAllLogs() {
        return a(2147483647L);
    }

    public boolean reportOneAidLog() {
        List<com.bytedance.framwork.core.sdklib.model.a> a2 = a(this.d);
        if (com.bytedance.framwork.core.sdklib.util.d.isEmpty(a2)) {
            return true;
        }
        long j = -1;
        boolean z = false;
        try {
            JSONArray jSONArray = new JSONArray();
            LinkedList linkedList = new LinkedList();
            for (com.bytedance.framwork.core.sdklib.model.a aVar : a2) {
                long j2 = aVar.id;
                if (j2 > j) {
                    j = j2;
                }
                String str = aVar.data;
                linkedList.add(aVar);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.put(l.KEY_LOG_ID, j2);
                    jSONObject.put("d_s_t", System.currentTimeMillis());
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
            z = a(jSONArray, false);
            if (z) {
                a(j);
            }
        } catch (Throwable unused2) {
        }
        return z;
    }

    private boolean a(JSONArray jSONArray, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (com.bytedance.framwork.core.sdklib.util.c.isEmpty(jSONArray)) {
                return false;
            }
            jSONObject.put("data", jSONArray);
            JSONObject jSONObject2 = this.h;
            if (jSONObject2 == null) {
                return true;
            }
            jSONObject.put("header", jSONObject2);
            return com.bytedance.framwork.core.sdklib.net.d.send(this.f, jSONObject.toString());
        } catch (Throwable unused) {
            return false;
        }
    }

    public void updateConfig() {
        b(com.bytedance.framwork.core.sdklib.config.c.getReportInterval(this.f));
        c(com.bytedance.framwork.core.sdklib.config.c.getReportCount(this.f));
        a(com.bytedance.framwork.core.sdklib.config.c.getReportJsonHeaderInfo(this.f));
        com.bytedance.framwork.core.sdklib.net.b impl = com.bytedance.framwork.core.sdklib.net.d.getImpl(this.f);
        if (impl instanceof com.bytedance.framwork.core.sdklib.net.a) {
            ((com.bytedance.framwork.core.sdklib.net.a) impl).setLastSuccessChannel(null);
        }
    }

    private void b(int i) {
        if (i <= 0) {
            return;
        }
        this.f2290c = i;
    }

    private void c(int i) {
        if (i <= 0) {
            return;
        }
        this.d = i;
    }

    private void a(JSONObject jSONObject) {
        this.h = jSONObject;
    }

    public void setCollectDelay(long j) {
        this.i = false;
        this.k = System.currentTimeMillis();
        this.l = j;
    }

    public void restoreCollectDelay() {
        this.i = true;
        this.l = 0L;
    }

    public void dropAllData() {
        this.j = true;
    }
}
