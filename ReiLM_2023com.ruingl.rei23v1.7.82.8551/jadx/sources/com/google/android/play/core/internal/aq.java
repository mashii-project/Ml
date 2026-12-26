package com.google.android.play.core.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class aq<T extends IInterface> {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, Handler> f3216a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Context f3217b;

    /* renamed from: c, reason: collision with root package name */
    private final ag f3218c;
    private final String d;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private final Intent f3219g;
    private final am<T> h;
    private ServiceConnection k;
    private T l;
    private final List<ah> e = new ArrayList();
    private final IBinder.DeathRecipient j = new IBinder.DeathRecipient(this) { // from class: com.google.android.play.core.internal.ai

        /* renamed from: a, reason: collision with root package name */
        private final aq f3208a;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f3208a = this;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            this.f3208a.n();
        }
    };
    private final WeakReference<al> i = new WeakReference<>(null);

    public aq(Context context, ag agVar, String str, Intent intent, am<T> amVar) {
        this.f3217b = context;
        this.f3218c = agVar;
        this.d = str;
        this.f3219g = intent;
        this.h = amVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void d(aq aqVar, ah ahVar) {
        if (aqVar.l != null || aqVar.f) {
            if (!aqVar.f) {
                ahVar.run();
                return;
            } else {
                aqVar.f3218c.d("Waiting to bind to the service.", new Object[0]);
                aqVar.e.add(ahVar);
                return;
            }
        }
        aqVar.f3218c.d("Initiate binding to the service.", new Object[0]);
        aqVar.e.add(ahVar);
        ap apVar = new ap(aqVar);
        aqVar.k = apVar;
        aqVar.f = true;
        if (aqVar.f3217b.bindService(aqVar.f3219g, apVar, 1)) {
            return;
        }
        aqVar.f3218c.d("Failed to bind to the service.", new Object[0]);
        aqVar.f = false;
        Iterator<ah> it = aqVar.e.iterator();
        while (it.hasNext()) {
            it.next().b(new ar());
        }
        aqVar.e.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void j(aq aqVar) {
        aqVar.f3218c.d("linkToDeath", new Object[0]);
        try {
            aqVar.l.asBinder().linkToDeath(aqVar.j, 0);
        } catch (RemoteException e) {
            aqVar.f3218c.c(e, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void m(aq aqVar) {
        aqVar.f3218c.d("unlinkToDeath", new Object[0]);
        aqVar.l.asBinder().unlinkToDeath(aqVar.j, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(ah ahVar) {
        Handler handler;
        Map<String, Handler> map = f3216a;
        synchronized (map) {
            if (!map.containsKey(this.d)) {
                HandlerThread handlerThread = new HandlerThread(this.d, 10);
                handlerThread.start();
                map.put(this.d, new Handler(handlerThread.getLooper()));
            }
            handler = map.get(this.d);
        }
        handler.post(ahVar);
    }

    public final void a(ah ahVar) {
        r(new aj(this, ahVar.c(), ahVar));
    }

    public final void b() {
        r(new ak(this));
    }

    public final T c() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ void n() {
        this.f3218c.d("reportBinderDeath", new Object[0]);
        al alVar = this.i.get();
        if (alVar != null) {
            this.f3218c.d("calling onBinderDied", new Object[0]);
            alVar.a();
            return;
        }
        this.f3218c.d("%s : Binder has died.", this.d);
        Iterator<ah> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().b(Build.VERSION.SDK_INT < 15 ? new RemoteException() : new RemoteException(String.valueOf(this.d).concat(" : Binder has died.")));
        }
        this.e.clear();
    }
}
