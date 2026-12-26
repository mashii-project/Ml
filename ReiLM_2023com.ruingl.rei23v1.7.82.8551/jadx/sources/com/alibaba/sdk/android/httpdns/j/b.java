package com.alibaba.sdk.android.httpdns.j;

import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.e.r;
import java.util.HashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HTTPDNSResult f286a;

    /* renamed from: a, reason: collision with other field name */
    public static final r f58a;

    /* renamed from: a, reason: collision with other field name */
    public static final Exception f59a;
    public static final int[] i = null;
    public static final String[] j;
    public static final HashMap<String, String> l;

    static {
        String[] strArr = new String[0];
        j = strArr;
        HashMap<String, String> hashMap = new HashMap<>();
        l = hashMap;
        f286a = new HTTPDNSResult("", strArr, strArr, hashMap, false, false);
        f58a = new r("sniff too often");
        f59a = new Exception("region not match");
    }
}
