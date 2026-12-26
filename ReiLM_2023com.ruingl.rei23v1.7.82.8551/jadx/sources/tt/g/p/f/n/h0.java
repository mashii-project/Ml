package tt.g.p.f.n;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.JProtect;
import com.facebook.appevents.UserDataStore;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@JProtect
/* loaded from: classes.dex */
public class h0 implements i0 {
    private static int m = 2000;
    private static String n = x.f4301a;
    private static String o = x.f4302b;

    /* renamed from: a, reason: collision with root package name */
    public String f4270a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f4271b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f4272c = "";
    public String d = "";
    public String e = "";
    public String f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f4273g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";

    protected static h0 a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            String string = extras.getString(x.s);
            if (TextUtils.isEmpty(string) || !string.startsWith(n)) {
                return null;
            }
            h0 h0Var = new h0();
            String substring = string.substring(n.length());
            h0Var.k = string;
            Map<String, String> d = d(substring);
            h0Var.f4270a = d.containsKey(x.e) ? d.get(x.e) : "";
            h0Var.d = d.containsKey(x.h) ? d.get(x.h) : "";
            String str = d.containsKey(x.f) ? d.get(x.f) : "";
            h0Var.f4272c = str;
            h0Var.f4272c = o0.a(str);
            if (d.containsKey(x.t) && h0Var.a(d.get(x.t))) {
                return h0Var.c();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static h0 a(Intent intent, String str) {
        h0 a2 = a(intent);
        if (a2 == null) {
            a2 = b(intent);
        }
        if (a2 != null) {
            a2.c(str);
        }
        return a2;
    }

    public static h0 a(String str, String str2) {
        h0 h0Var = new h0();
        h0Var.k = str;
        h0Var.b(str);
        h0Var.l = str2;
        return h0Var.c();
    }

    protected static h0 b(Intent intent) {
        String dataString = intent.getDataString();
        if (TextUtils.isEmpty(dataString) || !dataString.startsWith(o)) {
            return null;
        }
        h0 h0Var = new h0();
        h0Var.k = dataString;
        Map<String, String> d = d(dataString.substring(o.length()));
        h0Var.f4270a = d.containsKey(x.p) ? d.get(x.p) : "";
        if (!d.containsKey(x.q)) {
            return null;
        }
        try {
            h0Var.b(URLDecoder.decode(new JSONObject(new String(Base64.decode(d.get(x.q), 0))).optString(x.r)));
            return h0Var.c();
        } catch (Throwable unused) {
            return null;
        }
    }

    private h0 c() {
        if (TextUtils.isEmpty(this.e)) {
            this.e = "null";
            return null;
        }
        String str = this.f4270a;
        if (str == null) {
            str = "";
        }
        this.f4270a = str;
        String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        this.d = str2;
        String str3 = this.j;
        if (str3 == null) {
            str3 = "";
        }
        this.j = str3;
        this.f4272c = TextUtils.isEmpty(this.f4272c) ? o0.a() : this.f4272c;
        String str4 = this.h;
        if (str4 == null) {
            str4 = "";
        }
        this.h = str4;
        String str5 = this.i;
        if (str5 == null) {
            str5 = "";
        }
        this.i = str5;
        String str6 = this.f4271b;
        if (str6 == null) {
            str6 = "";
        }
        this.f4271b = str6;
        String str7 = this.f;
        if (str7 == null) {
            str7 = "";
        }
        this.f = str7;
        String str8 = this.f4273g;
        this.f4273g = str8 != null ? str8 : "";
        return this;
    }

    protected static Map<String, String> d(String str) {
        HashMap hashMap = new HashMap();
        try {
            for (String str2 : str.split("[&]")) {
                String[] split = str2.split("[=]");
                if (split.length == 2) {
                    hashMap.put(split[0], URLDecoder.decode(split[1]));
                }
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    @Override // tt.g.p.f.n.i0
    public int a() {
        return 2;
    }

    protected JSONObject a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(x.i, this.e);
            jSONObject.put(x.e, this.f4270a);
            jSONObject.put(x.f, this.f4272c);
            jSONObject.put(x.f4304g, this.f4271b);
            if (z2) {
                jSONObject.put(x.h, this.d);
            }
            jSONObject.put(x.j, this.f);
            jSONObject.put(x.k, this.f4273g);
            if (z3) {
                jSONObject.put(x.l, this.h);
            }
            if (z4) {
                jSONObject.put(x.m, this.i);
            }
            jSONObject.put(x.n, this.j);
            if (z) {
                jSONObject.put(x.o, this.k);
            }
            if (z5) {
                jSONObject.put(UserDataStore.STATE, this.l);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    protected boolean a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(x.i)) {
                this.e = jSONObject.optString(x.i);
            }
            if (jSONObject.has(x.v)) {
                this.j = jSONObject.optString(x.v);
            }
            if (jSONObject.has(x.l)) {
                this.h = jSONObject.optString(x.l);
            }
            if (jSONObject.has(x.m)) {
                this.i = jSONObject.optString(x.m);
            }
            if (!jSONObject.has(x.k)) {
                return true;
            }
            this.f4273g = jSONObject.optString(x.k);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // tt.g.p.f.n.i0
    public JSONObject b() {
        JSONObject a2 = a(true, true, true, true, true);
        try {
            if (a2.toString().length() > m) {
                a2 = a(false, true, true, true, true);
            }
            if (a2.toString().length() > m) {
                a2 = a(false, false, true, true, true);
            }
            if (a2.toString().length() > m) {
                a2 = a(false, false, false, true, true);
            }
            if (a2.toString().length() > m) {
                a2 = a(false, false, false, false, true);
            }
            int length = a2.toString().length();
            int i = m;
            if (length <= i) {
                return a2;
            }
            if (length - i > this.l.length()) {
                return a(false, false, false, false, false);
            }
            String str = this.l;
            this.l = str.substring(0, str.length() - (length - m));
            return a(false, false, false, false, true);
        } catch (Throwable unused) {
            return a2;
        }
    }

    protected boolean b(String str) {
        try {
            Map<String, String> d = d(str);
            this.f4270a = d.containsKey(x.e) ? d.get(x.e).replace("\"", "") : this.f4270a;
            this.d = d.containsKey(x.h) ? d.get(x.h).replace("\"", "") : "";
            String replace = d.containsKey(x.f) ? d.get(x.f).replace("\"", "") : "";
            this.f4272c = replace;
            this.f4272c = o0.a(replace);
            if (d.containsKey(x.t)) {
                a(d.get(x.t));
            } else {
                this.f4271b = d.containsKey(x.u) ? d.get(x.u).replace("\"", "") : "";
                this.e = d.containsKey(x.i) ? d.get(x.i).replace("\"", "") : "";
                this.f = d.containsKey(x.j) ? d.get(x.j).replace("\"", "") : "";
                this.h = d.containsKey(x.l) ? d.get(x.l).replace("\"", "") : "";
                this.i = d.containsKey(x.m) ? d.get(x.m).replace("\"", "") : "";
                this.j = d.containsKey(x.n) ? d.get(x.n).replace("\"", "") : "";
                this.f4273g = d.containsKey(x.k) ? d.get(x.k).replace("\"", "") : "";
            }
            this.d = URLDecoder.decode(this.d);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void c(String str) {
        this.l = str;
    }
}
