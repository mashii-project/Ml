package com.bytedance.crash.entity;

import com.bytedance.crash.CrashType;
import com.bytedance.crash.MonitorCrashHandler;
import com.bytedance.crash.runtime.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CommonCustomBody.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentLinkedQueue<MonitorCrashHandler> f1884a = new ConcurrentLinkedQueue<>();

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<Integer, MonitorCrashHandler> f1885b = new ConcurrentHashMap<>();

    /* compiled from: CommonCustomBody.java */
    /* renamed from: com.bytedance.crash.entity.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0080a {
        boolean upload(JSONObject jSONObject);
    }

    public static void register(MonitorCrashHandler monitorCrashHandler) {
        f1884a.add(monitorCrashHandler);
        if (monitorCrashHandler.manuelUpload()) {
            f1885b.put(Integer.valueOf(r.AID_DEFAULT), monitorCrashHandler);
        }
    }

    public static File getAllDataFile(File file) {
        return new File(file, "all_data.json");
    }

    public static JSONArray getAllHeader() {
        MonitorCrashHandler next;
        JSONArray jSONArray = new JSONArray();
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.getHeader());
        }
        return jSONArray;
    }

    public static JSONArray getAllData() {
        MonitorCrashHandler next;
        JSONArray jSONArray = new JSONArray();
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.getData(null));
        }
        return jSONArray;
    }

    public static int getAidSize() {
        return f1884a.size();
    }

    public static List<String> getAllAid() {
        MonitorCrashHandler next;
        ArrayList arrayList = new ArrayList();
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            arrayList.add(next.getAid());
        }
        return arrayList;
    }

    public static JSONArray getAllDataByToken(Object obj) {
        JSONArray jSONArray = new JSONArray();
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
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
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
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
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
        while (it.hasNext()) {
            MonitorCrashHandler next = it.next();
            if (next != null && next.checkToken(obj)) {
                return next.getHeader();
            }
        }
        return null;
    }

    public static String getAidByToken(Object obj) {
        Iterator<MonitorCrashHandler> it = f1884a.iterator();
        while (it.hasNext()) {
            MonitorCrashHandler next = it.next();
            if (next != null && next.checkToken(obj)) {
                return next.getAid();
            }
        }
        return null;
    }
}
