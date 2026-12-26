package com.alibaba.sdk.android.httpdns.g;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.just.agentweb.DefaultWebClient;

/* loaded from: classes.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    private RequestIpType f274c;
    private String d;
    private String j;
    private String k;
    private int port;
    private int timeout;

    public d(String str, String str2, int i, String str3, int i2, RequestIpType requestIpType) {
        this.d = DefaultWebClient.HTTP_SCHEME;
        this.timeout = 15000;
        this.f274c = RequestIpType.v4;
        this.d = str;
        this.j = str2;
        this.port = i;
        this.k = str3;
        this.timeout = i2;
        this.f274c = requestIpType;
    }

    public RequestIpType b() {
        return this.f274c;
    }

    public String d() {
        return this.d;
    }

    public int getPort() {
        return this.port;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public String h() {
        return this.j;
    }

    public String i() {
        StringBuilder sb;
        String str;
        if (this.f274c == RequestIpType.v6) {
            sb = new StringBuilder();
            sb.append(this.d);
            sb.append("[");
            sb.append(this.j);
            str = "]:";
        } else {
            sb = new StringBuilder();
            sb.append(this.d);
            sb.append(this.j);
            str = ":";
        }
        sb.append(str);
        sb.append(this.port);
        sb.append(this.k);
        return sb.toString();
    }

    public void j(String str) {
        this.j = str;
    }

    public void setPort(int i) {
        this.port = i;
    }
}
