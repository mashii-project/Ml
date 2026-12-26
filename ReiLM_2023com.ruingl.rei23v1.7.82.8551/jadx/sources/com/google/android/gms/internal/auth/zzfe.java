package com.google.android.gms.internal.auth;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* loaded from: classes2.dex */
public abstract class zzfe {
    private static final zzfe zza;
    private static final zzfe zzb;

    static {
        zzfb zzfbVar = null;
        zza = new zzfc(zzfbVar);
        zzb = new zzfd(zzfbVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzfe(zzfb zzfbVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzfe zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzfe zzd() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zza(Object obj, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> void zzb(Object obj, Object obj2, long j);
}
