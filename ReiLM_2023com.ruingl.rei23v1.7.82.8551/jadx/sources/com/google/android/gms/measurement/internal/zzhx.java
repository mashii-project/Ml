package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@19.0.2 */
/* loaded from: classes2.dex */
final class zzhx implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Uri zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzhz zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhx(zzhz zzhzVar, boolean z, Uri uri, String str, String str2) {
        this.zze = zzhzVar;
        this.zza = z;
        this.zzb = uri;
        this.zzc = str;
        this.zzd = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8 A[Catch: RuntimeException -> 0x0159, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0159, blocks: (B:3:0x0011, B:9:0x007f, B:11:0x008d, B:14:0x009a, B:16:0x00a0, B:17:0x00b4, B:18:0x00c0, B:23:0x00c8, B:27:0x00ef, B:28:0x010d, B:30:0x00fc, B:31:0x0114, B:33:0x011a, B:35:0x0120, B:37:0x0126, B:39:0x012c, B:41:0x0134, B:43:0x013c, B:45:0x0142, B:48:0x0149, B:50:0x002e, B:52:0x0034, B:54:0x003a, B:56:0x0040, B:58:0x0046, B:59:0x0054, B:61:0x0060, B:62:0x006b, B:64:0x0075, B:65:0x0065), top: B:2:0x0011 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bundle zzs;
        Bundle zzs2;
        zzhz zzhzVar = this.zze;
        boolean z = this.zza;
        Uri uri = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        zzhzVar.zza.zzg();
        try {
            zzkz zzv = zzhzVar.zza.zzs.zzv();
            if (!TextUtils.isEmpty(str2)) {
                if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium")) {
                    String valueOf = String.valueOf(str2);
                    zzs = zzv.zzs(Uri.parse(valueOf.length() != 0 ? "https://google.com/search?".concat(valueOf) : new String("https://google.com/search?")));
                    if (zzs != null) {
                        zzs.putString("_cis", "referrer");
                    }
                    if (z && (zzs2 = zzhzVar.zza.zzs.zzv().zzs(uri)) != null) {
                        zzs2.putString("_cis", "intent");
                        if (!zzs2.containsKey("gclid") && zzs != null && zzs.containsKey("gclid")) {
                            zzs2.putString("_cer", String.format("gclid=%s", zzs.getString("gclid")));
                        }
                        zzhzVar.zza.zzG(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzs2);
                        zzhzVar.zza.zzb.zza(str, zzs2);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        zzhzVar.zza.zzs.zzay().zzc().zzb("Activity created with referrer", str2);
                        if (zzhzVar.zza.zzs.zzf().zzs(null, zzdy.zzaa)) {
                            if (zzs != null) {
                                zzhzVar.zza.zzG(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzs);
                                zzhzVar.zza.zzb.zza(str, zzs);
                            } else {
                                zzhzVar.zza.zzs.zzay().zzc().zzb("Referrer does not contain valid parameters", str2);
                            }
                            zzhzVar.zza.zzX("auto", "_ldl", null, true);
                            return;
                        }
                        if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                            zzhzVar.zza.zzs.zzay().zzc().zza("Activity created with data 'referrer' without required params");
                            return;
                        } else {
                            if (TextUtils.isEmpty(str2)) {
                                return;
                            }
                            zzhzVar.zza.zzX("auto", "_ldl", str2, true);
                            return;
                        }
                    }
                    return;
                }
                zzv.zzs.zzay().zzc().zza("Activity created with data 'referrer' without required params");
            }
            zzs = null;
            if (z) {
                zzs2.putString("_cis", "intent");
                if (!zzs2.containsKey("gclid")) {
                    zzs2.putString("_cer", String.format("gclid=%s", zzs.getString("gclid")));
                }
                zzhzVar.zza.zzG(str, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzs2);
                zzhzVar.zza.zzb.zza(str, zzs2);
            }
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (RuntimeException e) {
            zzhzVar.zza.zzs.zzay().zzd().zzb("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
