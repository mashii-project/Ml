package a.t.g.g.g;

import a.t.g.g.a.g;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* loaded from: classes.dex */
public class e {

    /* renamed from: g, reason: collision with root package name */
    public Context f149g = null;

    /* renamed from: a, reason: collision with root package name */
    public a.t.g.g.a.g f148a = null;
    public a m = null;
    public m e = null;
    public ServiceConnection t = new g();

    /* loaded from: classes.dex */
    public interface a {
        void g();
    }

    /* loaded from: classes.dex */
    public class g implements ServiceConnection {
        public g() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            a.t.g.g.a.g c0016g;
            Log.d("GameServiceHelper2", "game service connect");
            e eVar = e.this;
            int i = g.AbstractBinderC0015g.f143g;
            if (service == null) {
                c0016g = null;
            } else {
                IInterface queryLocalInterface = service.queryLocalInterface("com.samsung.android.game.tencentsdk.ISceneSdkService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a.t.g.g.a.g)) {
                    c0016g = (a.t.g.g.a.g) queryLocalInterface;
                } else {
                    c0016g = new g.AbstractBinderC0015g.C0016g(service);
                }
            }
            eVar.f148a = c0016g;
            a aVar = e.this.m;
            if (aVar != null) {
                aVar.g();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Log.d("GameServiceHelper2", "game service disconnect");
            e.this.f148a = null;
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
        this.f149g = context;
        PackageManager packageManager = context.getPackageManager();
        String str = "com.samsung.android.game.gos";
        if (packageManager != null) {
            try {
                packageManager.getPackageInfo("com.samsung.android.game.gos", 128);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("GameServiceHelper2", "New package doesn't exist.");
            }
            Log.d("GameServiceHelper2", "targetPkgName: " + str);
            Intent intent = new Intent("com.samsung.android.game.tencentsdk.SceneSdkService");
            intent.setPackage(str);
            context2 = this.f149g;
            if (context2 != null) {
                return false;
            }
            boolean bindService = context2.bindService(intent, this.t, 1);
            Log.i("GameServiceHelper2", "bindService. ret: " + bindService);
            return bindService;
        }
        str = "com.enhance.gameservice";
        Log.d("GameServiceHelper2", "targetPkgName: " + str);
        Intent intent2 = new Intent("com.samsung.android.game.tencentsdk.SceneSdkService");
        intent2.setPackage(str);
        context2 = this.f149g;
        if (context2 != null) {
        }
    }
}
