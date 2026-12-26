package com.alibaba.sdk.android.httpdns.a;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f188a;

    /* renamed from: b, reason: collision with root package name */
    private String f189b;
    private String host;
    private String[] ips;
    private long queryTime;
    private String region;
    private int ttl;
    private int type;
    private long id = -1;
    private boolean fromDB = false;

    public static a a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i) {
        a aVar = new a();
        aVar.region = str;
        aVar.host = str2;
        aVar.type = requestIpType.ordinal();
        aVar.ips = strArr;
        aVar.ttl = i;
        aVar.queryTime = System.currentTimeMillis();
        aVar.f188a = str3;
        aVar.f189b = str4;
        return aVar;
    }

    public int a() {
        return this.ttl;
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m7a() {
        return this.queryTime;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m8a() {
        return this.f189b;
    }

    public void a(int i) {
        this.ttl = i;
    }

    public void a(long j) {
        this.queryTime = j;
    }

    public void a(String str) {
        this.f188a = str;
    }

    public void a(boolean z) {
        this.fromDB = z;
    }

    public void a(String[] strArr) {
        this.ips = strArr;
    }

    public void b(long j) {
        this.id = j;
    }

    public void b(String str) {
        this.f189b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.id == aVar.id && this.type == aVar.type && this.ttl == aVar.ttl && this.queryTime == aVar.queryTime && this.region.equals(aVar.region) && this.host.equals(aVar.host) && Arrays.equals(this.ips, aVar.ips) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f188a, aVar.f188a) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f189b, aVar.f189b);
    }

    public String getExtra() {
        return this.f188a;
    }

    public String getHost() {
        return this.host;
    }

    public long getId() {
        return this.id;
    }

    public String[] getIps() {
        return this.ips;
    }

    public String getRegion() {
        return this.region;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return (Arrays.hashCode(new Object[]{Long.valueOf(this.id), this.region, this.host, Integer.valueOf(this.type), Integer.valueOf(this.ttl), Long.valueOf(this.queryTime), this.f188a, this.f189b}) * 31) + Arrays.hashCode(this.ips);
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.queryTime + ((long) (this.ttl * 1000));
    }

    public boolean isFromDB() {
        return this.fromDB;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "HostRecord{id=" + this.id + ", region='" + this.region + "', host='" + this.host + "', ips=" + Arrays.toString(this.ips) + ", type=" + this.type + ", ttl=" + this.ttl + ", queryTime=" + this.queryTime + ", extra='" + this.f188a + "', cacheKey='" + this.f189b + "', fromDB=" + this.fromDB + '}';
    }
}
