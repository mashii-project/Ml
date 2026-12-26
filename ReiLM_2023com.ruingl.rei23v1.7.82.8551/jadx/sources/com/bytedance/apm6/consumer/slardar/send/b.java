package com.bytedance.apm6.consumer.slardar.send;

import android.content.SharedPreferences;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DropDataMonitor.java */
/* loaded from: classes.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1312a = "drop_data_count";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1313b = "drop_data_bytes";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1314c = "x-tt-logid";
    private static final String d = "timestamp";
    private static final String e = "drop_timestamp";
    private static final String f = "drop_reason";

    /* renamed from: g, reason: collision with root package name */
    private static final String f1315g = "server_drop_data";
    private static final String h = "log_type";
    private static final String i = "drop_message";
    private static final String j = "drop_data_items";
    private static final int k = 10;
    private SharedPreferences l;
    private JSONArray m = new JSONArray();
    private volatile boolean n;
    private String o;
    private long p;

    b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b a() {
        return a.f1316a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.o = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        this.p = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2, long j3, long j4, EnumC0060b enumC0060b) {
        c();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_type", f1315g);
            jSONObject.put("timestamp", j4);
            jSONObject.put(f1312a, j2);
            jSONObject.put(f1313b, j3);
            if (enumC0060b == EnumC0060b.SERVER_DROP) {
                jSONObject.put("x-tt-logid", this.o);
                jSONObject.put(e, this.p);
            }
            if (enumC0060b != null) {
                jSONObject.put(f, enumC0060b);
            }
            this.m.put(jSONObject);
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "monitorDropLog:" + this.m.toString());
            }
            this.l.edit().putString(j, this.m.toString()).commit();
        } catch (Exception e2) {
            com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "monitorDropLog:", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONArray b() {
        c();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < this.m.length(); i2++) {
            try {
                if (i2 < 10) {
                    jSONArray.put(this.m.get(i2));
                } else {
                    jSONArray2.put(this.m.get(i2));
                }
            } catch (Exception unused) {
            }
        }
        this.m = jSONArray2;
        this.l.edit().putString(j, this.m.toString()).commit();
        return jSONArray;
    }

    private synchronized void c() {
        if (this.n) {
            return;
        }
        this.n = true;
        SharedPreferences sharedPreferences = com.bytedance.apm6.foundation.context.a.getContext().getSharedPreferences(com.bytedance.apm6.foundation.context.a.getCurrentProcessName() + "_" + i, 0);
        this.l = sharedPreferences;
        String string = sharedPreferences.getString(j, "");
        if (!TextUtils.isEmpty(string)) {
            try {
                this.m = new JSONArray(string);
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: DropDataMonitor.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f1316a = new b();

        private a() {
        }
    }

    /* compiled from: DropDataMonitor.java */
    /* renamed from: com.bytedance.apm6.consumer.slardar.send.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    enum EnumC0060b {
        SERVER_DROP("server drop message"),
        FULL_DISK("disk is full");


        /* renamed from: a, reason: collision with root package name */
        private String f1318a;

        EnumC0060b(String str) {
            this.f1318a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f1318a;
        }
    }
}
