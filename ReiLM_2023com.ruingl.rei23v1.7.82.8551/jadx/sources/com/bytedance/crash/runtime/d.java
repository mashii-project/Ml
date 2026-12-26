package com.bytedance.crash.runtime;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.ICommonParams;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.util.ac;
import com.bytedance.crash.util.ae;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: CommonParams.java */
/* loaded from: classes.dex */
public class d {
    private static JSONObject d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f2050a;

    /* renamed from: b, reason: collision with root package name */
    private final ICommonParams f2051b;

    /* renamed from: c, reason: collision with root package name */
    private final ICommonParams f2052c;

    public d(Context context, ICommonParams iCommonParams) {
        this(context, iCommonParams, null);
    }

    public d(Context context, ICommonParams iCommonParams, d dVar) {
        this.f2050a = context;
        this.f2051b = iCommonParams;
        this.f2052c = dVar == null ? null : dVar.f2051b;
    }

    public Map<String, Object> getParamsMap() {
        Map<String, Object> paramsMapRaw = getParamsMapRaw();
        if (a(paramsMapRaw, "aid") == null) {
            paramsMapRaw.put("aid", Integer.valueOf(r.AID_DEFAULT));
        }
        return paramsMapRaw;
    }

    public static void setMPParams(Map<String, Object> map) {
        if (map == null) {
            d = null;
        } else {
            if (d == null) {
                d = new JSONObject();
            }
            com.bytedance.crash.util.q.jsonPutAll(d, map);
        }
        n.getDefaultHandler().post(com.bytedance.crash.runtime.task.b.get());
    }

    public static Map<String, String> getMapSelectKey(Map<String, Object> map, String... strArr) {
        HashMap hashMap = new HashMap();
        if (strArr == null || strArr.length == 0 || strArr.length % 2 != 0) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, new IllegalArgumentException("err keysWithDefaultValue:" + strArr));
            return hashMap;
        }
        for (int i = 0; i < strArr.length; i += 2) {
            String str = strArr[i];
            Object obj = map.get(str);
            if (obj == null) {
                hashMap.put(str, strArr[i + 1]);
            } else {
                hashMap.put(str, String.valueOf(obj));
            }
        }
        return hashMap;
    }

    public static Map<String, String> getMapSelectKey(JSONObject jSONObject, String... strArr) {
        return getMapSelectKey(com.bytedance.crash.util.q.jsonToMap(jSONObject), strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> getParamsMapRaw() {
        Map<String, Object> map;
        Throwable th;
        Map<String, Object> map2;
        JSONObject jSONObject;
        try {
            ICommonParams iCommonParams = this.f2052c;
            if (iCommonParams != null) {
                map2 = iCommonParams.getCommonParams();
            } else {
                map2 = new HashMap<>();
            }
        } catch (Throwable th2) {
            th = th2;
            map = null;
        }
        try {
            map2.putAll(this.f2051b.getCommonParams());
            th = null;
        } catch (Throwable th3) {
            map = map2;
            th = th3;
            Map<String, Object> map3 = map;
            th = th;
            map2 = map3;
            if (map2 == null) {
            }
            if (!unavailableParams(map2)) {
            }
            map2.putAll(ac.getAllValues());
            jSONObject = d;
            if (jSONObject != null) {
            }
            map2.put(Header.FIRST_UPDATE_LAUNCH, Integer.valueOf(q.getInstance().checkIsUpdate(String.valueOf(map2.get("update_version_code")))));
            return map2;
        }
        if (map2 == null) {
            map2 = new HashMap<>(4);
            if (th != null) {
                try {
                    map2.put("err_info", ae.getExceptionStack(th));
                    map2.put(Header.PARAMS_ERR, "crash while getting params");
                } catch (Throwable unused) {
                }
            } else {
                map2.put(Header.PARAMS_ERR, "empty params");
            }
        }
        if (!unavailableParams(map2)) {
            try {
                PackageInfo packageInfo = this.f2050a.getPackageManager().getPackageInfo(this.f2050a.getPackageName(), 128);
                map2.put("version_name", packageInfo.versionName);
                map2.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (map2.get("update_version_code") == null) {
                    Object obj = packageInfo.applicationInfo.metaData != null ? packageInfo.applicationInfo.metaData.get("UPDATE_VERSION_CODE") : null;
                    if (obj == null) {
                        obj = map2.get("version_code");
                    }
                    map2.put("update_version_code", obj);
                }
            } catch (Throwable unused2) {
                map2.put("version_name", com.bytedance.crash.util.b.getVersionNameFromBuildConfig(this.f2050a));
                map2.put("version_code", Integer.valueOf(com.bytedance.crash.util.b.getVersionCodeFromBuildConfig(this.f2050a)));
                if (map2.get("update_version_code") == null) {
                    map2.put("update_version_code", map2.get("version_code"));
                }
            }
            if (!map2.containsKey(Header.PARAMS_ERR)) {
                map2.put(Header.PARAMS_ERR, "unavailable params");
            }
        } else {
            try {
                String str = this.f2050a.getPackageManager().getPackageInfo(this.f2050a.getPackageName(), 128).versionName;
                String str2 = (String) Class.forName(this.f2050a.getPackageName() + ".BuildConfig").getDeclaredField("VERSION_NAME").get(null);
                if (str != null && !str.equals(str2)) {
                    map2.put(Header.MANIFEST_VERSION, str);
                }
            } catch (Throwable unused3) {
            }
        }
        map2.putAll(ac.getAllValues());
        jSONObject = d;
        if (jSONObject != null) {
            map2.put("mp_params", jSONObject);
        }
        map2.put(Header.FIRST_UPDATE_LAUNCH, Integer.valueOf(q.getInstance().checkIsUpdate(String.valueOf(map2.get("update_version_code")))));
        return map2;
    }

    public static boolean unavailableParams(Map<String, Object> map) {
        return map == null || map.isEmpty() || !((map.containsKey("app_version") || map.containsKey("version_name")) && map.containsKey("version_code") && map.containsKey("update_version_code"));
    }

    private static String a(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || (obj = map.get(str)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    public ICommonParams getCommonParams() {
        return this.f2051b;
    }

    public String getProcessName() {
        return com.bytedance.crash.util.b.getCurProcessName(this.f2050a);
    }

    public String getDeviceId() {
        try {
            return this.f2051b.getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String getAid() {
        try {
            return String.valueOf(this.f2051b.getCommonParams().get("aid"));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    public String a() {
        try {
            return String.valueOf(this.f2051b.getCommonParams().get("app_version"));
        } catch (Throwable unused) {
            return "";
        }
    }

    public String b() {
        try {
            return String.valueOf(this.f2051b.getCommonParams().get("update_version_code"));
        } catch (Throwable unused) {
            return "";
        }
    }

    public String getSessionId() {
        try {
            return this.f2051b.getSessionId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public long getUserId() {
        try {
            return this.f2051b.getUserId();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
