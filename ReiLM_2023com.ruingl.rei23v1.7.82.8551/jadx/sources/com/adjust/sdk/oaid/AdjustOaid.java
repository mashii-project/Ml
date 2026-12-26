package com.adjust.sdk.oaid;

import android.content.Context;
import com.adjust.sdk.Reflection;

/* loaded from: classes.dex */
public class AdjustOaid {
    static boolean isMsaSdkAvailable;
    static boolean isOaidToBeRead;

    public static void readOaid() {
        isOaidToBeRead = true;
        isMsaSdkAvailable = Reflection.forName("com.bun.miitmdid.core.MdidSdkHelper") != null;
    }

    public static void readOaid(Context context) {
        readOaid();
    }

    public static void doNotReadOaid() {
        isOaidToBeRead = false;
    }
}
