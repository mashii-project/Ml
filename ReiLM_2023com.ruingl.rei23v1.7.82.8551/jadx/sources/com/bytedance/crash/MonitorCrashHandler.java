package com.bytedance.crash;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.crash.entity.c;
import com.bytedance.crash.runtime.task.b;
import com.bytedance.crash.upload.n;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.y;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MonitorCrashHandler {

    /* renamed from: b, reason: collision with root package name */
    private static MonitorCrash f1799b;

    /* renamed from: a, reason: collision with root package name */
    protected MonitorCrash f1800a;

    public boolean manuelUpload() {
        return false;
    }

    private MonitorCrashHandler(MonitorCrash monitorCrash) {
        this.f1800a = monitorCrash;
        c.register(this);
        b.updateWhenChange();
        n.checkAndUpdateConfigAsync(0L);
    }

    public boolean checkToken(Object obj) {
        return this.f1800a == obj;
    }

    public static MonitorCrash getAppCrash() {
        return f1799b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, final MonitorCrash monitorCrash) {
        MonitorCrashHandler monitorCrashHandler = new MonitorCrashHandler(monitorCrash);
        f1799b = monitorCrash;
        NpthBus.a((Application) context.getApplicationContext(), context, new ICommonParams() { // from class: com.bytedance.crash.MonitorCrashHandler.1
            @Override // com.bytedance.crash.ICommonParams
            public List<String> getPatchInfo() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public Map<String, Integer> getPluginInfo() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public String getSessionId() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public Map<String, Object> getCommonParams() {
                return q.toMap(MonitorCrashHandler.this.a());
            }

            @Override // com.bytedance.crash.ICommonParams
            public String getDeviceId() {
                return monitorCrash.mConfig.mDeviceId;
            }

            @Override // com.bytedance.crash.ICommonParams
            public long getUserId() {
                return monitorCrash.mConfig.mUID;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(MonitorCrash monitorCrash) {
        new MonitorCrashHandler(monitorCrash);
    }

    public JSONArray acceptJavaCrash(StackTraceElement[] stackTraceElementArr, Throwable th) {
        if (this.f1800a.mConfig.mPackageName == null) {
            return new JSONArray().put(new ae.a(0, stackTraceElementArr.length).toJson());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        return ae.getMatchLines(stackTraceElementArr, this.f1800a.mConfig.mPackageName);
    }

    public JSONArray acceptAnr(String[] strArr) {
        if (this.f1800a.config().mPackageName == null) {
            return new JSONArray().put(new ae.a(0, strArr.length).toJson());
        }
        return ae.getMatchLines(strArr, this.f1800a.mConfig.mPackageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f1800a.mConfig.mPackageName == null) {
                Context applicationContext = NpthBus.getApplicationContext();
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 128);
                if (packageInfo != null) {
                    if (this.f1800a.mConfig.mVersionInt == -1) {
                        this.f1800a.mConfig.mVersionInt = packageInfo.versionCode;
                    }
                    if (this.f1800a.mConfig.mVersionStr == null) {
                        this.f1800a.mConfig.mVersionStr = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(this.f1800a.mConfig.mDeviceId)) {
            this.f1800a.mConfig.mDeviceId = NpthBus.getSettingManager().getDeviceId();
        }
        try {
            jSONObject.put("aid", String.valueOf(this.f1800a.mConfig.mAid));
            jSONObject.put("update_version_code", this.f1800a.mConfig.mVersionInt);
            jSONObject.put("version_code", this.f1800a.mConfig.mVersionInt);
            jSONObject.put("app_version", this.f1800a.mConfig.mVersionStr);
            jSONObject.put("channel", this.f1800a.mConfig.mChannel);
            jSONObject.put("package", this.f1800a.mConfig.mPackageName);
            jSONObject.put("device_id", this.f1800a.mConfig.mDeviceId);
            jSONObject.put("user_id", this.f1800a.mConfig.mUID);
            jSONObject.put("os", Constants.ANDROID);
            if (this.f1800a.mConfig.mSoList != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : this.f1800a.mConfig.mSoList) {
                    jSONArray.put(str);
                }
                jSONObject.put("so_list", jSONArray);
            }
            jSONObject.put("single_upload", manuelUpload() ? 1 : 0);
        } catch (JSONException e) {
            y.e(e);
        }
        return jSONObject;
    }

    private JSONObject a(CrashType crashType) {
        Map<? extends String, ? extends String> userData;
        if (this.f1800a.mCustomData == null || (userData = this.f1800a.mCustomData.getUserData(crashType)) == null) {
            return null;
        }
        return new JSONObject(userData);
    }

    private JSONObject b(CrashType crashType) {
        return new JSONObject(this.f1800a.mTagMap);
    }

    public String getAid() {
        return this.f1800a.mConfig.mAid;
    }

    public JSONObject getData(CrashType crashType, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", a());
            if (crashType != null) {
                jSONObject.put("custom", a(crashType));
                jSONObject.put("filters", b(crashType));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public JSONObject getOnlyAidData(CrashType crashType) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", a());
            if (crashType != null) {
                jSONObject.put("custom", a(crashType));
                jSONObject.put("filters", b(crashType));
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public JSONObject getData(CrashType crashType) {
        return getData(crashType, null);
    }

    public JSONObject getHeader() {
        return a();
    }
}
