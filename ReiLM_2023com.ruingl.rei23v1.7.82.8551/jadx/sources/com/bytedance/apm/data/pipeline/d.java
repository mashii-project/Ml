package com.bytedance.apm.data.pipeline;

import android.text.TextUtils;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.util.l;
import com.bytedance.apm.util.s;
import com.bytedance.apm.util.w;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetDataPipeline.java */
/* loaded from: classes.dex */
public class d extends com.bytedance.apm.data.a<com.bytedance.apm.data.type.a> {
    private static final String p = "download";
    private static long q = 30000;
    private static boolean r;

    /* renamed from: a, reason: collision with root package name */
    private int f782a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f783b;

    /* renamed from: c, reason: collision with root package name */
    private volatile int f784c;
    private volatile List<String> d;
    private List<Pattern> e;
    private List<String> f;

    /* renamed from: g, reason: collision with root package name */
    private List<Pattern> f785g;
    private List<String> h;
    private List<String> i;
    private List<String> j;
    private boolean k;
    private boolean l;
    private double m;
    private boolean n;
    private c o;

    private d() {
        this.f783b = true;
        this.k = true;
        this.l = false;
    }

    public static d getInstance() {
        return a.f786a;
    }

    /* compiled from: NetDataPipeline.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f786a = new d();

        private a() {
        }
    }

    public void setNetSlaListener(c cVar) {
        this.o = cVar;
    }

    public void setNetMonitorWithDisconnected(boolean z) {
        this.n = z;
    }

    @Override // com.bytedance.apm.data.a, com.bytedance.services.slardar.config.a
    public void onRefresh(JSONObject jSONObject, boolean z) {
        JSONObject jsonObject = w.getJsonObject(jSONObject, p.SETTING_NETWORK_IMAGE_MODULES);
        if (jsonObject != null) {
            JSONObject jsonObject2 = w.getJsonObject(jsonObject, p.SETTING_NETWORK);
            if (jsonObject2 != null) {
                this.d = w.parseList(jsonObject2, p.SETTING_NET_API_BLOCK_LIST);
                this.e = w.parsePatterns(jsonObject2, p.SETTING_NET_API_BLOCK_LIST);
                this.f = w.parseMapList(jsonObject2, p.SETTING_NET_API_ALLOW_LIST);
                this.f785g = w.parseMapPatterns(jsonObject2, p.SETTING_NET_API_ALLOW_LIST);
                this.f782a = jsonObject2.optInt(p.SETTING_NET_ENABLE_API_ALL_UPLOAD, 0);
                this.f783b = jsonObject2.optBoolean(p.SETTING_NET_ENABLE_HOOK_NET_SAMPLE, true);
                this.f784c = jsonObject2.optInt(p.SETTING_NET_ENABLE_API_ERROR_UPLOAD, 1);
                this.l = jsonObject2.optInt(p.SETTING_ENABLE_CANCEL_ERROR_REPORT) == 1;
                this.i = w.parseMapList(jsonObject2, p.SETTING_REQUEST_ALLOW_HEADER);
                this.j = w.parseMapList(jsonObject2, p.SETTING_RESPONSE_ALLOW_HEADER);
                this.m = jsonObject2.optDouble(p.SETTING_ENABLE_BASE_API_ALL, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
            JSONObject jsonObject3 = w.getJsonObject(jsonObject, "image");
            if (jsonObject3 != null) {
                this.h = w.parseMapList(jsonObject3, p.SETTING_IMAGE_ALLOW_LIST);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.data.a
    public boolean a(com.bytedance.apm.data.type.a aVar) {
        return (aVar == null || TextUtils.isEmpty(aVar.sendUrl)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.data.a
    public void b(com.bytedance.apm.data.type.a aVar) {
        try {
            aVar.appendFront(!a());
            if (isNeedNetInfo()) {
                aVar.appendLaunchTraceInfo();
            }
            aVar.appendConsumeType(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_SOURCE_TTNET);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.data.a
    public void c(com.bytedance.apm.data.type.a aVar) {
        d(aVar);
    }

    private boolean a(String str) {
        return w.isMatch(str, this.f, this.f785g);
    }

    private boolean b(String str) {
        return w.isMatch(str, this.d, this.e);
    }

    private boolean c(String str) {
        return w.isHostEquals(str, this.h);
    }

    private void d(com.bytedance.apm.data.type.a aVar) {
        boolean z;
        String str = aVar.sendUrl;
        if (c(str)) {
            return;
        }
        if (s.isNetworkAvailable(com.bytedance.apm.c.getContext()) || this.n) {
            if (!a(aVar.extJson) || this.l) {
                String str2 = aVar.apiType;
                JSONObject packLog = aVar.packLog();
                l.combineJson(packLog, aVar.extJson);
                if (packLog == null) {
                    return;
                }
                if (TextUtils.equals(str2, "api_all")) {
                    if (isEnableBaseApiAll()) {
                        a(str, packLog);
                        z = true;
                    } else {
                        if (!b(str)) {
                            z = a(str, packLog);
                        }
                        z = false;
                    }
                } else {
                    if (TextUtils.equals(str2, "api_error")) {
                        z = this.f784c == 1;
                    }
                    z = false;
                }
                if (this.k) {
                    a(packLog, aVar.apiType);
                }
                b(packLog);
                if (this.o != null && "api_all".equals(str2) && !aVar.extJson.optBoolean(p, false)) {
                    this.o.deliver(str, aVar.extJson);
                }
                a(str2, str2, packLog, z, true);
            }
        }
    }

    private boolean a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            String optString = jSONObject.optString(com.bytedance.apm.constant.d.CRONET_INTERNAL_ERROR_CODE);
            if (com.bytedance.apm.constant.d.CRONET_ERROR_CODE_CANCEL.equals(jSONObject.optString(com.bytedance.apm.constant.d.CRONET_ERROR_CODE))) {
                return com.bytedance.apm.constant.d.CRONET_INTERNAL_ERROR_CODE_CANCEL.equals(optString);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private void b(JSONObject jSONObject) {
        a(this.i, jSONObject, p.EXT_REQUEST_HEADER);
        a(this.j, jSONObject, p.EXT_RESPONSE_HEADER);
    }

    private void a(List<String> list, JSONObject jSONObject, String str) {
        if (list == null || jSONObject == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                String optString = jSONObject.optString(str);
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(optString);
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (list.contains(next)) {
                        jSONObject3.put(next, jSONObject2.opt(next));
                    }
                }
                jSONObject.put(str, jSONObject3.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            try {
                if (TextUtils.equals(str, "api_all")) {
                    jSONObject.put(com.bytedance.apm.constant.c.KEY_NET_LOG_TYPE, com.bytedance.apm.constant.d.MONITOR_TYPE_API_ALL_V2);
                } else if (TextUtils.equals(str, "api_error")) {
                    jSONObject.put(com.bytedance.apm.constant.c.KEY_NET_LOG_TYPE, com.bytedance.apm.constant.d.MONITOR_TYPE_API_ERROR_V2);
                }
                if (isEnableBaseApiAll() && isEnableHookNetSample()) {
                    jSONObject.put(com.bytedance.apm.constant.d.MONITOR_INJECT_TRACE_LOG, "01");
                } else if (getReportSLA() == 1 && isEnableHookNetSample()) {
                    jSONObject.put(com.bytedance.apm.constant.d.MONITOR_INJECT_TRACE_LOG, "02");
                }
                double d = this.m;
                if (d != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    jSONObject.put(p.SETTING_ENABLE_BASE_API_ALL, d);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean a(String str, String str2, JSONObject jSONObject) {
        if (TextUtils.equals(str, "api_all")) {
            return a(str2, jSONObject);
        }
        return TextUtils.equals(str, "api_error") && this.f784c == 1;
    }

    private boolean a(String str, JSONObject jSONObject) {
        int i = (isEnableBaseApiAll() || this.f782a != 0 || a(str)) ? 1 : 0;
        boolean serviceSwitch = com.bytedance.apm.samplers.c.getServiceSwitch(com.bytedance.apm.constant.d.MONITOR_TYPE_SMART_TRAFFIC);
        try {
            jSONObject.put("hit_rules", serviceSwitch ? i | 4 : i);
        } catch (JSONException unused) {
        }
        return i != 0 || serviceSwitch;
    }

    public boolean isEnableBaseApiAll() {
        return this.k && this.m != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public int getReportSLA() {
        return this.f782a;
    }

    public boolean isNetWorkV2() {
        return this.k;
    }

    public boolean isEnableHookNetSample() {
        return this.f783b;
    }

    public static void setLaunchCollectExtraInfoTimeMs(long j) {
        q = j;
    }

    public static void setLaunchCollectExtraInfoFlag(boolean z) {
        r = z;
    }

    public static boolean isNeedNetInfo() {
        return r && com.bytedance.apm.c.getAppLaunchStartTimestamp() != 0 && System.currentTimeMillis() - com.bytedance.apm.c.getAppLaunchStartTimestamp() <= q;
    }
}
