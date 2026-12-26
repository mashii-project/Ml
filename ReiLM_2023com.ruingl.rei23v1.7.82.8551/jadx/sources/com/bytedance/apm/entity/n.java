package com.bytedance.apm.entity;

import java.util.List;
import org.json.JSONObject;

/* compiled from: UploadRequest.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private String f817a;

    /* renamed from: b, reason: collision with root package name */
    private String f818b;

    /* renamed from: c, reason: collision with root package name */
    private String f819c;
    private List<String> d;
    private JSONObject e;

    public String getDid() {
        return this.f817a;
    }

    public void setDid(String str) {
        this.f817a = str;
    }

    public String getAid() {
        return this.f818b;
    }

    public void setAid(String str) {
        this.f818b = str;
    }

    public String getProcessName() {
        return this.f819c;
    }

    public void setProcessName(String str) {
        this.f819c = str;
    }

    public List<String> getAlogFiles() {
        return this.d;
    }

    public void setAlogFiles(List<String> list) {
        this.d = list;
    }

    public JSONObject getCommonParams() {
        return this.e;
    }

    public void setCommonParams(JSONObject jSONObject) {
        this.e = jSONObject;
    }
}
