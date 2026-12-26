package a.m.g.g.g.a;

import android.text.TextUtils;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a implements r {
    @Override // a.m.g.g.g.a.r
    public final t g(String str, String str2) {
        e eVar;
        if (!TextUtils.isEmpty(str2)) {
            return m.g();
        }
        try {
            int i = new JSONObject(str).getInt("MessageType");
            if (i >= 0 && i <= 9999) {
                "GameDeliver message: ".concat(String.valueOf(i));
                synchronized (e.class) {
                    if (e.f117g == null) {
                        e.f117g = new e();
                    }
                    eVar = e.f117g;
                }
                return eVar;
            }
            Log.i("DownstreamTranslatorFactory", "Do not translate MessageTypeID: ".concat(String.valueOf(i)));
            return m.g();
        } catch (JSONException unused) {
            Log.e("DownstreamTranslatorFactory", "getManager JSONObject operation exception");
            return m.g();
        }
    }
}
