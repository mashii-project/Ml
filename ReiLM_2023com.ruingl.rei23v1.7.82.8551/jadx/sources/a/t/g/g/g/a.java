package a.t.g.g.g;

import a.t.g.g.m.g;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* loaded from: classes.dex */
public class a {

    /* renamed from: g, reason: collision with root package name */
    public Context f146g = null;

    /* renamed from: a, reason: collision with root package name */
    public a.t.g.g.m.g f145a = null;
    public InterfaceC0017a m = null;
    public m e = null;
    public ServiceConnection t = new g();

    /* renamed from: a.t.g.g.g.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0017a {
        void g();
    }

    /* loaded from: classes.dex */
    public class g implements ServiceConnection {
        public g() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            a.t.g.g.m.g c0019g;
            Log.d("GameServiceHelper", "game service connect");
            a aVar = a.this;
            int i = g.AbstractBinderC0018g.f153g;
            if (service == null) {
                c0019g = null;
            } else {
                IInterface queryLocalInterface = service.queryLocalInterface("com.samsung.android.game.tsdk.ISceneSdkService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a.t.g.g.m.g)) {
                    c0019g = (a.t.g.g.m.g) queryLocalInterface;
                } else {
                    c0019g = new g.AbstractBinderC0018g.C0019g(service);
                }
            }
            aVar.f145a = c0019g;
            InterfaceC0017a interfaceC0017a = a.this.m;
            if (interfaceC0017a != null) {
                interfaceC0017a.g();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Log.d("GameServiceHelper", "game service disconnect");
            a.this.f145a = null;
        }
    }

    /* loaded from: classes.dex */
    public interface m {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean g(Context context) {
        Context context2;
        this.f146g = context;
        PackageManager packageManager = context.getPackageManager();
        String str = "com.samsung.android.game.gos";
        if (packageManager != null) {
            try {
                packageManager.getPackageInfo("com.samsung.android.game.gos", 128);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("GameServiceHelper", "New package doesn't exist.");
            }
            Log.d("GameServiceHelper", "targetPkgName: " + str);
            Intent intent = new Intent("com.samsung.android.game.tsdk.SceneSdkService");
            intent.setPackage(str);
            context2 = this.f146g;
            if (context2 != null) {
                return false;
            }
            boolean bindService = context2.bindService(intent, this.t, 1);
            Log.i("GameServiceHelper", "bindService. ret: " + bindService);
            return bindService;
        }
        str = "com.enhance.gameservice";
        Log.d("GameServiceHelper", "targetPkgName: " + str);
        Intent intent2 = new Intent("com.samsung.android.game.tsdk.SceneSdkService");
        intent2.setPackage(str);
        context2 = this.f146g;
        if (context2 != null) {
        }
    }
}
