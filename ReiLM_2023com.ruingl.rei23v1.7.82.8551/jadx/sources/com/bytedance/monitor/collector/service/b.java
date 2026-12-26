package com.bytedance.monitor.collector.service;

import android.os.Message;
import java.util.HashSet;
import java.util.Set;

/* compiled from: MessageHandleUtils.java */
/* loaded from: classes.dex */
public class b {
    public static final int BIND_SERVICE = 121;
    public static final int CREATE_SERVICE = 114;
    public static final int DUMP_SERVICE = 123;
    public static final int SERVICE_ARGS = 115;
    public static final int STOP_SERVICE = 116;
    public static final int UNBIND_SERVICE = 122;

    /* renamed from: a, reason: collision with root package name */
    private static Set<Integer> f2560a;

    static {
        HashSet hashSet = new HashSet();
        f2560a = hashSet;
        hashSet.add(114);
        f2560a.add(115);
        f2560a.add(116);
        f2560a.add(121);
        f2560a.add(122);
        f2560a.add(123);
    }

    public static boolean isServiceMessage(Message message) {
        return f2560a.contains(Integer.valueOf(message.what));
    }
}
