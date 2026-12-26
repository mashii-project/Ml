package com.bytedance.crash.launch;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.crash.runtime.q;
import java.util.UUID;

/* compiled from: DeviceUuidFactory.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile UUID f1934a = null;

    /* renamed from: b, reason: collision with root package name */
    private static String f1935b = "";

    public static synchronized String getDeviceId(Context context) {
        String str;
        UUID a2;
        synchronized (a.class) {
            if (TextUtils.isEmpty(f1935b) && (a2 = new a(context).a()) != null) {
                f1935b = a2.toString();
            }
            str = f1935b;
        }
        return str;
    }

    private a(Context context) {
        if (f1934a == null) {
            synchronized (a.class) {
                if (f1934a == null) {
                    String str = null;
                    String deviceUuid = q.getInstance().getDeviceUuid(null);
                    if (!TextUtils.isEmpty(deviceUuid)) {
                        try {
                            f1934a = UUID.fromString(deviceUuid);
                        } catch (Throwable unused) {
                            f1934a = UUID.randomUUID();
                        }
                    } else {
                        try {
                            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        } catch (Throwable unused2) {
                        }
                        try {
                            if (str != null) {
                                f1934a = UUID.nameUUIDFromBytes(str.getBytes("utf8"));
                            } else {
                                f1934a = UUID.randomUUID();
                            }
                        } catch (Throwable unused3) {
                            f1934a = UUID.randomUUID();
                        }
                        q.getInstance().setDeviceUuid(String.valueOf(f1934a));
                    }
                }
            }
        }
    }

    private UUID a() {
        return f1934a;
    }
}
