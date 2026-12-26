package com.bytedance.hades.tgrp.api;

import android.content.Context;
import com.bytedance.hades.tgrp.impl.TGRPServiceImpl;

/* loaded from: classes.dex */
public abstract class TGRPService {
    public abstract TGRPDownloader obtain(Context context, String str);

    public abstract TGRPDownloader obtain(Context context, String str, String str2);

    public abstract TGRPDownloader obtain(Context context, String str, String str2, String str3);

    public abstract void release(TGRPDownloader tGRPDownloader);

    public abstract void setGlobalThrottleSpeed(int i);

    public abstract void setGlobalThrottleSpeed(int i, int i2, boolean z);

    public abstract void setLogLevel(int i);

    public static void init(TGRPDepend tGRPDepend) {
        TGRPServiceImpl.init(tGRPDepend);
    }

    public static TGRPService getInstance() {
        return TGRPServiceImpl.getInstance();
    }
}
