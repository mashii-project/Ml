package tt.g.p.f.n;

import android.content.Context;
import android.util.Log;

/* loaded from: classes3.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private static volatile n f4285a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Context f4286b = null;

    /* renamed from: c, reason: collision with root package name */
    public static long f4287c = 0;
    public static String d = "";
    public static String e = "";
    public static boolean f = false;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f4288g = false;

    public static n a() {
        if (f4285a == null) {
            synchronized (n.class) {
                if (f4285a == null) {
                    f4285a = new n();
                }
            }
        }
        return f4285a;
    }

    public void a(Context context, long j) {
        if (context != null) {
            f4286b = context;
        }
        f4287c = j;
    }

    public void a(String str, String str2) {
        if (str != null && str.length() > 0) {
            e = str;
        }
        if (str2 != null) {
            str2.length();
        }
    }

    public void a(byte[] bArr) {
        try {
            new o(f4286b, d).a(1, 2, bArr);
        } catch (Throwable unused) {
            Log.e("CZL_META", "[-] a little bird cut off");
        }
    }
}
