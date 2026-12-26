package com.google.android.play.core.assetpacks;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bo {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, Double> f3036a = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(String str) {
        this.f3036a.put(str, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized double b(String str) {
        Double d = this.f3036a.get(str);
        if (d == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        return d.doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized double c(String str, cc ccVar) {
        double d;
        double d2 = ((bi) ccVar).e;
        Double.isNaN(d2);
        double d3 = d2 + 1.0d;
        double d4 = ((bi) ccVar).f;
        Double.isNaN(d4);
        d = d3 / d4;
        this.f3036a.put(str, Double.valueOf(d));
        return d;
    }
}
