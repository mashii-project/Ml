package tt.g.p.f.n;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.facebook.appevents.UserDataStore;
import java.net.URLDecoder;
import org.json.JSONObject;

@JProtect
/* loaded from: classes.dex */
public class j0 implements i0 {
    private static int j = 2000;
    private static String k = y.h;
    private static String l = y.f4305a;
    private static String m = y.i;

    /* renamed from: a, reason: collision with root package name */
    public String f4274a;

    /* renamed from: b, reason: collision with root package name */
    public String f4275b;

    /* renamed from: c, reason: collision with root package name */
    public String f4276c;
    public String d;
    public String e;
    public String f;

    /* renamed from: g, reason: collision with root package name */
    public String f4277g;
    public String h;
    public String i = "";

    protected static j0 a(Intent intent) {
        Bundle extras = intent.getExtras();
        ComponentName component = intent.getComponent();
        if (component == null) {
            return null;
        }
        try {
            if (!component.getPackageName().equalsIgnoreCase(k) || !component.getClassName().contains(l) || extras == null) {
                return null;
            }
            j0 j0Var = new j0();
            j0Var.f4274a = extras.getString(y.f4306b);
            j0Var.f4275b = extras.getString(y.f4307c);
            j0Var.d = extras.getString(y.d);
            j0Var.e = extras.getString(y.e);
            j0Var.f = extras.getString(y.r);
            j0Var.f4276c = extras.getString(y.f);
            j0Var.f4277g = extras.getString(y.f4308g);
            j0Var.h = extras.toString();
            return j0Var.c();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static j0 a(Intent intent, String str) {
        j0 a2 = a(intent);
        if (a2 == null) {
            a2 = b(intent);
        }
        if (a2 != null) {
            a2.a(str);
        }
        return a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (r7 == 1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r7 == 2) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        if (r7 == 3) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
    
        r0.f4277g = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        r0.f = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        r0.d = r4[1];
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static j0 b(Intent intent) {
        try {
            String dataString = intent.getDataString();
            if (TextUtils.isEmpty(dataString) || !dataString.startsWith(m)) {
                return null;
            }
            j0 j0Var = new j0();
            j0Var.h = dataString;
            for (String str : URLDecoder.decode(dataString.substring(m.length())).split("[&]")) {
                String[] split = str.split("[=]");
                if (split.length == 2) {
                    String str2 = split[0];
                    char c2 = 65535;
                    int hashCode = str2.hashCode();
                    if (hashCode != -1279545600) {
                        if (hashCode != -807062458) {
                            if (hashCode != 3530173) {
                                if (hashCode == 1408027618 && str2.equals("noncestr")) {
                                    c2 = 1;
                                }
                            } else if (str2.equals("sign")) {
                                c2 = 2;
                            }
                        } else if (str2.equals("package")) {
                            c2 = 3;
                        }
                    } else if (str2.equals("prepayid")) {
                        c2 = 0;
                    }
                    j0Var.f4276c = split[1];
                }
            }
            j0Var.e = o0.a();
            return j0Var.c();
        } catch (Throwable unused) {
            return null;
        }
    }

    private j0 c() {
        if (TextUtils.isEmpty(this.f4276c)) {
            this.f4276c = "null";
            return null;
        }
        String str = this.f4274a;
        if (str == null) {
            str = "";
        }
        this.f4274a = str;
        String str2 = this.f4275b;
        if (str2 == null) {
            str2 = "";
        }
        this.f4275b = str2;
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        this.d = str3;
        String str4 = this.e;
        if (str4 == null) {
            str4 = "";
        }
        this.e = str4;
        String str5 = this.f;
        if (str5 == null) {
            str5 = "";
        }
        this.f = str5;
        String str6 = this.f4277g;
        if (str6 == null) {
            str6 = "";
        }
        this.f4277g = str6;
        String str7 = this.h;
        this.h = str7 != null ? str7 : "";
        return this;
    }

    @Override // tt.g.p.f.n.i0
    public int a() {
        return 1;
    }

    protected JSONObject a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            try {
                jSONObject.put(y.j, this.f4274a);
            } catch (Throwable unused) {
            }
        }
        if (z3) {
            jSONObject.put(y.k, this.f4275b);
        }
        jSONObject.put(y.l, this.f4276c);
        if (z4) {
            jSONObject.put(y.m, this.d);
        }
        jSONObject.put(y.n, this.e);
        if (z5) {
            jSONObject.put(y.o, this.f);
        }
        if (z6) {
            jSONObject.put(y.p, this.f4277g);
        }
        if (z) {
            jSONObject.put(y.q, this.h);
        }
        if (z7) {
            jSONObject.put(UserDataStore.STATE, this.i);
        }
        return jSONObject;
    }

    public void a(String str) {
        this.i = str;
    }

    @Override // tt.g.p.f.n.i0
    public JSONObject b() {
        JSONObject a2 = a(true, true, true, true, true, true, true);
        try {
            if (a2.toString().length() > j) {
                a2 = a(false, true, true, true, true, true, true);
            }
            if (a2.toString().length() > j) {
                a2 = a(false, false, true, true, true, true, true);
            }
            if (a2.toString().length() > j) {
                a2 = a(false, false, false, true, true, true, true);
            }
            if (a2.toString().length() > j) {
                a2 = a(false, false, false, false, true, true, true);
            }
            if (a2.toString().length() > j) {
                a2 = a(false, false, false, false, false, true, true);
            }
            if (a2.toString().length() > j) {
                a2 = a(false, false, false, false, false, false, true);
            }
            int length = a2.toString().length();
            int i = j;
            if (length <= i) {
                return a2;
            }
            if (length - i > this.i.length()) {
                return a(false, false, false, false, false, false, false);
            }
            String str = this.i;
            this.i = str.substring(0, str.length() - (length - j));
            return a(false, false, false, false, false, false, true);
        } catch (Throwable unused) {
            return a2;
        }
    }
}
