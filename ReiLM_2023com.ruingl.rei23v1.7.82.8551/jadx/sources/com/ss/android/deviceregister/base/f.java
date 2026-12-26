package com.ss.android.deviceregister.base;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;

/* compiled from: ServiceBlockBinder.java */
/* loaded from: classes3.dex */
final class f<SERVICE, RESULT> {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f3707a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    private final Intent f3708b;

    /* renamed from: c, reason: collision with root package name */
    private final b<SERVICE, RESULT> f3709c;
    private final Context d;

    /* compiled from: ServiceBlockBinder.java */
    /* loaded from: classes3.dex */
    interface b<T, RESULT> {
        T asInterface(IBinder iBinder);

        RESULT fetchResult(T t);
    }

    f(Context context, Intent intent, b<SERVICE, RESULT> bVar) {
        this.d = context;
        this.f3708b = intent;
        this.f3709c = bVar;
    }

    RESULT a() {
        f<SERVICE, RESULT>.a aVar;
        try {
            aVar = new a(this.f3707a, this.f3709c);
            this.d.bindService(this.f3708b, aVar, 1);
            this.f3707a.await();
            try {
                return this.f3709c.fetchResult(aVar.f3710a);
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    a(aVar);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            aVar = null;
        }
    }

    private void a(f<SERVICE, RESULT>.a aVar) {
        if (aVar != null) {
            try {
                this.d.unbindService(aVar);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: ServiceBlockBinder.java */
    /* loaded from: classes3.dex */
    class a implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        SERVICE f3710a;

        /* renamed from: c, reason: collision with root package name */
        private final CountDownLatch f3712c;
        private final b<SERVICE, RESULT> d;

        a(CountDownLatch countDownLatch, b<SERVICE, RESULT> bVar) {
            this.f3712c = countDownLatch;
            this.d = bVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.ss.android.common.util.b.d("ServiceBlockBinder#onServiceConnected " + componentName);
            try {
                try {
                    this.f3710a = this.d.asInterface(iBinder);
                    this.f3712c.countDown();
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        com.ss.android.common.util.b.e("ServiceBlockBinder#onServiceConnected", th);
                        this.f3712c.countDown();
                    } catch (Throwable th2) {
                        try {
                            this.f3712c.countDown();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.ss.android.common.util.b.d("ServiceBlockBinder#onServiceDisconnected" + componentName);
            try {
                this.f3712c.countDown();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
