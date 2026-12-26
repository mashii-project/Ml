package a.m.g.g.g.a;

import a.m.g.g.g.a.g;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.constant.d;
import com.facebook.internal.ServerProtocol;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.aihelp.ui.helper.LogoutMqttHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e implements a.m.g.g.g.a.t {

    /* renamed from: g, reason: collision with root package name */
    public static e f117g;

    /* renamed from: a, reason: collision with root package name */
    public Map<Integer, a.m.g.g.g.a.g> f118a;

    /* loaded from: classes.dex */
    public static class a extends a.m.g.g.g.a.g {
        public a() {
            HashMap hashMap = new HashMap();
            hashMap.put("NetLatency", LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE);
            hashMap.put("NetServerIP", "9");
            this.f119g.put("default", hashMap);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("NetServerIP", "15");
            hashMap2.put("NetLatency", "12");
            this.f119g.put("com.tencent.tmgp.sgame", hashMap2);
        }

        @Override // a.m.g.g.g.a.g
        public final Object g(String str, Object obj) {
            if (!"NetLatency".equals(str)) {
                return obj;
            }
            String valueOf = String.valueOf(obj);
            int indexOf = valueOf.indexOf(":") + 1;
            int indexOf2 = valueOf.indexOf("|");
            if (indexOf2 <= indexOf) {
                return obj;
            }
            try {
                return Integer.valueOf(valueOf.substring(indexOf, indexOf2));
            } catch (NumberFormatException unused) {
                Log.w("GameDeliverMessage", "translateValue NetLatency failed");
                return obj;
            }
        }
    }

    /* renamed from: a.m.g.g.g.a.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0011e extends a.m.g.g.g.a.g {
        public C0011e() {
            HashMap hashMap = new HashMap();
            hashMap.put("SceneID", "1");
            hashMap.put("KeyThread", "15");
            hashMap.put("PeopleNum", "13");
            hashMap.put("CurrentFps", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID);
            hashMap.put("MaxFps", "10");
            hashMap.put("SpecialEffect", "44");
            this.f119g.put("default", hashMap);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("SceneID", LogoutMqttHelper.LOGOUT_TYPE_FORM_DISPLAY);
            hashMap2.put("KeyThread", "51");
            hashMap2.put("PeopleNum", d.CRONET_ERROR_CODE_CANCEL);
            hashMap2.put("CurrentFps", LogoutMqttHelper.LOGOUT_TYPE_FAQ_DISPLAY);
            hashMap2.put("MaxFps", LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE);
            hashMap2.put("SpecialEffect", "44");
            this.f119g.put("com.tencent.tmgp.sgame", hashMap2);
        }

        @Override // a.m.g.g.g.a.g
        public final Object g(String str, Object obj) {
            return "KeyThread".equals(str) ? String.valueOf(obj).replaceAll("render\\|", "").replaceAll("logic\\|", "").replaceAll("net\\|", "") : obj;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends a.m.g.g.g.a.g {
        public g() {
            this.f119g.put("default", new HashMap());
            HashMap hashMap = new HashMap();
            hashMap.put("AppVersion", "1");
            hashMap.put("ResourceVersion", LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL);
            this.f119g.put("com.tencent.tmgp.sgame", hashMap);
        }
    }

    /* loaded from: classes.dex */
    public static class m extends a.m.g.g.g.a.g {
        public m() {
            HashMap hashMap = new HashMap();
            hashMap.put("Status", "16");
            this.f119g.put("default", hashMap);
        }
    }

    /* loaded from: classes.dex */
    public static class t extends a.m.g.g.g.a.g {
        public t() {
            HashMap hashMap = new HashMap();
            hashMap.put("PictureQualityCurLevel", "12");
            hashMap.put("MaxFps", "10");
            hashMap.put("FrameRateCurValue", LogoutMqttHelper.LOGOUT_TYPE_BOT_STUPID);
            hashMap.put("AntiAliasing", "54");
            hashMap.put("HDMode", d.CRONET_ERROR_CODE_CANCEL);
            this.f119g.put("default", hashMap);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("PictureQualityCurLevel", LogoutMqttHelper.LOGOUT_TYPE_FORM_SUBMIT);
            hashMap2.put("MaxFps", LogoutMqttHelper.LOGOUT_TYPE_FORM_GOTO_PAGE);
            hashMap2.put("FrameRateCurValue", LogoutMqttHelper.LOGOUT_TYPE_FAQ_DISPLAY);
            hashMap2.put("MultiThread", "43");
            hashMap2.put("Particle", "9");
            hashMap2.put("HDMode", "10");
            this.f119g.put("com.tencent.tmgp.sgame", hashMap2);
        }

        @Override // a.m.g.g.g.a.g
        public final Object g(String str, Object obj) {
            return ("AntiAliasing".equals(str) || "HDMode".equals(str) || "MultiThread".equals(str)) ? Integer.valueOf(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE.equalsIgnoreCase(String.valueOf(obj)) ? 1 : 0) : obj;
        }
    }

    /* loaded from: classes.dex */
    public static class u extends a.m.g.g.g.a.g {
        public u() {
            this.f119g.put("default", new HashMap());
        }
    }

    public e() {
        HashMap hashMap = new HashMap();
        this.f118a = hashMap;
        hashMap.put(0, new g());
        this.f118a.put(1, new t());
        this.f118a.put(2, new m());
        this.f118a.put(3, new C0011e());
        this.f118a.put(4, new u());
        this.f118a.put(5, new a());
    }

    @Override // a.m.g.g.g.a.t
    public final String g(String str, String str2) {
        int i;
        Object g2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                linkedHashMap.put(next, jSONObject.get(next));
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    i = Integer.parseInt(String.valueOf(linkedHashMap.get("MessageType")));
                } catch (NumberFormatException unused) {
                    Log.e("GameDeliverMessage", "getMessageType illegal MessageType");
                    i = -1;
                }
                a.m.g.g.g.a.g gVar = this.f118a.get(Integer.valueOf(i));
                if (gVar == null) {
                    return str2;
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str3 = (String) entry.getKey();
                    Object value = entry.getValue();
                    Map<String, String> g3 = gVar.g(str);
                    g.C0012g c0012g = null;
                    String str4 = g3.containsKey(str3) ? g3.get(str3) : null;
                    if (!TextUtils.isEmpty(str4) && (g2 = gVar.g(str3, value)) != null) {
                        c0012g = new g.C0012g(str4, g2);
                    }
                    if (c0012g != null) {
                        jSONObject2.put(c0012g.f121g, c0012g.f120a);
                    }
                }
                return jSONObject2.toString();
            } catch (JSONException unused2) {
                Log.e("GameDeliverMessage", "translateMessage outJson operation exception");
                return str2;
            }
        } catch (JSONException unused3) {
            Log.e("GameDeliverMessage", "translateMessage JSONObject operation exception");
            return str2;
        }
    }
}
