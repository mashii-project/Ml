package com.bytedance.apm;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.apm.battery.BatteryEnergyCollector;
import com.bytedance.apm.constant.n;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.util.aj;
import com.bytedance.librarian.c;
import com.bytedance.monitor.collector.o;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ApmAgent.java */
/* loaded from: classes.dex */
public class b {
    public static final String MSG_TIP_NOTHING_TO_DO_PLEASE_NOT_USE = "nothing to do, implementation code has been removed in version 5+";
    public static final String TAG_DEPRECATED = "Deprecated";

    /* renamed from: a, reason: collision with root package name */
    static AtomicLong f472a = new AtomicLong(0);

    /* renamed from: b, reason: collision with root package name */
    private static final long f473b = 2097152;

    /* renamed from: c, reason: collision with root package name */
    private static final long f474c = 262144;
    private static final long d = 1073741824;
    private static final long e = 1073741824;
    private static final long f = 3600000;

    /* renamed from: g, reason: collision with root package name */
    private static File f475g = null;
    private static long h = -1;
    private static final int i = 60;
    private static MappedByteBuffer j = null;
    private static final String k = "_debug_uuid";
    private static final String l = "_debug_self";

    @Deprecated
    public static void addBlockFilter(Map<String, String> map) {
    }

    @Deprecated
    public static void addFpsFilter(Map<String, String> map) {
    }

    @Deprecated
    public static void monitorImageSample(String str, int i2, String str2, long j2, JSONObject jSONObject) {
    }

    public static void reportLegacyMonitorLog(Context context, long j2, long j3, boolean z) {
    }

    public static void monitorSLA(final long j2, final long j3, final String str, final String str2, final String str3, final int i2, JSONObject jSONObject) {
        final JSONObject b2 = b(jSONObject);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.d.getInstance().handle(new com.bytedance.apm.data.type.a("api_all", j2, j3, str, str2, str3, i2, com.bytedance.apm.util.l.deepCopy(b2)));
            }
        });
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.12
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.a("api_all", j2, j3, str, str2, str3, i2, b2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorSLA", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorApiError(final long j2, final long j3, final String str, final String str2, final String str3, final int i2, JSONObject jSONObject) {
        final JSONObject b2 = b(jSONObject);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.23
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.d.getInstance().handle(new com.bytedance.apm.data.type.a("api_error", j2, j3, str, str2, str3, i2, com.bytedance.apm.util.l.deepCopy(b2)));
            }
        });
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.27
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.a("api_error", j2, j3, str, str2, str3, i2, b2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorApiError", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorSLA(final long j2, final long j3, final String str, final String str2, final String str3, final int i2, JSONObject jSONObject, com.bytedance.ttnet.http.b bVar) {
        final JSONObject b2 = b(jSONObject);
        com.bytedance.apm.ttnet.b.updateNetAllExtraInfo(bVar, b2);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.28
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.d.getInstance().handle(new com.bytedance.apm.data.type.a("api_all", j2, j3, str, str2, str3, i2, com.bytedance.apm.util.l.deepCopy(b2)));
            }
        });
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.29
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.a("api_all", j2, j3, str, str2, str3, i2, b2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorSLA", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorApiError(final long j2, final long j3, final String str, final String str2, final String str3, final int i2, JSONObject jSONObject, com.bytedance.ttnet.http.b bVar, Throwable th) {
        final JSONObject b2 = b(jSONObject);
        com.bytedance.apm.ttnet.b.updateNetErrorExtraInfo(bVar, th, b2);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.30
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.d.getInstance().handle(new com.bytedance.apm.data.type.a("api_error", j2, j3, str, str2, str3, i2, com.bytedance.apm.util.l.deepCopy(b2)));
            }
        });
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.31
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.a("api_error", j2, j3, str, str2, str3, i2, b2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorApiError", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorEvent(final String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject b2 = b(jSONObject3);
        d(b2);
        com.bytedance.apm6.commonevent.b.monitorEvent(str, com.bytedance.apm.util.l.safeCopyJson2(jSONObject), com.bytedance.apm.util.l.safeCopyJson2(jSONObject2), b2);
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(jSONObject);
            final JSONObject deepCopy2 = com.bytedance.apm.util.l.deepCopy(jSONObject2);
            final JSONObject deepCopy3 = com.bytedance.apm.util.l.deepCopy(b2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.32
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(str, 0, null, deepCopy, deepCopy2, deepCopy3).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorEvent", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorEvent(final com.bytedance.apm.config.f fVar) {
        if (fVar == null) {
            return;
        }
        final JSONObject a2 = a(fVar.getExtraLog());
        d(a2);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm6.commonevent.b.monitorEvent(com.bytedance.apm.config.f.this.getServiceName(), com.bytedance.apm.config.f.this.getStatus(), null, com.bytedance.apm.config.f.this.getCategory(), com.bytedance.apm.config.f.this.getMetric(), a2);
            }
        });
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(fVar.getCategory());
            final JSONObject deepCopy2 = com.bytedance.apm.util.l.deepCopy(fVar.getMetric());
            final JSONObject deepCopy3 = com.bytedance.apm.util.l.deepCopy(a2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.3
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(com.bytedance.apm.config.f.this.getServiceName(), com.bytedance.apm.config.f.this.getStatus(), null, deepCopy, deepCopy2, deepCopy3, com.bytedance.apm.config.f.this.isUploadImmediate()).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorEvent", packLog.toString());
                    }
                }
            });
        }
    }

    private static JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.isNull("timestamp")) {
            try {
                jSONObject.put("timestamp", System.currentTimeMillis());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    public static void monitorStatusAndEvent(final String str, final int i2, final JSONObject jSONObject, final JSONObject jSONObject2, JSONObject jSONObject3) {
        final JSONObject b2 = b(jSONObject3);
        d(b2);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm6.commonevent.b.monitorStatusAndEvent(str, i2, com.bytedance.apm.util.l.deepCopy(jSONObject), com.bytedance.apm.util.l.deepCopy(jSONObject2), com.bytedance.apm.util.l.deepCopy(b2));
            }
        });
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(jSONObject);
            final JSONObject deepCopy2 = com.bytedance.apm.util.l.deepCopy(jSONObject2);
            final JSONObject deepCopy3 = com.bytedance.apm.util.l.deepCopy(b2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.5
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(str, i2, null, deepCopy, deepCopy2, deepCopy3).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorStatusAndEvent", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorStatusRate(final String str, final int i2, JSONObject jSONObject) {
        JSONObject b2 = b(jSONObject);
        d(b2);
        com.bytedance.apm6.commonevent.b.monitorStatusRate(str, i2, b2);
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(b2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.6
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(str, i2, null, null, null, deepCopy).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorStatusRate", packLog.toString());
                    }
                }
            });
        }
    }

    @Deprecated
    public static void monitorDuration(final String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject c2 = c(jSONObject2);
        d(c2);
        com.bytedance.apm6.commonevent.b.monitorDuration(str, com.bytedance.apm6.util.f.safeCopyJson(jSONObject), c2);
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(jSONObject);
            final JSONObject deepCopy2 = com.bytedance.apm.util.l.deepCopy(c2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.7
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(str, 0, deepCopy, null, null, deepCopy2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorDuration", packLog.toString());
                    }
                }
            });
        }
    }

    @Deprecated
    public static void monitorDuration(final String str, final JSONObject jSONObject, JSONObject jSONObject2, long j2) {
        if (jSONObject2 != null) {
            try {
                jSONObject2.put("timestamp", j2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        final JSONObject b2 = b(jSONObject2);
        d(b2);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.8
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm6.commonevent.b.monitorDuration(str, com.bytedance.apm.util.l.deepCopy(jSONObject), com.bytedance.apm.util.l.deepCopy(b2));
            }
        });
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(jSONObject);
            final JSONObject deepCopy2 = com.bytedance.apm.util.l.deepCopy(b2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.9
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(str, 0, deepCopy, null, null, deepCopy2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorDuration", packLog.toString());
                    }
                }
            });
        }
    }

    @Deprecated
    public static void monitorStatusAndDuration(final String str, final int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject b2 = b(jSONObject2);
        d(b2);
        com.bytedance.apm6.commonevent.b.monitorStatusAndDuration(str, i2, com.bytedance.apm.util.l.safeCopyJson2(jSONObject), com.bytedance.apm.util.l.safeCopyJson2(b2));
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(jSONObject);
            final JSONObject deepCopy2 = com.bytedance.apm.util.l.deepCopy(b2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.10
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.c(str, i2, deepCopy, null, null, deepCopy2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorStatusAndDuration", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorCommonLog(String str, JSONObject jSONObject) {
        monitorCommonLog(str, jSONObject, false);
    }

    public static void monitorExceptionLog(final String str, JSONObject jSONObject) {
        final JSONObject b2 = b(jSONObject);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.11
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d(str, b2));
            }
        });
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.13
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.d(str, b2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorExceptionLog", packLog.toString());
                    }
                }
            });
        }
    }

    public static void monitorCommonLog(final String str, JSONObject jSONObject, final boolean z) {
        final JSONObject b2 = b(jSONObject);
        d(b2);
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.14
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm6.commonevent.b.monitorCommonLog(str, b2);
            }
        });
        if (c.isInternalTest()) {
            final JSONObject deepCopy = com.bytedance.apm.util.l.deepCopy(b2);
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.15
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.b(str, deepCopy, z).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorCommonLog", packLog.toString());
                    }
                }
            });
        }
    }

    public static boolean getServiceSwitch(String str) {
        return ApmDelegate.getInstance().getServiceNameSwitch(str);
    }

    public static boolean getLogTypeSwitch(String str) {
        return ApmDelegate.getInstance().getLogTypeSwitch(str);
    }

    @Deprecated
    public static void setReportMode(com.bytedance.apm.config.d dVar) {
        ApmDelegate.getInstance().setReportConfig(dVar);
    }

    @Deprecated
    public static boolean getMetricsSwitch(String str) {
        return ApmDelegate.getInstance().getMetricsTypeSwitch(str);
    }

    public static boolean isConfigReady() {
        return ApmDelegate.getInstance().isConfigReady();
    }

    public static void monitorPageLoad(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            monitorPerformance("page_load", "page_load", jSONObject, jSONObject2, null);
        } catch (Exception unused) {
        }
    }

    public static void monitorUIAction(String str, String str2, JSONObject jSONObject) {
        monitorUIAction(str, str2, jSONObject, null);
    }

    public static void monitorUIAction(final String str, final String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            final JSONObject copyJson2 = com.bytedance.apm.util.l.copyJson2(jSONObject);
            final JSONObject b2 = b(jSONObject2);
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.16
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.g(str, str2, copyJson2, b2));
                }
            });
            if (c.isInternalTest()) {
                com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.17
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject packLog = new com.bytedance.apm.data.type.g(str, str2, copyJson2, b2).packLog();
                        if (packLog != null) {
                            b.storeLogBypass("monitorUIAction", packLog.toString());
                        }
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    public static void monitorPerformance(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        monitorPerformance(str, "", jSONObject, jSONObject2, jSONObject3);
    }

    public static void monitorPerformance(final String str, final String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            final JSONObject copyJson2 = com.bytedance.apm.util.l.copyJson2(jSONObject2);
            final JSONObject copyJson22 = com.bytedance.apm.util.l.copyJson2(jSONObject);
            final JSONObject b2 = b(jSONObject3);
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.18
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.f(str, str2, copyJson22, copyJson2, b2));
                }
            });
            if (c.isInternalTest()) {
                com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.19
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONObject packLog = new com.bytedance.apm.data.type.f(str, str2, copyJson22, copyJson2, b2).packLog();
                        if (packLog != null) {
                            b.storeLogBypass("monitorPerformance", packLog.toString());
                        }
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public static void monitorDirectOnTimer(final String str, final String str2, final float f2) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.20
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.e(str, str2, f2));
            }
        });
        if (c.isInternalTest()) {
            com.bytedance.apm.thread.c.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.21
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject packLog = new com.bytedance.apm.data.type.e(str, str2, f2).packLog();
                    if (packLog != null) {
                        b.storeLogBypass("monitorDirectOnTimer", packLog.toString());
                    }
                }
            });
        }
    }

    private static JSONObject b(JSONObject jSONObject) {
        try {
            JSONObject copyJson2 = com.bytedance.apm.util.l.copyJson2(jSONObject);
            if (copyJson2 == null) {
                copyJson2 = new JSONObject();
            }
            if (copyJson2.isNull("timestamp")) {
                copyJson2.put("timestamp", System.currentTimeMillis());
            }
            return copyJson2;
        } catch (Exception unused) {
            return jSONObject;
        }
    }

    private static JSONObject c(JSONObject jSONObject) {
        try {
            JSONObject safeCopyJson = com.bytedance.apm6.util.f.safeCopyJson(jSONObject);
            if (safeCopyJson == null) {
                safeCopyJson = new JSONObject();
            }
            if (safeCopyJson.isNull("timestamp")) {
                safeCopyJson.put("timestamp", System.currentTimeMillis());
            }
            return safeCopyJson;
        } catch (Exception unused) {
            return jSONObject;
        }
    }

    public static void activeUploadAlog(String str, long j2, long j3, String str2, com.bytedance.apm.alog.e eVar, com.bytedance.apm.alog.d dVar) {
        ApmDelegate.getInstance().activeUploadAlog(str, j2, j3, str2, eVar, dVar);
    }

    public static void activeUploadAlog(String str, long j2, long j3, String str2, com.bytedance.apm.alog.e eVar) {
        activeUploadAlog(str, j2, j3, str2, eVar, null);
    }

    public static void activeUploadAlog(long j2, long j3, String str, com.bytedance.apm.alog.e eVar) {
        activeUploadAlog("", j2, j3, str, eVar);
    }

    public static int reportThreadCount(String str) {
        try {
            return com.bytedance.apm.perf.j.reportThreadCount(str, true);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void trafficStats(long j2, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        com.bytedance.apm.perf.traffic.b.getInstance().trafficStats(j2, str, str2, str3, jSONObject, jSONObject2);
    }

    public static void startTrafficStats(String str) {
        com.bytedance.apm.perf.traffic.g.getInstance().startMetric(str, false);
    }

    public static void startTrafficStats(String str, boolean z) {
        com.bytedance.apm.perf.traffic.g.getInstance().startMetric(str, z);
    }

    public static void stopTrafficStats(String str) {
        com.bytedance.apm.perf.traffic.g.getInstance().stopMetric(str);
    }

    public static void startScene(String str) {
        com.bytedance.apm.perf.g.getInstance().startScene(str);
        com.bytedance.apm6.perf.base.e.getInstance().startScene(str);
    }

    public static void stopScene(String str) {
        com.bytedance.apm.perf.g.getInstance().stopScene(str);
        com.bytedance.apm6.perf.base.e.getInstance().stopScene(str);
    }

    public static void addPerfTag(String str, String str2) {
        com.bytedance.apm.perf.g.getInstance().addPerfTag(str, str2);
        com.bytedance.apm6.perf.base.e.getInstance().addPerfTag(str, str2);
    }

    public static void removePerfTag(String str, String str2) {
        com.bytedance.apm.perf.g.getInstance().removePerfTag(str, str2);
        com.bytedance.apm6.perf.base.e.getInstance().removePerfTag(str, str2);
    }

    public static void startCollectCurrent(final String str) {
        if (c.getContext() != null) {
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.22
                @Override // java.lang.Runnable
                public void run() {
                    BatteryEnergyCollector.getInstance().startSceneMonitor(str);
                }
            });
        } else {
            com.bytedance.apm.logging.a.i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, "ApmAgent#startCollectCurrent  apm do not be init");
        }
    }

    public static void stopCollectCurrent(final String str) {
        if (c.getContext() != null) {
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.24
                @Override // java.lang.Runnable
                public void run() {
                    BatteryEnergyCollector.getInstance().endSceneMonitor(str);
                }
            });
        } else {
            com.bytedance.apm.logging.a.i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, "ApmAgent#stopCollectCurrent  apm do not be init");
        }
    }

    public static void uploadMappingFile(String str, com.bytedance.services.apm.api.f fVar) {
        String optString = c.getHeader().optString("aid");
        String optString2 = c.getHeader().optString("update_version_code");
        String optString3 = c.getHeader().optString("channel");
        String optString4 = c.getHeader().optString("release_build");
        String optString5 = c.getHeader().optString("device_id");
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString4)) {
            com.bytedance.apm.report.b.uploadMappingFiles(optString, optString2, optString3, optString4, str, null, optString5, fVar);
        } else if (fVar != null) {
            fVar.onFail("Missing required parameters");
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, com.bytedance.services.apm.api.f fVar, String str6) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            com.bytedance.apm.report.b.setMappingFileUploadHost(str6);
            com.bytedance.apm.report.b.uploadMappingFiles(str2, str3, str4, str5, str, null, fVar);
        } else if (fVar != null) {
            fVar.onFail("Missing required parameters");
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, com.bytedance.services.apm.api.f fVar, String str6, String str7) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str6)) {
            com.bytedance.apm.report.b.setMappingFileUploadHost(str6);
            com.bytedance.apm.report.b.uploadMappingFiles(str2, str3, str4, str5, str, null, str7, fVar);
        } else if (fVar != null) {
            fVar.onFail("Missing required parameters");
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, com.bytedance.services.apm.api.f fVar) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
            a(str, str2, str3, str4, str5, null, fVar);
        } else if (fVar != null) {
            fVar.onFail("Missing required parameters");
        }
    }

    public static void uploadMappingFile(String str, String str2, String str3, String str4, String str5, String str6, com.bytedance.services.apm.api.f fVar) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            a(str, str2, str3, str4, str5, str6, fVar);
        } else if (fVar != null) {
            fVar.onFail("Missing required parameters");
        }
    }

    private static void a(String str, String str2, String str3, String str4, String str5, String str6, com.bytedance.services.apm.api.f fVar) {
        if (com.bytedance.apm.util.m.isEmpty(n.REPORT_URL_LIST)) {
            if (fVar != null) {
                fVar.onFail("need host");
            }
        } else {
            try {
                com.bytedance.apm.report.b.setMappingFileUploadHost(new URL(n.REPORT_URL_LIST.get(0)).getHost());
                com.bytedance.apm.report.b.uploadMappingFiles(str2, str3, str4, str5, str, null, str6, fVar);
            } catch (MalformedURLException unused) {
                if (fVar != null) {
                    fVar.onFail("MalformedURLException");
                }
            }
        }
    }

    public static void feedbackReport(final long j2, final long j3, final boolean z) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.b.25
            @Override // java.lang.Runnable
            public void run() {
                b.reportLegacyMonitorLog(c.getContext(), j2, j3, z);
            }
        });
    }

    private static void a() {
        try {
            if (!com.bytedance.apm.perf.i.getInstance().isRegistered() && c.getContext() != null) {
                com.bytedance.apm.perf.i.getInstance().registerTemperatureReceiver();
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject perfFiltersJson = com.bytedance.apm.perf.g.getInstance().getPerfFiltersJson(true);
            perfFiltersJson.put("crash_section", c.getTimeRange(System.currentTimeMillis()));
            perfFiltersJson.put("crash_type", "feedback");
            JSONObject dumpInfos = o.getInstance().dumpInfos();
            dumpInfos.put(com.bytedance.crash.entity.b.ACTIVITY_TRACK, com.bytedance.crash.util.a.getActivityTrack());
            dumpInfos.put("cpu_info", com.bytedance.apm.perf.f.getInstance().getCpuInfo());
            dumpInfos.put(com.bytedance.crash.entity.b.MEMINFO, a(com.bytedance.apm.perf.d.getMemory(c.getContext())));
            dumpInfos.put(com.bytedance.apm.constant.d.MONITOR_TYPE_TEMPERATURE, com.bytedance.apm.perf.i.getInstance().getTemperature());
            String evilMethod = com.bytedance.apm.block.trace.h.getInstance().getEvilMethod(0L, SystemClock.uptimeMillis());
            if (!TextUtils.isEmpty(evilMethod)) {
                dumpInfos.put("evil_method", evilMethod);
                perfFiltersJson.put(com.bytedance.apm.constant.c.KEY_WITH_EVIL_METHOD, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            }
            String dumpSortedStackTrace = o.getInstance().dumpSortedStackTrace(0L, SystemClock.uptimeMillis());
            if (!TextUtils.isEmpty(dumpSortedStackTrace) && dumpSortedStackTrace.length() > 10) {
                dumpInfos.put("profiler_monitor", dumpSortedStackTrace);
            }
            dumpInfos.put("battery", b());
            dumpInfos.put("battery_current", c());
            jSONObject.put("custom", dumpInfos);
            jSONObject.put("filters", perfFiltersJson);
            jSONObject.put("stack", "at feedback.*(a.java:-1)");
            jSONObject.put("event_type", com.bytedance.apm.constant.f.EXCEPTION_EVENT_TYPE_SERIOUS_LAG);
            com.bytedance.apm.data.type.d dVar = new com.bytedance.apm.data.type.d("serious_block_monitor", jSONObject);
            dVar.forceSample();
            com.bytedance.apm.data.pipeline.a.getInstance().handle(dVar);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private static JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("battery_percent", com.ss.thor.d.getCapacity(c.getContext()));
            JSONObject mainThreadBatteryData = com.bytedance.apm.battery.internal.a.getInstance().getMainThreadBatteryData();
            if (mainThreadBatteryData.length() == 0) {
                jSONObject.put("more", "no-more-info");
            } else {
                jSONObject.put("more", mainThreadBatteryData);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private static JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("battery_current", com.ss.thor.d.getGalvanicNow(c.getContext()));
            jSONObject.put("scene", ActivityLifeObserver.getInstance().getTopActivityClassName());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private static JSONObject a(com.bytedance.apm.perf.entity.b bVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("javaTotalMemory", bVar.javaTotalMemory);
        jSONObject.put("javaFreeMemory", bVar.javaFreeMemory);
        jSONObject.put("javaUsedMemory", bVar.javaUsedMemory);
        jSONObject.put("pssDalvik", bVar.pssDalvik);
        jSONObject.put("pssNative", bVar.pssNative);
        jSONObject.put("pssTotal", bVar.pssTotal);
        jSONObject.put("graphics", bVar.graphics);
        jSONObject.put("vmSize", bVar.vmSize);
        return jSONObject;
    }

    public static void storeLogBypass(String str, String str2) {
        try {
            synchronized (b.class) {
                String currentProcessName = c.getCurrentProcessName();
                long id = Thread.currentThread().getId();
                long currentTimeMillis = System.currentTimeMillis();
                String currentFormatTime = aj.getCurrentFormatTime();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append("#");
                stringBuffer.append(id);
                stringBuffer.append("#");
                stringBuffer.append(currentTimeMillis);
                stringBuffer.append("#");
                stringBuffer.append(currentFormatTime);
                stringBuffer.append("\n");
                stringBuffer.append(str2);
                stringBuffer.append("\n");
                byte[] bytes = stringBuffer.toString().getBytes("UTF-8");
                String absolutePath = c.getContext().getExternalFilesDir(null).getAbsolutePath();
                if (j == null) {
                    File file = new File(absolutePath + "/logs");
                    f475g = new File(absolutePath + "/logs/proc: " + currentProcessName);
                    File file2 = new File(absolutePath + "/logs/proc: " + currentProcessName + c.a.SEPARATOR + currentFormatTime);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (!f475g.exists()) {
                        f475g.mkdirs();
                    }
                    file2.createNewFile();
                    j = new RandomAccessFile(file2, "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, c.isMainProcess() ? 2097152L : 262144L);
                }
                if (j.remaining() < bytes.length) {
                    j.force();
                    j = new RandomAccessFile(new File(absolutePath + "/logs/proc: " + currentProcessName + c.a.SEPARATOR + currentFormatTime), "rw").getChannel().map(FileChannel.MapMode.READ_WRITE, 0L, c.isMainProcess() ? 2097152L : 262144L);
                }
                j.put(bytes);
                if (h == -1 || System.currentTimeMillis() - h > 3600000) {
                    if (com.bytedance.apm.util.i.getSize(f475g) > 1073741824 || com.bytedance.apm.util.i.getExternalRootDir(c.getContext()).getFreeSpace() < 1073741824) {
                        d();
                    }
                    h = System.currentTimeMillis();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void d() {
        if (c.isMainProcess() && f475g.exists()) {
            File[] listFiles = f475g.listFiles();
            Arrays.sort(listFiles, new Comparator<File>() { // from class: com.bytedance.apm.b.26
                @Override // java.util.Comparator
                public int compare(File file, File file2) {
                    if (Build.VERSION.SDK_INT < 19) {
                        long lastModified = file.lastModified();
                        long lastModified2 = file2.lastModified();
                        if (lastModified < lastModified2) {
                            return -1;
                        }
                        return lastModified == lastModified2 ? 0 : 1;
                    }
                    return (file.lastModified() > file2.lastModified() ? 1 : (file.lastModified() == file2.lastModified() ? 0 : -1));
                }
            });
            int length = listFiles.length <= 60 ? listFiles.length : 60;
            for (int i2 = 0; i2 < length; i2++) {
                listFiles[i2].delete();
            }
        }
    }

    private static void d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(k, c.getStartId() + "_" + f472a.getAndAdd(1L));
            jSONObject.put(l, jSONObject2);
        } catch (Exception unused) {
        }
    }
}
