package com.bytedance.apm.perf.traffic;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.util.ak;
import com.bytedance.apm.util.s;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BizTrafficStats.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1008a = "BizTrafficStats";

    /* renamed from: b, reason: collision with root package name */
    private static final int f1009b = 30;

    /* renamed from: c, reason: collision with root package name */
    private static final long f1010c = 102400;
    private static final String q = "image";
    private boolean d;
    private boolean e;
    private Map<String, a> f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, a> f1011g;
    private Map<String, a> h;
    private Map<String, a> i;
    private Map<String, a> j;
    private Map<String, a> k;
    private ak<i> l;
    private volatile long m;
    private Map<String, Map<String, a>> n;
    private double o;
    private double p;

    @Deprecated
    public void httpImageApiTrafficStats(JSONObject jSONObject) {
    }

    public static b getInstance() {
        return C0052b.f1018a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BizTrafficStats.java */
    /* renamed from: com.bytedance.apm.perf.traffic.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0052b {

        /* renamed from: a, reason: collision with root package name */
        private static final b f1018a = new b();

        private C0052b() {
        }
    }

    private b() {
        this.m = 0L;
        this.o = 102400.0d;
        this.p = 102400.0d;
    }

    public void start() {
        a(true);
        b(true);
        a();
        b();
    }

    private void a(boolean z) {
        this.d = z;
    }

    private void b(boolean z) {
        this.e = z;
        com.bytedance.apm.logging.a.setEnable(z);
    }

    private void a() {
        com.bytedance.apm.data.pipeline.d.getInstance().setNetSlaListener(new com.bytedance.apm.data.pipeline.c() { // from class: com.bytedance.apm.perf.traffic.b.1
            @Override // com.bytedance.apm.data.pipeline.c
            public void deliver(String str, JSONObject jSONObject) {
                if (b.this.d) {
                    b.this.httpApiTrafficStats(str, jSONObject);
                }
            }
        });
    }

    private void b() {
        com.bytedance.apm.data.pipeline.a.getInstance().setCommonDataListener(new com.bytedance.apm.data.pipeline.b() { // from class: com.bytedance.apm.perf.traffic.b.2
            @Override // com.bytedance.apm.data.pipeline.b
            public void deliver(String str, String str2, JSONObject jSONObject) {
                if (b.this.d && "image_monitor_v2".equals(str2)) {
                    b.this.httpImageApiTrafficStats(jSONObject);
                }
            }
        });
    }

    public void setSingleRequestTrafficThresholdBytes(double d) {
        this.o = d;
    }

    public void setAlogRecordThreshold(double d) {
        this.p = d;
    }

    public void initCustomMetricBizTrafficStats(String str) {
        if (this.n == null) {
            this.n = new HashMap();
        }
        this.n.put(str, new HashMap());
    }

    public void clearCustomMetricStats(String str) {
        Map<String, Map<String, a>> map = this.n;
        if (map == null) {
            return;
        }
        map.remove(str);
    }

    public Map<String, a> getCustomMetricBizStats(String str) {
        if (this.n == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.n.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean isWifi = s.isWifi(com.bytedance.apm.c.getContext());
        com.bytedance.apm6.service.lifecycle.a aVar = (com.bytedance.apm6.service.lifecycle.a) com.bytedance.apm6.service.d.getService(com.bytedance.apm6.service.lifecycle.a.class);
        boolean isForeground = aVar != null ? aVar.isForeground() : false;
        if (this.f == null) {
            this.f = new HashMap();
        }
        if (this.f1011g == null) {
            this.f1011g = new HashMap();
        }
        if (this.h == null) {
            this.h = new HashMap();
        }
        if (this.i == null) {
            this.i = new HashMap();
        }
        if (this.j == null) {
            this.j = new HashMap();
        }
        if (this.f.containsKey(str)) {
            this.f.get(str).appendBytesBySourceId(str2, j);
        } else {
            a aVar2 = new a(str);
            aVar2.appendBytesBySourceId(str2, j);
            this.f.put(str, aVar2);
        }
        if (isWifi && !isForeground) {
            if (this.f1011g.containsKey(str)) {
                this.f1011g.get(str).appendBytesBySourceId(str2, j);
            } else {
                a aVar3 = new a(str);
                aVar3.appendBytesBySourceId(str2, j);
                this.f1011g.put(str, aVar3);
            }
        }
        if (isWifi && isForeground) {
            if (this.h.containsKey(str)) {
                this.h.get(str).appendBytesBySourceId(str2, j);
            } else {
                a aVar4 = new a(str);
                aVar4.appendBytesBySourceId(str2, j);
                this.h.put(str, aVar4);
            }
        }
        if (!isWifi && !isForeground) {
            if (this.i.containsKey(str)) {
                this.i.get(str).appendBytesBySourceId(str2, j);
            } else {
                a aVar5 = new a(str);
                aVar5.appendBytesBySourceId(str2, j);
                this.i.put(str, aVar5);
            }
        }
        if (!isWifi && isForeground) {
            if (this.j.containsKey(str)) {
                this.j.get(str).appendBytesBySourceId(str2, j);
            } else {
                a aVar6 = new a(str);
                aVar6.appendBytesBySourceId(str2, j);
                this.j.put(str, aVar6);
            }
        }
        if (this.k == null) {
            this.k = new HashMap();
        }
        if (this.k.containsKey(str)) {
            this.k.get(str).appendBytesBySourceId(str2, j);
        } else {
            a aVar7 = new a(str);
            aVar7.appendBytesBySourceId(str2, j);
            this.k.put(str, aVar7);
        }
        Map<String, Map<String, a>> map = this.n;
        if (map != null) {
            Iterator<Map.Entry<String, Map<String, a>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map<String, a> value = it.next().getValue();
                if (value.containsKey(str)) {
                    value.get(str).appendBytesBySourceId(str2, j);
                } else {
                    a aVar8 = new a(str);
                    aVar8.appendBytesBySourceId(str2, j);
                    value.put(str, aVar8);
                }
            }
        }
    }

    public Map<String, a> getTotalBizTraffic() {
        return this.k;
    }

    public void trafficStats(final long j, final String str, final String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.d) {
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.perf.traffic.b.3
                @Override // java.lang.Runnable
                public void run() {
                    b.this.a(str2, j, str);
                }
            });
            if (this.e && j > this.p) {
                Object[] objArr = new Object[6];
                objArr[0] = Long.valueOf(j);
                objArr[1] = str;
                objArr[2] = str2;
                objArr[3] = str3 == null ? "" : str3;
                objArr[4] = jSONObject == null ? "" : jSONObject.toString();
                objArr[5] = jSONObject2 == null ? "" : jSONObject2.toString();
                com.bytedance.apm.logging.a.i(f1008a, String.format("trafficBytes: %d, sourceId: %s, business: %s, scene: %s, extraStatus: %s, extraLog: %s", objArr));
            }
            if (com.bytedance.apm.c.isDebugMode()) {
                Object[] objArr2 = new Object[6];
                objArr2[0] = Long.valueOf(j);
                objArr2[1] = str;
                objArr2[2] = str2;
                objArr2[3] = str3 == null ? "" : str3;
                objArr2[4] = jSONObject == null ? "" : jSONObject.toString();
                objArr2[5] = jSONObject2 != null ? jSONObject2.toString() : "";
                Log.d(f1008a, String.format("trafficBytes: %d, sourceId: %s, business: %s, scene: %s, extraStatus: %s, extraLog: %s", objArr2));
            }
            this.m += j;
        }
    }

    public void httpApiTrafficStats(String str, JSONObject jSONObject) {
        if (this.d && !TextUtils.isEmpty(str) && jSONObject != null && jSONObject.length() != 0) {
            try {
                String path = new URL(str).getPath();
                if (TextUtils.isEmpty(path)) {
                    return;
                }
                String optString = jSONObject.optString(com.bytedance.apm.constant.s.KEY_NET_CONSUME_TYPE, com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_SOURCE_TTNET);
                JSONObject optJSONObject = jSONObject.optJSONObject(com.bytedance.apm.perf.traffic.a.TTNET_REQUEST_LOG);
                if (optJSONObject == null) {
                    String optString2 = jSONObject.optString(com.bytedance.apm.perf.traffic.a.TTNET_REQUEST_LOG);
                    if (!TextUtils.isEmpty(optString2)) {
                        optJSONObject = new JSONObject(optString2);
                    }
                }
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(com.bytedance.apm.perf.traffic.a.TTNET_RESPONSE);
                long optLong = optJSONObject2 != null ? optJSONObject2.optLong(com.bytedance.apm.perf.traffic.a.TTNET_RECEIVED_BYTES) + optJSONObject2.optLong(com.bytedance.apm.perf.traffic.a.TTNET_SENT_BYTES) : 0L;
                this.m += optLong;
                if (optLong > this.o) {
                    if (this.l == null) {
                        this.l = new ak<>(30);
                    }
                    this.l.add(new i(path, optLong, optString));
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        str = Uri.parse(str).buildUpon().clearQuery().build().toString();
                    } catch (Exception unused) {
                    }
                }
                a(optString, optLong, str);
                d.getInstance().add(optLong, path, optString);
            } catch (Throwable unused2) {
            }
        }
    }

    public ak<i> getTopPathTraffic() {
        return this.l;
    }

    public Map<String, a> getBizTraffic() {
        return this.f;
    }

    public Map<String, a> getBizMobileBackTraffic() {
        return this.i;
    }

    public Map<String, a> getBizMobileFrontTraffic() {
        return this.j;
    }

    public Map<String, a> getBizWifiFrontTraffic() {
        return this.h;
    }

    public Map<String, a> getBizWifiBackTraffic() {
        return this.f1011g;
    }

    public long getBizIntervalTotalBytes() {
        return this.m;
    }

    public void clear() {
        Map<String, a> map = this.f;
        if (map != null) {
            map.clear();
        }
        Map<String, a> map2 = this.f1011g;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, a> map3 = this.h;
        if (map3 != null) {
            map3.clear();
        }
        Map<String, a> map4 = this.i;
        if (map4 != null) {
            map4.clear();
        }
        Map<String, a> map5 = this.j;
        if (map5 != null) {
            map5.clear();
        }
        ak<i> akVar = this.l;
        if (akVar != null) {
            akVar.clear();
        }
        this.m = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BizTrafficStats.java */
    /* loaded from: classes.dex */
    public class a {
        public String biz;
        public long totalUsage = 0;
        public Map<String, Long> sourceIdMap = new HashMap();

        public a(String str) {
            this.biz = str;
        }

        public void appendBytesBySourceId(String str, long j) {
            if (this.sourceIdMap.containsKey(str)) {
                Map<String, Long> map = this.sourceIdMap;
                map.put(str, Long.valueOf(map.get(str).longValue() + j));
            } else {
                this.sourceIdMap.put(str, Long.valueOf(j));
            }
            this.totalUsage += j;
        }

        public JSONObject toJSONObject() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(com.bytedance.apm.perf.traffic.a.KEY_BIZ, this.biz);
                jSONObject.put("usage", this.totalUsage);
                JSONArray jSONArray = new JSONArray();
                Map<String, Long> map = this.sourceIdMap;
                if (map != null && map.size() > 0) {
                    for (Map.Entry<String, Long> entry : this.sourceIdMap.entrySet()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(com.bytedance.apm.perf.traffic.a.KEY_SOURCE_ID, entry.getKey());
                        jSONObject2.put("usage", entry.getValue());
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("detail", jSONArray);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public JSONObject toJSONObject(long j) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(com.bytedance.apm.perf.traffic.a.KEY_BIZ, this.biz);
                jSONObject.put("usage", this.totalUsage);
                JSONArray jSONArray = new JSONArray();
                Map<String, Long> map = this.sourceIdMap;
                if (map != null && map.size() > 0) {
                    for (Map.Entry<String, Long> entry : this.sourceIdMap.entrySet()) {
                        if (entry.getValue().longValue() >= j) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.bytedance.apm.perf.traffic.a.KEY_SOURCE_ID, entry.getKey());
                            jSONObject2.put("usage", entry.getValue());
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                jSONObject.put("detail", jSONArray);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }
}
