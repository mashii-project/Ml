package a.e.a.g;

import a.a.g.g.a;
import a.a.g.g.g;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.oplus.ocs.base.common.AuthResult;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class t implements u {
    public WeakReference<a.e.a.g.g> e;

    /* renamed from: g, reason: collision with root package name */
    public Context f80g = null;

    /* renamed from: a, reason: collision with root package name */
    public a.a.g.g.a f79a = null;
    public boolean m = false;
    public ServiceConnection t = new g();
    public a.a.g.g.g u = new a();

    /* loaded from: classes.dex */
    public class a extends g.AbstractBinderC0001g {
        public a() {
        }
    }

    /* loaded from: classes.dex */
    public class g implements ServiceConnection {
        public g() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.a.g.g.a c0000g;
            Log.d("HyperBoostSdk", "hyperboost service connect");
            t tVar = t.this;
            int i = a.g.f69g;
            if (iBinder == null) {
                c0000g = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coloros.gamespace.gamesdk.IHyperBoostService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a.a.g.g.a)) {
                    c0000g = (a.a.g.g.a) queryLocalInterface;
                } else {
                    c0000g = new a.g.C0000g(iBinder);
                }
            }
            tVar.f79a = c0000g;
            t.this.getClass();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("HyperBoostSdk", "hyperboost service disconnect");
            t.this.f79a = null;
        }
    }

    @Override // a.e.a.g.u
    public boolean a() {
        a.a.g.g.a aVar = this.f79a;
        if (aVar == null || !this.m) {
            return false;
        }
        try {
            g.AbstractBinderC0001g abstractBinderC0001g = (g.AbstractBinderC0001g) this.u;
            abstractBinderC0001g.getClass();
            boolean g2 = aVar.g(abstractBinderC0001g);
            Log.i("HyperBoostSdk", "registerClient. register: ".concat(String.valueOf(g2)));
            return g2;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // a.e.a.g.u
    public void g(Context context) {
        this.f80g = context;
        Intent intent = new Intent("com.coloros.gamespace.gamesdk.HyperBoostService");
        intent.setPackage("com.coloros.gamespace");
        Context context2 = this.f80g;
        if (context2 != null) {
            Log.i("HyperBoostSdk", "bindService. ret->".concat(String.valueOf(context2.bindService(intent, this.t, 1))));
        }
    }

    @Override // a.e.a.g.u
    public void g(AuthResult authResult) {
        boolean z = authResult.getErrrorCode() == 1001;
        this.m = z;
        if (z) {
            return;
        }
        Log.e("HyperBoostSdk", "Auth Check Error with code-> " + authResult.getErrrorCode());
    }

    @Override // a.e.a.g.u
    public boolean g(a.e.a.g.g gVar) {
        this.e = new WeakReference<>(gVar);
        a.a.g.g.a aVar = this.f79a;
        if (aVar == null || !this.m) {
            return false;
        }
        try {
            aVar.m();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
