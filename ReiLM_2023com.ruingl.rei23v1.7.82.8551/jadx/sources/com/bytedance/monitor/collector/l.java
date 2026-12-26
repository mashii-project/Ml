package com.bytedance.monitor.collector;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;

/* compiled from: LooperUtil.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static MessageQueue f2532a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f2533b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f2534c;

    public static MessageQueue getMainMessageQueue() {
        if (f2532a == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                f2532a = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                f2532a = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    f2532a = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return f2532a;
    }

    public static Message getMessageObject(MessageQueue messageQueue) {
        Field field = f2533b;
        if (field == null) {
            try {
                Field declaredField = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
                f2533b = declaredField;
                declaredField.setAccessible(true);
                return (Message) f2533b.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return (Message) field.get(messageQueue);
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Message a(Message message) {
        Field field = f2534c;
        if (field == null) {
            try {
                Field declaredField = Class.forName("android.os.Message").getDeclaredField("next");
                f2534c = declaredField;
                declaredField.setAccessible(true);
                return (Message) f2534c.get(message);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return (Message) field.get(message);
        } catch (Exception unused2) {
            return null;
        }
    }
}
