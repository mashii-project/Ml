package com.bytedance.crash.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.crash.NpthBus;

/* compiled from: SettingManager.java */
/* loaded from: classes.dex */
public final class r {
    public static final int AID_DEFAULT = 4444;

    /* renamed from: a, reason: collision with root package name */
    private String f2100a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2101b = -1;

    public r(Context context) {
    }

    public void setDeviceId(String str) {
        this.f2100a = str;
        q.getInstance().a(str);
    }

    public int getAid() {
        try {
            return Integer.parseInt(NpthBus.getCommonParams().getAid());
        } catch (Throwable unused) {
            return AID_DEFAULT;
        }
    }

    public String getDeviceId() {
        if (!TextUtils.isEmpty(this.f2100a) && !"0".equals(this.f2100a)) {
            return this.f2100a;
        }
        String deviceId = NpthBus.getCommonParams().getDeviceId();
        this.f2100a = deviceId;
        if (TextUtils.isEmpty(deviceId) || "0".equals(this.f2100a)) {
            String a2 = q.getInstance().a();
            this.f2100a = a2;
            return a2;
        }
        setDeviceId(this.f2100a);
        return this.f2100a;
    }

    public boolean isDidSet() {
        return (TextUtils.isEmpty(this.f2100a) || "0".equals(this.f2100a)) ? false : true;
    }
}
