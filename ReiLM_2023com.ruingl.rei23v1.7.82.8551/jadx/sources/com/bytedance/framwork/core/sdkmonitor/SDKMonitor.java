package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.constant.o;
import com.bytedance.apm.constant.p;
import com.bytedance.crash.Constants;
import com.bytedance.framwork.core.sdklog.c;
import com.bytedance.framwork.core.sdkmonitor.j;
import com.bytedance.services.apm.api.IHttpService;
import com.facebook.share.internal.ShareConstants;
import com.ss.android.common.applog.AppLog;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SDKMonitor implements com.bytedance.framwork.core.sdklib.config.b, com.bytedance.framwork.core.sdklib.net.c, com.bytedance.framwork.core.sdklib.thread.b {
    private static final int J = 1;

    /* renamed from: a, reason: collision with root package name */
    private static final int f2358a = 400;
    private volatile boolean A;
    private volatile boolean C;
    private volatile long E;
    private String H;
    private boolean I;

    /* renamed from: b, reason: collision with root package name */
    private Context f2359b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f2360c;
    private com.bytedance.framwork.core.sdklib.e d;
    private com.bytedance.framwork.core.sdklib.b e;

    /* renamed from: g, reason: collision with root package name */
    private volatile long f2361g;
    private volatile int h;
    private volatile int i;
    private volatile int j;
    private volatile int k;
    private volatile JSONObject l;
    private volatile JSONObject m;
    private volatile IHttpService n;
    private volatile int o;
    private volatile int p;
    private volatile List<String> q;
    private volatile List<Pattern> r;
    private volatile List<String> s;
    private volatile List<Pattern> t;
    private volatile long v;
    private c w;
    private Map<String, String> x;
    private volatile boolean z;
    private volatile long f = 0;
    private volatile int u = 1;
    private List<String> y = new LinkedList();
    private volatile boolean B = true;
    private List<String> F = new LinkedList();
    private volatile boolean D = false;
    private com.bytedance.framwork.core.sdkmonitor.b G = new com.bytedance.framwork.core.sdkmonitor.b();

    /* loaded from: classes.dex */
    public interface a {
        void callback(boolean z);
    }

    /* loaded from: classes.dex */
    public interface b {
        String getSessionId();
    }

    /* loaded from: classes.dex */
    public interface c {
        Map<String, String> getCommonParams();

        String getSessionId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SDKMonitor(String str) {
        this.H = str;
    }

    public boolean init(Context context, JSONObject jSONObject, final b bVar) {
        if (bVar == null) {
            return init(context, jSONObject, new c() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.1
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.c
                public Map<String, String> getCommonParams() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.c
                public String getSessionId() {
                    return null;
                }
            });
        }
        return init(context, jSONObject, new c() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.7
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.c
            public Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.c
            public String getSessionId() {
                return bVar.getSessionId();
            }
        });
    }

    public boolean init(final Context context, final JSONObject jSONObject, final c cVar) {
        this.C = true;
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().postDelay(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.8
            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.a(context, jSONObject, cVar);
                if (SDKMonitor.this.D) {
                    SDKMonitor.this.G.handleCacheData(SDKMonitor.this);
                }
            }
        }, 5000L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a() {
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, JSONObject jSONObject, c cVar) {
        if (context == null || jSONObject == null) {
            return;
        }
        this.C = true;
        this.f2359b = context.getApplicationContext();
        this.f2360c = jSONObject;
        try {
            jSONObject.put("aid", this.H);
            this.f2360c.put("os", Constants.ANDROID);
            this.f2360c.put("device_platform", com.facebook.appevents.codeless.internal.Constants.PLATFORM);
            this.f2360c.put("os_version", Build.VERSION.RELEASE);
            this.f2360c.put("os_api", Build.VERSION.SDK_INT);
            this.f2360c.put("device_model", Build.MODEL);
            this.f2360c.put("device_brand", Build.BRAND);
            this.f2360c.put("device_manufacturer", Build.MANUFACTURER);
            this.f2360c.put(h.KEY_MONITOR_VERSION, com.bytedance.frameworks.core.sdkmonitor.a.VERSION_NAME);
            this.f2360c.put(h.KEY_MONITOR_FROM, "sdk");
            if (TextUtils.isEmpty(this.f2360c.optString(h.HOST_APP_PACKAGE_NAME))) {
                this.f2360c.put(h.HOST_APP_PACKAGE_NAME, context.getPackageName());
            }
            PackageInfo packageInfo = null;
            if (TextUtils.isEmpty(this.f2360c.optString("version_name"))) {
                packageInfo = this.f2359b.getPackageManager().getPackageInfo(this.f2359b.getPackageName(), 0);
                this.f2360c.put("version_name", packageInfo.versionName);
            }
            if (TextUtils.isEmpty(this.f2360c.optString("version_code"))) {
                if (packageInfo == null) {
                    packageInfo = this.f2359b.getPackageManager().getPackageInfo(this.f2359b.getPackageName(), 0);
                }
                this.f2360c.put("version_code", packageInfo.versionCode);
            }
            this.w = cVar;
            if (cVar == null) {
                this.w = new c() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.9
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.c
                    public Map<String, String> getCommonParams() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.c
                    public String getSessionId() {
                        return null;
                    }
                };
            }
            Map<String, String> commonParams = this.w.getCommonParams();
            this.x = commonParams;
            if (commonParams == null) {
                this.x = new HashMap();
            }
            this.I = TextUtils.equals(this.x.get("oversea"), "1");
            this.x.put("aid", this.H);
            this.x.put("device_id", this.f2360c.optString("device_id"));
            this.x.put("device_platform", com.facebook.appevents.codeless.internal.Constants.PLATFORM);
            this.x.put(h.HOST_APP_PACKAGE_NAME, this.f2360c.optString(h.HOST_APP_PACKAGE_NAME));
            this.x.put("channel", this.f2360c.optString("channel"));
            this.x.put("app_version", this.f2360c.optString("app_version"));
            this.x.put(h.KEY_MONITOR_VERSION, com.bytedance.frameworks.core.sdkmonitor.a.VERSION_NAME);
            this.x.put("minor_version", "1");
            com.bytedance.framwork.core.sdklib.config.c.setCommonConfig(this.H, this);
            com.bytedance.framwork.core.sdklib.net.d.setISendLog(this.H, this);
            g();
            com.bytedance.framwork.core.sdklib.e eVar = new com.bytedance.framwork.core.sdklib.e(this.f2359b, this.H);
            this.d = eVar;
            eVar.init();
            this.n = (IHttpService) com.bytedance.news.common.service.manager.e.getService(IHttpService.class);
            d();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IHttpService c() {
        if (this.n == null) {
            this.n = (IHttpService) com.bytedance.news.common.service.manager.e.getService(IHttpService.class);
        }
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<String> list) {
        if (list == null || g.isEmpty(list)) {
            return;
        }
        this.y.clear();
        this.y.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List<String> list) {
        if (list == null || g.isEmpty(list)) {
            return;
        }
        this.F.clear();
        this.F.addAll(list);
    }

    private void d() {
        SharedPreferences e = e();
        String string = e.getString("monitor_net_config", null);
        this.f = e.getLong("monitor_configure_refresh_time", 0L);
        boolean z = e.getInt(h.MONITOR_CONFIG_UPDATE, 0) == 1;
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().addTimeTask(this);
        if (!TextUtils.isEmpty(string)) {
            try {
                this.D = true;
                JSONObject jSONObject = new JSONObject(string);
                if (!z) {
                    jSONObject.remove("report_host_new");
                }
                a(jSONObject);
            } catch (Exception unused) {
                Log.e("monitor_config", "config error");
            }
        }
        a(false);
    }

    private SharedPreferences e() {
        String shortProcessName = i.getShortProcessName(this.f2359b);
        return this.f2359b.getSharedPreferences("monitor_config" + this.H + shortProcessName, 0);
    }

    void a(boolean z) {
        if (this.f2361g < 600) {
            this.f2361g = 600L;
        }
        if ((z || f()) && j.isNetworkAvailable(this.f2359b)) {
            synchronized (SDKMonitor.class) {
                this.f = System.currentTimeMillis();
            }
            try {
                com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.10
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (SDKMonitor.this.x != null) {
                                Iterator it = SDKMonitor.this.y.iterator();
                                while (it.hasNext()) {
                                    StringBuilder a2 = SDKMonitor.this.a((String) it.next());
                                    a2.append("&encrypt=close");
                                    String sb = a2.toString();
                                    try {
                                        byte[] responseBytes = SDKMonitor.this.c() != null ? SDKMonitor.this.c().doGet(sb, null).getResponseBytes() : j.getRequest(sb, null, SDKMonitor.this.B);
                                        if (responseBytes != null) {
                                            SDKMonitor.this.b(new JSONObject(new String(responseBytes)));
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            if (!SDKMonitor.this.D) {
                                SDKMonitor.this.D = true;
                                SDKMonitor.this.G.handleCacheData(SDKMonitor.this);
                            }
                            th2.printStackTrace();
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    private boolean f() {
        return (System.currentTimeMillis() - this.f) / 1000 > this.f2361g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            a(jSONObject.getJSONObject(o.CONFIG_RET));
            SharedPreferences.Editor edit = e().edit();
            edit.putLong("monitor_configure_refresh_time", System.currentTimeMillis());
            edit.putInt(h.MONITOR_CONFIG_UPDATE, 1);
            edit.putString("monitor_net_config", jSONObject.getJSONObject(o.CONFIG_RET).toString());
            edit.apply();
            if (this.D) {
                return;
            }
            this.D = true;
            this.G.handleCacheData(this);
        } catch (Throwable unused) {
        }
    }

    synchronized void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = f.optJSONObject(jSONObject, h.SETTING_GENERAL, h.SETTING_GENERAL_API);
        if (optJSONObject != null) {
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(h.SETTING_GENERAL_API_FETCH);
            if (optJSONObject2 != null) {
                this.f2361g = optJSONObject2.optLong(h.SETTING_GENERAL_API_FETCH_INTERVAL, 1200L);
            }
            if (this.f2361g < 600) {
                this.f2361g = 600L;
            }
            if (f()) {
                return;
            }
            JSONObject optJSONObject3 = optJSONObject.optJSONObject(h.SETTING_GENERAL_API_REPORT);
            if (optJSONObject3 != null) {
                ArrayList arrayList = new ArrayList();
                try {
                    JSONArray optJSONArray = optJSONObject3.optJSONArray(p.SETTING_GENERAL_API_REPORT_HOSTS);
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        int length = optJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String string = optJSONArray.getString(i);
                            if (this.I && (string.contains(".snssdk.") || string.contains(".toutiao."))) {
                                arrayList.clear();
                                break;
                            }
                            if (!TextUtils.isEmpty(string) && string.indexOf(46) > 0) {
                                arrayList.add(string);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (!arrayList.isEmpty()) {
                    this.F = SDKMonitorUtils.convertReportUrl(arrayList);
                }
                int i2 = 120;
                this.h = optJSONObject3.optInt(p.SETTING_GENERAL_API_REPORT_UOLOADING_INTERVAL, 120);
                if (this.h >= 0) {
                    i2 = this.h;
                }
                this.h = i2;
                int i3 = 100;
                this.i = optJSONObject3.optInt(p.BASE_KEY_ONCE_MAX_COUNT, 100);
                if (this.i >= 0) {
                    i3 = this.i;
                }
                this.i = i3;
                this.j = optJSONObject3.optInt(p.BASE_KEY_MAX_RETRY_COUNT, 4);
                this.k = optJSONObject3.optInt("report_fail_base_interval", 15);
                this.u = optJSONObject3.optInt(p.BASE_KEY_LOG_SEND_SWITCH, 1);
                this.v = optJSONObject3.optLong(p.BASE_KEY_MORE_CHANNEL_STOP_INTERVAL, h.STOP_MORE_CHANNEL_INTERVAL);
                this.B = optJSONObject3.optBoolean(p.SETTING_GENERAL_API_REPORT_ENCRYPT, true);
                this.E = optJSONObject3.optLong(p.BASE_MEMORY_STORE_CACHE_MAX_COUNT, 2000L);
                this.z = optJSONObject3.optBoolean(p.BASE_KEY_LOG_REMOVE_SWITCH, false);
            }
        }
        if (jSONObject.length() <= 0) {
            this.F = null;
            return;
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject(h.SETTING_CUSTOM_EVENT);
        if (optJSONObject4 != null) {
            this.l = optJSONObject4.optJSONObject(p.BASE_KEY_ALLOW_SERVICE_NAME);
            this.m = optJSONObject4.optJSONObject("allow_log_type");
        }
        JSONObject optJSONObject5 = f.optJSONObject(jSONObject, h.SETTING_NETWORK_IMAGE_MODULES, h.SETTING_NETWORK);
        if (optJSONObject5 != null) {
            this.o = optJSONObject5.optInt(p.SETTING_NET_ENABLE_API_ERROR_UPLOAD, 0);
            this.p = optJSONObject5.optInt(p.SETTING_NET_ENABLE_API_ALL_UPLOAD, 0);
            this.q = g.parseList(optJSONObject5, p.SETTING_NET_API_BLOCK_LIST);
            this.r = g.parsePatterns(optJSONObject5, p.SETTING_NET_API_BLOCK_LIST);
            this.s = g.parseList(optJSONObject5, p.SETTING_NET_API_ALLOW_LIST);
            this.t = g.parsePatterns(optJSONObject5, p.SETTING_NET_API_ALLOW_LIST);
        }
        if (this.e == null) {
            com.bytedance.framwork.core.sdklib.b bVar = new com.bytedance.framwork.core.sdklib.b(this.f2359b, this.H);
            this.e = bVar;
            bVar.init();
        }
        this.e.updateConfig();
    }

    public boolean getServiceSwitch(String str) {
        return (this.l == null || TextUtils.isEmpty(str) || this.l.opt(str) == null) ? false : true;
    }

    public boolean getLogTypeSwitch(String str) {
        return (this.m == null || TextUtils.isEmpty(str) || this.m.opt(str) == null) ? false : true;
    }

    boolean b() {
        return this.u == 1;
    }

    public int getNetWorkType() {
        return com.bytedance.framwork.core.sdklib.util.e.getNetworkType(this.f2359b).getValue();
    }

    @Override // com.bytedance.framwork.core.sdklib.thread.b
    public void onTimeEvent(long j) {
        if (this.f2361g <= 0) {
            return;
        }
        a(false);
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public boolean isLogSendSwitch() {
        return this.u == 1;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportInterval() {
        if (this.h <= 0) {
            return 120;
        }
        return this.h;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportCount() {
        if (this.i <= 0) {
            return 100;
        }
        return this.i;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public List<String> reportUrl(String str) {
        return this.F;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public long getMonitorLogMaxSaveCount() {
        return getMonitorLogMaxSaveCount();
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public JSONObject reportJsonHeaderInfo() {
        return this.f2360c;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportFailRepeatCount() {
        if (this.j <= 0) {
            return 4;
        }
        return this.j;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportFailRepeatBaseTime() {
        if (this.k <= 0) {
            return 15;
        }
        return this.k;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public long stopMoreChannelInterval() {
        if (this.v == 0) {
            return 1800000L;
        }
        return this.v * 1000;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public boolean getRemoveSwitch() {
        return this.A ? this.A : this.z;
    }

    @Override // com.bytedance.framwork.core.sdklib.net.c
    public com.bytedance.framwork.core.sdklib.net.f sendLog(String str, byte[] bArr) {
        byte[] responseBytes;
        Map<String, String> headers;
        com.bytedance.framwork.core.sdklib.net.f fVar = new com.bytedance.framwork.core.sdklib.net.f();
        try {
            String sb = a(str).toString();
            new HashMap();
            if (c() != null) {
                HashMap hashMap = new HashMap();
                byte[] compress = j.compress(bArr, hashMap);
                if (this.B) {
                    byte[] encrypt = com.bytedance.frameworks.core.encrypt.c.encrypt(compress, compress.length);
                    if (encrypt != null) {
                        sb = sb + "&tt_data=a";
                        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
                    }
                    com.bytedance.services.apm.api.d doPost = c().doPost(sb, encrypt, hashMap);
                    responseBytes = doPost.getResponseBytes();
                    headers = doPost.getHeaders();
                } else {
                    com.bytedance.services.apm.api.d doPost2 = c().doPost(sb, compress, hashMap);
                    responseBytes = doPost2.getResponseBytes();
                    headers = doPost2.getHeaders();
                }
            } else {
                com.bytedance.services.apm.api.d excutePost = j.excutePost(sb, bArr, j.a.GZIP, "application/json; charset=utf-8", this.B);
                responseBytes = excutePost.getResponseBytes();
                headers = excutePost.getHeaders();
            }
            String str2 = null;
            if (headers != null && !headers.isEmpty()) {
                str2 = headers.get("ran");
            }
            fVar.stateCode = 200;
            JSONObject jSONObject = new JSONObject(new String(responseBytes));
            try {
                String optString = jSONObject.optString("data");
                if (!optString.isEmpty()) {
                    String decodeData = com.bytedance.framwork.core.sdklib.util.b.decodeData(optString.getBytes(), str2);
                    if (!TextUtils.isEmpty(decodeData)) {
                        jSONObject = new JSONObject(decodeData);
                    } else {
                        jSONObject.put("message", "success");
                    }
                }
                fVar.responseMsg = jSONObject;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            fVar.responseMsg = jSONObject;
            return fVar;
        } catch (Throwable th2) {
            if (th2 instanceof d) {
                fVar.stateCode = th2.getStatusCode();
            } else {
                fVar.stateCode = -1;
            }
            return fVar;
        }
    }

    public void setCollectDelay(long j) {
        this.e.setCollectDelay(j);
    }

    public void restoreCollectDelay() {
        this.e.restoreCollectDelay();
    }

    public void dropAllData() {
        this.e.dropAllData();
        this.A = true;
    }

    public void setStopCollect(boolean z) {
        this.d.setStopCollect(z);
    }

    public void deleteAllLogs() {
        try {
            this.d.clearBufferQueue();
            this.e.deleteAllLogs();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StringBuilder a(String str) {
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isDigitsOnly(str) && this.x != null) {
            if (!str.contains("?")) {
                sb.append("?");
            }
            a(sb, "sdk_version", String.valueOf(400));
            Map<String, String> map = this.x;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        a(sb, String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                    }
                }
            }
        }
        return sb;
    }

    private StringBuilder a(StringBuilder sb, String str, String str2) {
        if (sb.charAt(sb.length() - 1) != '?') {
            sb.append("&");
        }
        sb.append(a(str, "UTF-8"));
        sb.append('=');
        sb.append(a(str2, "UTF-8"));
        return sb;
    }

    private static String a(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private void g() {
        com.bytedance.framwork.core.sdklog.c.init(new c.b() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.11
            @Override // com.bytedance.framwork.core.sdklog.c.b
            public boolean isNetworkAvailable(Context context) {
                return j.isNetworkAvailable(context);
            }
        });
    }

    private String h() {
        c cVar = this.w;
        if (cVar != null) {
            return cVar.getSessionId();
        }
        return null;
    }

    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (!this.D) {
                this.G.insertServiceMonitorData(new k(str, i, jSONObject, null, null, jSONObject2, System.currentTimeMillis()));
            } else {
                a(str, i, jSONObject, (JSONObject) null, (JSONObject) null, jSONObject2, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        monitorStatusAndDuration(str, i, null, jSONObject);
    }

    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        monitorStatusAndDuration(str, 0, jSONObject, jSONObject2);
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.D) {
                this.G.insertServiceMonitorData(new k(str, 0, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                a(str, 0, (JSONObject) null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.D) {
                this.G.insertServiceMonitorData(new k(str, i, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                a(str, i, (JSONObject) null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorSLA(final long j, final long j2, final String str, final String str2, final String str3, final int i, final JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.G.insertApiData(new com.bytedance.framwork.core.sdkmonitor.a("api_all", j, j2, str, str2, str3, i, jSONObject));
            } else {
                com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.12
                    @Override // java.lang.Runnable
                    public void run() {
                        SDKMonitor.this.a(j, j2, str, str2, str3, i, jSONObject);
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorApiError(final long j, final long j2, final String str, final String str2, final String str3, final int i, final JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.G.insertApiData(new com.bytedance.framwork.core.sdkmonitor.a("api_all", j, j2, str, str2, str3, i, jSONObject));
            } else {
                com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.13
                    @Override // java.lang.Runnable
                    public void run() {
                        SDKMonitor.this.b(j, j2, str, str2, str3, i, jSONObject);
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    void a(final String str, final int i, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final JSONObject jSONObject4, final long j) {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.14
            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.b(str, i, jSONObject, jSONObject2, jSONObject3, jSONObject4, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j) {
        if (jSONObject4 == null) {
            try {
                jSONObject4 = new JSONObject();
            } catch (Throwable unused) {
                return;
            }
        }
        jSONObject4.put("log_type", "service_monitor");
        jSONObject4.put("service", str);
        jSONObject4.put("status", i);
        jSONObject4.put("network_type", getNetWorkType());
        jSONObject4.put("value", jSONObject);
        if (jSONObject2 != null) {
            jSONObject4.put("category", jSONObject2);
        }
        if (jSONObject3 != null) {
            jSONObject4.put("metric", jSONObject3);
        }
        if (jSONObject4.isNull("timestamp")) {
            jSONObject4.put("timestamp", j);
        }
        if (!TextUtils.isEmpty(h())) {
            jSONObject4.put("session_id", h());
        }
        if (this.d == null || !getServiceSwitch(str)) {
            return;
        }
        this.d.logSend("service_monitor", "service_monitor", jSONObject4);
    }

    public void monitorCommonLog(String str, JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.G.insertCommonLogData(new com.bytedance.framwork.core.sdkmonitor.c(str, jSONObject, System.currentTimeMillis()));
            } else {
                a(str, jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void flushBuffer() {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                if (SDKMonitor.this.d != null) {
                    SDKMonitor.this.d.processPendingQueue(0L, true);
                }
            }
        });
    }

    public void flushBuffer(final a aVar) {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    boolean processPendingQueue = SDKMonitor.this.d != null ? SDKMonitor.this.d.processPendingQueue(0L, true) : false;
                } finally {
                    aVar.callback(false);
                }
            }
        });
    }

    public void flushReport() {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                if (SDKMonitor.this.d == null || SDKMonitor.this.e == null) {
                    return;
                }
                SDKMonitor.this.e.packAndSendLog(true);
            }
        });
    }

    public void flushReport(final a aVar) {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z = false;
                try {
                    if (SDKMonitor.this.d != null && SDKMonitor.this.e != null) {
                        z = SDKMonitor.this.e.packAndSendLog(true);
                    }
                } finally {
                    aVar.callback(false);
                }
            }
        });
    }

    void a(final String str, final JSONObject jSONObject, final long j) {
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.6
            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.b(str, jSONObject, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, JSONObject jSONObject, long j) {
        try {
            jSONObject.put("log_type", str);
            jSONObject.put("network_type", getNetWorkType());
            if (!TextUtils.isEmpty(h())) {
                jSONObject.put("session_id", h());
            }
            if (jSONObject.isNull("timestamp")) {
                jSONObject.put("timestamp", j);
            }
            if (this.d == null || !getLogTypeSwitch(str)) {
                return;
            }
            this.d.logSend("common_log", "common_log", jSONObject);
        } catch (Throwable unused) {
        }
    }

    void a(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        if (c(str) || !j.isNetworkAvailable(this.f2359b)) {
            return;
        }
        JSONObject a2 = a("api_all", j, j2, str, str2, str3, i);
        a(a2, jSONObject);
        if ((a2 == null || !b(str)) && this.p == 0) {
            return;
        }
        try {
            a2.put("hit_rules", 1);
            this.d.logSend("api_all", "api_all", a2);
        } catch (JSONException unused) {
        }
    }

    void b(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        com.bytedance.framwork.core.sdklib.e eVar;
        if (this.o == 1 || c(str)) {
            return;
        }
        JSONObject a2 = a("api_error", j, j2, str, str2, str3, i);
        a(a2, jSONObject);
        if (a2 == null || a2.length() <= 0 || (eVar = this.d) == null) {
            return;
        }
        eVar.logSend("api_error", "api_error", a2);
    }

    private boolean b(String str) {
        return a(str, this.s, this.t);
    }

    private boolean c(String str) {
        return a(str, this.q, this.r);
    }

    private boolean a(String str, List<String> list, List<Pattern> list2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!g.isEmpty(list)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        try {
            String path = new URI(str).getPath();
            if (!g.isEmpty(list2)) {
                Iterator<Pattern> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next().matcher(path).matches()) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private JSONObject a(String str, long j, long j2, String str2, String str3, String str4, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_type", str);
            jSONObject.put(AppLog.KEY_DURATION, j);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(ShareConstants.MEDIA_URI, Uri.parse(str2));
            }
            if (j2 > 0) {
                jSONObject.put("timestamp", j2);
            }
            jSONObject.put("status", i);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("ip", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("trace_code", str4);
            } else {
                jSONObject.put("trace_code", "");
            }
            jSONObject.put("network_type", j.getNetworkType(this.f2359b).getValue());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
