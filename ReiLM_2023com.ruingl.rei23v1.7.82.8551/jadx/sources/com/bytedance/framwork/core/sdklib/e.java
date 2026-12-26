package com.bytedance.framwork.core.sdklib;

import android.content.Context;
import java.util.LinkedList;
import org.json.JSONObject;

/* compiled from: MonitorManager.java */
/* loaded from: classes.dex */
public class e implements com.bytedance.framwork.core.sdklib.thread.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2298a = "MonitorManager";
    private static final int d = 200;

    /* renamed from: b, reason: collision with root package name */
    private c f2299b;
    private String h;

    /* renamed from: c, reason: collision with root package name */
    private final LinkedList<com.bytedance.framwork.core.sdklib.model.a> f2300c = new LinkedList<>();
    private final int e = 5;
    private long f = 0;

    /* renamed from: g, reason: collision with root package name */
    private final int f2301g = 120000;
    private boolean i = false;

    public e(Context context, String str) {
        this.f2299b = c.getInstance(context);
        this.h = str;
    }

    public void init() {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().addTimeTask(this);
    }

    public void logSend(String str, String str2, JSONObject jSONObject) {
        if (this.i || jSONObject == null) {
            return;
        }
        a(new com.bytedance.framwork.core.sdklib.model.a(this.h, str, str2, jSONObject.toString(), System.currentTimeMillis()));
    }

    @Override // com.bytedance.framwork.core.sdklib.thread.b
    public void onTimeEvent(long j) {
        if (this.i) {
            return;
        }
        processPendingQueue(j, false);
    }

    protected void a(com.bytedance.framwork.core.sdklib.model.a aVar) {
        if (this.f2300c.size() >= 200) {
            processPendingQueue(System.currentTimeMillis(), true);
        }
        this.f2300c.add(aVar);
    }

    public boolean processPendingQueue(long j, boolean z) {
        LinkedList linkedList;
        int size = this.f2300c.size();
        if (size <= 0) {
            return false;
        }
        if (!z && size < 5 && j - this.f <= 120000) {
            return false;
        }
        this.f = j;
        synchronized (this.f2300c) {
            linkedList = new LinkedList(this.f2300c);
            this.f2300c.clear();
        }
        if (com.bytedance.framwork.core.sdklib.util.d.isEmpty(linkedList)) {
            return true;
        }
        try {
            this.f2299b.insertLocalLogBatch(this.h, linkedList);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public void clearBufferQueue() {
        synchronized (this.f2300c) {
            this.f2300c.clear();
        }
    }

    public void setStopCollect(boolean z) {
        this.i = z;
    }
}
