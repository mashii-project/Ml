package com.google.ads.conversiontracking;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.ads.conversiontracking.g;

/* loaded from: classes2.dex */
public class AdWordsConversionReporter extends GoogleConversionReporter {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2808a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2809b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2810c;
    private final g.d d;
    private final String e;
    private final String f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f2811g;

    public AdWordsConversionReporter(Context context, String str, String str2, String str3, boolean z) {
        this(context, str, str2, str3, null, z);
    }

    public AdWordsConversionReporter(Context context, String str, String str2, String str3, String str4, boolean z) {
        g.d dVar;
        this.f2808a = context;
        this.f2809b = str;
        this.f2810c = str2;
        this.e = str3;
        this.f = str4;
        this.f2811g = z;
        if (this instanceof DoubleClickConversionReporter) {
            dVar = g.d.DOUBLECLICK_CONVERSION;
        } else {
            dVar = g.d.GOOGLE_CONVERSION;
        }
        this.d = dVar;
    }

    @Override // com.google.ads.conversiontracking.GoogleConversionReporter
    public void report() {
        boolean z;
        g.c c2 = new g.c().a(this.f2809b).a(this.d).b(this.f2810c).c(this.e);
        String str = this.f;
        if (str != null) {
            c2.d(str);
        }
        if (this.d == g.d.GOOGLE_CONVERSION) {
            c a2 = c.a(this.f2808a);
            a2.c(this.f2809b);
            c2.a(a2.d(this.f2809b));
        }
        if (g.a(this.f2808a, c2, this.f2811g)) {
            try {
                if (this.d == g.d.GOOGLE_CONVERSION) {
                    c2.a(g.a(this.f2808a, this.f2809b));
                    z = true;
                } else {
                    z = false;
                }
                a(this.f2808a, c2, true, this.f2811g, z);
            } catch (Exception e) {
                Log.e("GoogleConversionReporter", "Error sending ping", e);
            }
        }
    }

    public static boolean registerReferrer(Context context, Uri uri) {
        if (uri == null) {
            Log.e("GoogleConversionReporter", "Failed to register referrer from a null click url");
            return false;
        }
        String valueOf = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
        sb.append("Registering: ");
        sb.append(valueOf);
        Log.i("GoogleConversionReporter", sb.toString());
        g.b a2 = g.a(uri);
        if (a2 == null) {
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 31);
            sb2.append("Failed to parse referrer from: ");
            sb2.append(valueOf2);
            Log.w("GoogleConversionReporter", sb2.toString());
            return false;
        }
        boolean a3 = g.a(context, a2);
        if (a3) {
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 25);
            sb3.append("Successfully registered: ");
            sb3.append(valueOf3);
            Log.i("GoogleConversionReporter", sb3.toString());
        } else {
            String valueOf4 = String.valueOf(uri);
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 20);
            sb4.append("Failed to register: ");
            sb4.append(valueOf4);
            Log.w("GoogleConversionReporter", sb4.toString());
        }
        return a3;
    }

    public static void reportWithConversionId(Context context, String str, String str2, String str3, boolean z) {
        new AdWordsConversionReporter(context, str, str2, str3, z).report();
    }

    public static void reportWithConversionId(Context context, String str, String str2, String str3, String str4, boolean z) {
        new AdWordsConversionReporter(context, str, str2, str3, str4, z).report();
    }
}
