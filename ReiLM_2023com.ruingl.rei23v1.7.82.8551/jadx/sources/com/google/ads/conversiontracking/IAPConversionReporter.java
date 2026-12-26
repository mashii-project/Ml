package com.google.ads.conversiontracking;

import android.content.Context;
import com.google.ads.conversiontracking.g;

/* loaded from: classes2.dex */
public class IAPConversionReporter extends GoogleConversionReporter {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2822a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2823b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2824c;
    private final g.d d = g.d.IAP_CONVERSION;
    private final String e;

    public IAPConversionReporter(Context context, String str, String str2, boolean z) {
        this.f2822a = context;
        this.f2824c = str;
        this.e = str2;
        this.f2823b = z;
    }

    @Override // com.google.ads.conversiontracking.GoogleConversionReporter
    public void report() {
        g.c c2 = new g.c().e(this.f2824c).a(this.d).c(this.e);
        if (g.a(this.f2822a, c2, this.f2823b)) {
            a(this.f2822a, c2, true, this.f2823b, true);
        }
    }

    public static void reportWithProductId(Context context, String str, String str2, boolean z) {
        new IAPConversionReporter(context, str, str2, z).report();
    }
}
