package com.ss.android.deviceregister.core;

import com.bytedance.common.utility.o;
import com.ss.android.common.applog.UrlConfig;

/* compiled from: DeviceRegisterConfig.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static String[] f3713a = null;

    /* renamed from: b, reason: collision with root package name */
    private static InterfaceC0136a f3714b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f3715c = "log.isnssdk.com";
    private static boolean d = false;
    public static boolean sAntiCheatingSwitch = false;

    /* compiled from: DeviceRegisterConfig.java */
    /* renamed from: com.ss.android.deviceregister.core.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0136a {
        boolean getEncryptSwitch();
    }

    public static void setEncryptInstance(InterfaceC0136a interfaceC0136a) {
        if (interfaceC0136a != null) {
            f3714b = interfaceC0136a;
        }
    }

    public static String[] URL_DEVICE_REGISTER() {
        String[] strArr = f3713a;
        if (strArr != null && strArr.length > 0 && !o.isEmpty(strArr[0])) {
            return f3713a;
        }
        return new String[]{"https://" + f3715c + UrlConfig.PATH_DEVICE_REGISTER, "https://" + f3715c + UrlConfig.PATH_DEVICE_REGISTER};
    }

    public static boolean isAntiCheatingSwitchOpen() {
        return sAntiCheatingSwitch;
    }

    public static void setAntiCheatingSwitch(boolean z) {
        sAntiCheatingSwitch = z;
    }

    public static void setDeviceRegisterURL(String[] strArr) {
        if (strArr == null || strArr.length <= 0 || o.isEmpty(strArr[0])) {
            return;
        }
        f3713a = strArr;
    }

    public static void setInitWithActivity(boolean z) {
        d = z;
    }

    public static boolean isInitWithActivity() {
        return d;
    }

    public static boolean isEncrypt() {
        InterfaceC0136a interfaceC0136a = f3714b;
        if (interfaceC0136a != null) {
            return interfaceC0136a.getEncryptSwitch();
        }
        return true;
    }
}
