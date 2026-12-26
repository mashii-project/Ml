package a.g.g.g.g.u;

import a.g.g.g.g.g;
import android.net.LocalSocket;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import net.aihelp.ui.helper.LogoutMqttHelper;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public e f108a;

    /* renamed from: g, reason: collision with root package name */
    public final LocalSocket f109g = new LocalSocket();
    public boolean m = false;

    public final void g(String message) {
        this.m = true;
        e eVar = this.f108a;
        if (eVar != null) {
            eVar.getClass();
            try {
                JSONObject jSONObject = new JSONObject(message);
                if (jSONObject.has("1")) {
                    g.C0006g.f94g.notifyTemperature(jSONObject.getString("1"));
                }
                if (jSONObject.has(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL)) {
                    String string = jSONObject.getString(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL);
                    char c2 = 65535;
                    switch (string.hashCode()) {
                        case 48:
                            if (string.equals("0")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 49:
                            if (string.equals("1")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 50:
                            if (string.equals(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL)) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 51:
                            if (string.equals(LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID)) {
                                c2 = 3;
                                break;
                            }
                            break;
                    }
                    if (c2 == 0) {
                        g.C0006g.f94g.notifyFrequency(0);
                    } else if (c2 == 1) {
                        g.C0006g.f94g.notifyFrequency(1);
                    } else if (c2 == 2 || c2 == 3) {
                        g.C0006g.f94g.notifyFrequency(2);
                    }
                }
            } catch (Exception unused) {
                Log.d(GameTurboInstance.TAG, "vivo handle accept message error: " + message);
            }
        }
        Log.d(GameTurboInstance.TAG, "handle accept message:" + message);
    }
}
