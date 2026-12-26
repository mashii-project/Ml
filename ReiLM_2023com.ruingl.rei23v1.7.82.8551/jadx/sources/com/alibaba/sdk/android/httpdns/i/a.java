package com.alibaba.sdk.android.httpdns.i;

import android.util.Log;
import java.util.Random;

/* loaded from: classes.dex */
public class a {
    private String n;

    /* renamed from: com.alibaba.sdk.android.httpdns.i.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0037a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f284a = new a();
    }

    private a() {
        try {
            Random random = new Random();
            char[] cArr = new char[12];
            for (int i = 0; i < 12; i++) {
                cArr[i] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62));
            }
            this.n = new String(cArr);
        } catch (Exception e) {
            Log.d("SessionTrackMgr", e.getMessage(), e);
        }
    }

    public static a a() {
        return C0037a.f284a;
    }

    public String getSessionId() {
        return this.n;
    }
}
