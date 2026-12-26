package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SDKMonitorUtils {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentHashMap<String, SDKMonitor> f2392a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, List<String>> f2393b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap<String, List<String>> f2394c = new ConcurrentHashMap<>();

    public static String getSdkVersion() {
        return com.bytedance.frameworks.core.sdkmonitor.a.VERSION_NAME;
    }

    public static synchronized void setConfigUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            if (!TextUtils.isEmpty(str) && !g.isEmpty(list)) {
                LinkedList linkedList = new LinkedList();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        linkedList.add(("https://" + new URL(it.next()).getHost()) + h.SETTING_V3_PATH);
                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                    }
                }
                f2394c.put(str, linkedList);
            }
        }
    }

    @Deprecated
    public static synchronized void setDeafultReportUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            if (!TextUtils.isEmpty(str) && !g.isEmpty(list)) {
                f2393b.put(str, convertReportUrl(list));
            }
        }
    }

    public static synchronized void setDefaultReportUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            if (!TextUtils.isEmpty(str) && !g.isEmpty(list)) {
                f2393b.put(str, convertReportUrl(list));
            }
        }
    }

    public static List<String> convertReportUrl(List<String> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                linkedList.add(("https://" + new URL(it.next()).getHost()) + h.COLLECT_PATH);
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }

    @Deprecated
    public static synchronized void init(Context context, String str, JSONObject jSONObject, SDKMonitor.b bVar) {
        synchronized (SDKMonitorUtils.class) {
            if (context == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
            }
            if (jSONObject == null) {
                throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
            }
            if (f2392a.get(str) == null || !f2392a.get(str).a()) {
                SDKMonitor sDKMonitor = f2392a.get(str);
                if (sDKMonitor == null) {
                    sDKMonitor = new SDKMonitor(str);
                    f2392a.put(str, sDKMonitor);
                }
                sDKMonitor.a(f2394c.remove(str));
                sDKMonitor.b(f2393b.remove(str));
                sDKMonitor.init(context, jSONObject, bVar);
            }
        }
    }

    public static synchronized void initMonitor(Context context, String str, JSONObject jSONObject, SDKMonitor.c cVar) {
        synchronized (SDKMonitorUtils.class) {
            if (context == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
            }
            if (jSONObject == null) {
                throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
            }
            if (f2392a.get(str) == null || !f2392a.get(str).a()) {
                SDKMonitor sDKMonitor = f2392a.get(str);
                if (sDKMonitor == null) {
                    sDKMonitor = new SDKMonitor(str);
                    f2392a.put(str, sDKMonitor);
                }
                sDKMonitor.a(f2394c.remove(str));
                sDKMonitor.b(f2393b.remove(str));
                sDKMonitor.init(context, jSONObject, cVar);
            }
        }
    }

    public static SDKMonitor getInstance(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
        }
        if (f2392a.get(str) == null) {
            synchronized (SDKMonitorUtils.class) {
                if (f2392a.get(str) == null) {
                    f2392a.put(str, new SDKMonitor(str));
                }
            }
        }
        return f2392a.get(str);
    }
}
