package gsdk.impl.webview.isolate;

import android.app.Application;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.bytedance.ttgame.module.webview.aidl.Command.IWebAidlResultCallback;
import com.bytedance.ttgame.module.webview.api.WebViewService;
import com.bytedance.ttgame.module.webview.api.common.GSDKError;
import com.bytedance.ttgame.module.webview.api.util.ProcessUtils;
import gsdk.impl.webview.isolate.f;
import gsdk.impl.webview.isolate.g;
import gsdk.impl.webview.isolate.i;
import gsdk.impl.webview.isolate.j;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommandDispatcher.java */
/* loaded from: classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    protected static j f4161a = null;

    /* renamed from: b, reason: collision with root package name */
    protected static g f4162b = null;

    /* renamed from: c, reason: collision with root package name */
    protected static f f4163c = null;
    private static final String d = "gsdk_webview_service";
    private static final String e = "gsdk_webview";
    private static r f;

    private r() {
    }

    public static r a() {
        if (f == null) {
            synchronized (r.class) {
                if (f == null) {
                    f = new r();
                }
            }
        }
        return f;
    }

    public j a(Context context) {
        j jVar = f4161a;
        if (jVar == null || !jVar.asBinder().isBinderAlive()) {
            d(context);
        }
        return f4161a;
    }

    public g b(Context context) {
        g gVar = f4162b;
        if (gVar == null || !gVar.asBinder().isBinderAlive()) {
            d(context);
        }
        return f4162b;
    }

    public f c(Context context) {
        f fVar = f4163c;
        if (fVar == null || !fVar.asBinder().isBinderAlive()) {
            d(context);
        }
        return f4163c;
    }

    public void d(final Context context) {
        j jVar = f4161a;
        if (jVar == null || f4162b == null || f4163c == null || jVar.asBinder().isBinderAlive() || f4162b.asBinder().isBinderAlive() || f4163c.asBinder().isBinderAlive()) {
            Thread thread = new Thread(new Runnable() { // from class: gsdk.impl.webview.isolate.r.1
                @Override // java.lang.Runnable
                public void run() {
                    v a2 = v.a(context);
                    r.f4161a = j.b.a(a2.a(1));
                    r.f4162b = g.b.a(a2.a(2));
                    r.f4163c = f.b.a(a2.a(3));
                    r.a().a(new i.b() { // from class: gsdk.impl.webview.isolate.r.1.1
                        @Override // gsdk.impl.webview.isolate.i
                        public void a(boolean z, String str, Map map) {
                            if (z) {
                                ac.f4051a.a().b();
                            }
                        }
                    });
                }
            });
            thread.setPriority(10);
            thread.start();
        }
    }

    public void a(Context context, int i, String str, Map map, final IWebAidlResultCallback iWebAidlResultCallback) {
        if (context != null && !ProcessUtils.getProcessName(context).contains(e)) {
            t.a().a(context, i, str, map, iWebAidlResultCallback);
            return;
        }
        if (context == null || ProcessUtils.getProcessName(context).contains(e)) {
            if (f4161a != null) {
                if (map == null) {
                    try {
                        map = new HashMap();
                    } catch (RemoteException e2) {
                        Log.e("gsdk_webview_service", "" + e2);
                        iWebAidlResultCallback.onError(str, new GSDKError(-1, e2.toString()));
                        return;
                    }
                }
                if (f4161a.asBinder().isBinderAlive()) {
                    f4161a.a(i, str, map, new i.b() { // from class: gsdk.impl.webview.isolate.r.2
                        @Override // gsdk.impl.webview.isolate.i
                        public void a(boolean z, String str2, Map map2) {
                            try {
                                if (z) {
                                    iWebAidlResultCallback.onResult(str2, map2);
                                } else {
                                    iWebAidlResultCallback.onError(str2, new GSDKError(-1, (String) map2.get("error_msg")));
                                }
                            } catch (Exception e3) {
                                Log.e("gsdk_webview_service", e3.toString());
                                iWebAidlResultCallback.onError(str2, new GSDKError(-1, e3.toString()));
                            }
                        }
                    });
                    return;
                } else {
                    d(context);
                    iWebAidlResultCallback.onError(str, new GSDKError(-1, "service disconnected"));
                    return;
                }
            }
            Log.e("gsdk_webview_service", "webAidlInterface is null");
            iWebAidlResultCallback.onError(str, new GSDKError(-1, "webAidlInterface is null"));
        }
    }

    public Map a(Context context, int i, String str, Map map) {
        if (context != null && !ProcessUtils.getProcessName(context).contains(com.bytedance.apm.constant.s.NET_CONSUME_TYPE_WEBVIEW)) {
            return t.a().a(context, i, str, map);
        }
        if (context == null || ProcessUtils.getProcessName(context).contains(e)) {
            if (f4161a != null) {
                if (map == null) {
                    try {
                        map = new HashMap();
                    } catch (RemoteException e2) {
                        Log.e("gsdk_webview_service", e2.toString());
                        HashMap hashMap = new HashMap();
                        hashMap.put("error_msg", e2.toString());
                        return hashMap;
                    }
                }
                return f4161a.a(i, str, map);
            }
            Log.e("gsdk_webview_service", "webAidlInterface is null； action name is " + str + " params is" + map.toString());
            HashMap hashMap2 = new HashMap();
            hashMap2.put("error_msg", "webAidlInterface is null");
            return hashMap2;
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("error_msg", "not in main process or webview process");
        return hashMap3;
    }

    public void a(IWebAidlResultCallback iWebAidlResultCallback) {
        Application b2 = WebViewService.INSTANCE.b();
        if (b2 == null || ProcessUtils.getProcessName(b2).contains(e)) {
            g gVar = f4162b;
            if (gVar != null) {
                try {
                    gVar.a("onExit");
                    return;
                } catch (RemoteException e2) {
                    Log.e("gsdk_webview_service", "" + e2);
                    return;
                }
            }
            Log.e("gsdk_webview_service", "exitAidlInterface is null");
            return;
        }
        Log.e("gsdk_webview_service", "Process is not MainProcess or WebViewProcess");
    }

    public void a(i.b bVar) {
        Application b2 = WebViewService.INSTANCE.b();
        Log.d("gsdk_webview_service", "registerCloseCommand");
        if (b2 == null || ProcessUtils.getProcessName(b2).contains(e)) {
            f fVar = f4163c;
            if (fVar != null) {
                try {
                    fVar.a(bVar);
                    return;
                } catch (RemoteException e2) {
                    Log.e("gsdk_webview_service", "" + e2);
                    return;
                }
            }
            Log.e("gsdk_webview_service", "closeAidlInterface is null");
            return;
        }
        Log.e("gsdk_webview_service", "Process is not MainProcess or WebViewProcess");
    }
}
