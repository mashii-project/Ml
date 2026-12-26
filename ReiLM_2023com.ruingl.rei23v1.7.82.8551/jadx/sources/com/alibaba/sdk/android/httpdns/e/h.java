package com.alibaba.sdk.android.httpdns.e;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private String f231a;

    /* renamed from: g, reason: collision with root package name */
    private String[] f232g;
    private String hostName;
    private String[] ips;
    private int ttl;

    public h(String str, String[] strArr, String[] strArr2, int i, String str2) {
        this.hostName = str;
        if (strArr != null) {
            this.ips = strArr;
        } else {
            this.ips = new String[0];
        }
        if (strArr2 != null) {
            this.f232g = strArr2;
        } else {
            this.f232g = new String[0];
        }
        if (i > 0) {
            this.ttl = i;
        } else {
            this.ttl = 60;
        }
        this.f231a = str2;
    }

    public static h a(String str) {
        String[] strArr;
        String[] strArr2;
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("host");
        String str2 = null;
        try {
            if (jSONObject.has("ips")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("ips");
                int length = jSONArray2.length();
                strArr2 = new String[length];
                for (int i = 0; i < length; i++) {
                    try {
                        strArr2[i] = jSONArray2.getString(i);
                    } catch (Exception e) {
                        e = e;
                        strArr = null;
                        e.printStackTrace();
                        return new h(string, strArr2, strArr, jSONObject.getInt("ttl"), str2);
                    }
                }
            } else {
                strArr2 = null;
            }
            if (!jSONObject.has("ipsv6") || (jSONArray = jSONObject.getJSONArray("ipsv6")) == null || jSONArray.length() == 0) {
                strArr = null;
            } else {
                strArr = new String[jSONArray.length()];
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        strArr[i2] = jSONArray.getString(i2);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        return new h(string, strArr2, strArr, jSONObject.getInt("ttl"), str2);
                    }
                }
            }
            if (jSONObject.has("extra")) {
                str2 = jSONObject.getString("extra");
            }
        } catch (Exception e3) {
            e = e3;
            strArr = null;
            strArr2 = null;
        }
        return new h(string, strArr2, strArr, jSONObject.getInt("ttl"), str2);
    }

    public static h a(String str, int i) {
        return new h(str, null, null, i, null);
    }

    public int a() {
        return this.ttl;
    }

    public String[] c() {
        return this.f232g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.ttl == hVar.ttl && this.hostName.equals(hVar.hostName) && Arrays.equals(this.ips, hVar.ips) && Arrays.equals(this.f232g, hVar.f232g) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f231a, hVar.f231a);
    }

    public String f() {
        return this.f231a;
    }

    public String[] getIps() {
        return this.ips;
    }

    public int hashCode() {
        return (((Arrays.hashCode(new Object[]{this.hostName, Integer.valueOf(this.ttl), this.f231a}) * 31) + Arrays.hashCode(this.ips)) * 31) + Arrays.hashCode(this.f232g);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("host: ");
        sb.append(this.hostName);
        sb.append(" ip cnt: ");
        String[] strArr = this.ips;
        sb.append(strArr != null ? strArr.length : 0);
        sb.append(" ttl: ");
        sb.append(this.ttl);
        String sb2 = sb.toString();
        if (this.ips != null) {
            for (int i = 0; i < this.ips.length; i++) {
                sb2 = sb2 + "\n ip: " + this.ips[i];
            }
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        sb3.append("\n ipv6 cnt: ");
        String[] strArr2 = this.f232g;
        sb3.append(strArr2 != null ? strArr2.length : 0);
        String sb4 = sb3.toString();
        if (this.f232g != null) {
            for (int i2 = 0; i2 < this.f232g.length; i2++) {
                sb4 = sb4 + "\n ipv6: " + this.f232g[i2];
            }
        }
        return sb4 + "\n extra: " + this.f231a;
    }
}
