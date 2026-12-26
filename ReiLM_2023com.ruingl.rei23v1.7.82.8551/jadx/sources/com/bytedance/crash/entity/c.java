package com.bytedance.crash.entity;

import com.bytedance.crash.CrashType;
import com.bytedance.crash.MonitorCrashHandler;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CustomBody.java */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<MonitorCrashHandler> f1890a = new ConcurrentLinkedQueue<>();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<Integer, MonitorCrashHandler> f1891b = new ConcurrentHashMap<>();
    public static final Object DEFAULT_TOKEN = new Object();

    public static JSONArray getLineNumByToken(Object obj, Throwable th, StackTraceElement[] stackTraceElementArr) {
        return null;
    }

    public static JSONArray onNativeCrash(String str, String str2, JSONArray jSONArray) {
        return null;
    }

    public static void register(MonitorCrashHandler monitorCrashHandler) {
        f1890a.add(monitorCrashHandler);
        if (monitorCrashHandler.manuelUpload()) {
            f1891b.put(Integer.valueOf(r.AID_DEFAULT), monitorCrashHandler);
        }
    }

    public static File getAllDataFile(File file) {
        return new File(file, "all_data.json");
    }

    public static JSONArray onJavaCrash(Throwable th, Thread thread, File file) {
        return new JSONArray();
    }

    public static JSONArray onAnr(String str) {
        return new JSONArray();
    }

    public static JSONArray getAllHeader() {
        MonitorCrashHandler next;
        JSONArray jSONArray = new JSONArray();
        Iterator<MonitorCrashHandler> it = f1890a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.getHeader());
        }
        return jSONArray;
    }

    public static JSONArray getAllData() {
        return new JSONArray();
    }

    public static int getAidSize() {
        return f1890a.size();
    }

    public static List<String> getAllAid() {
        MonitorCrashHandler next;
        ArrayList arrayList = new ArrayList();
        Iterator<MonitorCrashHandler> it = f1890a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            arrayList.add(next.getAid());
        }
        return arrayList;
    }

    public static JSONArray getAllDataByToken(Object obj) {
        JSONArray jSONArray = new JSONArray();
        Iterator<MonitorCrashHandler> it = f1890a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MonitorCrashHandler next = it.next();
            if (next != null && next.checkToken(obj)) {
                jSONArray.put(next.getData(CrashType.JAVA, null));
                break;
            }
        }
        return jSONArray;
    }

    public static JSONArray getAllAidOnlyDataByToken(Object obj) {
        JSONArray jSONArray = new JSONArray();
        Iterator<MonitorCrashHandler> it = f1890a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MonitorCrashHandler next = it.next();
            if (next != null && next.checkToken(obj)) {
                jSONArray.put(next.getOnlyAidData(CrashType.JAVA));
                break;
            }
        }
        return jSONArray;
    }

    public static JSONObject getHeaderByToken(Object obj) {
        Iterator<MonitorCrashHandler> it = f1890a.iterator();
        while (it.hasNext()) {
            MonitorCrashHandler next = it.next();
            if (next != null && next.checkToken(obj)) {
                return next.getHeader();
            }
        }
        return null;
    }

    public static String getAidByToken(Object obj) {
        if (obj == DEFAULT_TOKEN) {
            return NpthBus.getCommonParams().getAid();
        }
        Iterator<MonitorCrashHandler> it = f1890a.iterator();
        while (it.hasNext()) {
            MonitorCrashHandler next = it.next();
            if (next != null && next.checkToken(obj)) {
                return next.getAid();
            }
        }
        return null;
    }
}
