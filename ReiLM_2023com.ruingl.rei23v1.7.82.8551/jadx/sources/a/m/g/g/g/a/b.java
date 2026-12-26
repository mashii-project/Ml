package a.m.g.g.g.a;

import android.util.Log;
import com.bytedance.apm.constant.d;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b implements r {
    @Override // a.m.g.g.g.a.r
    public final t g(String str, String str2) {
        boolean z;
        u uVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has(d.MONITOR_TYPE_TEMPERATURE) && !jSONObject.has("cpu_level")) {
                z = false;
                boolean z2 = !jSONObject.has("MessageType");
                if (!z && z2) {
                    synchronized (u.class) {
                        if (u.f123g == null) {
                            u.f123g = new u();
                        }
                        uVar = u.f123g;
                    }
                    return uVar;
                }
                return m.g();
            }
            z = true;
            boolean z22 = !jSONObject.has("MessageType");
            if (!z) {
            }
            return m.g();
        } catch (JSONException unused) {
            Log.e("UpstreamTranslatorFactory", "getManager JSONObject operation exception");
            return m.g();
        }
    }
}
