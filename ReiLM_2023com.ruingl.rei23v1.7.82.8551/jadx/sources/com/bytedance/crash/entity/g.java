package com.bytedance.crash.entity;

import java.util.List;
import org.json.JSONObject;

/* compiled from: UploadRequest.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private String f1899a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f1900b;

    /* renamed from: c, reason: collision with root package name */
    private String f1901c;
    private boolean d;
    private String e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private String f1902g;
    private List<String> h;

    public String getUploadUrl() {
        return this.f1899a;
    }

    public void setUploadUrl(String str) {
        this.f1899a = str;
    }

    public JSONObject getUploadBody() {
        return this.f1900b;
    }

    public void setUploadBody(JSONObject jSONObject) {
        this.f1900b = jSONObject;
    }

    public String getDumpFilePath() {
        return this.f1901c;
    }

    public void setDumpFilePath(String str) {
        this.f1901c = str;
    }

    public boolean isEncrypt() {
        return this.d;
    }

    public void setEncrypt(boolean z) {
        this.d = z;
    }

    public String getDid() {
        return this.e;
    }

    public void setDid(String str) {
        this.e = str;
    }

    public String getAid() {
        return this.f;
    }

    public void setAid(String str) {
        this.f = str;
    }

    public String getProcessName() {
        return this.f1902g;
    }

    public void setProcessName(String str) {
        this.f1902g = str;
    }

    public List<String> getAlogFiles() {
        return this.h;
    }

    public void setAlogFiles(List<String> list) {
        this.h = list;
    }
}
