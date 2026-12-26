package com.bytedance.crash.upload;

import android.os.Looper;
import com.bytedance.crash.Constants;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.x;
import com.bytedance.crash.util.y;
import com.bytedance.services.slardar.config.IConfigManager;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApmConfigFetcher.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static Runnable f2123a = new Runnable() { // from class: com.bytedance.crash.upload.a.1
        @Override // java.lang.Runnable
        public void run() {
            a.f();
            if (a.f2124b > 0) {
                if (com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext())) {
                    com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(a.f2123a, com.bytedance.apm.constant.r.APP_START_MAX_LIMIT_MS);
                } else {
                    com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(a.f2123a, 60000L);
                }
            }
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private static int f2124b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2125c = false;
    private static IConfigManager d = null;
    private static boolean e = false;
    private static boolean f = true;

    public static void fetchSync() {
    }

    static /* synthetic */ byte[] d() {
        return e();
    }

    public static void startFetch() {
        f2124b = 40;
        com.bytedance.crash.runtime.n.getDefaultHandler().post(f2123a);
    }

    public static void fetchAidSync(Object obj) {
        byte[] a2;
        if (n.a(com.bytedance.crash.entity.c.getAidByToken(obj)) && x.isNetworkAvailable(NpthBus.getApplicationContext()) && (a2 = a(obj)) != null) {
            try {
                com.bytedance.crash.runtime.b.updateConfig(wrapWithAid(com.bytedance.crash.entity.c.getAidByToken(obj), new JSONObject(new String(a2)).optJSONObject(com.bytedance.apm.constant.o.CONFIG_RET)), true);
                y.i("success fetchAidConfig net");
            } catch (Throwable unused) {
            }
        }
    }

    private static byte[] a(Object obj) {
        try {
            return g.doGet(NpthBus.getConfigManager().getApmConfigUrl(), com.bytedance.crash.runtime.d.getMapSelectKey(com.bytedance.crash.entity.c.getHeaderByToken(obj), "aid", "4444", AppMeasurement.CRASH_ORIGIN, com.bytedance.crash.constants.b.NPTH_NAME, "os", Constants.ANDROID, "update_version_code", "000000", "channel", "unknown", "app_version", "0.0.0", "device_id", NpthBus.getSettingManager().getDeviceId()));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static byte[] e() {
        try {
            String uploadCheckCoreDumpUrl = NpthBus.getConfigManager().getUploadCheckCoreDumpUrl();
            NpthBus.getCommonParams();
            return g.doGet(uploadCheckCoreDumpUrl, com.bytedance.crash.runtime.d.getMapSelectKey(NpthBus.getCommonParams().getCommonParams().getCommonParams(), "aid", "4444", AppMeasurement.CRASH_ORIGIN, "1", "os", Constants.ANDROID, "update_version_code", "000000", "channel", "unknown", "app_version", "0.0.0", "device_id", NpthBus.getSettingManager().getDeviceId()));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean uploadCheckCoredump() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Runnable runnable = new Runnable() { // from class: com.bytedance.crash.upload.a.2
            @Override // java.lang.Runnable
            public void run() {
                byte[] d2 = a.d();
                if (d2 == null || d2.length <= 0) {
                    return;
                }
                try {
                    boolean unused = a.f2125c = new JSONObject(new String(d2)).optBoolean("should_upload");
                } catch (Throwable unused2) {
                }
                countDownLatch.countDown();
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            try {
                new Thread(runnable).start();
            } catch (Throwable unused) {
            }
            try {
                countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            } catch (Throwable unused2) {
            }
        } else {
            runnable.run();
        }
        return f2125c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        int i = f2124b;
        if (i <= 0) {
            return;
        }
        f2124b = i - 1;
        y.i("try fetchApmConfig");
        if (com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext())) {
            try {
                IConfigManager apmConfigManager = getApmConfigManager();
                if (apmConfigManager != null) {
                    JSONObject jSONObject = new JSONObject(apmConfigManager.queryConfig());
                    f2124b = 0;
                    com.bytedance.crash.runtime.b.updateConfig(wrapWithAid(NpthBus.getCommonParams().getAid(), jSONObject), true);
                    y.i("success fetchApmConfig");
                    return;
                }
                return;
            } catch (JSONException unused) {
                return;
            } catch (Throwable unused2) {
                f2124b = 0;
                return;
            }
        }
        n.c();
        if (n.a()) {
            f2124b = 0;
        }
    }

    public static JSONArray wrapWithAid(String str, JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(str, jSONObject);
            jSONArray.put(jSONObject2);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    public static IConfigManager getApmConfigManager() {
        if (f && d == null) {
            try {
                d = (IConfigManager) com.bytedance.news.common.service.manager.e.getService(IConfigManager.class);
            } catch (Throwable unused) {
                f = false;
            }
            IConfigManager iConfigManager = d;
            if (iConfigManager != null) {
                iConfigManager.registerConfigListener(new com.bytedance.services.slardar.config.a() { // from class: com.bytedance.crash.upload.a.3
                    @Override // com.bytedance.services.slardar.config.a
                    public void onRefresh(JSONObject jSONObject, boolean z) {
                    }

                    @Override // com.bytedance.services.slardar.config.a
                    public void onReady() {
                        boolean unused2 = a.e = true;
                    }
                });
            }
        }
        if (f && e) {
            return d;
        }
        return null;
    }

    public static boolean isApmExists() {
        return f;
    }

    public static void updateWhenCrash() {
        y.i("try updateWhenCrash");
        n.updateWhenCrash(true);
    }
}
