package com.alibaba.sdk.android.httpdns.b;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private AtomicBoolean f192a = new AtomicBoolean(false);

    /* renamed from: com.alibaba.sdk.android.httpdns.b.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class RunnableC0032a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private a f193a;

        /* renamed from: a, reason: collision with other field name */
        private com.alibaba.sdk.android.httpdns.d.d f1a;
        private Context context;

        public RunnableC0032a(Context context, com.alibaba.sdk.android.httpdns.d.d dVar, a aVar) {
            this.context = context;
            this.f1a = dVar;
            this.f193a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f193a.f192a.set(false);
            SharedPreferences.Editor edit = this.context.getSharedPreferences("httpdns_config_" + this.f1a.getAccountId(), 0).edit();
            for (d dVar : this.f1a.m21a()) {
                dVar.a(edit);
            }
            edit.commit();
        }
    }

    public void a(Context context, com.alibaba.sdk.android.httpdns.d.d dVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("httpdns_config_" + dVar.getAccountId(), 0);
        for (d dVar2 : dVar.m21a()) {
            dVar2.a(sharedPreferences);
        }
    }

    public void b(Context context, com.alibaba.sdk.android.httpdns.d.d dVar) {
        if (this.f192a.compareAndSet(false, true)) {
            try {
                dVar.m19a().execute(new RunnableC0032a(context, dVar, this));
            } catch (Exception unused) {
                this.f192a.set(false);
            }
        }
    }
}
