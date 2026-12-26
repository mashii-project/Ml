package com.bytedance.framwork.core.sdklib.model;

/* compiled from: LocalLog.java */
/* loaded from: classes.dex */
public class a {
    public String aid;
    public long createTime;
    public String data;
    public long id;
    public String type;
    public String type2;

    public a() {
    }

    public a(long j, String str) {
        this.id = j;
        this.data = str;
    }

    public a(long j, String str, String str2) {
        this.id = j;
        this.aid = str;
        this.data = str2;
    }

    public a(String str, String str2, String str3, String str4, long j) {
        this.aid = str;
        this.type = str2;
        this.type2 = str3;
        this.data = str4;
        this.createTime = j;
    }

    public a setAid(String str) {
        this.aid = str;
        return this;
    }

    public a setId(long j) {
        this.id = j;
        return this;
    }

    public a setType(String str) {
        this.type = str;
        return this;
    }

    public a setType2(String str) {
        this.type2 = str;
        return this;
    }

    public a setData(String str) {
        this.data = str;
        return this;
    }

    public a setTimestamp(long j) {
        this.createTime = j;
        return this;
    }

    public static a newLocalLog(String str) {
        return new a().setType(str);
    }

    public String toString() {
        return "LocalLog{id=" + this.id + ", aid=" + this.aid + ", type='" + this.type + "', type2='" + this.type2 + "', data='" + this.data + "', createTime=" + this.createTime + '}';
    }
}
