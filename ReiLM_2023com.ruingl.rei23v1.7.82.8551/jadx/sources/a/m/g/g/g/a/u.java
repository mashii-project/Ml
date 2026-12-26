package a.m.g.g.g.a;

import a.m.g.g.g.a.g;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.constant.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u implements t {

    /* renamed from: g, reason: collision with root package name */
    public static u f123g;

    /* renamed from: a, reason: collision with root package name */
    public a.m.g.g.g.a.g f124a = new g();

    /* loaded from: classes.dex */
    public static class g extends a.m.g.g.g.a.g {

        /* renamed from: a, reason: collision with root package name */
        public Map<String, String> f125a;

        public g() {
            HashMap hashMap = new HashMap();
            this.f125a = hashMap;
            hashMap.put(d.MONITOR_TYPE_TEMPERATURE, "TempCurLevel");
            this.f125a.put("cpu_level", "CpuCurLevel");
            this.f125a.put("gpu_level", "GpuCurLevel");
            this.f125a.put("cpu_load", "CpuLoadCurLevel");
            this.f125a.put("gpu_load", "GpuLoadCurLevel");
            this.f125a.put("fps_limit", "FpsLimit");
            this.f125a.put("rpic_set", "RpicSet");
            this.f125a.put("fps", "Fps");
            this.f125a.put("frame_drops", "FrameDrops");
            this.f125a.put("game_overheat", "GameOverHeat");
        }

        @Override // a.m.g.g.g.a.g
        public final Map<String, String> g(String str) {
            return this.f125a;
        }
    }

    @Override // a.m.g.g.g.a.t
    public final String g(String str, String str2) {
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
                jSONObject2.put("MessageType", 20002);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str3 = (String) entry.getKey();
                    Object value = entry.getValue();
                    a.m.g.g.g.a.g gVar = this.f124a;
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
            } catch (JSONException unused) {
                Log.e("SystemUploadMessage", "translateMessage outJson operation exception");
                return str2;
            }
        } catch (JSONException unused2) {
            Log.e("SystemUploadMessage", "translateMessage JSONObject operation exception");
            return str2;
        }
    }
}
