package com.alibaba.sdk.android.crashdefend.a;

import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;

/* loaded from: classes.dex */
public class b implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public String f177a;

    /* renamed from: b, reason: collision with root package name */
    public String f178b;

    /* renamed from: c, reason: collision with root package name */
    public int f179c;
    public int d;
    public int e;
    public long f;

    /* renamed from: g, reason: collision with root package name */
    public long f180g;
    public int h = 0;
    public long i = 0;
    public volatile boolean j = false;
    public CrashDefendCallback k = null;

    public Object clone() {
        try {
            return (b) super.clone();
        } catch (CloneNotSupportedException e) {
            com.alibaba.sdk.android.crashdefend.c.b.a("CrashSDK", "clone fail: ", e);
            return null;
        }
    }
}
