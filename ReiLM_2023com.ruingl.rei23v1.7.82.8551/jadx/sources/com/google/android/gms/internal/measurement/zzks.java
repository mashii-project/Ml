package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@19.0.2 */
/* loaded from: classes2.dex */
final class zzks extends zzku {
    private zzks() {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzks(zzkr zzkrVar) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzku
    public final void zza(Object obj, long j) {
        ((zzkg) zzms.zzf(obj, j)).zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzku
    public final <E> void zzb(Object obj, Object obj2, long j) {
        zzkg zzkgVar = (zzkg) zzms.zzf(obj, j);
        zzkg zzkgVar2 = (zzkg) zzms.zzf(obj2, j);
        int size = zzkgVar.size();
        int size2 = zzkgVar2.size();
        if (size > 0 && size2 > 0) {
            if (!zzkgVar.zzc()) {
                zzkgVar = zzkgVar.zzd(size2 + size);
            }
            zzkgVar.addAll(zzkgVar2);
        }
        if (size > 0) {
            zzkgVar2 = zzkgVar;
        }
        zzms.zzs(obj, j, zzkgVar2);
    }
}
