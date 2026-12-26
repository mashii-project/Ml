package com.bytedance.crash;

import com.bytedance.crash.runtime.task.b;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.t;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppDataCenter extends t<CrashType, AttachUserData> {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, String> f1792a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private ICrashFilter f1793b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            addMulti(attachUserData, CrashType.ANR, CrashType.LAUNCH, CrashType.JAVA, CrashType.DART, CrashType.GAME, CrashType.NATIVE, CrashType.CUSTOM_JAVA);
        } else {
            add(crashType, attachUserData);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            removeAll(attachUserData);
        } else {
            removeInList(crashType, attachUserData);
        }
    }

    public List<AttachUserData> getAttachUserData(CrashType crashType) {
        return getList(crashType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Map<? extends String, ? extends String> map) {
        this.f1792a.putAll(map);
        b.updateWhenChange();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        if (str2 == null) {
            this.f1792a.remove(str);
        } else {
            this.f1792a.put(str, str2);
        }
        b.updateWhenChange();
    }

    public Map<String, String> getTagMap() {
        return this.f1792a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ICrashFilter iCrashFilter) {
        this.f1793b = iCrashFilter;
    }

    public ICrashFilter getCrashFilter() {
        return this.f1793b;
    }

    public void a(JSONObject jSONObject) {
        Map<String, Object> paramsMap = NpthBus.getCommonParams().getParamsMap();
        if (paramsMap == null || jSONObject == null) {
            return;
        }
        try {
            String stringFromParent = q.getStringFromParent(jSONObject, "filters", "plugin_version");
            if ((stringFromParent == null || stringFromParent == "") && paramsMap.containsKey("tv_plugin_version")) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "plugin_version", paramsMap.get("tv_plugin_version"));
            }
        } catch (Throwable unused) {
        }
    }
}
