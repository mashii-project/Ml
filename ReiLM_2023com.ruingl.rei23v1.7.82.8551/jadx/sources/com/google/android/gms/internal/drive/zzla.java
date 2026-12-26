package com.google.android.gms.internal.drive;

/* loaded from: classes2.dex */
abstract class zzla {
    private static final zzla zztm;
    private static final zzla zztn;

    private zzla() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zza(Object obj, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <L> void zza(Object obj, Object obj2, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzla zzdt() {
        return zztm;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzla zzdu() {
        return zztn;
    }

    static {
        zzlb zzlbVar = null;
        zztm = new zzlc();
        zztn = new zzld();
    }
}
