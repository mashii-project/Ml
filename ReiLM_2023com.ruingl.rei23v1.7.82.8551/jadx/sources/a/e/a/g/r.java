package a.e.a.g;

import a.e.g.g.a;
import a.e.g.g.g;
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
public class r implements u {
    public WeakReference<a.e.a.g.g> e;

    /* renamed from: g, reason: collision with root package name */
    public Context f76g = null;

    /* renamed from: a, reason: collision with root package name */
    public a.e.g.g.a f75a = null;
    public boolean m = false;
    public ServiceConnection t = new g();
    public a.e.g.g.g u = new a();

    /* loaded from: classes.dex */
    public class a extends g.AbstractBinderC0003g {
        public a() {
        }
    }

    /* loaded from: classes.dex */
    public class g implements ServiceConnection {
        public g() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.e.g.g.a c0002g;
            Log.d("OplusHyperBoostSdk", "hyperboost service connect");
            r rVar = r.this;
            int i = a.g.f83g;
            if (iBinder == null) {
                c0002g = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a.e.g.g.a)) {
                    c0002g = (a.e.g.g.a) queryLocalInterface;
                } else {
                    c0002g = new a.g.C0002g(iBinder);
                }
            }
            rVar.f75a = c0002g;
            r.this.getClass();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("OplusHyperBoostSdk", "hyperboost service disconnect");
            r.this.f75a = null;
        }
    }

    @Override // a.e.a.g.u
    public boolean a() {
        a.e.g.g.a aVar = this.f75a;
        if (aVar == null || !this.m) {
            return false;
        }
        try {
            g.AbstractBinderC0003g abstractBinderC0003g = (g.AbstractBinderC0003g) this.u;
            abstractBinderC0003g.getClass();
            boolean g2 = aVar.g(abstractBinderC0003g);
            Log.i("OplusHyperBoostSdk", "registerClient. register: ".concat(String.valueOf(g2)));
            return g2;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // a.e.a.g.u
    public void g(Context context) {
        this.f76g = context;
        Intent intent = new Intent("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
        intent.setPackage("com.oplus.cosa");
        Context context2 = this.f76g;
        if (context2 != null) {
            Log.i("OplusHyperBoostSdk", "bindService. ret-> ".concat(String.valueOf(context2.bindService(intent, this.t, 1))));
        }
    }

    @Override // a.e.a.g.u
    public void g(AuthResult authResult) {
        boolean z = authResult.getErrrorCode() == 1001;
        this.m = z;
        if (z) {
            return;
        }
        Log.e("OplusHyperBoostSdk", "Auth Check Error with code-> " + authResult.getErrrorCode());
    }

    @Override // a.e.a.g.u
    public boolean g(a.e.a.g.g gVar) {
        this.e = new WeakReference<>(gVar);
        a.e.g.g.a aVar = this.f75a;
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
