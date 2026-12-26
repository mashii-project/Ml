package com.bytedance.apm.config;

import android.os.Build;
import com.bytedance.apm.constant.n;
import com.bytedance.apm.impl.DefaultTTNetImpl;
import com.bytedance.apm.util.l;
import com.bytedance.apm.util.y;
import com.bytedance.services.apm.api.IHttpService;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApmStartConfig.java */
/* loaded from: classes.dex */
public class e {
    private final com.bytedance.services.apm.api.e A;
    private final String B;
    private final com.bytedance.apm.listener.f C;
    private final com.bytedance.apm.listener.d D;

    /* renamed from: a, reason: collision with root package name */
    private List<String> f735a;

    /* renamed from: b, reason: collision with root package name */
    private List<String> f736b;

    /* renamed from: c, reason: collision with root package name */
    private List<String> f737c;
    private com.bytedance.apm.listener.c d;
    private final boolean e;
    private final boolean f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f738g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final long k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final boolean p;
    private final JSONObject q;
    private final com.bytedance.apm.core.c r;
    private final com.bytedance.apm.core.d s;
    private final IHttpService t;
    private final Set<com.bytedance.services.apm.api.j> u;
    private final long v;
    private final com.bytedance.apm.listener.b w;
    private final com.bytedance.apm.listener.a x;
    private final com.bytedance.apm.listener.e y;
    private final ExecutorService z;

    public static a builder() {
        return new a();
    }

    public static a builder(e eVar) {
        return new a(eVar);
    }

    private e(a aVar) {
        this.q = aVar.p;
        this.n = aVar.f739a;
        this.o = aVar.f740b;
        this.r = aVar.q;
        this.f735a = aVar.m;
        this.t = aVar.r;
        this.f = aVar.j;
        this.e = aVar.i;
        this.h = aVar.d;
        this.i = aVar.e;
        this.j = aVar.f;
        this.k = aVar.f742g;
        this.m = aVar.l;
        this.u = aVar.s;
        this.f736b = aVar.n;
        this.f737c = aVar.o;
        this.v = aVar.t;
        this.l = aVar.h;
        this.f738g = aVar.k;
        this.x = aVar.v;
        this.w = aVar.u;
        this.y = aVar.w;
        this.z = aVar.z;
        this.d = aVar.A;
        this.A = aVar.B;
        this.p = aVar.f741c;
        this.B = aVar.E;
        this.C = aVar.x;
        this.D = aVar.F;
        this.s = aVar.y;
        com.bytedance.apm.logging.a.setApmLogger(aVar.C);
        com.bytedance.apm.logging.a.setUnSampleListener(aVar.D);
    }

    public com.bytedance.apm.listener.d getNtpTimeService() {
        return this.D;
    }

    public com.bytedance.apm.core.d getQueryParams() {
        return this.s;
    }

    public com.bytedance.apm.core.c getDynamicParams() {
        return this.r;
    }

    public com.bytedance.apm.listener.c getMemoryReachTopListener() {
        return this.d;
    }

    public List<String> getSlardarConfigUrls() {
        return this.f735a;
    }

    public boolean isForceUpdateSlardarSetting() {
        return this.n;
    }

    public boolean isEnableMultiProcessRequestSetting() {
        return this.o;
    }

    public List<String> getDefaultLogReportUrls() {
        return this.f736b;
    }

    public void setDefaultLogReportUrlsCompat(List<String> list) {
        this.f736b = list;
    }

    public void setSlardarConfigUrlsCompat(List<String> list) {
        this.f735a = list;
    }

    public void setExceptionLogReportUrlsCompat(List<String> list) {
        this.f737c = list;
    }

    public List<String> getExceptionLogReportUrls() {
        return this.f737c;
    }

    public JSONObject getHeader() {
        return this.q;
    }

    public long getDeviceId() {
        return this.q.optLong("device_id");
    }

    public IHttpService getHttpService() {
        return this.t;
    }

    public Set<com.bytedance.services.apm.api.j> getWidgets() {
        return this.u;
    }

    public boolean isWithExceptionTrafficDetect() {
        return this.e;
    }

    public boolean isWithBlockDetect() {
        return this.h;
    }

    public boolean isEnableBlockOnlySampled() {
        return this.i;
    }

    public boolean isWithSeriousBlockDetect() {
        return this.j;
    }

    public long getBlockThresholdMs() {
        return this.k;
    }

    public boolean isWithTemperatureDetect() {
        return this.l;
    }

    public boolean isWithWebViewDetect() {
        return this.f738g;
    }

    public long getDelayRequestSeconds() {
        return this.v;
    }

    public boolean isWithBatteryDetect() {
        return this.m;
    }

    public boolean isEnableTrafficDetect() {
        return this.f;
    }

    public com.bytedance.apm.listener.b getApmStartListener() {
        return this.w;
    }

    public com.bytedance.apm.listener.a getApmLogListener() {
        return this.x;
    }

    public com.bytedance.apm.listener.e getStorageCheckListener() {
        return this.y;
    }

    public ExecutorService getExecutor() {
        return this.z;
    }

    public com.bytedance.services.apm.api.e getEncryptor() {
        return this.A;
    }

    public boolean getNetMonitorWithDisconnected() {
        return this.p;
    }

    public String getAlogFilesDir() {
        return this.B;
    }

    public com.bytedance.apm.listener.f getTrafficCallback() {
        return this.C;
    }

    /* compiled from: ApmStartConfig.java */
    /* loaded from: classes.dex */
    public static final class a {
        com.bytedance.apm.listener.c A;
        com.bytedance.services.apm.api.e B;
        com.bytedance.apm.logging.c C;
        com.bytedance.apm6.foundation.b D;
        String E;
        com.bytedance.apm.listener.d F;

        /* renamed from: a, reason: collision with root package name */
        boolean f739a;

        /* renamed from: b, reason: collision with root package name */
        boolean f740b;

        /* renamed from: c, reason: collision with root package name */
        boolean f741c;
        boolean d;
        boolean e;
        boolean f;

        /* renamed from: g, reason: collision with root package name */
        long f742g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        List<String> m;
        List<String> n;
        List<String> o;
        JSONObject p;
        com.bytedance.apm.core.c q;
        IHttpService r;
        Set<com.bytedance.services.apm.api.j> s;
        long t;
        com.bytedance.apm.listener.b u;
        com.bytedance.apm.listener.a v;
        com.bytedance.apm.listener.e w;
        com.bytedance.apm.listener.f x;
        com.bytedance.apm.core.d y;
        ExecutorService z;

        a() {
            this.e = false;
            this.j = true;
            this.m = n.FETCH_SETTING_LIST;
            this.n = n.REPORT_URL_LIST;
            this.o = n.EXCEPTION_UPLOAD_URL_LIST;
            this.p = new JSONObject();
            this.s = new HashSet();
            this.t = 0L;
            this.f742g = com.bytedance.apm.constant.i.DEFAULT_BLOCK_INTERVAL_MS;
            this.B = new com.bytedance.services.apm.api.e() { // from class: com.bytedance.apm.config.e.a.1
                @Override // com.bytedance.services.apm.api.e
                public byte[] encrypt(byte[] bArr) {
                    return com.bytedance.frameworks.core.encrypt.c.encrypt(bArr, bArr.length);
                }
            };
            this.d = j.BLOCK_COLLECT_ENABLE_SWITCH;
            this.h = j.TEMPERATURE_COLLECT_ENABLE_SWITCH;
            this.i = j.TRAFFIC_EXCEPTION_COLLECT_ENABLE_SWITCH;
        }

        a(e eVar) {
            this.e = false;
            this.j = true;
            this.m = eVar.f735a;
            this.n = eVar.f736b;
            this.o = eVar.f737c;
            this.d = eVar.h;
            this.e = eVar.i;
            this.f = eVar.j;
            this.f742g = eVar.k;
            this.h = eVar.l;
            this.k = eVar.f738g;
            this.l = eVar.m;
            this.p = eVar.q;
            this.q = eVar.r;
            this.s = eVar.u;
            this.r = eVar.t;
            this.v = eVar.getApmLogListener();
            this.A = eVar.d;
            this.B = eVar.A;
            this.f741c = eVar.p;
            this.F = eVar.D;
            this.y = eVar.s;
        }

        public a memoryReachTop(com.bytedance.apm.listener.c cVar) {
            this.A = cVar;
            return this;
        }

        public a queryParams(com.bytedance.apm.core.d dVar) {
            this.y = dVar;
            return this;
        }

        public a releaseBuild(String str) {
            return param("release_build", str);
        }

        public a aid(int i) {
            return param("aid", i);
        }

        public a deviceId(String str) {
            return param("device_id", str);
        }

        public a appVersion(String str) {
            return param("app_version", str);
        }

        public a updateVersionCode(String str) {
            return param("update_version_code", str);
        }

        public a channel(String str) {
            return param("channel", str);
        }

        public a enableTrafficDetect(boolean z) {
            this.j = z;
            return this;
        }

        public a enableNetMonitorWithDisconnected(boolean z) {
            this.f741c = z;
            return this;
        }

        public a exceptionTrafficDetect(boolean z) {
            this.i = z;
            return this;
        }

        public a webViewTrafficDetect(boolean z) {
            this.k = z;
            return this;
        }

        public a blockDetect(boolean z) {
            this.d = z && Build.VERSION.SDK_INT >= 21;
            return this;
        }

        public a blockDetectOnlySampled(boolean z) {
            this.e = z;
            return this;
        }

        public a blockThresholdMs(long j) {
            this.f742g = j;
            return this;
        }

        public a seriousBlockDetect(boolean z) {
            this.f = z && Build.VERSION.SDK_INT >= 21;
            return this;
        }

        public a forceUpdateSlardarSetting(boolean z) {
            this.f739a = z;
            return this;
        }

        public a enableMultiProcessRequestSetting(boolean z) {
            this.f740b = z;
            return this;
        }

        public a batteryDetect(boolean z) {
            this.l = z && Build.VERSION.SDK_INT >= 21;
            return this;
        }

        public a temperatureDetect(boolean z) {
            this.h = z;
            return this;
        }

        public a injectExecutor(ExecutorService executorService) {
            this.z = executorService;
            return this;
        }

        public a defaultReportUrls(List<String> list) {
            this.n = list;
            return this;
        }

        public a exceptionLogDefaultReportUrls(List<String> list) {
            this.o = list;
            return this;
        }

        public a configFetchUrl(List<String> list) {
            this.m = list;
            return this;
        }

        public a delayReport(long j) {
            this.t = Math.min(j, 30L);
            return this;
        }

        public a dynamicParams(com.bytedance.apm.core.c cVar) {
            this.q = cVar;
            return this;
        }

        public a useDefaultTTNetImpl(boolean z) {
            if (z) {
                this.r = new DefaultTTNetImpl();
            }
            return this;
        }

        public a useHttpService(IHttpService iHttpService) {
            this.r = iHttpService;
            return this;
        }

        public a apmStartListener(com.bytedance.apm.listener.b bVar) {
            this.u = bVar;
            return this;
        }

        public a apmLogListener(com.bytedance.apm.listener.a aVar) {
            this.v = aVar;
            return this;
        }

        public a setStorageCheckListener(com.bytedance.apm.listener.e eVar) {
            this.w = eVar;
            return this;
        }

        public a setAlogInstance(com.bytedance.apm.logging.c cVar) {
            this.C = cVar;
            return this;
        }

        public a setUnSampleListener(com.bytedance.apm6.foundation.b bVar) {
            this.D = bVar;
            return this;
        }

        public a setAlogFilesDir(String str) {
            this.E = str;
            return this;
        }

        public a setTrafficCallback(com.bytedance.apm.listener.f fVar) {
            this.x = fVar;
            return this;
        }

        public a setNptTimeService(com.bytedance.apm.listener.d dVar) {
            this.F = dVar;
            return this;
        }

        public a setEncrypt(com.bytedance.services.apm.api.e eVar) {
            this.B = eVar;
            return this;
        }

        public a widget(com.bytedance.services.apm.api.j jVar) {
            if (jVar == null || (!com.bytedance.apm.c.isMainProcess() && jVar.isOnlyMainProcess())) {
                return this;
            }
            this.s.add(jVar);
            return this;
        }

        public a params(JSONObject jSONObject) {
            try {
                l.copyJson2(this.p, jSONObject);
            } catch (JSONException unused) {
            }
            return this;
        }

        public a param(String str, String str2) {
            try {
                this.p.put(str, str2);
            } catch (JSONException unused) {
            }
            return this;
        }

        public a param(String str, int i) {
            try {
                this.p.put(str, i);
            } catch (JSONException unused) {
            }
            return this;
        }

        public a param(String str, long j) {
            try {
                this.p.put(str, j);
            } catch (JSONException unused) {
            }
            return this;
        }

        public e build() {
            y.checkNotEmpty(this.p.optString("aid"), "aid");
            y.checkNotEmptySafely(this.p.optString("app_version"), "app_version");
            y.checkNotEmptySafely(this.p.optString("update_version_code"), "update_version_code");
            y.checkNotEmptySafely(this.p.optString("device_id"), "device_id");
            return new e(this);
        }
    }
}
