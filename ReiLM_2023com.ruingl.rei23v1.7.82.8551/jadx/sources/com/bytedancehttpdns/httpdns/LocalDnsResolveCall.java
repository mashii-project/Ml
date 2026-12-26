package com.bytedancehttpdns.httpdns;

import android.os.Bundle;
import android.os.Message;
import com.bytedancehttpdns.httpdns.util.WeakHandler;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class LocalDnsResolveCall implements Callable<Void> {
    public static final int MSG_LOCALDNS_COMPLETED = 1;
    public static final String MSG_LOCALDNS_COMPLETED_HOST_KEY = "localdns_completed_host";
    private final String TAG = "veHttpDns";
    private final String mHost;
    private final HostResolveManager mHostResolveManager;
    private final WeakHandler mHttpDnsHandler;

    public LocalDnsResolveCall(String str, HostResolveManager hostResolveManager, WeakHandler weakHandler) {
        this.mHost = str;
        this.mHostResolveManager = hostResolveManager;
        this.mHttpDnsHandler = weakHandler;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            long currentTimeStamps = HttpDns.getService().getCurrentTimeStamps();
            InetAddress[] allByName = InetAddress.getAllByName(this.mHost);
            long currentTimeStamps2 = HttpDns.getService().getCurrentTimeStamps() - currentTimeStamps;
            for (InetAddress inetAddress : allByName) {
                if (inetAddress instanceof Inet4Address) {
                    arrayList.add(inetAddress.getHostAddress());
                } else if (inetAddress instanceof Inet6Address) {
                    arrayList2.add(inetAddress.getHostAddress());
                }
            }
            if (arrayList.size() > 0 || arrayList2.size() > 0) {
                this.mHostResolveManager.addLocalDnsCache(this.mHost, new DnsRecord(this.mHost, HttpDns.getService().getCurrentTimeStamps(), arrayList, arrayList2, HttpDns.getService().getLocalDnsCacheTTL().get(), currentTimeStamps2, ""));
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        if (!HttpDns.getService().isHttpDnsPrefer()) {
            Message obtain = Message.obtain();
            obtain.obj = this;
            obtain.what = 1;
            Bundle bundle = new Bundle();
            bundle.putString(MSG_LOCALDNS_COMPLETED_HOST_KEY, this.mHost);
            obtain.setData(bundle);
            this.mHttpDnsHandler.sendMessage(obtain);
        }
        this.mHostResolveManager.removeLocalDnsResolvingFuture(this.mHost);
        return null;
    }
}
