package com.moba.unityplugin;

import android.content.res.AssetManager;
import android.util.Log;

/* loaded from: classes2.dex */
public class NativeUtility {
    public static native void invokeFunctionPointerLongLong(long j, long j2, long j3);

    public static native void invokeFunctionSetAssetManager(AssetManager assetManager);

    static {
        try {
            System.loadLibrary("moba");
        } catch (Throwable th) {
            Log.e("NativeUtility", "static, loadLibrary, Throwable: " + th.toString());
        }
    }
}
