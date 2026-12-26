package c;

import android.util.Log;

/* loaded from: classes.dex */
public class c {
    public static void a(String str, String str2) {
        Log.e("SDKShare", "[" + str + "] => " + str2);
    }

    public static void a(String str, String str2, Throwable th) {
        Log.e("SDKShare", "[" + str + "] => " + str2, th);
    }

    public static void b(String str, String str2) {
        Log.i("SDKShare", "[" + str + "] => " + str2);
    }
}
