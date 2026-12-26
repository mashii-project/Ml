package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class cx {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3122a = new com.google.android.play.core.internal.ag("PatchSliceTaskHandler");

    /* renamed from: b, reason: collision with root package name */
    private final au f3123b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.internal.ca<t> f3124c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cx(au auVar, com.google.android.play.core.internal.ca<t> caVar) {
        this.f3123b = auVar;
        this.f3124c = caVar;
    }

    public final void a(cw cwVar) {
        File f = this.f3123b.f(cwVar.k, cwVar.f3118a, cwVar.f3119b);
        File file = new File(this.f3123b.g(cwVar.k, cwVar.f3118a, cwVar.f3119b), cwVar.f);
        try {
            InputStream inputStream = cwVar.h;
            if (cwVar.e == 2) {
                inputStream = new GZIPInputStream(inputStream, 8192);
            }
            try {
                aw awVar = new aw(f, file);
                File h = this.f3123b.h(cwVar.k, cwVar.f3120c, cwVar.d, cwVar.f);
                if (!h.exists()) {
                    h.mkdirs();
                }
                cz czVar = new cz(this.f3123b, cwVar.k, cwVar.f3120c, cwVar.d, cwVar.f);
                com.google.android.play.core.internal.bh.l(awVar, inputStream, new bn(h, czVar), cwVar.f3121g);
                czVar.d(0);
                inputStream.close();
                f3122a.d("Patching and extraction finished for slice %s of pack %s.", cwVar.f, cwVar.k);
                this.f3124c.a().e(cwVar.j, cwVar.k, cwVar.f, 0);
                try {
                    cwVar.h.close();
                } catch (IOException unused) {
                    f3122a.e("Could not close file for slice %s of pack %s.", cwVar.f, cwVar.k);
                }
            } finally {
            }
        } catch (IOException e) {
            f3122a.b("IOException during patching %s.", e.getMessage());
            throw new bk(String.format("Error patching slice %s of pack %s.", cwVar.f, cwVar.k), e, cwVar.j);
        }
    }
}
