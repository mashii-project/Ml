package com.google.ads.conversiontracking;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.librarian.c;
import com.google.ads.conversiontracking.i;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f2851a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2852b = false;

    /* renamed from: c, reason: collision with root package name */
    private static long f2853c = -1;
    private static boolean d = true;
    private static boolean e = false;
    private static final Object f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private static e f2854g = null;
    private static boolean h = false;

    /* loaded from: classes2.dex */
    public enum d {
        DOUBLECLICK_AUDIENCE,
        DOUBLECLICK_CONVERSION,
        GOOGLE_CONVERSION,
        IAP_CONVERSION
    }

    public static e a(Context context) {
        e eVar;
        synchronized (f) {
            if (f2854g == null) {
                f2854g = new e(context);
            }
            eVar = f2854g;
        }
        return eVar;
    }

    public static boolean a(Context context, c cVar, boolean z) {
        return a(context, a(cVar), b(cVar), z);
    }

    public static boolean a(Context context, String str, String str2, boolean z) {
        if (f2852b && e) {
            return d;
        }
        if (z) {
            return true;
        }
        boolean z2 = context.getSharedPreferences(str, 0).getBoolean(str2, false);
        if (z2) {
            String valueOf = String.valueOf(str2);
            Log.i("GoogleConversionReporter", valueOf.length() != 0 ? "Already sent ping for conversion ".concat(valueOf) : new String("Already sent ping for conversion "));
        }
        return !z2;
    }

    public static long b(Context context) {
        return context.getSharedPreferences("google_conversion", 0).getLong("last_retry_time", 0L);
    }

    public static void a(Context context, String str, String str2) {
        SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
        edit.putBoolean(str2, true);
        edit.commit();
    }

    public static void c(Context context) {
        SharedPreferences.Editor edit = context.getSharedPreferences("google_conversion", 0).edit();
        edit.putLong("last_retry_time", a());
        edit.commit();
    }

    public static String a(Context context, c cVar) throws NoSuchAlgorithmException {
        return a(context, cVar, new com.google.ads.conversiontracking.a(context).a());
    }

    public static String a(Context context, c cVar, i.a aVar) throws NoSuchAlgorithmException {
        String str;
        String packageName = context.getPackageName();
        try {
            str = context.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("GoogleConversionReporter", "Error to retrieve app version", e2);
            str = "";
        }
        String e3 = aVar == null ? e(context) : null;
        if (!cVar.f2866c && cVar.d == d.DOUBLECLICK_CONVERSION) {
            return a(cVar, packageName, str, aVar, e3);
        }
        if (cVar.d == d.DOUBLECLICK_AUDIENCE) {
            return a(cVar, aVar);
        }
        if (cVar.d == d.IAP_CONVERSION) {
            return c(cVar, packageName, str, aVar, e3);
        }
        return b(cVar, packageName, str, aVar, e3);
    }

    private static void a(Uri.Builder builder, boolean z, Map<String, ?> map) {
        if (!z || map == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            if (entry.getValue() instanceof String) {
                String valueOf = String.valueOf(entry.getKey());
                builder.appendQueryParameter(valueOf.length() != 0 ? "data.".concat(valueOf) : new String("data."), (String) entry.getValue());
            } else if (entry.getValue() instanceof String[]) {
                for (String str : (String[]) entry.getValue()) {
                    String valueOf2 = String.valueOf(entry.getKey());
                    builder.appendQueryParameter(valueOf2.length() != 0 ? "data.".concat(valueOf2) : new String("data."), str);
                }
            }
        }
    }

    public static b a(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("referrer");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        String valueOf = String.valueOf(queryParameter);
        Uri parse = Uri.parse(valueOf.length() != 0 ? "http://hostname/?".concat(valueOf) : new String("http://hostname/?"));
        String queryParameter2 = parse.getQueryParameter("conv");
        String queryParameter3 = parse.getQueryParameter("gclid");
        if (TextUtils.isEmpty(queryParameter2) || TextUtils.isEmpty(queryParameter3)) {
            return null;
        }
        String queryParameter4 = parse.getQueryParameter("ai");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        return new b(queryParameter2, new a(queryParameter3, queryParameter4));
    }

    public static String a(a aVar) {
        if (aVar == null) {
            return "";
        }
        if (TextUtils.isEmpty(aVar.f2860b)) {
            String valueOf = String.valueOf(aVar.f2859a);
            return valueOf.length() != 0 ? "&gclid=".concat(valueOf) : new String("&gclid=");
        }
        String str = aVar.f2859a;
        String str2 = aVar.f2860b;
        StringBuilder sb = new StringBuilder("&gclid=".length() + 2 + String.valueOf(str).length() + "ai".length() + String.valueOf(str2).length());
        sb.append("&gclid=");
        sb.append(str);
        sb.append("&");
        sb.append("ai");
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    private static List<String> a(SharedPreferences sharedPreferences) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            if (a.a((String) entry.getValue()) == null) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList;
    }

    public static boolean a(Context context, final b bVar) {
        if (bVar == null) {
            return false;
        }
        final SharedPreferences sharedPreferences = context.getSharedPreferences("google_conversion_click_referrer", 0);
        final List<String> a2 = a(sharedPreferences);
        if (sharedPreferences.getString(bVar.f2862a, null) == null && sharedPreferences.getAll().size() == 100 && a2.isEmpty()) {
            return false;
        }
        String str = bVar.f2863b.f2859a;
        String str2 = bVar.f2863b.f2860b;
        long j = bVar.f2863b.f2861c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + " ".length() + String.valueOf(str2).length() + " ".length());
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        sb.append(" ");
        sb.append(j);
        final String sb2 = sb.toString();
        synchronized (f2851a) {
            Iterator<String> it = a2.iterator();
            while (it.hasNext()) {
                f2851a.remove(it.next());
            }
            f2851a.put(bVar.f2862a, sb2);
        }
        new Thread(new Runnable() { // from class: com.google.ads.conversiontracking.g.1
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                Iterator it2 = a2.iterator();
                while (it2.hasNext()) {
                    edit.remove((String) it2.next());
                }
                edit.putString(bVar.f2862a, sb2);
                edit.commit();
            }
        }).start();
        return true;
    }

    public static a a(Context context, String str) {
        String str2;
        Map<String, String> map = f2851a;
        synchronized (map) {
            str2 = map.get(str);
        }
        if (str2 == null) {
            str2 = context.getSharedPreferences("google_conversion_click_referrer", 0).getString(str, "");
        }
        return a.a(str2);
    }

    static String a(long j) {
        return String.format(Locale.US, "%d.%03d", Long.valueOf(j / 1000), Long.valueOf(j % 1000));
    }

    private static String a(i.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.b() ? "1" : "0";
    }

    private static void a(StringBuilder sb, i.a aVar, String str) {
        String a2 = a(aVar);
        if (a2 != null) {
            String valueOf = String.valueOf(a2);
            sb.append(valueOf.length() != 0 ? ";dc_lat=".concat(valueOf) : new String(";dc_lat="));
        }
        if (aVar == null) {
            String valueOf2 = String.valueOf(str);
            sb.append(valueOf2.length() != 0 ? ";isu=".concat(valueOf2) : new String(";isu="));
        } else {
            String valueOf3 = String.valueOf(aVar.a());
            sb.append(valueOf3.length() != 0 ? ";dc_rdid=".concat(valueOf3) : new String(";dc_rdid="));
        }
    }

    private static void a(Uri.Builder builder, i.a aVar, String str) {
        if (a(aVar) != null) {
            builder.appendQueryParameter("lat", a(aVar));
        }
        if (aVar != null) {
            builder.appendQueryParameter("rdid", aVar.a());
        } else {
            builder.appendQueryParameter("muid", str);
        }
    }

    public static String a(c cVar, String str, String str2, i.a aVar, String str3) {
        String str4 = cVar.f2864a;
        String valueOf = String.valueOf(Build.VERSION.RELEASE);
        String a2 = a(a());
        StringBuilder sb = new StringBuilder("https://pubads.g.doubleclick.net/activity;xsp=".length() + 13 + String.valueOf(str4).length() + "ait".length() + "bundleid".length() + String.valueOf(str).length() + "appversion".length() + String.valueOf(str2).length() + "osversion".length() + String.valueOf(valueOf).length() + "sdkversion".length() + "ct-sdk-a-v2.2.4".length() + "timestamp".length() + String.valueOf(a2).length());
        sb.append("https://pubads.g.doubleclick.net/activity;xsp=");
        sb.append(str4);
        sb.append(";");
        sb.append("ait");
        sb.append("=");
        sb.append("1");
        sb.append(";");
        sb.append("bundleid");
        sb.append("=");
        sb.append(str);
        sb.append(";");
        sb.append("appversion");
        sb.append("=");
        sb.append(str2);
        sb.append(";");
        sb.append("osversion");
        sb.append("=");
        sb.append(valueOf);
        sb.append(";");
        sb.append("sdkversion");
        sb.append("=");
        sb.append("ct-sdk-a-v2.2.4");
        sb.append(";");
        sb.append("timestamp");
        sb.append("=");
        sb.append(a2);
        StringBuilder sb2 = new StringBuilder(sb.toString());
        a(sb2, aVar, str3);
        return sb2.toString();
    }

    public static String a(c cVar, i.a aVar) {
        if (aVar == null) {
            return null;
        }
        String valueOf = String.valueOf(cVar.f);
        StringBuilder sb = new StringBuilder(valueOf.length() != 0 ? "https://pubads.g.doubleclick.net/activity;dc_iu=".concat(valueOf) : new String("https://pubads.g.doubleclick.net/activity;dc_iu="));
        a(sb, aVar, (String) null);
        if (cVar.i != null) {
            for (Map.Entry entry : cVar.i.entrySet()) {
                String encode = Uri.encode((String) entry.getKey());
                String encode2 = Uri.encode(entry.getValue().toString());
                StringBuilder sb2 = new StringBuilder(String.valueOf(encode).length() + 2 + String.valueOf(encode2).length());
                sb2.append(";");
                sb2.append(encode);
                sb2.append("=");
                sb2.append(encode2);
                sb.append(sb2.toString());
            }
        }
        return sb.toString();
    }

    public static String b(c cVar, String str, String str2, i.a aVar, String str3) {
        String a2 = a(cVar.h);
        Uri.Builder appendQueryParameter = Uri.parse("https://www.googleadservices.com/pagead/conversion/").buildUpon().appendEncodedPath(String.valueOf(cVar.f2864a).concat(c.a.SEPARATOR)).appendQueryParameter("bundleid", str).appendQueryParameter("appversion", str2).appendQueryParameter("osversion", Build.VERSION.RELEASE).appendQueryParameter("sdkversion", "ct-sdk-a-v2.2.4").appendQueryParameter("gms", aVar != null ? "1" : "0");
        a(appendQueryParameter, aVar, str3);
        if (cVar.e != null && cVar.f != null) {
            appendQueryParameter.appendQueryParameter("label", cVar.e).appendQueryParameter("value", cVar.f);
        }
        if (cVar.k != 0) {
            appendQueryParameter.appendQueryParameter("timestamp", a(cVar.k));
        } else {
            appendQueryParameter.appendQueryParameter("timestamp", a(a()));
        }
        if (cVar.f2866c) {
            appendQueryParameter.appendQueryParameter("remarketing_only", "1");
        }
        if (cVar.l) {
            appendQueryParameter.appendQueryParameter("auto", "1");
        }
        if (cVar.f2865b) {
            appendQueryParameter.appendQueryParameter("usage_tracking_enabled", "1");
        } else {
            appendQueryParameter.appendQueryParameter("usage_tracking_enabled", "0");
        }
        if (cVar.f2867g != null) {
            appendQueryParameter.appendQueryParameter("currency_code", cVar.f2867g);
        }
        a(appendQueryParameter, cVar.f2866c, (Map<String, ?>) cVar.i);
        String valueOf = String.valueOf(appendQueryParameter.build());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 0 + String.valueOf(a2).length());
        sb.append(valueOf);
        sb.append(a2);
        return sb.toString();
    }

    public static String c(c cVar, String str, String str2, i.a aVar, String str3) {
        Uri.Builder appendQueryParameter = Uri.parse("https://www.googleadservices.com/pagead/conversion/").buildUpon().appendQueryParameter("sku", cVar.j).appendQueryParameter("value", cVar.f).appendQueryParameter("bundleid", str).appendQueryParameter("appversion", str2).appendQueryParameter("osversion", Build.VERSION.RELEASE).appendQueryParameter("sdkversion", "ct-sdk-a-v2.2.4").appendQueryParameter("timestamp", a(a()));
        a(appendQueryParameter, aVar, str3);
        return appendQueryParameter.build().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.ads.conversiontracking.g$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2858a;

        static {
            int[] iArr = new int[d.values().length];
            f2858a = iArr;
            try {
                iArr[d.DOUBLECLICK_CONVERSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2858a[d.IAP_CONVERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2858a[d.GOOGLE_CONVERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static String a(c cVar) {
        int i = AnonymousClass2.f2858a[cVar.d.ordinal()];
        return i != 1 ? i != 2 ? "google_nonrepeatable_conversion" : "iap_nonrepeatable_conversion" : "doubleclick_nonrepeatable_conversion";
    }

    public static String b(c cVar) {
        int i = AnonymousClass2.f2858a[cVar.d.ordinal()];
        if (i != 1) {
            return i != 2 ? cVar.e : String.format("google_iap_ping:%s", cVar.j);
        }
        return cVar.f2864a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a() {
        if (f2852b) {
            long j = f2853c;
            if (j >= 0) {
                return j;
            }
        }
        return System.currentTimeMillis();
    }

    private static String e(Context context) throws NoSuchAlgorithmException {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null) {
            string = "null";
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(string.getBytes());
        return s.a(messageDigest.digest(), false);
    }

    public static boolean d(Context context) {
        if (f2852b) {
            return h;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static String a(String str) {
        if (((String) a(str)).length() != 0) {
            return str;
        }
        throw new IllegalStateException("Parameter cannot be empty string");
    }

    public static <T> T a(T t) {
        t.getClass();
        return t;
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f2862a;

        /* renamed from: b, reason: collision with root package name */
        private final a f2863b;

        public b(String str, a aVar) {
            this.f2862a = str;
            this.f2863b = aVar;
        }
    }

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f2859a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2860b;

        /* renamed from: c, reason: collision with root package name */
        private final long f2861c;

        private a(String str, String str2, long j) {
            this.f2859a = str;
            this.f2860b = str2;
            this.f2861c = j;
        }

        public a(String str, String str2) {
            this(str, str2, g.a());
        }

        public boolean a() {
            return this.f2861c + 7776000000L < g.a();
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] split = str.split(" ");
            if (split.length != 3) {
                return null;
            }
            try {
                a aVar = new a(split[0], split[1], Long.parseLong(split[2]));
                if (aVar.a()) {
                    return null;
                }
                return aVar;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private String f2864a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f2865b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2866c;
        private d d;
        private String e;
        private String f;

        /* renamed from: g, reason: collision with root package name */
        private String f2867g;
        private a h;
        private Map<String, ?> i;
        private String j;
        private long k;
        private boolean l;

        public c a(String str) {
            this.f2864a = str;
            return this;
        }

        public c a() {
            this.f2866c = true;
            return this;
        }

        public c a(d dVar) {
            this.d = dVar;
            return this;
        }

        public c b(String str) {
            this.e = str;
            return this;
        }

        public c c(String str) {
            this.f = str;
            return this;
        }

        public c d(String str) {
            this.f2867g = str;
            return this;
        }

        public c a(a aVar) {
            this.h = aVar;
            return this;
        }

        public c a(Map<String, ?> map) {
            this.i = map;
            return this;
        }

        public c e(String str) {
            this.j = str;
            return this;
        }

        public c a(boolean z) {
            this.f2865b = z;
            return this;
        }

        public c a(long j) {
            this.k = TimeUnit.MILLISECONDS.toSeconds(j);
            return this;
        }

        public c b() {
            this.l = true;
            return this;
        }
    }
}
