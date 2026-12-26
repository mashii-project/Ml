package com.bytedance.apm.launch;

import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import java.lang.reflect.Field;
import java.util.List;

/* compiled from: LaunchSceneHelper.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static final String f921a = "LaunchSceneHelper";

    public static Intent getFirstComponentIntent() {
        Intent d;
        Intent d2;
        try {
            MessageQueue messageQueue = (MessageQueue) com.bytedance.monitor.util.b.readField(Looper.getMainLooper(), "mQueue");
            synchronized (messageQueue) {
                Message message = (Message) com.bytedance.monitor.util.b.readField(messageQueue, "mMessages");
                if (message != null && message.getTarget() == com.bytedance.monitor.util.a.getHInActivityThread() && com.bytedance.monitor.util.a.isMessageNeedInterrupt(message) && (d2 = d(message)) != null) {
                    return d2;
                }
                Field field = com.bytedance.monitor.util.b.getField(Message.class, "next");
                field.setAccessible(true);
                while (message != null) {
                    message = (Message) com.bytedance.monitor.util.b.readField(field, message);
                    if (message != null && message.getTarget() == com.bytedance.monitor.util.a.getHInActivityThread() && com.bytedance.monitor.util.a.isMessageNeedInterrupt(message) && (d = d(message)) != null) {
                        return d;
                    }
                }
                return null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static Intent getFirstActivityIntent() {
        int i;
        int i2;
        Intent d;
        try {
            MessageQueue messageQueue = (MessageQueue) com.bytedance.monitor.util.b.readField(Looper.getMainLooper(), "mQueue");
            synchronized (messageQueue) {
                Message message = (Message) com.bytedance.monitor.util.b.readField(messageQueue, "mMessages");
                if (message != null && message.getTarget() == com.bytedance.monitor.util.a.getHInActivityThread() && com.bytedance.monitor.util.a.isMessageNeedInterrupt(message) && (((i2 = message.what) == 100 || i2 == 159) && (d = d(message)) != null)) {
                    return d;
                }
                Field field = com.bytedance.monitor.util.b.getField(Message.class, "next");
                field.setAccessible(true);
                while (message != null) {
                    message = (Message) com.bytedance.monitor.util.b.readField(field, message);
                    if (message != null && message.getTarget() == com.bytedance.monitor.util.a.getHInActivityThread() && com.bytedance.monitor.util.a.isMessageNeedInterrupt(message) && ((i = message.what) == 100 || i == 159)) {
                        Intent d2 = d(message);
                        if (d2 != null) {
                            return d2;
                        }
                    }
                }
                return null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static Intent d(Message message) {
        int i = message.what;
        if (i != 100) {
            if (i != 121) {
                if (i != 159) {
                    switch (i) {
                        case 113:
                            return c(message);
                        case 114:
                        case 115:
                            break;
                        default:
                            return null;
                    }
                }
            }
            return b(message);
        }
        return a(message);
    }

    static Intent a(Message message) {
        Intent intent;
        Object obj = message.obj;
        if (Build.VERSION.SDK_INT < 28 && message.what == 100) {
            try {
                return (Intent) com.bytedance.monitor.util.b.readField(obj, "intent");
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        }
        if (Build.VERSION.SDK_INT < 28 || message.what != 159) {
            return null;
        }
        try {
            List list = (List) com.bytedance.monitor.util.b.readField(obj, "mActivityCallbacks");
            if (list == null) {
                return null;
            }
            for (int i = 0; i < list.size(); i++) {
                Object obj2 = list.get(i);
                if (obj2 != null && (intent = (Intent) com.bytedance.monitor.util.b.readField(obj2, "mIntent")) != null) {
                    return intent;
                }
            }
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    static Intent b(Message message) {
        String str;
        if (message.what == 114 || message.what == 121) {
            str = "intent";
        } else {
            str = message.what == 115 ? "args" : "";
        }
        if (str.isEmpty() || message.obj == null) {
            return null;
        }
        try {
            return (Intent) com.bytedance.monitor.util.b.readField(message.obj, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    static Intent c(Message message) {
        String str = message.what == 113 ? "intent" : "";
        if (str.isEmpty() || message.obj == null) {
            return null;
        }
        try {
            return (Intent) com.bytedance.monitor.util.b.readField(message.obj, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
