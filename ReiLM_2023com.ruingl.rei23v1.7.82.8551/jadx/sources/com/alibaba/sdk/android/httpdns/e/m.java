package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m {

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<a> f256c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: b, reason: collision with root package name */
        private RequestIpType f257b;
        private String host;
        private String[] ips;
        private int ttl;

        public a(String str, RequestIpType requestIpType, String[] strArr, int i) {
            this.host = str;
            this.f257b = requestIpType;
            this.ips = strArr;
            if (i <= 0) {
                this.ttl = 60;
            } else {
                this.ttl = i;
            }
        }

        public int a() {
            return this.ttl;
        }

        /* renamed from: a, reason: collision with other method in class */
        public RequestIpType m32a() {
            return this.f257b;
        }

        public String getHost() {
            return this.host;
        }

        public String[] getIps() {
            return this.ips;
        }
    }

    public m(ArrayList<a> arrayList) {
        this.f256c = arrayList;
    }

    public static m a(String str) {
        String[] strArr;
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has("dns")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("dns");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String string = jSONObject2.getString("host");
            int i2 = jSONObject2.getInt("type");
            int i3 = jSONObject2.getInt("ttl");
            if (jSONObject2.has("ips")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("ips");
                int length = jSONArray2.length();
                strArr = new String[length];
                for (int i4 = 0; i4 < length; i4++) {
                    strArr[i4] = jSONArray2.getString(i4);
                }
            } else {
                strArr = null;
            }
            a aVar = i2 == 1 ? new a(string, RequestIpType.v4, strArr, i3) : i2 == 28 ? new a(string, RequestIpType.v6, strArr, i3) : null;
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return new m(arrayList);
    }

    public static m a(List<String> list, RequestIpType requestIpType, int i) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                arrayList.add(new a(str, RequestIpType.v4, null, i));
            }
            if (requestIpType == RequestIpType.v6 || requestIpType == RequestIpType.both) {
                arrayList.add(new a(str, RequestIpType.v6, null, i));
            }
        }
        return new m(arrayList);
    }

    public List<a> getItems() {
        return this.f256c;
    }
}
