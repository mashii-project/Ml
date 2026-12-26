package com.google.ads.conversiontracking;

import android.content.Context;
import android.util.Log;
import com.google.ads.conversiontracking.g;
import java.util.Map;

/* loaded from: classes2.dex */
public final class AdWordsRemarketingReporter extends GoogleConversionReporter {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2812a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2813b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f2814c;

    public AdWordsRemarketingReporter(Context context, String str, Map<String, Object> map) {
        this.f2812a = context;
        this.f2813b = str;
        this.f2814c = map;
    }

    public AdWordsRemarketingReporter(Context context, String str) {
        this.f2812a = context;
        this.f2813b = str;
        this.f2814c = null;
    }

    @Override // com.google.ads.conversiontracking.GoogleConversionReporter
    public void report() {
        c a2 = c.a(this.f2812a);
        a2.c(this.f2813b);
        try {
            a(this.f2812a, new g.c().a(this.f2813b).a().a(this.f2814c).a(a2.d(this.f2813b)), false, true, true);
        } catch (Exception e) {
            Log.e("GoogleConversionReporter", "Error sending ping", e);
        }
    }

    public static void reportWithConversionId(Context context, String str, Map<String, Object> map) {
        new AdWordsRemarketingReporter(context, str, map).report();
    }

    public static void reportWithConversionId(Context context, String str) {
        reportWithConversionId(context, str, null);
    }
}
