package com.alibaba.sdk.android.httpdns.net;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.j.c;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class HttpDnsNetworkDetector implements HttpDnsSettings.NetworkDetector {
    private static final int IPV4_ONLY = 1;
    private static final int IPV6_ONLY = 2;
    private static final int IP_DUAL_STACK = 3;
    private static final int IP_STACK_UNKNOWN = 0;
    private NetType cache;
    private boolean checkInterface;
    private Context context;
    private boolean disableCache;
    private String hostToCheckNetType;
    private ExecutorService worker;

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: b, reason: collision with root package name */
        private static final HttpDnsNetworkDetector f289b = new HttpDnsNetworkDetector();
    }

    private HttpDnsNetworkDetector() {
        this.worker = c.a("NetType");
        this.checkInterface = true;
        this.hostToCheckNetType = "www.taobao.com";
        this.cache = NetType.none;
        this.disableCache = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NetType detectNetType(Context context) {
        this.context = context.getApplicationContext();
        try {
            Class<?> cls = Class.forName("com.aliyun.ams.ipdetector.Inet64Util");
            if (this.checkInterface) {
                int intValue = ((Integer) cls.getMethod("getIpStack", Context.class).invoke(null, context)).intValue();
                return intValue == 3 ? NetType.both : intValue == 1 ? NetType.v4 : intValue == 2 ? NetType.v6 : NetType.none;
            }
            int intValue2 = ((Integer) cls.getMethod("getIpStackCheckLocal", Context.class).invoke(null, context)).intValue();
            if (HttpDnsLog.e()) {
                HttpDnsLog.d("ipdetector type is " + intValue2);
            }
            if (intValue2 != 3) {
                return intValue2 == 1 ? NetType.v4 : intValue2 == 2 ? NetType.v6 : NetType.none;
            }
            NetType netTypeByHost = getNetTypeByHost();
            return netTypeByHost == NetType.v4 ? netTypeByHost : NetType.both;
        } catch (Throwable unused) {
            if (HttpDnsLog.e()) {
                HttpDnsLog.i("ipdetector not exist.");
            }
            return getNetTypeByHost();
        }
    }

    public static HttpDnsNetworkDetector getInstance() {
        return a.f289b;
    }

    private static int getIpStackByHost(String str) {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            int i = 0;
            for (int i2 = 0; i2 < allByName.length; i2++) {
                if (allByName[i2] instanceof Inet4Address) {
                    i |= 1;
                } else if (allByName[i2] instanceof Inet6Address) {
                    i |= 2;
                }
            }
            return i;
        } catch (UnknownHostException unused) {
            return 0;
        }
    }

    private NetType getNetTypeByHost() {
        int ipStackByHost = getIpStackByHost(this.hostToCheckNetType);
        return ipStackByHost == 3 ? NetType.both : ipStackByHost == 1 ? NetType.v4 : ipStackByHost == 2 ? NetType.v6 : NetType.none;
    }

    public void cleanCache(boolean z) {
        if (this.disableCache) {
            return;
        }
        this.cache = NetType.none;
        if (!z || this.context == null) {
            return;
        }
        this.worker.execute(new Runnable() { // from class: com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector.1
            @Override // java.lang.Runnable
            public void run() {
                if (HttpDnsNetworkDetector.this.context != null) {
                    HttpDnsNetworkDetector httpDnsNetworkDetector = HttpDnsNetworkDetector.this;
                    httpDnsNetworkDetector.cache = httpDnsNetworkDetector.detectNetType(httpDnsNetworkDetector.context);
                }
            }
        });
    }

    public void disableCache(boolean z) {
        this.disableCache = z;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsSettings.NetworkDetector
    public NetType getNetType(Context context) {
        if (this.disableCache) {
            NetType detectNetType = detectNetType(context);
            if (HttpDnsLog.e()) {
                HttpDnsLog.d("ipdetector type is " + detectNetType.name());
            }
            return detectNetType;
        }
        if (this.cache != NetType.none) {
            return this.cache;
        }
        this.cache = detectNetType(context);
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("ipdetector type is " + this.cache.name());
        }
        return this.cache;
    }

    public void setCheckInterface(boolean z) {
        this.checkInterface = z;
    }

    public void setHostToCheckNetType(String str) {
        this.hostToCheckNetType = str;
    }
}
