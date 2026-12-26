package com.ss.android.common.profile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.common.utility.k;
import com.bytedance.common.utility.l;
import com.qiniu.android.http.Client;
import com.ss.android.common.applog.UserProfileHelper;
import java.util.HashMap;

/* compiled from: ReportUserProfile.java */
/* loaded from: classes3.dex */
public class a implements Runnable {
    private static final Handler f = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    private String f3680a;

    /* renamed from: b, reason: collision with root package name */
    private String f3681b;

    /* renamed from: c, reason: collision with root package name */
    private String f3682c;
    private final UserProfileHelper.UserProfileCallback d;
    private Context e;

    public a(String str, String str2, String str3, UserProfileHelper.UserProfileRetryCallback userProfileRetryCallback, Context context) {
        this.f3680a = str;
        this.f3681b = str2;
        this.f3682c = str3;
        this.d = userProfileRetryCallback;
        this.e = context;
        userProfileRetryCallback.setRunnable(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!l.isNetworkAvailable(this.e)) {
                a(0);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", Client.JsonMime);
            hashMap.put("X-APIKEY", this.f3681b);
            k.a aVar = new k.a();
            aVar.addCommonParams = true;
            k.getDefault().post(this.f3680a, this.f3682c.getBytes(), hashMap, aVar);
            a();
        } catch (Throwable th) {
            th.printStackTrace();
            a(1);
        }
    }

    private void a(final int i) {
        f.post(new Runnable() { // from class: com.ss.android.common.profile.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.d != null) {
                    a.this.d.onFail(i);
                }
            }
        });
    }

    private void a() {
        f.post(new Runnable() { // from class: com.ss.android.common.profile.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.d.onSuccess();
            }
        });
    }
}
