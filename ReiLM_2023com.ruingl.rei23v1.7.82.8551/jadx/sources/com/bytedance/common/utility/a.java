package com.bytedance.common.utility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.common.utility.l;

/* compiled from: AppLogNetworkStatusMonitor.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final Context f1683a;

    /* renamed from: c, reason: collision with root package name */
    BroadcastReceiver f1685c;

    /* renamed from: b, reason: collision with root package name */
    boolean f1684b = false;
    l.b d = l.b.MOBILE;

    public a(Context context) {
        this.f1683a = context;
        a();
    }

    private void a() {
        if (!this.f1684b) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.bytedance.common.utility.AppLogNetworkStatusMonitor$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        try {
                            a aVar = a.this;
                            aVar.d = l.getNetworkType(aVar.f1683a);
                        } catch (Exception e) {
                            com.ss.android.common.util.b.e("receive connectivity exception: ", e);
                        }
                    }
                }
            };
            this.f1685c = broadcastReceiver;
            this.f1684b = true;
            try {
                this.f1683a.registerReceiver(broadcastReceiver, intentFilter);
            } catch (Throwable unused) {
            }
        }
        this.d = l.getNetworkType(this.f1683a);
    }

    private void b() {
        if (this.f1684b) {
            this.f1684b = false;
            this.f1683a.unregisterReceiver(this.f1685c);
            this.f1685c = null;
        }
    }

    public void onResume() {
        a();
    }

    public void onPause() {
        b();
    }

    public void onDestroy() {
        b();
    }

    public l.b getNetworkType() {
        return this.d;
    }

    public boolean isWifiOn() {
        return l.b.WIFI == this.d;
    }

    public boolean isNetworkOn() {
        return l.b.NONE != this.d;
    }
}
