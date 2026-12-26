package com.alibaba.sdk.android.httpdns.h;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g {
    private String[] e;
    private int[] f;
    private int[] h;
    private String[] i;
    private boolean j;

    public g(boolean z, String[] strArr, String[] strArr2, int[] iArr, int[] iArr2) {
        this.j = z;
        this.e = strArr;
        this.i = strArr2;
        this.f = iArr;
        this.h = iArr2;
    }

    public static g a(String str) {
        String[] strArr;
        String[] strArr2;
        int[] iArr;
        int[] iArr2;
        JSONObject jSONObject = new JSONObject(str);
        boolean equals = jSONObject.has("service_status") ? true ^ jSONObject.optString("service_status").equals("disable") : true;
        if (jSONObject.has("service_ip")) {
            JSONArray jSONArray = jSONObject.getJSONArray("service_ip");
            int length = jSONArray.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = jSONArray.getString(i);
            }
        } else {
            strArr = null;
        }
        if (jSONObject.has("service_ipv6")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("service_ipv6");
            int length2 = jSONArray2.length();
            strArr2 = new String[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                strArr2[i2] = jSONArray2.getString(i2);
            }
        } else {
            strArr2 = null;
        }
        if (jSONObject.has("service_ip_port")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("service_ip_port");
            int length3 = jSONArray3.length();
            iArr = new int[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                iArr[i3] = jSONArray3.optInt(i3);
            }
        } else {
            iArr = null;
        }
        if (jSONObject.has("service_ipv6_port")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("service_ipv6_port");
            int length4 = jSONArray4.length();
            int[] iArr3 = new int[length4];
            for (int i4 = 0; i4 < length4; i4++) {
                iArr3[i4] = jSONArray4.optInt(i4);
            }
            iArr2 = iArr3;
        } else {
            iArr2 = null;
        }
        return new g(equals, strArr, strArr2, iArr, iArr2);
    }

    public String[] a() {
        return this.e;
    }

    public int[] b() {
        return this.f;
    }

    public int[] d() {
        return this.h;
    }

    public String[] e() {
        return this.i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.j == gVar.j && Arrays.equals(this.e, gVar.e) && Arrays.equals(this.i, gVar.i) && Arrays.equals(this.f, gVar.f) && Arrays.equals(this.h, gVar.h);
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(new Object[]{Boolean.valueOf(this.j)}) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.i)) * 31) + Arrays.hashCode(this.f)) * 31) + Arrays.hashCode(this.h);
    }

    public boolean i() {
        return this.j;
    }

    public String toString() {
        return "UpdateServerResponse{enable=" + this.j + ", serverIps=" + Arrays.toString(this.e) + ", serverIpv6s=" + Arrays.toString(this.i) + ", serverPorts=" + Arrays.toString(this.f) + ", serverIpv6Ports=" + Arrays.toString(this.h) + '}';
    }
}
