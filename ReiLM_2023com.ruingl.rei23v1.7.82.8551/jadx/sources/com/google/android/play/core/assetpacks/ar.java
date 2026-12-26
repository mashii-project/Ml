package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ar extends com.google.android.play.core.listener.b<AssetPackState> {

    /* renamed from: c, reason: collision with root package name */
    private final ca f2975c;
    private final bl d;
    private final com.google.android.play.core.internal.ca<t> e;
    private final be f;

    /* renamed from: g, reason: collision with root package name */
    private final bo f2976g;
    private final com.google.android.play.core.internal.ca<Executor> h;
    private final com.google.android.play.core.internal.ca<Executor> i;
    private final Handler j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ar(Context context, ca caVar, bl blVar, com.google.android.play.core.internal.ca<t> caVar2, bo boVar, be beVar, com.google.android.play.core.internal.ca<Executor> caVar3, com.google.android.play.core.internal.ca<Executor> caVar4) {
        super(new com.google.android.play.core.internal.ag("AssetPackServiceListenerRegistry"), new IntentFilter("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE"), context);
        this.j = new Handler(Looper.getMainLooper());
        this.f2975c = caVar;
        this.d = blVar;
        this.e = caVar2;
        this.f2976g = boVar;
        this.f = beVar;
        this.h = caVar3;
        this.i = caVar4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.core.listener.b
    public final void a(Context context, Intent intent) {
        final Bundle bundleExtra = intent.getBundleExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE");
        if (bundleExtra == null) {
            this.f3264a.b("Empty bundle received from broadcast.", new Object[0]);
            return;
        }
        ArrayList<String> stringArrayList = bundleExtra.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.size() != 1) {
            this.f3264a.b("Corrupt bundle received from broadcast.", new Object[0]);
            return;
        }
        final AssetPackState d = AssetPackState.d(bundleExtra, stringArrayList.get(0), this.f2976g, at.f2978b);
        this.f3264a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", d);
        PendingIntent pendingIntent = (PendingIntent) bundleExtra.getParcelable("confirmation_intent");
        if (pendingIntent != null) {
            this.f.a(pendingIntent);
        }
        this.i.a().execute(new Runnable(this, bundleExtra, d) { // from class: com.google.android.play.core.assetpacks.ap

            /* renamed from: a, reason: collision with root package name */
            private final ar f2970a;

            /* renamed from: b, reason: collision with root package name */
            private final Bundle f2971b;

            /* renamed from: c, reason: collision with root package name */
            private final AssetPackState f2972c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f2970a = this;
                this.f2971b = bundleExtra;
                this.f2972c = d;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f2970a.d(this.f2971b, this.f2972c);
            }
        });
        this.h.a().execute(new Runnable(this, bundleExtra) { // from class: com.google.android.play.core.assetpacks.aq

            /* renamed from: a, reason: collision with root package name */
            private final ar f2973a;

            /* renamed from: b, reason: collision with root package name */
            private final Bundle f2974b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f2973a = this;
                this.f2974b = bundleExtra;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f2973a.c(this.f2974b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(final AssetPackState assetPackState) {
        this.j.post(new Runnable(this, assetPackState) { // from class: com.google.android.play.core.assetpacks.ao

            /* renamed from: a, reason: collision with root package name */
            private final ar f2968a;

            /* renamed from: b, reason: collision with root package name */
            private final AssetPackState f2969b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f2968a = this;
                this.f2969b = assetPackState;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f2968a.i(this.f2969b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(Bundle bundle) {
        if (this.f2975c.d(bundle)) {
            this.d.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Bundle bundle, AssetPackState assetPackState) {
        if (this.f2975c.e(bundle)) {
            b(assetPackState);
            this.e.a().j();
        }
    }
}
