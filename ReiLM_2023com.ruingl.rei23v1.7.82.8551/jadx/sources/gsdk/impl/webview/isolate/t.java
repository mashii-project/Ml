package gsdk.impl.webview.isolate;

import android.content.Context;
import android.util.Log;
import com.bytedance.ttgame.module.webview.aidl.Command.AsyncCommand;
import com.bytedance.ttgame.module.webview.aidl.Command.IWebAidlResultCallback;
import com.bytedance.ttgame.module.webview.aidl.Command.SyncCommand;
import com.bytedance.ttgame.module.webview.api.common.GSDKError;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommandsManager.java */
/* loaded from: classes3.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public static final String f4170a = "gsdk_webview_service";

    /* renamed from: b, reason: collision with root package name */
    private static t f4171b;

    /* renamed from: c, reason: collision with root package name */
    private static p f4172c;
    private static u d;

    public static t a() {
        if (f4171b == null) {
            synchronized (t.class) {
                if (f4171b == null) {
                    f4171b = new t();
                }
            }
        }
        return f4171b;
    }

    private t() {
        f4172c = new p();
        d = new u();
    }

    public void a(int i, q qVar) {
        if (i == 0) {
            d.a(qVar);
        } else {
            if (i != 1) {
                return;
            }
            f4172c.a(qVar);
        }
    }

    public void a(Context context, int i, String str, Map map, IWebAidlResultCallback iWebAidlResultCallback) {
        q qVar;
        if (i != 0) {
            qVar = i != 1 ? null : f4172c.b().get(str);
        } else {
            qVar = d.b().get(str);
        }
        if (qVar != null) {
            try {
                ((AsyncCommand) qVar).execute(context, map, iWebAidlResultCallback);
                return;
            } catch (Exception unused) {
                Log.e("gsdk_webview_service", qVar.name() + " is not an AsyncCommand");
                iWebAidlResultCallback.onError(str, new GSDKError(-1, qVar.name() + " is not an AsyncCommand"));
                return;
            }
        }
        iWebAidlResultCallback.onError(str, new GSDKError(-1, str + "  not exists"));
        Log.e("gsdk_webview_service", str + " not exists");
    }

    public Map a(Context context, int i, String str, Map map) {
        q qVar;
        if (i != 0) {
            qVar = i != 1 ? null : f4172c.b().get(str);
        } else {
            qVar = d.b().get(str);
        }
        if (qVar != null) {
            HashMap hashMap = new HashMap();
            try {
                return ((SyncCommand) qVar).execute(context, map);
            } catch (Exception unused) {
                Log.e("gsdk_webview_service", qVar.name() + " is not a SyncCommand");
                hashMap.put("error_msg", qVar.name() + " is not a SyncCommand");
                return hashMap;
            }
        }
        HashMap hashMap2 = new HashMap();
        Log.e("gsdk_webview_service", str + " not exists");
        hashMap2.put("error_msg", str + " not exists");
        return hashMap2;
    }
}
