package gsdk.impl.webview.isolate;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: SpUtil.java */
/* loaded from: classes3.dex */
public class ar {

    /* renamed from: a, reason: collision with root package name */
    public static final String f4107a = "tt_game";

    public static String a(String str, Context context) {
        return context != null ? context.getSharedPreferences(f4107a, 4).getString(str, "") : "";
    }

    public static String a(String str, Context context, String str2) {
        return context != null ? context.getSharedPreferences(f4107a, 4).getString(str, str2) : str2;
    }

    public static String a(String str, String str2, Context context) {
        return context != null ? context.getSharedPreferences(str, 4).getString(str2, "") : "";
    }

    public static String a(String str, String str2, Context context, String str3) {
        return context != null ? context.getSharedPreferences(str, 0).getString(str2, str3) : str3;
    }

    public static int a(String str, String str2, Context context, int i) {
        return context != null ? context.getSharedPreferences(str, 0).getInt(str2, i) : i;
    }

    public static long a(String str, String str2, Context context, long j) {
        return context != null ? context.getSharedPreferences(str, 0).getLong(str2, j) : j;
    }

    public static boolean a(String str, Context context, boolean z) {
        return context != null ? context.getSharedPreferences(f4107a, 4).getBoolean(str, z) : z;
    }

    public static boolean a(String str, String str2, Context context, boolean z) {
        return context != null ? context.getSharedPreferences(str, 4).getBoolean(str2, z) : z;
    }

    public static long a(String str, Context context, long j) {
        return context != null ? context.getSharedPreferences(f4107a, 0).getLong(str, j) : j;
    }

    public static float a(String str, Context context, float f) {
        return context != null ? context.getSharedPreferences(f4107a, 0).getFloat(str, f) : f;
    }

    public static int a(String str, Context context, int i) {
        return context != null ? context.getSharedPreferences(f4107a, 0).getInt(str, i) : i;
    }

    public static double a(String str, Context context, double d) {
        try {
            return Double.parseDouble(a(str, context, ""));
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    public static void b(String str, String str2, Context context) {
        if (context != null) {
            context.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }
    }

    public static void b(String str, Context context) {
        if (context != null) {
            context.getSharedPreferences(str, 0).edit().clear().apply();
        }
    }

    public static void a(String str, int i, Context context) {
        if (context != null) {
            context.getSharedPreferences(f4107a, 0).edit().putInt(str, i).apply();
        }
    }

    public static void a(String str, String str2, boolean z, Context context) {
        if (context != null) {
            context.getSharedPreferences(str, 0).edit().putBoolean(str2, z).apply();
        }
    }

    public static void a(String str, long j, Context context) {
        if (context != null) {
            context.getSharedPreferences(f4107a, 0).edit().putLong(str, j).apply();
        }
    }

    public static void a(String str, float f, Context context) {
        if (context != null) {
            context.getSharedPreferences(f4107a, 0).edit().putFloat(str, f).apply();
        }
    }

    public static void a(String str, double d, Context context) {
        if (context != null) {
            c(str, String.valueOf(d), context);
        }
    }

    public static void a(String str, String str2, String str3, Context context) {
        if (context != null) {
            context.getSharedPreferences(str, 0).edit().putString(str2, str3).apply();
        }
    }

    public static void a(String str, String str2, int i, Context context) {
        if (context != null) {
            context.getSharedPreferences(str, 0).edit().putInt(str2, i).apply();
        }
    }

    public static void a(String str, String str2, long j, Context context) {
        if (context != null) {
            context.getSharedPreferences(str, 0).edit().putLong(str2, j).apply();
        }
    }

    public static void c(String str, String str2, Context context) {
        if (context != null) {
            context.getSharedPreferences(f4107a, 4).edit().putString(str, str2).apply();
        }
    }

    public static void a(String str, boolean z, Context context) {
        if (context != null) {
            context.getSharedPreferences(f4107a, 4).edit().putBoolean(str, z).apply();
        }
    }

    public static ArrayList<String> c(String str, Context context) {
        if (context == null) {
            return new ArrayList<>();
        }
        String string = context.getSharedPreferences(f4107a, 0).getString(str, "");
        if ("".equals(string)) {
            return null;
        }
        return new ArrayList<>(Arrays.asList(string.split("#")));
    }

    public static void a(String str, List<String> list, Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(f4107a, 0);
        if (list == null || list.size() <= 0) {
            return;
        }
        String str2 = "";
        for (String str3 : list) {
            str2 = ("".equals(str3) ? str2 + " " : str2 + str3) + "#";
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString(str, str2);
        edit.apply();
    }

    public static <K extends Serializable, V extends Serializable> void a(Context context, String str, Map<K, V> map) {
        try {
            a(f4107a, context, str, (Object) map);
        } catch (Exception unused) {
        }
    }

    public static <K extends Serializable, V extends Serializable> void a(String str, Context context, String str2, Map<K, V> map) {
        try {
            a(str, context, str2, (Object) map);
        } catch (Exception unused) {
        }
    }

    public static <K extends Serializable, V extends Serializable> Map<K, V> a(Context context, String str) {
        try {
            return (Map) c(f4107a, context, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <K extends Serializable, V extends Serializable> Map<K, V> b(String str, Context context, String str2) {
        try {
            return (Map) c(str, context, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void a(String str, Context context, String str2, Object obj) {
        if (obj == null) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(obj);
        String str3 = new String(Base64.encode(byteArrayOutputStream.toByteArray(), 0));
        byteArrayOutputStream.close();
        objectOutputStream.close();
        a(str, str2, str3, context);
    }

    private static Object c(String str, Context context, String str2) {
        String a2 = a(str, str2, context);
        if (a(a2)) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(a2.getBytes(), 0));
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        Object readObject = objectInputStream.readObject();
        byteArrayInputStream.close();
        objectInputStream.close();
        return readObject;
    }

    public static boolean a(String str) {
        return str == null || str.trim().equals("");
    }
}
