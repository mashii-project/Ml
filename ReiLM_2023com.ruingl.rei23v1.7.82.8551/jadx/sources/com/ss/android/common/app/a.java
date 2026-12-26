package com.ss.android.common.app;

import android.app.Activity;
import com.bytedance.common.utility.collection.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: ActivityStackManager.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static Set<String> f3642a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private static e<InterfaceC0134a> f3643b = new e<>();

    /* renamed from: c, reason: collision with root package name */
    private static volatile int f3644c;

    /* compiled from: ActivityStackManager.java */
    /* renamed from: com.ss.android.common.app.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0134a {
        String getRecorderKey();

        boolean isFinishing();
    }

    public static String buildKey(Activity activity) {
        StringBuilder sb = new StringBuilder();
        sb.append(activity.getClass().getCanonicalName());
        sb.append("@");
        int i = f3644c;
        f3644c = i + 1;
        sb.append(i);
        return sb.toString();
    }

    public static void addRecorder(InterfaceC0134a interfaceC0134a) {
        if (interfaceC0134a != null) {
            try {
                f3643b.add(interfaceC0134a);
                f3642a.add(interfaceC0134a.getRecorderKey());
            } catch (Throwable unused) {
            }
        }
    }

    public static void removeRecorder(InterfaceC0134a interfaceC0134a) {
        if (interfaceC0134a != null) {
            try {
                f3642a.remove(interfaceC0134a.getRecorderKey());
            } catch (Throwable unused) {
            }
        }
    }

    public static String getAliveActivitiesString() {
        Set<String> set = f3642a;
        if (set != null && !set.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                for (String str : f3642a) {
                    if (i < f3642a.size() - 1) {
                        sb.append(str);
                        sb.append("|");
                    } else {
                        sb.append(str);
                    }
                    i++;
                }
                return sb.toString();
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    public static String getFinishedActivitiesString() {
        e<InterfaceC0134a> eVar = f3643b;
        if (eVar != null && !eVar.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                int i = 0;
                Iterator<InterfaceC0134a> it = f3643b.iterator();
                while (it.hasNext()) {
                    InterfaceC0134a next = it.next();
                    if (next != null && !f3642a.contains(next.getRecorderKey()) && next.isFinishing()) {
                        if (i < f3643b.size() - 1) {
                            sb.append(next.getRecorderKey());
                            sb.append("|");
                        } else {
                            sb.append(next.getRecorderKey());
                        }
                    }
                    i++;
                }
                return sb.toString();
            } catch (Throwable unused) {
            }
        }
        return "";
    }
}
