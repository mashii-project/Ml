package com.alibaba.sdk.android.httpdns.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import com.alibaba.sdk.android.httpdns.j.c;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.bytedance.apm.constant.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class a {
    private Context context;
    private ArrayList<b> e;
    private String i;
    private ExecutorService worker;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alibaba.sdk.android.httpdns.net.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0039a {

        /* renamed from: b, reason: collision with root package name */
        private static final a f292b = new a();
    }

    /* loaded from: classes.dex */
    public interface b {
        void g(String str);
    }

    private a() {
        this.i = "None_Network";
        this.e = new ArrayList<>();
        this.worker = c.a(p.SETTING_NETWORK);
    }

    private static int a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    public static a a() {
        return C0039a.f292b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(Context context) {
        try {
            return a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        } catch (Throwable th) {
            HttpDnsLog.w("check network info permission fail", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                String typeName = activeNetworkInfo.getTypeName();
                if (HttpDnsLog.e()) {
                    HttpDnsLog.d("[detectCurrentNetwork] - Network name:" + typeName + " subType name: " + activeNetworkInfo.getSubtypeName());
                }
                return typeName == null ? "None_Network" : typeName;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "None_Network";
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m47a(Context context) {
        if (context == null) {
            throw new IllegalStateException("Context can't be null");
        }
        if (this.context != null) {
            return;
        }
        this.context = context.getApplicationContext();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.alibaba.sdk.android.httpdns.net.a.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(final Context context2, final Intent intent) {
                try {
                    a.this.worker.execute(new Runnable() { // from class: com.alibaba.sdk.android.httpdns.net.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (!isInitialStickyBroadcast() && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && a.a(context2)) {
                                    String g2 = a.this.g();
                                    HttpDnsNetworkDetector.getInstance().cleanCache(!g2.equals("None_Network"));
                                    if (!g2.equals("None_Network") && !g2.equalsIgnoreCase(a.this.i)) {
                                        Iterator it = a.this.e.iterator();
                                        while (it.hasNext()) {
                                            ((b) it.next()).g(g2);
                                        }
                                    }
                                    if (g2.equals("None_Network")) {
                                        return;
                                    }
                                    a.this.i = g2;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                } catch (Exception unused) {
                }
            }
        };
        try {
            if (a(this.context)) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                this.context.registerReceiver(broadcastReceiver, intentFilter);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(b bVar) {
        this.e.add(bVar);
    }
}
