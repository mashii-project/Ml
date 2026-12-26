package com.bytedance.monitor.collector;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Choreographer;

/* compiled from: DoFrameBooster.java */
/* loaded from: classes.dex */
public class d {
    public static final int SEND_AFTER_CURRENT = 1;
    public static final int SEND_AT_FRONT = 0;

    /* renamed from: a, reason: collision with root package name */
    private static final String f2491a = "doFrameBooster";

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f2492b;

    /* renamed from: c, reason: collision with root package name */
    private static Handler f2493c;
    private static final a d = new a(Looper.getMainLooper());
    private static Object e = null;
    private static volatile boolean f = false;

    /* renamed from: g, reason: collision with root package name */
    private static int f2494g = 0;
    private static int h = 1;

    public static synchronized void init() {
        synchronized (d.class) {
            init(Choreographer.getInstance());
        }
    }

    public static synchronized void init(Choreographer choreographer) {
        synchronized (d.class) {
            if (f2492b) {
                return;
            }
            try {
                f2493c = (Handler) com.bytedance.monitor.collector.service.a.readField(choreographer, "mHandler");
                e = com.bytedance.monitor.collector.service.a.readField(choreographer, "mDisplayEventReceiver");
                com.bytedance.monitor.util.unsafe.b.putObject(choreographer, com.bytedance.monitor.util.unsafe.b.objectFieldOffset(com.bytedance.monitor.collector.service.a.getField(Choreographer.class, "mHandler")), d);
                Log.i(f2491a, "hack Choreographer Success");
                f2492b = true;
            } catch (Exception e2) {
                Log.e(f2491a, "hack Choreographer Error", e2);
            }
        }
    }

    public static void setNeedHook(boolean z) {
        f = z;
    }

    public static void setMessageGap(int i) {
        f2494g = i;
    }

    public static void setRunMode(int i) {
        h = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DoFrameBooster.java */
    /* loaded from: classes.dex */
    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            d.f2493c.handleMessage(message);
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            if (message.getCallback() == d.e && d.f) {
                if (d.h == 0) {
                    return sendMessageAtFrontOfQueue(message);
                }
                Message messageObject = l.getMessageObject(l.getMainMessageQueue());
                if (messageObject != null) {
                    return super.sendMessageAtTime(message, Math.min(messageObject.getWhen() + d.f2494g, j));
                }
                return sendMessageAtFrontOfQueue(message);
            }
            return super.sendMessageAtTime(message, j);
        }
    }
}
