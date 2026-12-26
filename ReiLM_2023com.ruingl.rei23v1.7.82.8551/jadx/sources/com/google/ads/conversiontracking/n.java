package com.google.ads.conversiontracking;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes2.dex */
public class n implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    boolean f2881a = false;

    /* renamed from: b, reason: collision with root package name */
    private final BlockingQueue<IBinder> f2882b = new LinkedBlockingQueue();

    public IBinder a() throws InterruptedException {
        if (this.f2881a) {
            throw new IllegalStateException();
        }
        this.f2881a = true;
        return this.f2882b.take();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f2882b.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
