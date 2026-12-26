package gsdk.impl.webview.isolate;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.Locale;
import org.apache.http.message.TokenParser;

/* compiled from: LanguageManager.java */
/* loaded from: classes3.dex */
public class ad {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4055a = "language_config";

    public static Context a(Context context, String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -372468771:
                if (str.equals(ae.e)) {
                    c2 = 0;
                    break;
                }
                break;
            case -372468770:
                if (str.equals(ae.i)) {
                    c2 = 1;
                    break;
                }
                break;
            case 3121:
                if (str.equals(ae.o)) {
                    c2 = 2;
                    break;
                }
                break;
            case 3201:
                if (str.equals(ae.C)) {
                    c2 = 3;
                    break;
                }
                break;
            case 3241:
                if (str.equals(ae.f4058c)) {
                    c2 = 4;
                    break;
                }
                break;
            case 3246:
                if (str.equals(ae.s)) {
                    c2 = 5;
                    break;
                }
                break;
            case 3276:
                if (str.equals(ae.E)) {
                    c2 = 6;
                    break;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    c2 = 7;
                    break;
                }
                break;
            case 3371:
                if (str.equals(ae.G)) {
                    c2 = '\b';
                    break;
                }
                break;
            case 3383:
                if (str.equals(ae.k)) {
                    c2 = '\t';
                    break;
                }
                break;
            case 3428:
                if (str.equals(ae.m)) {
                    c2 = '\n';
                    break;
                }
                break;
            case 3588:
                if (str.equals(ae.u)) {
                    c2 = 11;
                    break;
                }
                break;
            case 3651:
                if (str.equals(ae.y)) {
                    c2 = '\f';
                    break;
                }
                break;
            case 3700:
                if (str.equals(ae.f4059g)) {
                    c2 = TokenParser.CR;
                    break;
                }
                break;
            case 3710:
                if (str.equals(ae.A)) {
                    c2 = 14;
                    break;
                }
                break;
            case 3763:
                if (str.equals(ae.w)) {
                    c2 = 15;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return a(context, 2);
            case 1:
                return a(context, 4);
            case 2:
                return a(context, 7);
            case 3:
                return a(context, 14);
            case 4:
                return a(context, 1);
            case 5:
                return a(context, 9);
            case 6:
                return a(context, 15);
            case 7:
                return a(context, 8);
            case '\b':
                return a(context, 16);
            case '\t':
                return a(context, 5);
            case '\n':
                return a(context, 6);
            case 11:
                return a(context, 10);
            case '\f':
                return a(context, 12);
            case '\r':
                return a(context, 3);
            case 14:
                return a(context, 13);
            case 15:
                return a(context, 11);
            default:
                return a(context, 0);
        }
    }

    public static Context a(Context context, int i) {
        Locale a2 = a(i);
        Locale.setDefault(a2);
        if (!(context instanceof Application)) {
            a(context.getApplicationContext(), a2, i);
        }
        return a(context, a2, i);
    }

    private static Context a(Context context, Locale locale, int i) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (Build.VERSION.SDK_INT >= 24) {
            configuration.setLocale(locale);
            context = context.createConfigurationContext(configuration);
        } else {
            configuration.locale = locale;
        }
        resources.updateConfiguration(configuration, displayMetrics);
        ar.a(f4055a, i, context);
        return context;
    }

    public static Context a(Context context) {
        return a(context, ar.a(f4055a, context, 0));
    }

    private static Locale a(int i) {
        switch (i) {
            case 0:
                return a(Resources.getSystem().getConfiguration());
            case 1:
                return Locale.US;
            case 2:
                return Locale.SIMPLIFIED_CHINESE;
            case 3:
                return new Locale(ae.f4059g, "TH", "TH");
            case 4:
                return Locale.TRADITIONAL_CHINESE;
            case 5:
                return Locale.JAPAN;
            case 6:
                return Locale.KOREA;
            case 7:
                return new Locale(ae.o, "SA");
            case 8:
                return new Locale("in", "ID");
            case 9:
                return new Locale(ae.s, "ES");
            case 10:
                return new Locale(ae.u, "PT");
            case 11:
                return new Locale(ae.w, "VN");
            case 12:
                return new Locale(ae.y, "RU");
            case 13:
                return new Locale(ae.A, "TR");
            case 14:
                return new Locale(ae.C, "DE");
            case 15:
                return new Locale(ae.E, "FR");
            case 16:
                return new Locale(ae.G, "IT");
            default:
                return a(Resources.getSystem().getConfiguration());
        }
    }

    private static Locale a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return configuration.getLocales().get(0);
        }
        return configuration.locale;
    }

    public static String a() {
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        return ("zh".equalsIgnoreCase(language) && ("tw".equalsIgnoreCase(country) || "hk".equalsIgnoreCase(country) || "mo".equalsIgnoreCase(country))) ? ae.i : "in".equalsIgnoreCase(language) ? "id" : language;
    }
}
