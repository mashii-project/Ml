package com.alibaba.sdk.android.httpdns;

import com.alibaba.sdk.android.httpdns.j.b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class HTTPDNSResult {
    Map<String, String> extra;
    boolean fromDB;
    String host;
    String[] ips;
    String[] ipv6s;
    long queryTime;
    int ttl;

    public HTTPDNSResult(String str) {
        this.fromDB = false;
        this.host = str;
        this.ips = b.j;
        this.ipv6s = b.j;
        this.extra = b.l;
        this.queryTime = 0L;
        this.ttl = 0;
        this.fromDB = false;
    }

    public HTTPDNSResult(String str, String[] strArr, String[] strArr2, Map<String, String> map, boolean z, boolean z2) {
        this.fromDB = false;
        this.host = str;
        this.ips = strArr;
        this.ipv6s = strArr2;
        this.extra = map;
        this.queryTime = System.currentTimeMillis();
        this.ttl = 60;
        this.fromDB = z2;
    }

    public static HTTPDNSResult empty(String str) {
        return new HTTPDNSResult(str, new String[0], new String[0], new HashMap(), false, false);
    }

    public Map<String, String> getExtras() {
        return this.extra;
    }

    public String getHost() {
        return this.host;
    }

    public String[] getIps() {
        return this.ips;
    }

    public String[] getIpv6s() {
        return this.ipv6s;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.queryTime + ((long) (this.ttl * 1000));
    }

    public boolean isFromDB() {
        return this.fromDB;
    }

    public String toString() {
        return "host:" + this.host + ", ips:" + Arrays.toString(this.ips) + ", ipv6s:" + Arrays.toString(this.ipv6s) + ", extras:" + this.extra + ", expired:" + isExpired() + ", fromDB:" + this.fromDB;
    }

    public void update(com.alibaba.sdk.android.httpdns.a.a aVar) {
        if (aVar.getHost().equals(this.host)) {
            if (aVar.getType() == RequestIpType.v4.ordinal()) {
                this.ips = aVar.getIps();
            } else if (aVar.getType() == RequestIpType.v6.ordinal()) {
                this.ipv6s = aVar.getIps();
            }
            this.extra = com.alibaba.sdk.android.httpdns.j.a.a(aVar.getExtra());
            this.queryTime = aVar.m7a();
            this.ttl = aVar.a();
            this.fromDB = aVar.isFromDB();
        }
    }

    public void update(List<com.alibaba.sdk.android.httpdns.a.a> list) {
        long currentTimeMillis = System.currentTimeMillis();
        String str = null;
        int i = Integer.MAX_VALUE;
        boolean z = false;
        for (com.alibaba.sdk.android.httpdns.a.a aVar : list) {
            if (aVar.getHost().equals(this.host)) {
                if (aVar.getType() == RequestIpType.v4.ordinal()) {
                    this.ips = aVar.getIps();
                } else if (aVar.getType() == RequestIpType.v6.ordinal()) {
                    this.ipv6s = aVar.getIps();
                }
                if (aVar.getExtra() != null && !aVar.getExtra().isEmpty()) {
                    str = aVar.getExtra();
                }
                if (currentTimeMillis > aVar.m7a()) {
                    currentTimeMillis = aVar.m7a();
                }
                if (i > aVar.a()) {
                    i = aVar.a();
                }
                z |= aVar.isFromDB();
            }
        }
        this.extra = com.alibaba.sdk.android.httpdns.j.a.a(str);
        this.queryTime = currentTimeMillis;
        this.ttl = i;
        this.fromDB = z;
    }
}
