package com.alibaba.sdk.android.httpdns.probe;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private IPProbeItem f298a;

    /* renamed from: a, reason: collision with other field name */
    private a f64a;

    /* renamed from: b, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.probe.a f299b;
    private String host;
    private String[] ips;

    /* loaded from: classes.dex */
    public interface a {
        Socket a();
    }

    public c(a aVar, String str, String[] strArr, IPProbeItem iPProbeItem, com.alibaba.sdk.android.httpdns.probe.a aVar2) {
        this.f64a = aVar;
        this.host = str;
        this.ips = strArr;
        this.f298a = iPProbeItem;
        this.f299b = aVar2;
    }

    private int a(String str, int i) {
        long j;
        Socket a2 = this.f64a.a();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            a2.connect(new InetSocketAddress(str, i), 5000);
            j = System.currentTimeMillis();
        } catch (IOException e) {
            e.printStackTrace();
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) (j - currentTimeMillis);
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] strArr;
        int[] iArr = new int[this.ips.length];
        int i = 0;
        while (true) {
            strArr = this.ips;
            if (i >= strArr.length) {
                break;
            }
            iArr[i] = a(strArr[i], this.f298a.getPort());
            i++;
        }
        String[] a2 = com.alibaba.sdk.android.httpdns.j.a.a(strArr, iArr);
        com.alibaba.sdk.android.httpdns.probe.a aVar = this.f299b;
        if (aVar != null) {
            aVar.a(this.host, a2);
        }
    }
}
