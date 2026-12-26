package com.bytedance.apm;

import java.util.Map;
import org.json.JSONObject;

/* compiled from: CommonParams.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private int f823a;

    /* renamed from: b, reason: collision with root package name */
    private String f824b;

    /* renamed from: c, reason: collision with root package name */
    private String f825c;
    private String d;
    private int e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private int f826g;
    private int h;
    private String i;
    private String j;
    private JSONObject k;
    private JSONObject l;
    private Map<String, String> m;

    public int getAid() {
        return this.f823a;
    }

    public void setAid(int i) {
        this.f823a = i;
    }

    public String getDeviceId() {
        return this.f824b;
    }

    public void setDeviceId(String str) {
        this.f824b = str;
    }

    public long getUid() {
        if (c.getDynamicParams() != null) {
            return c.getDynamicParams().getUid();
        }
        return 0L;
    }

    public String getSession() {
        if (c.getDynamicParams() != null) {
            return c.getDynamicParams().getSessionId();
        }
        return null;
    }

    public String getProcessName() {
        return this.f825c;
    }

    public void setProcessName(String str) {
        this.f825c = str;
    }

    public String getChannel() {
        return this.d;
    }

    public void setChannel(String str) {
        this.d = str;
    }

    public int getUpdateVersionCode() {
        return this.e;
    }

    public void setUpdateVersionCode(int i) {
        this.e = i;
    }

    public String getVersionName() {
        return this.f;
    }

    public void setVersionName(String str) {
        this.f = str;
    }

    public int getManifestVersionCode() {
        return this.f826g;
    }

    public void setManifestVersionCode(int i) {
        this.f826g = i;
    }

    public int getVersionCode() {
        return this.h;
    }

    public void setVersionCode(int i) {
        this.h = i;
    }

    public String getAppVersion() {
        return this.i;
    }

    public void setAppVersion(String str) {
        this.i = str;
    }

    public String getReleaseBuild() {
        return this.j;
    }

    public void setReleaseBuild(String str) {
        this.j = str;
    }

    public JSONObject getDynamicHeaderExtras() {
        return this.k;
    }

    public void setDynamicHeaderExtras(JSONObject jSONObject) {
        this.k = jSONObject;
    }

    public JSONObject getStaticHeaderExtras() {
        return this.l;
    }

    public void setStaticHeaderExtras(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public Map<String, String> getParamExtras() {
        return this.m;
    }

    public void setParamExtras(Map<String, String> map) {
        this.m = map;
    }
}
