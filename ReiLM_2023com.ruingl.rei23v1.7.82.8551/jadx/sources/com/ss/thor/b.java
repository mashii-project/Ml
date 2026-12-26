package com.ss.thor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Thor.java */
/* loaded from: classes3.dex */
public class b {
    public static final int NO_C = 3;
    public static final int NO_I = 1;
    public static final int NO_U = 2;
    public static final int NO_UI = 4;
    public static final int NO_UIC = 5;
    public static final String TAG = "Thor";

    /* renamed from: a, reason: collision with root package name */
    private static final int f3795a = 3000;

    /* renamed from: b, reason: collision with root package name */
    private static HandlerThread f3796b = null;

    /* renamed from: c, reason: collision with root package name */
    private static a f3797c = null;
    private static c d = null;
    private static int e = 0;
    private static ExecutorService f = null;

    /* renamed from: g, reason: collision with root package name */
    private static AtomicInteger f3798g = new AtomicInteger(0);
    private static final int h = 30;

    public static void start(Context context, c cVar) {
        start(context, cVar, 1, 3000);
    }

    public static void start(Context context, c cVar, int i, int i2) {
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (f3796b == null) {
            HandlerThread handlerThread = new HandlerThread("Thor-Handler-Thread");
            f3796b = handlerThread;
            handlerThread.start();
            f3797c = new a(f3796b.getLooper());
            d = cVar;
            cVar.onStart();
            e = i2;
        }
        a aVar = f3797c;
        aVar.sendMessage(aVar.obtainMessage(i, context));
    }

    public static void stop() {
        HandlerThread handlerThread = f3796b;
        if (handlerThread != null) {
            handlerThread.quit();
            d.onStop();
            f3796b = null;
            f3797c = null;
            d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Thor.java */
    /* loaded from: classes3.dex */
    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (b.d == null) {
                return;
            }
            int i = message.what;
            Context context = (Context) message.obj;
            if (i == 1) {
                b.d.onUpdate(d.getGalvanicNow(context), -1.0f, -1L);
            } else if (i == 2) {
                b.d.onUpdate(-1.0f, d.getVoltage(context), -1L);
            } else if (i == 3) {
                b.d.onUpdate(-1.0f, -1.0f, d.getCapacity(context));
            } else {
                if (i != 4) {
                    if (i == 5) {
                        b.d.onUpdate(d.getGalvanicNow(context), d.getVoltage(context), d.getCapacity(context));
                    }
                    sendMessageDelayed(obtainMessage(i, context), b.e);
                }
                b.d.onUpdate(d.getGalvanicNow(context), d.getVoltage(context), -1L);
            }
            sendMessageDelayed(obtainMessage(i, context), b.e);
        }
    }

    public static ExecutorService getExecutorService() {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    f = d();
                }
            }
        }
        return f;
    }

    private static ThreadFactory a(final String str, final boolean z, final int i) {
        return new ThreadFactory() { // from class: com.ss.thor.b.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                Thread thread = new Thread(new Runnable() { // from class: com.ss.thor.b.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(i);
                        runnable.run();
                    }
                });
                thread.setName(str + "-" + b.f3798g.incrementAndGet());
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    private static ExecutorService d() {
        return Executors.newSingleThreadExecutor(a(TAG, false, 0));
    }
}
