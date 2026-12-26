package a.u.g.g;

import a.g.g.g.g.g;
import a.g.g.g.g.t.g;
import a.u.g.g.e.a;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static a f155g;

    /* renamed from: a, reason: collision with root package name */
    public Application f156a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f157b;
    public a.u.g.g.g m;
    public a.u.g.g.e.a e = null;
    public ServiceConnectionC0020a t = new ServiceConnectionC0020a(this, null);
    public int u = 0;
    public boolean r = false;

    /* renamed from: a.u.g.g.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class ServiceConnectionC0020a implements ServiceConnection {
        public ServiceConnectionC0020a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
        @Override // android.content.ServiceConnection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.u.g.g.e.a c0021g;
            boolean z;
            a aVar = a.this;
            int i = a.g.f160g;
            if (iBinder == null) {
                c0021g = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.transsion.tms.sdk.aidl.ITMSServer");
                if (queryLocalInterface != null && (queryLocalInterface instanceof a.u.g.g.e.a)) {
                    c0021g = (a.u.g.g.e.a) queryLocalInterface;
                } else {
                    c0021g = new a.g.C0021g(iBinder);
                }
            }
            aVar.e = c0021g;
            if (a.this.e != null) {
                Log.d("Tran_TMSManager", "service connect success !!");
                a.u.g.g.g gVar = a.this.m;
                if (gVar != null) {
                    g.a aVar2 = (g.a) gVar;
                    a.g.g.g.g.t.g gVar2 = a.g.g.g.g.t.g.this;
                    boolean g2 = gVar2.f102g.g(gVar2.f101a);
                    a aVar3 = a.g.g.g.g.t.g.this.f102g;
                    if (aVar3.u == 1 && aVar3.e != null) {
                        try {
                            Log.d("Tran_TMSManager", "isSupportAccelerate");
                            z = aVar3.e.t();
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                        a.g.g.g.g.t.g.this.m = !g2 && z;
                        g.C0006g.f94g.onSuccess(a.g.g.g.g.t.g.this.m);
                        if (!g2) {
                            Log.d(GameTurboInstance.TAG, "transsion tms register callback failed");
                        }
                    }
                    z = false;
                    a.g.g.g.g.t.g.this.m = !g2 && z;
                    g.C0006g.f94g.onSuccess(a.g.g.g.g.t.g.this.m);
                    if (!g2) {
                    }
                }
                if (a.this.r) {
                    Log.d("Tran_TMSManager", "app start completed notified before service connected.");
                    try {
                        a.this.r = false;
                        a.this.e.u();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d("Tran_TMSManager", "onServiceDisconnected");
            a aVar = a.this;
            aVar.e = null;
            aVar.u = 0;
            a.u.g.g.g gVar = aVar.m;
            if (gVar != null) {
                g.C0006g.f94g.onSuccess(false);
                Log.d(GameTurboInstance.TAG, "transsion tms connect failed");
            }
        }

        public /* synthetic */ ServiceConnectionC0020a(a aVar, g gVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public class g extends Handler {
        public g() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Log.d("Tran_TMSManager", "handleMessage: " + message);
            int intValue = Integer.valueOf(message.what).intValue();
            if (intValue != 1) {
                if (intValue != 2) {
                    return;
                }
                a aVar = a.this;
                a.g(aVar, a.g(aVar), message.obj);
                return;
            }
            a aVar2 = a.this;
            aVar2.getClass();
            Log.d("Tran_TMSManager", "sendRequstWithOkHTTP: ");
            if (aVar2.g(new Intent("com.transsion.tms.sdk.TMS_SERVER")) != null) {
                new Thread(new m(aVar2)).start();
            }
        }
    }

    public a(Context context) {
        this.f156a = (Application) context.getApplicationContext();
        g();
        if (g(context)) {
            this.f157b.sendEmptyMessage(1);
        } else {
            this.f157b.sendEmptyMessage(2);
        }
    }

    public static String g(a aVar) {
        Object obj;
        aVar.getClass();
        try {
            Bundle bundle = aVar.f156a.getPackageManager().getApplicationInfo(aVar.f156a.getPackageName(), 128).metaData;
            if (bundle != null && (obj = bundle.get("com.transsion.tms.sdk.AUTH_CODE")) != null) {
                return obj.toString();
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean g(a aVar, String str, Object obj) {
        Log.d("Tran_TMSManager", "bindService: " + obj);
        if (TextUtils.isEmpty(str)) {
            Log.e("Tran_TMSManager", "App authority value is null!!!");
            return false;
        }
        Intent intent = new Intent("com.transsion.tms.sdk.TMS_SERVER");
        ComponentName g2 = aVar.g(intent);
        if (g2 == null) {
            return false;
        }
        Intent intent2 = new Intent(intent);
        intent2.putExtra("com.transsion.tms.sdk.AUTH_CODE", str);
        intent2.putExtra("package", aVar.f156a.getPackageName());
        Bundle bundle = new Bundle();
        bundle.putString("com.transsion.tms.sdk.AUTH_CODE", str);
        bundle.putString("package", aVar.f156a.getPackageName());
        bundle.putString("checkGuid", String.valueOf(obj));
        intent2.putExtras(bundle);
        intent2.setComponent(g2);
        try {
            return aVar.f156a.bindService(intent2, aVar.t, 1);
        } catch (Exception unused) {
            Log.e("Tran_TMSManager", "Filed to bind service: " + g2);
            return false;
        }
    }

    public final void g() {
        this.f157b = new g();
    }

    public static boolean g(Context context) {
        NetworkCapabilities networkCapabilities;
        Log.d("Tran_TMSManager", "isNetworkAvailable: ");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        return connectivityManager != null && Build.VERSION.SDK_INT >= 23 && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasCapability(16);
    }

    public final ComponentName g(Intent intent) {
        List<ResolveInfo> queryIntentServices = this.f156a.getPackageManager().queryIntentServices(intent, Build.VERSION.SDK_INT >= 24 ? 1048576 : 0);
        if (queryIntentServices != null && queryIntentServices.size() > 0) {
            return new ComponentName(queryIntentServices.get(0).serviceInfo.packageName, queryIntentServices.get(0).serviceInfo.name);
        }
        Log.e("Tran_TMSManager", "Not found TMS Server!!!");
        return null;
    }

    public boolean g(a.u.g.g.e.g gVar) {
        if (this.u == 1) {
            Log.d("Tran_TMSManager", "Client has registered !!");
            return false;
        }
        try {
            a.u.g.g.e.a aVar = this.e;
            if (aVar != null) {
                boolean a2 = aVar.a();
                if (!a2) {
                    return a2;
                }
                Log.d("Tran_TMSManager", "registerClient");
                Log.d("Tran_TMSManager", "Client register success !!");
                this.u = 1;
                return gVar != null ? this.e.g(gVar) : a2;
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void g(String str) {
        if (this.u != 1 || this.e == null) {
            return;
        }
        try {
            Log.d("Tran_TMSManager", "uploadAppInfo：" + str);
            this.e.a(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
