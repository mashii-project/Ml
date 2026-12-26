package com.bytedance.crash;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NpthApi {

    /* renamed from: a, reason: collision with root package name */
    private static NpthApi f1809a;

    /* renamed from: b, reason: collision with root package name */
    private static RetraceDataCallback f1810b;

    /* loaded from: classes.dex */
    public interface CustomDataCallback {
        Map<String, String> getData();
    }

    /* loaded from: classes.dex */
    public interface RetraceDataCallback {
        JSONObject getData();
    }

    protected void a() {
    }

    protected void a(CustomDataCallback customDataCallback) {
    }

    protected void a(String str) {
    }

    protected void a(String str, String str2) {
    }

    protected void a(Map<String, String> map) {
    }

    protected String b() {
        return "";
    }

    protected void b(String str, String str2) {
    }

    protected void c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NpthApi() {
        f1809a = this;
    }

    public static void startMonitor() {
        NpthApi npthApi = f1809a;
        if (npthApi != null) {
            npthApi.a();
        }
    }

    public static void addTags(Map<String, String> map) {
        NpthApi npthApi = f1809a;
        if (npthApi != null) {
            npthApi.a(map);
        }
    }

    public static void addCustomData(CustomDataCallback customDataCallback) {
        NpthApi npthApi = f1809a;
        if (npthApi != null) {
            npthApi.a(customDataCallback);
        }
    }

    public static void uploadKilledHistory() {
        NpthApi npthApi = f1809a;
        if (npthApi != null) {
            npthApi.c();
        }
    }

    public static void setRetraceData(RetraceDataCallback retraceDataCallback) {
        f1810b = retraceDataCallback;
    }

    public static JSONObject getRetraceParams() {
        RetraceDataCallback retraceDataCallback = f1810b;
        if (retraceDataCallback == null) {
            return null;
        }
        return retraceDataCallback.getData();
    }

    public static String getByTraceID() {
        NpthApi npthApi = f1809a;
        return npthApi == null ? "" : npthApi.b();
    }

    public static void checkInnerSoFile(String str) {
        NpthApi npthApi = f1809a;
        if (npthApi == null) {
            return;
        }
        npthApi.a(str);
    }

    public static void checkInnerSoFile(String str, String str2) {
        NpthApi npthApi = f1809a;
        if (npthApi == null) {
            return;
        }
        npthApi.b(str, str2);
    }

    public static void registerSDKVersion(String str, String str2) {
        NpthApi npthApi = f1809a;
        if (npthApi == null) {
            return;
        }
        npthApi.a(str, str2);
    }
}
