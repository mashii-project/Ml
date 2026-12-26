package a.r.g;

import android.util.Log;
import com.bytedance.crash.entity.Header;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f139a;

    /* renamed from: g, reason: collision with root package name */
    public static g f140g;
    public static boolean m;
    public g.g.g.a e;

    public g() {
        f139a = false;
        m = g.g.g.g.g();
        this.e = g.g.g.a.r();
    }

    public void a(boolean z, int i) {
        if (g()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", z);
                jSONObject.put("timeout", i);
                g.g.g.g.g(20, jSONObject.toString());
            } catch (JSONException unused) {
                Log.e("GameHelper", "hint light scene failed");
            }
        }
    }

    public void g(boolean z, int i) {
        if (g()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", z);
                jSONObject.put("timeout", i);
                g.g.g.g.g(21, jSONObject.toString());
            } catch (JSONException unused) {
                Log.e("GameHelper", "hint heavy scene failed");
            }
        }
    }

    public final boolean g() {
        if (f139a) {
            return true;
        }
        if (g.g.g.g.g("ro.miui.ui.version.code", (String) null) == null && g.g.g.g.g("ro.miui.ui.version.name", (String) null) == null && g.g.g.g.g("ro.miui.internal.storage", (String) null) == null) {
            f139a = false;
            Log.e("GameHelper", "the system dont support the game sdk");
        } else {
            f139a = true;
        }
        return f139a;
    }

    public void g(a aVar, m mVar) {
        if (g()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Header.HARDWARE, aVar.f138b);
                jSONObject.put(FirebaseAnalytics.Param.LEVEL, mVar.t);
                g.g.g.g.g(17, jSONObject.toString());
            } catch (JSONException unused) {
                Log.e("GameHelper", "tag thread failed");
            }
        }
    }

    public void g(String str) {
        if (g()) {
            if (str.length() == 0) {
                Log.e("GameHelper", "the game info cant be empty");
            } else {
                g.g.g.g.g(1, str);
            }
        }
    }
}
