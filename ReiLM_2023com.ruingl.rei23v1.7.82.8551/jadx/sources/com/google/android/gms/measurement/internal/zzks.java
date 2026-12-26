package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.adjust.sdk.AdjustConfig;
import com.bytedance.common.utility.date.a;
import com.facebook.appevents.codeless.internal.Constants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzna;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzpo;
import com.google.android.gms.internal.measurement.zzpx;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;
import org.apache.http.HttpHeaders;

/* compiled from: com.google.android.gms:play-services-measurement@@19.0.2 */
/* loaded from: classes2.dex */
public final class zzks implements zzgq {
    private static volatile zzks zzb;
    private long zzA;
    private final Map<String, zzag> zzB;
    long zza;
    private final zzfm zzc;
    private final zzer zzd;
    private zzaj zze;
    private zzet zzf;
    private zzkg zzg;
    private zzz zzh;
    private final zzku zzi;
    private zzif zzj;
    private zzjp zzk;
    private final zzkj zzl;
    private zzfd zzm;
    private final zzfv zzn;
    private boolean zzp;
    private List<Runnable> zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private FileLock zzw;
    private FileChannel zzx;
    private List<Long> zzy;
    private List<Long> zzz;
    private boolean zzo = false;
    private final zzky zzC = new zzkp(this);

    zzks(zzkt zzktVar, zzfv zzfvVar) {
        Preconditions.checkNotNull(zzktVar);
        this.zzn = zzfv.zzp(zzktVar.zza, null, null);
        this.zzA = -1L;
        this.zzl = new zzkj(this);
        zzku zzkuVar = new zzku(this);
        zzkuVar.zzZ();
        this.zzi = zzkuVar;
        zzer zzerVar = new zzer(this);
        zzerVar.zzZ();
        this.zzd = zzerVar;
        zzfm zzfmVar = new zzfm(this);
        zzfmVar.zzZ();
        this.zzc = zzfmVar;
        this.zzB = new HashMap();
        zzaz().zzp(new zzkk(this, zzktVar));
    }

    static final void zzY(com.google.android.gms.internal.measurement.zzfn zzfnVar, int i, String str) {
        List<com.google.android.gms.internal.measurement.zzfs> zzp = zzfnVar.zzp();
        for (int i2 = 0; i2 < zzp.size(); i2++) {
            if ("_err".equals(zzp.get(i2).zzg())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzfr zze = com.google.android.gms.internal.measurement.zzfs.zze();
        zze.zzj("_err");
        zze.zzi(Long.valueOf(i).longValue());
        com.google.android.gms.internal.measurement.zzfs zzaA = zze.zzaA();
        com.google.android.gms.internal.measurement.zzfr zze2 = com.google.android.gms.internal.measurement.zzfs.zze();
        zze2.zzj("_ev");
        zze2.zzk(str);
        com.google.android.gms.internal.measurement.zzfs zzaA2 = zze2.zzaA();
        zzfnVar.zzf(zzaA);
        zzfnVar.zzf(zzaA2);
    }

    static final void zzZ(com.google.android.gms.internal.measurement.zzfn zzfnVar, String str) {
        List<com.google.android.gms.internal.measurement.zzfs> zzp = zzfnVar.zzp();
        for (int i = 0; i < zzp.size(); i++) {
            if (str.equals(zzp.get(i).zzg())) {
                zzfnVar.zzh(i);
                return;
            }
        }
    }

    private final zzp zzaa(String str) {
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        zzg zzj = zzajVar.zzj(str);
        if (zzj == null || TextUtils.isEmpty(zzj.zzw())) {
            zzay().zzc().zzb("No app data available; dropping", str);
            return null;
        }
        Boolean zzab = zzab(zzj);
        if (zzab == null || zzab.booleanValue()) {
            String zzz = zzj.zzz();
            String zzw = zzj.zzw();
            long zzb2 = zzj.zzb();
            String zzv = zzj.zzv();
            long zzm = zzj.zzm();
            long zzj2 = zzj.zzj();
            boolean zzaj = zzj.zzaj();
            String zzx = zzj.zzx();
            long zza = zzj.zza();
            boolean zzai = zzj.zzai();
            String zzr = zzj.zzr();
            Boolean zzq = zzj.zzq();
            long zzk = zzj.zzk();
            List<String> zzC = zzj.zzC();
            zzot.zzc();
            return new zzp(str, zzz, zzw, zzb2, zzv, zzm, zzj2, (String) null, zzaj, false, zzx, zza, 0L, 0, zzai, false, zzr, zzq, zzk, zzC, zzg().zzs(str, zzdy.zzad) ? zzj.zzy() : null, zzh(str).zzi());
        }
        zzay().zzd().zzb("App version does not match; dropping. appId", zzel.zzn(str));
        return null;
    }

    private final Boolean zzab(zzg zzgVar) {
        try {
            if (zzgVar.zzb() == -2147483648L) {
                String str = Wrappers.packageManager(this.zzn.zzau()).getPackageInfo(zzgVar.zzt(), 0).versionName;
                String zzw = zzgVar.zzw();
                if (zzw != null && zzw.equals(str)) {
                    return true;
                }
            } else {
                if (zzgVar.zzb() == Wrappers.packageManager(this.zzn.zzau()).getPackageInfo(zzgVar.zzt(), 0).versionCode) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void zzac() {
        zzaz().zzg();
        if (this.zzt || this.zzu || this.zzv) {
            zzay().zzj().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzt), Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv));
            return;
        }
        zzay().zzj().zza("Stopping uploading service(s)");
        List<Runnable> list = this.zzq;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        ((List) Preconditions.checkNotNull(this.zzq)).clear();
    }

    private final void zzad(com.google.android.gms.internal.measurement.zzfx zzfxVar, long j, boolean z) {
        zzkx zzkxVar;
        String str = true != z ? "_lte" : "_se";
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        zzkx zzp = zzajVar.zzp(zzfxVar.zzal(), str);
        if (zzp == null || zzp.zze == null) {
            zzkxVar = new zzkx(zzfxVar.zzal(), "auto", str, zzav().currentTimeMillis(), Long.valueOf(j));
        } else {
            zzkxVar = new zzkx(zzfxVar.zzal(), "auto", str, zzav().currentTimeMillis(), Long.valueOf(((Long) zzp.zze).longValue() + j));
        }
        com.google.android.gms.internal.measurement.zzgg zzd = com.google.android.gms.internal.measurement.zzgh.zzd();
        zzd.zzf(str);
        zzd.zzg(zzav().currentTimeMillis());
        zzd.zze(((Long) zzkxVar.zze).longValue());
        com.google.android.gms.internal.measurement.zzgh zzaA = zzd.zzaA();
        int zza = zzku.zza(zzfxVar, str);
        if (zza < 0) {
            zzfxVar.zzl(zzaA);
        } else {
            zzfxVar.zzai(zza, zzaA);
        }
        if (j > 0) {
            zzaj zzajVar2 = this.zze;
            zzak(zzajVar2);
            zzajVar2.zzN(zzkxVar);
            zzay().zzj().zzc("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", zzkxVar.zze);
        }
    }

    private final void zzae(com.google.android.gms.internal.measurement.zzfn zzfnVar, com.google.android.gms.internal.measurement.zzfn zzfnVar2) {
        Preconditions.checkArgument("_e".equals(zzfnVar.zzo()));
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfs zzC = zzku.zzC(zzfnVar.zzaA(), "_et");
        if (zzC == null || !zzC.zzw() || zzC.zzd() <= 0) {
            return;
        }
        long zzd = zzC.zzd();
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfs zzC2 = zzku.zzC(zzfnVar2.zzaA(), "_et");
        if (zzC2 != null && zzC2.zzd() > 0) {
            zzd += zzC2.zzd();
        }
        zzak(this.zzi);
        zzku.zzA(zzfnVar2, "_et", Long.valueOf(zzd));
        zzak(this.zzi);
        zzku.zzA(zzfnVar, "_fr", 1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0238  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzaf() {
        long max;
        long j;
        zzaz().zzg();
        zzB();
        if (this.zza > 0) {
            long abs = a.HOUR - Math.abs(zzav().elapsedRealtime() - this.zza);
            if (abs > 0) {
                zzay().zzj().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                zzm().zzc();
                zzkg zzkgVar = this.zzg;
                zzak(zzkgVar);
                zzkgVar.zza();
                return;
            }
            this.zza = 0L;
        }
        if (!this.zzn.zzM() || !zzai()) {
            zzay().zzj().zza("Nothing to upload or uploading impossible");
            zzm().zzc();
            zzkg zzkgVar2 = this.zzg;
            zzak(zzkgVar2);
            zzkgVar2.zza();
            return;
        }
        long currentTimeMillis = zzav().currentTimeMillis();
        zzg();
        long max2 = Math.max(0L, zzdy.zzz.zza(null).longValue());
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        boolean z = true;
        if (!zzajVar.zzJ()) {
            zzaj zzajVar2 = this.zze;
            zzak(zzajVar2);
            if (!zzajVar2.zzI()) {
                z = false;
            }
        }
        if (z) {
            String zzl = zzg().zzl();
            if (TextUtils.isEmpty(zzl) || ".none.".equals(zzl)) {
                zzg();
                max = Math.max(0L, zzdy.zzt.zza(null).longValue());
            } else {
                zzg();
                max = Math.max(0L, zzdy.zzu.zza(null).longValue());
            }
        } else {
            zzg();
            max = Math.max(0L, zzdy.zzs.zza(null).longValue());
        }
        long zza = this.zzk.zzc.zza();
        long zza2 = this.zzk.zzd.zza();
        zzaj zzajVar3 = this.zze;
        zzak(zzajVar3);
        boolean z2 = z;
        long zzd = zzajVar3.zzd();
        zzaj zzajVar4 = this.zze;
        zzak(zzajVar4);
        long max3 = Math.max(zzd, zzajVar4.zze());
        if (max3 != 0) {
            long abs2 = currentTimeMillis - Math.abs(max3 - currentTimeMillis);
            long abs3 = Math.abs(zza - currentTimeMillis);
            long abs4 = currentTimeMillis - Math.abs(zza2 - currentTimeMillis);
            long max4 = Math.max(currentTimeMillis - abs3, abs4);
            j = abs2 + max2;
            if (z2 && max4 > 0) {
                j = Math.min(abs2, max4) + max;
            }
            zzku zzkuVar = this.zzi;
            zzak(zzkuVar);
            if (!zzkuVar.zzx(max4, max)) {
                j = max4 + max;
            }
            if (abs4 != 0 && abs4 >= abs2) {
                int i = 0;
                while (true) {
                    zzg();
                    if (i >= Math.min(20, Math.max(0, zzdy.zzB.zza(null).intValue()))) {
                        break;
                    }
                    zzg();
                    j += Math.max(0L, zzdy.zzA.zza(null).longValue()) * (1 << i);
                    if (j > abs4) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            if (j == 0) {
                zzer zzerVar = this.zzd;
                zzak(zzerVar);
                if (zzerVar.zzc()) {
                    long zza3 = this.zzk.zzb.zza();
                    zzg();
                    long max5 = Math.max(0L, zzdy.zzq.zza(null).longValue());
                    zzku zzkuVar2 = this.zzi;
                    zzak(zzkuVar2);
                    if (!zzkuVar2.zzx(zza3, max5)) {
                        j = Math.max(j, zza3 + max5);
                    }
                    zzm().zzc();
                    long currentTimeMillis2 = j - zzav().currentTimeMillis();
                    if (currentTimeMillis2 <= 0) {
                        zzg();
                        currentTimeMillis2 = Math.max(0L, zzdy.zzv.zza(null).longValue());
                        this.zzk.zzc.zzb(zzav().currentTimeMillis());
                    }
                    zzay().zzj().zzb("Upload scheduled in approximately ms", Long.valueOf(currentTimeMillis2));
                    zzkg zzkgVar3 = this.zzg;
                    zzak(zzkgVar3);
                    zzkgVar3.zzd(currentTimeMillis2);
                    return;
                }
                zzay().zzj().zza("No network");
                zzm().zzb();
                zzkg zzkgVar4 = this.zzg;
                zzak(zzkgVar4);
                zzkgVar4.zza();
                return;
            }
            zzay().zzj().zza("Next upload time is 0");
            zzm().zzc();
            zzkg zzkgVar5 = this.zzg;
            zzak(zzkgVar5);
            zzkgVar5.zza();
            return;
        }
        j = 0;
        if (j == 0) {
        }
    }

    private final boolean zzag(zzp zzpVar) {
        zzot.zzc();
        return zzg().zzs(zzpVar.zza, zzdy.zzad) ? (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzu) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true : (TextUtils.isEmpty(zzpVar.zzb) && TextUtils.isEmpty(zzpVar.zzq)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:430:0x0ce7, code lost:
    
        if (r10 > (com.google.android.gms.measurement.internal.zzaf.zzA() + r8)) goto L419;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0640 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0658 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04eb A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0987 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x09d0 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x09f3 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0a74 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0aa0 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0cd7 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0d5e A[Catch: all -> 0x0e20, TRY_LEAVE, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0d7a A[Catch: SQLiteException -> 0x0d92, all -> 0x0e20, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x0d92, blocks: (B:438:0x0d6b, B:440:0x0d7a), top: B:437:0x0d6b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03c7 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x048c A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0630 A[Catch: all -> 0x0e20, TryCatch #0 {all -> 0x0e20, blocks: (B:3:0x0010, B:5:0x0028, B:8:0x0030, B:9:0x0058, B:12:0x006a, B:15:0x0091, B:17:0x00c7, B:20:0x00d9, B:22:0x00e3, B:25:0x069e, B:26:0x010b, B:28:0x0119, B:31:0x0139, B:33:0x013f, B:35:0x0151, B:37:0x015f, B:39:0x016f, B:41:0x017c, B:46:0x0181, B:49:0x019a, B:66:0x03c7, B:67:0x03d3, B:70:0x03de, B:74:0x0401, B:75:0x03f0, B:84:0x0480, B:86:0x048c, B:89:0x049f, B:91:0x04b0, B:93:0x04bc, B:97:0x0630, B:99:0x063a, B:101:0x0640, B:102:0x0658, B:104:0x066b, B:105:0x0683, B:106:0x068c, B:113:0x04eb, B:115:0x04fa, B:118:0x050f, B:120:0x0521, B:122:0x052d, B:129:0x054f, B:131:0x0565, B:133:0x0571, B:136:0x0584, B:138:0x0597, B:140:0x05e0, B:141:0x05e7, B:143:0x05ed, B:145:0x05f7, B:146:0x05fe, B:148:0x0604, B:150:0x0610, B:151:0x0622, B:154:0x0409, B:156:0x0415, B:158:0x0421, B:162:0x0466, B:163:0x043e, B:166:0x0450, B:168:0x0456, B:170:0x0460, B:175:0x01fa, B:178:0x0204, B:180:0x0212, B:182:0x025d, B:183:0x0230, B:185:0x0241, B:193:0x026e, B:195:0x029d, B:196:0x02c7, B:198:0x02fe, B:199:0x0304, B:202:0x0310, B:204:0x0346, B:205:0x0361, B:207:0x0367, B:209:0x0375, B:211:0x0388, B:212:0x037d, B:220:0x038f, B:223:0x0396, B:224:0x03ae, B:240:0x06b9, B:242:0x06c7, B:244:0x06d2, B:246:0x0706, B:247:0x06da, B:249:0x06e5, B:251:0x06eb, B:253:0x06f7, B:255:0x0701, B:262:0x070b, B:263:0x0717, B:266:0x071f, B:269:0x0731, B:270:0x073d, B:272:0x0745, B:273:0x076a, B:275:0x078f, B:277:0x07a0, B:279:0x07a6, B:281:0x07b2, B:282:0x07e3, B:284:0x07e9, B:288:0x07f7, B:286:0x07fb, B:290:0x07fe, B:291:0x0801, B:292:0x080f, B:294:0x0815, B:296:0x0825, B:297:0x082c, B:299:0x0838, B:301:0x083f, B:304:0x0842, B:306:0x0880, B:307:0x0893, B:309:0x0899, B:312:0x08b1, B:314:0x08cc, B:316:0x08e3, B:318:0x08e8, B:320:0x08ec, B:322:0x08f0, B:324:0x08fa, B:325:0x0904, B:327:0x0908, B:329:0x090e, B:330:0x091e, B:331:0x0927, B:334:0x0b7b, B:335:0x0932, B:401:0x0949, B:338:0x0965, B:340:0x0987, B:341:0x098f, B:343:0x0995, B:347:0x09a7, B:352:0x09d0, B:353:0x09f3, B:355:0x09ff, B:357:0x0a14, B:358:0x0a55, B:361:0x0a6d, B:363:0x0a74, B:365:0x0a83, B:367:0x0a87, B:369:0x0a8b, B:371:0x0a8f, B:372:0x0a9b, B:373:0x0aa0, B:375:0x0aa6, B:377:0x0ac2, B:378:0x0ac7, B:379:0x0b78, B:381:0x0ae0, B:383:0x0ae8, B:386:0x0b13, B:388:0x0b3f, B:389:0x0b4e, B:392:0x0b5e, B:394:0x0b68, B:395:0x0af9, B:399:0x09bb, B:405:0x0950, B:407:0x0b83, B:409:0x0b8f, B:410:0x0b95, B:411:0x0b9d, B:413:0x0ba3, B:416:0x0bbc, B:418:0x0bcd, B:419:0x0c41, B:421:0x0c47, B:423:0x0c5f, B:426:0x0c66, B:427:0x0c95, B:429:0x0cd7, B:431:0x0d0c, B:433:0x0d10, B:434:0x0d1b, B:436:0x0d5e, B:438:0x0d6b, B:440:0x0d7a, B:444:0x0d94, B:447:0x0dad, B:448:0x0ce9, B:449:0x0c6e, B:451:0x0c7a, B:452:0x0c7e, B:453:0x0dc5, B:456:0x0dd9, B:457:0x0dfc, B:464:0x0de9, B:465:0x0be5, B:467:0x0beb, B:469:0x0bf5, B:470:0x0bfc, B:475:0x0c0c, B:476:0x0c13, B:478:0x0c32, B:479:0x0c39, B:480:0x0c36, B:481:0x0c10, B:483:0x0bf9, B:485:0x074a, B:487:0x0750, B:491:0x0e0e), top: B:2:0x0010, inners: #1, #2, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzah(String str, long j) {
        String str2;
        long j2;
        long j3;
        zzkr zzkrVar;
        zzaj zzajVar;
        com.google.android.gms.internal.measurement.zzfy zzfyVar;
        long currentTimeMillis;
        long zzm;
        ContentValues contentValues;
        long parseLong;
        int zzc;
        long j4;
        SecureRandom secureRandom;
        com.google.android.gms.internal.measurement.zzfx zzfxVar;
        zzkr zzkrVar2;
        zzap zzapVar;
        Long l;
        long zzr;
        String str3;
        String str4;
        boolean z;
        int i;
        String str5;
        com.google.android.gms.internal.measurement.zzfx zzfxVar2;
        int i2;
        String str6;
        String str7;
        com.google.android.gms.internal.measurement.zzfx zzfxVar3;
        int i3;
        String str8;
        com.google.android.gms.internal.measurement.zzfx zzfxVar4;
        int i4;
        int i5;
        String str9;
        String str10;
        int i6;
        com.google.android.gms.internal.measurement.zzfn zzfnVar;
        int i7;
        int i8;
        com.google.android.gms.internal.measurement.zzfn zzfnVar2;
        char c2;
        String str11 = "_sn";
        String str12 = "_npa";
        String str13 = "_ai";
        zzaj zzajVar2 = this.zze;
        zzak(zzajVar2);
        zzajVar2.zzw();
        try {
            zzkr zzkrVar3 = new zzkr(this, null);
            zzaj zzajVar3 = this.zze;
            zzak(zzajVar3);
            zzajVar3.zzW(null, j, this.zzA, zzkrVar3);
            List<com.google.android.gms.internal.measurement.zzfo> list = zzkrVar3.zzc;
            if (list != null && !list.isEmpty()) {
                com.google.android.gms.internal.measurement.zzfx zzbv = zzkrVar3.zza.zzbv();
                zzbv.zzp();
                boolean zzs = zzg().zzs(zzkrVar3.zza.zzy(), zzdy.zzT);
                com.google.android.gms.internal.measurement.zzfn zzfnVar3 = null;
                com.google.android.gms.internal.measurement.zzfn zzfnVar4 = null;
                int i9 = -1;
                int i10 = 0;
                int i11 = -1;
                long j5 = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    String str14 = "_fr";
                    String str15 = "_et";
                    str2 = str12;
                    j2 = j5;
                    if (i10 >= zzkrVar3.zzc.size()) {
                        break;
                    }
                    com.google.android.gms.internal.measurement.zzfn zzbv2 = zzkrVar3.zzc.get(i10).zzbv();
                    zzfm zzfmVar = this.zzc;
                    zzak(zzfmVar);
                    int i14 = i10;
                    if (zzfmVar.zzo(zzkrVar3.zza.zzy(), zzbv2.zzo())) {
                        zzay().zzk().zzc("Dropping blocked raw event. appId", zzel.zzn(zzkrVar3.zza.zzy()), this.zzn.zzj().zzd(zzbv2.zzo()));
                        zzfm zzfmVar2 = this.zzc;
                        zzak(zzfmVar2);
                        if (!zzfmVar2.zzm(zzkrVar3.zza.zzy())) {
                            zzfm zzfmVar3 = this.zzc;
                            zzak(zzfmVar3);
                            if (!zzfmVar3.zzp(zzkrVar3.zza.zzy()) && !"_err".equals(zzbv2.zzo())) {
                                zzv().zzM(this.zzC, zzkrVar3.zza.zzy(), 11, "_ev", zzbv2.zzo(), 0);
                            }
                        }
                        str3 = str13;
                        zzfxVar4 = zzbv;
                        z = zzs;
                        j5 = j2;
                        i7 = i14;
                        str10 = str11;
                    } else {
                        if (zzbv2.zzo().equals(zzgs.zza(str13))) {
                            zzbv2.zzi(str13);
                            zzay().zzj().zza("Renaming ad_impression to _ai");
                            if (Log.isLoggable(zzay().zzq(), 5)) {
                                int i15 = 0;
                                while (i15 < zzbv2.zza()) {
                                    String str16 = str13;
                                    if (FirebaseAnalytics.Param.AD_PLATFORM.equals(zzbv2.zzn(i15).zzg()) && !TextUtils.isEmpty(zzbv2.zzn(i15).zzh()) && AdjustConfig.AD_REVENUE_ADMOB.equalsIgnoreCase(zzbv2.zzn(i15).zzh())) {
                                        zzay().zzl().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i15++;
                                    str13 = str16;
                                }
                            }
                        }
                        str3 = str13;
                        zzfm zzfmVar4 = this.zzc;
                        zzak(zzfmVar4);
                        boolean zzn = zzfmVar4.zzn(zzkrVar3.zza.zzy(), zzbv2.zzo());
                        if (zzn) {
                            str4 = str11;
                            z = zzs;
                        } else {
                            zzak(this.zzi);
                            String zzo = zzbv2.zzo();
                            Preconditions.checkNotEmpty(zzo);
                            z = zzs;
                            int hashCode = zzo.hashCode();
                            str4 = str11;
                            if (hashCode == 94660) {
                                if (zzo.equals("_in")) {
                                    c2 = 0;
                                    if (c2 != 0) {
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                }
                            } else if (hashCode != 95025) {
                                if (hashCode == 95027 && zzo.equals("_ui")) {
                                    c2 = 1;
                                    if (c2 != 0 && c2 != 1 && c2 != 2) {
                                        i2 = i9;
                                        str6 = "_fr";
                                        str5 = "_et";
                                        i = i11;
                                        zzn = false;
                                        str7 = "_e";
                                        zzfxVar2 = zzbv;
                                        if (zzn) {
                                            ArrayList arrayList = new ArrayList(zzbv2.zzp());
                                            int i16 = -1;
                                            int i17 = -1;
                                            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                                                if ("value".equals(((com.google.android.gms.internal.measurement.zzfs) arrayList.get(i18)).zzg())) {
                                                    i16 = i18;
                                                } else if (FirebaseAnalytics.Param.CURRENCY.equals(((com.google.android.gms.internal.measurement.zzfs) arrayList.get(i18)).zzg())) {
                                                    i17 = i18;
                                                }
                                            }
                                            if (i16 != -1) {
                                                if (((com.google.android.gms.internal.measurement.zzfs) arrayList.get(i16)).zzw() || ((com.google.android.gms.internal.measurement.zzfs) arrayList.get(i16)).zzu()) {
                                                    if (i17 != -1) {
                                                        String zzh = ((com.google.android.gms.internal.measurement.zzfs) arrayList.get(i17)).zzh();
                                                        if (zzh.length() == 3) {
                                                            int i19 = 0;
                                                            while (i19 < zzh.length()) {
                                                                int codePointAt = zzh.codePointAt(i19);
                                                                if (Character.isLetter(codePointAt)) {
                                                                    i19 += Character.charCount(codePointAt);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    zzay().zzl().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                                    zzbv2.zzh(i16);
                                                    zzZ(zzbv2, "_c");
                                                    zzY(zzbv2, 19, FirebaseAnalytics.Param.CURRENCY);
                                                    break;
                                                }
                                                zzay().zzl().zza("Value must be specified with a numeric type.");
                                                zzbv2.zzh(i16);
                                                zzZ(zzbv2, "_c");
                                                zzY(zzbv2, 18, "value");
                                            }
                                            if (str7.equals(zzbv2.zzo())) {
                                                zzfxVar4 = zzfxVar2;
                                                i4 = i2;
                                                if ("_vs".equals(zzbv2.zzo())) {
                                                    zzak(this.zzi);
                                                    str9 = str5;
                                                    if (zzku.zzC(zzbv2.zzaA(), str9) == null) {
                                                        if (zzfnVar3 == null || Math.abs(zzfnVar3.zzc() - zzbv2.zzc()) > 1000) {
                                                            i11 = i;
                                                            zzfnVar4 = zzbv2;
                                                            i9 = i12;
                                                        } else {
                                                            com.google.android.gms.internal.measurement.zzfn clone = zzfnVar3.clone();
                                                            if (zzaj(clone, zzbv2)) {
                                                                i6 = i;
                                                                zzfxVar4.zzO(i6, clone);
                                                                i9 = i4;
                                                                zzfnVar = null;
                                                                zzfnVar3 = null;
                                                            } else {
                                                                i6 = i;
                                                                zzfnVar = zzbv2;
                                                                i9 = i12;
                                                            }
                                                            zzfnVar4 = zzfnVar;
                                                            i11 = i6;
                                                        }
                                                        str10 = str4;
                                                    } else {
                                                        i5 = i;
                                                        str10 = str4;
                                                        i11 = i5;
                                                        i9 = i4;
                                                    }
                                                } else {
                                                    i5 = i;
                                                    str9 = str5;
                                                    if (zzg().zzs(zzkrVar3.zza.zzy(), zzdy.zzag) && "_ab".equals(zzbv2.zzo())) {
                                                        zzak(this.zzi);
                                                        if (zzku.zzC(zzbv2.zzaA(), str9) == null && zzfnVar3 != null && Math.abs(zzfnVar3.zzc() - zzbv2.zzc()) <= 4000) {
                                                            com.google.android.gms.internal.measurement.zzfn clone2 = zzfnVar3.clone();
                                                            zzae(clone2, zzbv2);
                                                            Preconditions.checkArgument(str7.equals(clone2.zzo()));
                                                            zzak(this.zzi);
                                                            str10 = str4;
                                                            com.google.android.gms.internal.measurement.zzfs zzC = zzku.zzC(clone2.zzaA(), str10);
                                                            zzak(this.zzi);
                                                            com.google.android.gms.internal.measurement.zzfs zzC2 = zzku.zzC(clone2.zzaA(), "_sc");
                                                            zzak(this.zzi);
                                                            com.google.android.gms.internal.measurement.zzfs zzC3 = zzku.zzC(clone2.zzaA(), "_si");
                                                            String zzh2 = zzC != null ? zzC.zzh() : "";
                                                            if (!TextUtils.isEmpty(zzh2)) {
                                                                zzak(this.zzi);
                                                                zzku.zzA(zzbv2, str10, zzh2);
                                                            }
                                                            String zzh3 = zzC2 != null ? zzC2.zzh() : "";
                                                            if (!TextUtils.isEmpty(zzh3)) {
                                                                zzak(this.zzi);
                                                                zzku.zzA(zzbv2, "_sc", zzh3);
                                                            }
                                                            if (zzC3 != null) {
                                                                zzak(this.zzi);
                                                                zzku.zzA(zzbv2, "_si", Long.valueOf(zzC3.zzd()));
                                                            }
                                                            zzfxVar4.zzO(i5, clone2);
                                                            i11 = i5;
                                                            i9 = i4;
                                                            zzfnVar3 = null;
                                                        }
                                                    }
                                                    str10 = str4;
                                                    i11 = i5;
                                                    i9 = i4;
                                                }
                                                if (!z) {
                                                }
                                                j5 = j2;
                                                i7 = i14;
                                                zzkrVar3.zzc.set(i7, zzbv2.zzaA());
                                                i12++;
                                                zzfxVar4.zzj(zzbv2);
                                            } else {
                                                zzak(this.zzi);
                                                if (zzku.zzC(zzbv2.zzaA(), str6) == null) {
                                                    if (zzfnVar4 == null || Math.abs(zzfnVar4.zzc() - zzbv2.zzc()) > 1000) {
                                                        zzfxVar4 = zzfxVar2;
                                                        zzfnVar3 = zzbv2;
                                                        i9 = i2;
                                                        i11 = i12;
                                                    } else {
                                                        com.google.android.gms.internal.measurement.zzfn clone3 = zzfnVar4.clone();
                                                        if (zzaj(zzbv2, clone3)) {
                                                            zzfxVar4 = zzfxVar2;
                                                            i8 = i2;
                                                            zzfxVar4.zzO(i8, clone3);
                                                            i11 = i;
                                                            zzfnVar2 = null;
                                                            zzfnVar4 = null;
                                                        } else {
                                                            zzfxVar4 = zzfxVar2;
                                                            i8 = i2;
                                                            zzfnVar2 = zzbv2;
                                                            i11 = i12;
                                                        }
                                                        zzfnVar3 = zzfnVar2;
                                                        i9 = i8;
                                                    }
                                                    str10 = str4;
                                                    str9 = str5;
                                                    if (!z && str7.equals(zzbv2.zzo())) {
                                                        if (zzbv2.zza() != 0) {
                                                            zzay().zzk().zzb("Engagement event does not contain any parameters. appId", zzel.zzn(zzkrVar3.zza.zzy()));
                                                        } else {
                                                            zzak(this.zzi);
                                                            Long l2 = (Long) zzku.zzD(zzbv2.zzaA(), str9);
                                                            if (l2 == null) {
                                                                zzay().zzk().zzb("Engagement event does not include duration. appId", zzel.zzn(zzkrVar3.zza.zzy()));
                                                            } else {
                                                                j5 = j2 + l2.longValue();
                                                                i7 = i14;
                                                                zzkrVar3.zzc.set(i7, zzbv2.zzaA());
                                                                i12++;
                                                                zzfxVar4.zzj(zzbv2);
                                                            }
                                                        }
                                                    }
                                                    j5 = j2;
                                                    i7 = i14;
                                                    zzkrVar3.zzc.set(i7, zzbv2.zzaA());
                                                    i12++;
                                                    zzfxVar4.zzj(zzbv2);
                                                } else {
                                                    zzfxVar4 = zzfxVar2;
                                                    i4 = i2;
                                                    i5 = i;
                                                    str10 = str4;
                                                    str9 = str5;
                                                    i11 = i5;
                                                    i9 = i4;
                                                    if (!z) {
                                                        if (zzbv2.zza() != 0) {
                                                        }
                                                    }
                                                    j5 = j2;
                                                    i7 = i14;
                                                    zzkrVar3.zzc.set(i7, zzbv2.zzaA());
                                                    i12++;
                                                    zzfxVar4.zzj(zzbv2);
                                                }
                                            }
                                        }
                                        if (str7.equals(zzbv2.zzo())) {
                                        }
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                    i2 = i9;
                                    str6 = "_fr";
                                    str5 = "_et";
                                    i = i11;
                                    zzn = false;
                                    str7 = "_e";
                                    zzfxVar2 = zzbv;
                                    if (zzn) {
                                    }
                                    if (str7.equals(zzbv2.zzo())) {
                                    }
                                }
                            } else {
                                if (zzo.equals("_ug")) {
                                    c2 = 2;
                                    if (c2 != 0) {
                                    }
                                }
                                c2 = 65535;
                                if (c2 != 0) {
                                }
                            }
                        }
                        i = i11;
                        int i20 = 0;
                        boolean z2 = false;
                        boolean z3 = false;
                        while (true) {
                            str5 = str15;
                            if (i20 >= zzbv2.zza()) {
                                break;
                            }
                            if ("_c".equals(zzbv2.zzn(i20).zzg())) {
                                com.google.android.gms.internal.measurement.zzfr zzbv3 = zzbv2.zzn(i20).zzbv();
                                zzfxVar3 = zzbv;
                                i3 = i9;
                                zzbv3.zzi(1L);
                                zzbv2.zzk(i20, zzbv3.zzaA());
                                str8 = str14;
                                z2 = true;
                            } else {
                                zzfxVar3 = zzbv;
                                i3 = i9;
                                if ("_r".equals(zzbv2.zzn(i20).zzg())) {
                                    com.google.android.gms.internal.measurement.zzfr zzbv4 = zzbv2.zzn(i20).zzbv();
                                    str8 = str14;
                                    zzbv4.zzi(1L);
                                    zzbv2.zzk(i20, zzbv4.zzaA());
                                    z3 = true;
                                } else {
                                    str8 = str14;
                                }
                            }
                            i20++;
                            str14 = str8;
                            zzbv = zzfxVar3;
                            str15 = str5;
                            i9 = i3;
                        }
                        zzfxVar2 = zzbv;
                        i2 = i9;
                        String str17 = str14;
                        if (z2 || !zzn) {
                            str6 = str17;
                        } else {
                            zzay().zzj().zzb("Marking event as conversion", this.zzn.zzj().zzd(zzbv2.zzo()));
                            com.google.android.gms.internal.measurement.zzfr zze = com.google.android.gms.internal.measurement.zzfs.zze();
                            zze.zzj("_c");
                            str6 = str17;
                            zze.zzi(1L);
                            zzbv2.zze(zze);
                        }
                        if (!z3) {
                            zzay().zzj().zzb("Marking event as real-time", this.zzn.zzj().zzd(zzbv2.zzo()));
                            com.google.android.gms.internal.measurement.zzfr zze2 = com.google.android.gms.internal.measurement.zzfs.zze();
                            zze2.zzj("_r");
                            zze2.zzi(1L);
                            zzbv2.zze(zze2);
                        }
                        zzaj zzajVar4 = this.zze;
                        zzak(zzajVar4);
                        str7 = "_e";
                        if (zzajVar4.zzl(zza(), zzkrVar3.zza.zzy(), false, false, false, false, true).zze > zzg().zze(zzkrVar3.zza.zzy(), zzdy.zzn)) {
                            zzZ(zzbv2, "_r");
                        } else {
                            i13 = 1;
                        }
                        if (zzkz.zzah(zzbv2.zzo()) && zzn) {
                            zzaj zzajVar5 = this.zze;
                            zzak(zzajVar5);
                            if (zzajVar5.zzl(zza(), zzkrVar3.zza.zzy(), false, false, true, false, false).zzc > zzg().zze(zzkrVar3.zza.zzy(), zzdy.zzm)) {
                                zzay().zzk().zzb("Too many conversions. Not logging as conversion. appId", zzel.zzn(zzkrVar3.zza.zzy()));
                                com.google.android.gms.internal.measurement.zzfr zzfrVar = null;
                                boolean z4 = false;
                                int i21 = -1;
                                for (int i22 = 0; i22 < zzbv2.zza(); i22++) {
                                    com.google.android.gms.internal.measurement.zzfs zzn2 = zzbv2.zzn(i22);
                                    if ("_c".equals(zzn2.zzg())) {
                                        zzfrVar = zzn2.zzbv();
                                        i21 = i22;
                                    } else if ("_err".equals(zzn2.zzg())) {
                                        z4 = true;
                                    }
                                }
                                if (z4) {
                                    if (zzfrVar != null) {
                                        zzbv2.zzh(i21);
                                    } else {
                                        zzfrVar = null;
                                    }
                                }
                                if (zzfrVar != null) {
                                    com.google.android.gms.internal.measurement.zzfr clone4 = zzfrVar.clone();
                                    clone4.zzj("_err");
                                    clone4.zzi(10L);
                                    zzbv2.zzk(i21, clone4.zzaA());
                                } else {
                                    zzay().zzd().zzb("Did not find conversion parameter. appId", zzel.zzn(zzkrVar3.zza.zzy()));
                                }
                            }
                        }
                        if (zzn) {
                        }
                        if (str7.equals(zzbv2.zzo())) {
                        }
                    }
                    i10 = i7 + 1;
                    zzbv = zzfxVar4;
                    str11 = str10;
                    str12 = str2;
                    zzs = z;
                    str13 = str3;
                }
                com.google.android.gms.internal.measurement.zzfx zzfxVar5 = zzbv;
                if (zzs) {
                    int i23 = i12;
                    j3 = j2;
                    int i24 = 0;
                    while (i24 < i23) {
                        com.google.android.gms.internal.measurement.zzfo zze3 = zzfxVar5.zze(i24);
                        if ("_e".equals(zze3.zzh())) {
                            zzak(this.zzi);
                            if (zzku.zzC(zze3, "_fr") != null) {
                                zzfxVar5.zzw(i24);
                                i23--;
                                i24--;
                                i24++;
                            }
                        }
                        zzak(this.zzi);
                        com.google.android.gms.internal.measurement.zzfs zzC4 = zzku.zzC(zze3, "_et");
                        if (zzC4 != null) {
                            Long valueOf = zzC4.zzw() ? Long.valueOf(zzC4.zzd()) : null;
                            if (valueOf != null && valueOf.longValue() > 0) {
                                j3 += valueOf.longValue();
                            }
                        }
                        i24++;
                    }
                } else {
                    j3 = j2;
                }
                zzad(zzfxVar5, j3, false);
                Iterator<com.google.android.gms.internal.measurement.zzfo> it = zzfxVar5.zzao().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if ("_s".equals(it.next().zzh())) {
                        zzaj zzajVar6 = this.zze;
                        zzak(zzajVar6);
                        zzajVar6.zzB(zzfxVar5.zzal(), "_se");
                        break;
                    }
                }
                if (zzku.zza(zzfxVar5, "_sid") >= 0) {
                    zzad(zzfxVar5, j3, true);
                } else {
                    int zza = zzku.zza(zzfxVar5, "_se");
                    if (zza >= 0) {
                        zzfxVar5.zzx(zza);
                        zzay().zzd().zzb("Session engagement user property is in the bundle without session ID. appId", zzel.zzn(zzkrVar3.zza.zzy()));
                    }
                }
                zzku zzkuVar = this.zzi;
                zzak(zzkuVar);
                zzkuVar.zzs.zzay().zzj().zza("Checking account type status for ad personalization signals");
                zzfm zzfmVar5 = zzkuVar.zzf.zzc;
                zzak(zzfmVar5);
                if (zzfmVar5.zzk(zzfxVar5.zzal())) {
                    zzaj zzajVar7 = zzkuVar.zzf.zze;
                    zzak(zzajVar7);
                    zzg zzj = zzajVar7.zzj(zzfxVar5.zzal());
                    if (zzj != null && zzj.zzai() && zzkuVar.zzs.zzg().zze()) {
                        zzkuVar.zzs.zzay().zzc().zza("Turning off ad personalization due to account type");
                        com.google.android.gms.internal.measurement.zzgg zzd = com.google.android.gms.internal.measurement.zzgh.zzd();
                        zzd.zzf(str2);
                        zzd.zzg(zzkuVar.zzs.zzg().zza());
                        zzd.zze(1L);
                        com.google.android.gms.internal.measurement.zzgh zzaA = zzd.zzaA();
                        int i25 = 0;
                        while (true) {
                            if (i25 >= zzfxVar5.zzb()) {
                                zzfxVar5.zzl(zzaA);
                                break;
                            }
                            if (str2.equals(zzfxVar5.zzak(i25).zzf())) {
                                zzfxVar5.zzai(i25, zzaA);
                                break;
                            }
                            i25++;
                        }
                    }
                }
                zzfxVar5.zzae(Long.MAX_VALUE);
                zzfxVar5.zzN(Long.MIN_VALUE);
                for (int i26 = 0; i26 < zzfxVar5.zza(); i26++) {
                    com.google.android.gms.internal.measurement.zzfo zze4 = zzfxVar5.zze(i26);
                    if (zze4.zzd() < zzfxVar5.zzd()) {
                        zzfxVar5.zzae(zze4.zzd());
                    }
                    if (zze4.zzd() > zzfxVar5.zzc()) {
                        zzfxVar5.zzN(zze4.zzd());
                    }
                }
                zzfxVar5.zzv();
                zzfxVar5.zzn();
                zzz zzzVar = this.zzh;
                zzak(zzzVar);
                zzfxVar5.zzf(zzzVar.zza(zzfxVar5.zzal(), zzfxVar5.zzao(), zzfxVar5.zzap(), Long.valueOf(zzfxVar5.zzd()), Long.valueOf(zzfxVar5.zzc())));
                if (zzg().zzw(zzkrVar3.zza.zzy())) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom zzF = zzv().zzF();
                    int i27 = 0;
                    while (i27 < zzfxVar5.zza()) {
                        com.google.android.gms.internal.measurement.zzfn zzbv5 = zzfxVar5.zze(i27).zzbv();
                        if (zzbv5.zzo().equals("_ep")) {
                            zzak(this.zzi);
                            String str18 = (String) zzku.zzD(zzbv5.zzaA(), "_en");
                            zzap zzapVar2 = (zzap) hashMap.get(str18);
                            if (zzapVar2 == null) {
                                zzaj zzajVar8 = this.zze;
                                zzak(zzajVar8);
                                zzapVar2 = zzajVar8.zzn(zzkrVar3.zza.zzy(), (String) Preconditions.checkNotNull(str18));
                                if (zzapVar2 != null) {
                                    hashMap.put(str18, zzapVar2);
                                }
                            }
                            if (zzapVar2 != null && zzapVar2.zzi == null) {
                                Long l3 = zzapVar2.zzj;
                                if (l3 != null && l3.longValue() > 1) {
                                    zzak(this.zzi);
                                    zzku.zzA(zzbv5, "_sr", zzapVar2.zzj);
                                }
                                Boolean bool = zzapVar2.zzk;
                                if (bool != null && bool.booleanValue()) {
                                    zzak(this.zzi);
                                    zzku.zzA(zzbv5, "_efs", 1L);
                                }
                                arrayList2.add(zzbv5.zzaA());
                            }
                            zzfxVar5.zzO(i27, zzbv5);
                        } else {
                            zzfm zzfmVar6 = this.zzc;
                            zzak(zzfmVar6);
                            String zzy = zzkrVar3.zza.zzy();
                            String zza2 = zzfmVar6.zza(zzy, "measurement.account.time_zone_offset_minutes");
                            if (!TextUtils.isEmpty(zza2)) {
                                try {
                                    parseLong = Long.parseLong(zza2);
                                } catch (NumberFormatException e) {
                                    zzfmVar6.zzs.zzay().zzk().zzc("Unable to parse timezone offset. appId", zzel.zzn(zzy), e);
                                }
                                long zzr2 = zzv().zzr(zzbv5.zzc(), parseLong);
                                com.google.android.gms.internal.measurement.zzfo zzaA2 = zzbv5.zzaA();
                                long j6 = parseLong;
                                Long l4 = 1L;
                                if (!TextUtils.isEmpty("_dbg")) {
                                    Iterator<com.google.android.gms.internal.measurement.zzfs> it2 = zzaA2.zzi().iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.zzfs next = it2.next();
                                        Iterator<com.google.android.gms.internal.measurement.zzfs> it3 = it2;
                                        if (!"_dbg".equals(next.zzg())) {
                                            it2 = it3;
                                        } else if (l4.equals(Long.valueOf(next.zzd()))) {
                                            zzc = 1;
                                        }
                                    }
                                }
                                zzfm zzfmVar7 = this.zzc;
                                zzak(zzfmVar7);
                                zzc = zzfmVar7.zzc(zzkrVar3.zza.zzy(), zzbv5.zzo());
                                if (zzc > 0) {
                                    zzay().zzk().zzc("Sample rate must be positive. event, rate", zzbv5.zzo(), Integer.valueOf(zzc));
                                    arrayList2.add(zzbv5.zzaA());
                                    zzfxVar5.zzO(i27, zzbv5);
                                } else {
                                    zzap zzapVar3 = (zzap) hashMap.get(zzbv5.zzo());
                                    if (zzapVar3 == null) {
                                        zzaj zzajVar9 = this.zze;
                                        zzak(zzajVar9);
                                        zzapVar3 = zzajVar9.zzn(zzkrVar3.zza.zzy(), zzbv5.zzo());
                                        if (zzapVar3 == null) {
                                            j4 = zzr2;
                                            zzay().zzk().zzc("Event being bundled has no eventAggregate. appId, eventName", zzkrVar3.zza.zzy(), zzbv5.zzo());
                                            zzapVar3 = new zzap(zzkrVar3.zza.zzy(), zzbv5.zzo(), 1L, 1L, 1L, zzbv5.zzc(), 0L, null, null, null, null);
                                            zzak(this.zzi);
                                            Long l5 = (Long) zzku.zzD(zzbv5.zzaA(), "_eid");
                                            Boolean valueOf2 = Boolean.valueOf(l5 == null);
                                            if (zzc != 1) {
                                                arrayList2.add(zzbv5.zzaA());
                                                if (valueOf2.booleanValue() && (zzapVar3.zzi != null || zzapVar3.zzj != null || zzapVar3.zzk != null)) {
                                                    hashMap.put(zzbv5.zzo(), zzapVar3.zza(null, null, null));
                                                }
                                                zzfxVar5.zzO(i27, zzbv5);
                                            } else {
                                                if (zzF.nextInt(zzc) == 0) {
                                                    zzak(this.zzi);
                                                    Long valueOf3 = Long.valueOf(zzc);
                                                    zzku.zzA(zzbv5, "_sr", valueOf3);
                                                    arrayList2.add(zzbv5.zzaA());
                                                    if (valueOf2.booleanValue()) {
                                                        zzapVar3 = zzapVar3.zza(null, valueOf3, null);
                                                    }
                                                    hashMap.put(zzbv5.zzo(), zzapVar3.zzb(zzbv5.zzc(), j4));
                                                    zzkrVar2 = zzkrVar3;
                                                    secureRandom = zzF;
                                                } else {
                                                    secureRandom = zzF;
                                                    long j7 = j4;
                                                    Long l6 = zzapVar3.zzh;
                                                    if (l6 != null) {
                                                        zzfxVar = zzfxVar5;
                                                        zzapVar = zzapVar3;
                                                        l = l5;
                                                        zzkrVar2 = zzkrVar3;
                                                        zzr = l6.longValue();
                                                    } else {
                                                        zzfxVar = zzfxVar5;
                                                        zzkrVar2 = zzkrVar3;
                                                        zzapVar = zzapVar3;
                                                        l = l5;
                                                        zzr = zzv().zzr(zzbv5.zzb(), j6);
                                                    }
                                                    if (zzr != j7) {
                                                        zzak(this.zzi);
                                                        zzku.zzA(zzbv5, "_efs", 1L);
                                                        zzak(this.zzi);
                                                        Long valueOf4 = Long.valueOf(zzc);
                                                        zzku.zzA(zzbv5, "_sr", valueOf4);
                                                        arrayList2.add(zzbv5.zzaA());
                                                        hashMap.put(zzbv5.zzo(), (valueOf2.booleanValue() ? zzapVar.zza(null, valueOf4, true) : zzapVar).zzb(zzbv5.zzc(), j7));
                                                    } else {
                                                        zzap zzapVar4 = zzapVar;
                                                        if (valueOf2.booleanValue()) {
                                                            hashMap.put(zzbv5.zzo(), zzapVar4.zza(l, null, null));
                                                        }
                                                    }
                                                    zzfxVar5 = zzfxVar;
                                                }
                                                zzfxVar5.zzO(i27, zzbv5);
                                                i27++;
                                                zzF = secureRandom;
                                                zzkrVar3 = zzkrVar2;
                                            }
                                        }
                                    }
                                    j4 = zzr2;
                                    zzak(this.zzi);
                                    Long l52 = (Long) zzku.zzD(zzbv5.zzaA(), "_eid");
                                    Boolean valueOf22 = Boolean.valueOf(l52 == null);
                                    if (zzc != 1) {
                                    }
                                }
                            }
                            parseLong = 0;
                            long zzr22 = zzv().zzr(zzbv5.zzc(), parseLong);
                            com.google.android.gms.internal.measurement.zzfo zzaA22 = zzbv5.zzaA();
                            long j62 = parseLong;
                            Long l42 = 1L;
                            if (!TextUtils.isEmpty("_dbg")) {
                            }
                            zzfm zzfmVar72 = this.zzc;
                            zzak(zzfmVar72);
                            zzc = zzfmVar72.zzc(zzkrVar3.zza.zzy(), zzbv5.zzo());
                            if (zzc > 0) {
                            }
                        }
                        zzkrVar2 = zzkrVar3;
                        secureRandom = zzF;
                        i27++;
                        zzF = secureRandom;
                        zzkrVar3 = zzkrVar2;
                    }
                    zzkr zzkrVar4 = zzkrVar3;
                    if (arrayList2.size() < zzfxVar5.zza()) {
                        zzfxVar5.zzp();
                        zzfxVar5.zzg(arrayList2);
                    }
                    for (Map.Entry entry : hashMap.entrySet()) {
                        zzaj zzajVar10 = this.zze;
                        zzak(zzajVar10);
                        zzajVar10.zzF((zzap) entry.getValue());
                    }
                    zzkrVar = zzkrVar4;
                } else {
                    zzkrVar = zzkrVar3;
                }
                String zzy2 = zzkrVar.zza.zzy();
                zzaj zzajVar11 = this.zze;
                zzak(zzajVar11);
                zzg zzj2 = zzajVar11.zzj(zzy2);
                if (zzj2 == null) {
                    zzay().zzd().zzb("Bundling raw events w/o app info. appId", zzel.zzn(zzkrVar.zza.zzy()));
                } else if (zzfxVar5.zza() > 0) {
                    long zzn3 = zzj2.zzn();
                    if (zzn3 != 0) {
                        zzfxVar5.zzY(zzn3);
                    } else {
                        zzfxVar5.zzs();
                    }
                    long zzp = zzj2.zzp();
                    if (zzp != 0) {
                        zzn3 = zzp;
                    }
                    if (zzn3 != 0) {
                        zzfxVar5.zzZ(zzn3);
                    } else {
                        zzfxVar5.zzt();
                    }
                    zzj2.zzE();
                    zzfxVar5.zzF((int) zzj2.zzo());
                    zzj2.zzad(zzfxVar5.zzd());
                    zzj2.zzab(zzfxVar5.zzc());
                    String zzs2 = zzj2.zzs();
                    if (zzs2 != null) {
                        zzfxVar5.zzT(zzs2);
                    } else {
                        zzfxVar5.zzq();
                    }
                    zzaj zzajVar12 = this.zze;
                    zzak(zzajVar12);
                    zzajVar12.zzE(zzj2);
                }
                if (zzfxVar5.zza() > 0) {
                    this.zzn.zzaw();
                    zzfm zzfmVar8 = this.zzc;
                    zzak(zzfmVar8);
                    com.google.android.gms.internal.measurement.zzfc zze5 = zzfmVar8.zze(zzkrVar.zza.zzy());
                    try {
                        try {
                            if (zze5 != null && zze5.zzq()) {
                                zzfxVar5.zzH(zze5.zzc());
                                zzajVar = this.zze;
                                zzak(zzajVar);
                                zzfyVar = (com.google.android.gms.internal.measurement.zzfy) zzfxVar5.zzaA();
                                zzajVar.zzg();
                                zzajVar.zzY();
                                Preconditions.checkNotNull(zzfyVar);
                                Preconditions.checkNotEmpty(zzfyVar.zzy());
                                Preconditions.checkState(zzfyVar.zzbc());
                                zzajVar.zzA();
                                currentTimeMillis = zzajVar.zzs.zzav().currentTimeMillis();
                                zzm = zzfyVar.zzm();
                                zzajVar.zzs.zzf();
                                if (zzm >= currentTimeMillis - zzaf.zzA()) {
                                    long zzm2 = zzfyVar.zzm();
                                    zzajVar.zzs.zzf();
                                }
                                zzajVar.zzs.zzay().zzk().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzel.zzn(zzfyVar.zzy()), Long.valueOf(currentTimeMillis), Long.valueOf(zzfyVar.zzm()));
                                byte[] zzbs = zzfyVar.zzbs();
                                zzku zzkuVar2 = zzajVar.zzf.zzi;
                                zzak(zzkuVar2);
                                byte[] zzz = zzkuVar2.zzz(zzbs);
                                zzajVar.zzs.zzay().zzj().zzb("Saving bundle, size", Integer.valueOf(zzz.length));
                                contentValues = new ContentValues();
                                contentValues.put("app_id", zzfyVar.zzy());
                                contentValues.put("bundle_end_timestamp", Long.valueOf(zzfyVar.zzm()));
                                contentValues.put("data", zzz);
                                contentValues.put("has_realtime", Integer.valueOf(i13));
                                if (zzfyVar.zzbi()) {
                                    contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, Integer.valueOf(zzfyVar.zze()));
                                }
                                if (zzajVar.zzh().insert(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, null, contentValues) == -1) {
                                    zzajVar.zzs.zzay().zzd().zzb("Failed to insert bundle (got -1). appId", zzel.zzn(zzfyVar.zzy()));
                                }
                            }
                            if (zzajVar.zzh().insert(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, null, contentValues) == -1) {
                            }
                        } catch (SQLiteException e2) {
                            zzajVar.zzs.zzay().zzd().zzc("Error storing bundle. appId", zzel.zzn(zzfyVar.zzy()), e2);
                        }
                        zzku zzkuVar22 = zzajVar.zzf.zzi;
                        zzak(zzkuVar22);
                        byte[] zzz2 = zzkuVar22.zzz(zzbs);
                        zzajVar.zzs.zzay().zzj().zzb("Saving bundle, size", Integer.valueOf(zzz2.length));
                        contentValues = new ContentValues();
                        contentValues.put("app_id", zzfyVar.zzy());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(zzfyVar.zzm()));
                        contentValues.put("data", zzz2);
                        contentValues.put("has_realtime", Integer.valueOf(i13));
                        if (zzfyVar.zzbi()) {
                        }
                    } catch (IOException e3) {
                        zzajVar.zzs.zzay().zzd().zzc("Data loss. Failed to serialize bundle. appId", zzel.zzn(zzfyVar.zzy()), e3);
                    }
                    if (TextUtils.isEmpty(zzkrVar.zza.zzH())) {
                        zzfxVar5.zzH(-1L);
                    } else {
                        zzay().zzk().zzb("Did not find measurement config or missing version info. appId", zzel.zzn(zzkrVar.zza.zzy()));
                    }
                    zzajVar = this.zze;
                    zzak(zzajVar);
                    zzfyVar = (com.google.android.gms.internal.measurement.zzfy) zzfxVar5.zzaA();
                    zzajVar.zzg();
                    zzajVar.zzY();
                    Preconditions.checkNotNull(zzfyVar);
                    Preconditions.checkNotEmpty(zzfyVar.zzy());
                    Preconditions.checkState(zzfyVar.zzbc());
                    zzajVar.zzA();
                    currentTimeMillis = zzajVar.zzs.zzav().currentTimeMillis();
                    zzm = zzfyVar.zzm();
                    zzajVar.zzs.zzf();
                    if (zzm >= currentTimeMillis - zzaf.zzA()) {
                    }
                    zzajVar.zzs.zzay().zzk().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzel.zzn(zzfyVar.zzy()), Long.valueOf(currentTimeMillis), Long.valueOf(zzfyVar.zzm()));
                    byte[] zzbs2 = zzfyVar.zzbs();
                }
                zzaj zzajVar13 = this.zze;
                zzak(zzajVar13);
                zzajVar13.zzx(zzkrVar.zzb);
                zzaj zzajVar14 = this.zze;
                zzak(zzajVar14);
                try {
                    zzajVar14.zzh().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{zzy2, zzy2});
                } catch (SQLiteException e4) {
                    zzajVar14.zzs.zzay().zzd().zzc("Failed to remove unused event metadata. appId", zzel.zzn(zzy2), e4);
                }
                zzaj zzajVar15 = this.zze;
                zzak(zzajVar15);
                zzajVar15.zzD();
                zzaj zzajVar16 = this.zze;
                zzak(zzajVar16);
                zzajVar16.zzy();
                return true;
            }
            zzaj zzajVar17 = this.zze;
            zzak(zzajVar17);
            zzajVar17.zzD();
            zzaj zzajVar18 = this.zze;
            zzak(zzajVar18);
            zzajVar18.zzy();
            return false;
        } catch (Throwable th) {
            zzaj zzajVar19 = this.zze;
            zzak(zzajVar19);
            zzajVar19.zzy();
            throw th;
        }
    }

    private final boolean zzai() {
        zzaz().zzg();
        zzB();
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        if (zzajVar.zzH()) {
            return true;
        }
        zzaj zzajVar2 = this.zze;
        zzak(zzajVar2);
        return !TextUtils.isEmpty(zzajVar2.zzr());
    }

    private final boolean zzaj(com.google.android.gms.internal.measurement.zzfn zzfnVar, com.google.android.gms.internal.measurement.zzfn zzfnVar2) {
        Preconditions.checkArgument("_e".equals(zzfnVar.zzo()));
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfs zzC = zzku.zzC(zzfnVar.zzaA(), "_sc");
        String zzh = zzC == null ? null : zzC.zzh();
        zzak(this.zzi);
        com.google.android.gms.internal.measurement.zzfs zzC2 = zzku.zzC(zzfnVar2.zzaA(), "_pc");
        String zzh2 = zzC2 != null ? zzC2.zzh() : null;
        if (zzh2 == null || !zzh2.equals(zzh)) {
            return false;
        }
        zzae(zzfnVar, zzfnVar2);
        return true;
    }

    private static final zzki zzak(zzki zzkiVar) {
        if (zzkiVar != null) {
            if (zzkiVar.zzaa()) {
                return zzkiVar;
            }
            String valueOf = String.valueOf(zzkiVar.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        throw new IllegalStateException("Upload Component not created");
    }

    public static zzks zzt(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzks.class) {
                if (zzb == null) {
                    zzb = new zzks((zzkt) Preconditions.checkNotNull(new zzkt(context)), null);
                }
            }
        }
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzy(zzks zzksVar, zzkt zzktVar) {
        zzksVar.zzaz().zzg();
        zzksVar.zzm = new zzfd(zzksVar);
        zzaj zzajVar = new zzaj(zzksVar);
        zzajVar.zzZ();
        zzksVar.zze = zzajVar;
        zzksVar.zzg().zzq((zzae) Preconditions.checkNotNull(zzksVar.zzc));
        zzjp zzjpVar = new zzjp(zzksVar);
        zzjpVar.zzZ();
        zzksVar.zzk = zzjpVar;
        zzz zzzVar = new zzz(zzksVar);
        zzzVar.zzZ();
        zzksVar.zzh = zzzVar;
        zzif zzifVar = new zzif(zzksVar);
        zzifVar.zzZ();
        zzksVar.zzj = zzifVar;
        zzkg zzkgVar = new zzkg(zzksVar);
        zzkgVar.zzZ();
        zzksVar.zzg = zzkgVar;
        zzksVar.zzf = new zzet(zzksVar);
        if (zzksVar.zzr != zzksVar.zzs) {
            zzksVar.zzay().zzd().zzc("Not all upload components initialized", Integer.valueOf(zzksVar.zzr), Integer.valueOf(zzksVar.zzs));
        }
        zzksVar.zzo = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzA() {
        zzaz().zzg();
        zzB();
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        if (zzX()) {
            FileChannel fileChannel = this.zzx;
            zzaz().zzg();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                zzay().zzd().zza("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i = allocate.getInt();
                    } else if (read != -1) {
                        zzay().zzk().zzb("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e) {
                    zzay().zzd().zzb("Failed to read from channel", e);
                }
            }
            int zzi = this.zzn.zzh().zzi();
            zzaz().zzg();
            if (i > zzi) {
                zzay().zzd().zzc("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzi));
                return;
            }
            if (i < zzi) {
                FileChannel fileChannel2 = this.zzx;
                zzaz().zzg();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    zzay().zzd().zza("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(zzi);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        if (zzg().zzs(null, zzdy.zzal) && Build.VERSION.SDK_INT <= 19) {
                            fileChannel2.position(0L);
                        }
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            zzay().zzd().zzb("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        zzay().zzj().zzc("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzi));
                        return;
                    } catch (IOException e2) {
                        zzay().zzd().zzb("Failed to write to channel", e2);
                    }
                }
                zzay().zzd().zzc("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(zzi));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzB() {
        if (!this.zzo) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void zzC(zzg zzgVar) {
        zzaz().zzg();
        zzot.zzc();
        if (!zzg().zzs(zzgVar.zzt(), zzdy.zzad)) {
            if (TextUtils.isEmpty(zzgVar.zzz()) && TextUtils.isEmpty(zzgVar.zzr())) {
                zzH((String) Preconditions.checkNotNull(zzgVar.zzt()), 204, null, null, null);
                return;
            }
        } else if (TextUtils.isEmpty(zzgVar.zzz()) && TextUtils.isEmpty(zzgVar.zzy()) && TextUtils.isEmpty(zzgVar.zzr())) {
            zzH((String) Preconditions.checkNotNull(zzgVar.zzt()), 204, null, null, null);
            return;
        }
        zzkj zzkjVar = this.zzl;
        Uri.Builder builder = new Uri.Builder();
        String zzz = zzgVar.zzz();
        if (TextUtils.isEmpty(zzz)) {
            zzot.zzc();
            if (!zzkjVar.zzs.zzf().zzs(zzgVar.zzt(), zzdy.zzad)) {
                zzz = zzgVar.zzr();
            } else {
                zzz = zzgVar.zzy();
                if (TextUtils.isEmpty(zzz)) {
                    zzz = zzgVar.zzr();
                }
            }
        }
        ArrayMap arrayMap = null;
        Uri.Builder encodedAuthority = builder.scheme(zzdy.zzd.zza(null)).encodedAuthority(zzdy.zze.zza(null));
        String valueOf = String.valueOf(zzz);
        Uri.Builder appendQueryParameter = encodedAuthority.path(valueOf.length() != 0 ? "config/app/".concat(valueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", zzgVar.zzu()).appendQueryParameter("platform", Constants.PLATFORM);
        zzkjVar.zzs.zzf().zzh();
        appendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(43042L));
        zzpo.zzc();
        if (zzkjVar.zzs.zzf().zzs(zzgVar.zzt(), zzdy.zzav)) {
            builder.appendQueryParameter("runtime_version", "0");
        }
        String uri = builder.build().toString();
        try {
            String str = (String) Preconditions.checkNotNull(zzgVar.zzt());
            URL url = new URL(uri);
            zzay().zzj().zzb("Fetching remote configuration", str);
            zzfm zzfmVar = this.zzc;
            zzak(zzfmVar);
            com.google.android.gms.internal.measurement.zzfc zze = zzfmVar.zze(str);
            zzfm zzfmVar2 = this.zzc;
            zzak(zzfmVar2);
            String zzf = zzfmVar2.zzf(str);
            if (zze != null && !TextUtils.isEmpty(zzf)) {
                arrayMap = new ArrayMap();
                arrayMap.put(HttpHeaders.IF_MODIFIED_SINCE, zzf);
            }
            this.zzt = true;
            zzer zzerVar = this.zzd;
            zzak(zzerVar);
            zzkm zzkmVar = new zzkm(this);
            zzerVar.zzg();
            zzerVar.zzY();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zzkmVar);
            zzerVar.zzs.zzaz().zzo(new zzeq(zzerVar, str, url, null, arrayMap, zzkmVar));
        } catch (MalformedURLException unused) {
            zzay().zzd().zzc("Failed to parse config URL. Not fetching. appId", zzel.zzn(zzgVar.zzt()), uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzD(zzat zzatVar, zzp zzpVar) {
        zzat zzatVar2;
        List<zzab> zzt;
        List<zzab> zzt2;
        List<zzab> zzt3;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzaz().zzg();
        zzB();
        String str = zzpVar.zza;
        zzat zzatVar3 = zzatVar;
        long j = zzatVar3.zzd;
        zzpx.zzc();
        if (zzg().zzs(null, zzdy.zzaB)) {
            zzem zzb2 = zzem.zzb(zzatVar);
            zzaz().zzg();
            zzkz.zzJ(null, zzb2.zzd, false);
            zzatVar3 = zzb2.zza();
        }
        zzak(this.zzi);
        if (zzku.zzB(zzatVar3, zzpVar)) {
            if (!zzpVar.zzh) {
                zzd(zzpVar);
                return;
            }
            List<String> list = zzpVar.zzt;
            if (list == null) {
                zzatVar2 = zzatVar3;
            } else if (list.contains(zzatVar3.zza)) {
                Bundle zzc = zzatVar3.zzb.zzc();
                zzc.putLong("ga_safelisted", 1L);
                zzatVar2 = new zzat(zzatVar3.zza, new zzar(zzc), zzatVar3.zzc, zzatVar3.zzd);
            } else {
                zzay().zzc().zzd("Dropping non-safelisted event. appId, event name, origin", str, zzatVar3.zza, zzatVar3.zzc);
                return;
            }
            zzaj zzajVar = this.zze;
            zzak(zzajVar);
            zzajVar.zzw();
            try {
                zzaj zzajVar2 = this.zze;
                zzak(zzajVar2);
                Preconditions.checkNotEmpty(str);
                zzajVar2.zzg();
                zzajVar2.zzY();
                if (j < 0) {
                    zzajVar2.zzs.zzay().zzk().zzc("Invalid time querying timed out conditional properties", zzel.zzn(str), Long.valueOf(j));
                    zzt = Collections.emptyList();
                } else {
                    zzt = zzajVar2.zzt("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzab zzabVar : zzt) {
                    if (zzabVar != null) {
                        zzay().zzj().zzd("User property timed out", zzabVar.zza, this.zzn.zzj().zzf(zzabVar.zzc.zzb), zzabVar.zzc.zza());
                        zzat zzatVar4 = zzabVar.zzg;
                        if (zzatVar4 != null) {
                            zzW(new zzat(zzatVar4, j), zzpVar);
                        }
                        zzaj zzajVar3 = this.zze;
                        zzak(zzajVar3);
                        zzajVar3.zza(str, zzabVar.zzc.zzb);
                    }
                }
                zzaj zzajVar4 = this.zze;
                zzak(zzajVar4);
                Preconditions.checkNotEmpty(str);
                zzajVar4.zzg();
                zzajVar4.zzY();
                if (j < 0) {
                    zzajVar4.zzs.zzay().zzk().zzc("Invalid time querying expired conditional properties", zzel.zzn(str), Long.valueOf(j));
                    zzt2 = Collections.emptyList();
                } else {
                    zzt2 = zzajVar4.zzt("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(zzt2.size());
                for (zzab zzabVar2 : zzt2) {
                    if (zzabVar2 != null) {
                        zzay().zzj().zzd("User property expired", zzabVar2.zza, this.zzn.zzj().zzf(zzabVar2.zzc.zzb), zzabVar2.zzc.zza());
                        zzaj zzajVar5 = this.zze;
                        zzak(zzajVar5);
                        zzajVar5.zzB(str, zzabVar2.zzc.zzb);
                        zzat zzatVar5 = zzabVar2.zzk;
                        if (zzatVar5 != null) {
                            arrayList.add(zzatVar5);
                        }
                        zzaj zzajVar6 = this.zze;
                        zzak(zzajVar6);
                        zzajVar6.zza(str, zzabVar2.zzc.zzb);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzW(new zzat((zzat) it.next(), j), zzpVar);
                }
                zzaj zzajVar7 = this.zze;
                zzak(zzajVar7);
                String str2 = zzatVar2.zza;
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotEmpty(str2);
                zzajVar7.zzg();
                zzajVar7.zzY();
                if (j < 0) {
                    zzajVar7.zzs.zzay().zzk().zzd("Invalid time querying triggered conditional properties", zzel.zzn(str), zzajVar7.zzs.zzj().zzd(str2), Long.valueOf(j));
                    zzt3 = Collections.emptyList();
                } else {
                    zzt3 = zzajVar7.zzt("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(zzt3.size());
                for (zzab zzabVar3 : zzt3) {
                    if (zzabVar3 != null) {
                        zzkv zzkvVar = zzabVar3.zzc;
                        zzkx zzkxVar = new zzkx((String) Preconditions.checkNotNull(zzabVar3.zza), zzabVar3.zzb, zzkvVar.zzb, j, Preconditions.checkNotNull(zzkvVar.zza()));
                        zzaj zzajVar8 = this.zze;
                        zzak(zzajVar8);
                        if (zzajVar8.zzN(zzkxVar)) {
                            zzay().zzj().zzd("User property triggered", zzabVar3.zza, this.zzn.zzj().zzf(zzkxVar.zzc), zzkxVar.zze);
                        } else {
                            zzay().zzd().zzd("Too many active user properties, ignoring", zzel.zzn(zzabVar3.zza), this.zzn.zzj().zzf(zzkxVar.zzc), zzkxVar.zze);
                        }
                        zzat zzatVar6 = zzabVar3.zzi;
                        if (zzatVar6 != null) {
                            arrayList2.add(zzatVar6);
                        }
                        zzabVar3.zzc = new zzkv(zzkxVar);
                        zzabVar3.zze = true;
                        zzaj zzajVar9 = this.zze;
                        zzak(zzajVar9);
                        zzajVar9.zzM(zzabVar3);
                    }
                }
                zzW(zzatVar2, zzpVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    zzW(new zzat((zzat) it2.next(), j), zzpVar);
                }
                zzaj zzajVar10 = this.zze;
                zzak(zzajVar10);
                zzajVar10.zzD();
            } finally {
                zzaj zzajVar11 = this.zze;
                zzak(zzajVar11);
                zzajVar11.zzy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzE(zzat zzatVar, String str) {
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        zzg zzj = zzajVar.zzj(str);
        if (zzj == null || TextUtils.isEmpty(zzj.zzw())) {
            zzay().zzc().zzb("No app data available; dropping event", str);
            return;
        }
        Boolean zzab = zzab(zzj);
        if (zzab == null) {
            if (!"_ui".equals(zzatVar.zza)) {
                zzay().zzk().zzb("Could not find package. appId", zzel.zzn(str));
            }
        } else if (!zzab.booleanValue()) {
            zzay().zzd().zzb("App version does not match; dropping event. appId", zzel.zzn(str));
            return;
        }
        String zzz = zzj.zzz();
        String zzw = zzj.zzw();
        long zzb2 = zzj.zzb();
        String zzv = zzj.zzv();
        long zzm = zzj.zzm();
        long zzj2 = zzj.zzj();
        boolean zzaj = zzj.zzaj();
        String zzx = zzj.zzx();
        long zza = zzj.zza();
        boolean zzai = zzj.zzai();
        String zzr = zzj.zzr();
        Boolean zzq = zzj.zzq();
        long zzk = zzj.zzk();
        List<String> zzC = zzj.zzC();
        zzot.zzc();
        zzF(zzatVar, new zzp(str, zzz, zzw, zzb2, zzv, zzm, zzj2, (String) null, zzaj, false, zzx, zza, 0L, 0, zzai, false, zzr, zzq, zzk, zzC, zzg().zzs(zzj.zzt(), zzdy.zzad) ? zzj.zzy() : null, zzh(str).zzi()));
    }

    final void zzF(zzat zzatVar, zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzem zzb2 = zzem.zzb(zzatVar);
        zzkz zzv = zzv();
        Bundle bundle = zzb2.zzd;
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        zzv.zzK(bundle, zzajVar.zzi(zzpVar.zza));
        zzv().zzL(zzb2, zzg().zzd(zzpVar.zza));
        zzat zza = zzb2.zza();
        if (Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zza.zza) && "referrer API v2".equals(zza.zzb.zzg("_cis"))) {
            String zzg = zza.zzb.zzg("gclid");
            if (!TextUtils.isEmpty(zzg)) {
                zzU(new zzkv("_lgclid", zza.zzd, zzg, "auto"), zzpVar);
            }
        }
        zzD(zza, zzpVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzG() {
        this.zzs++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:5:0x002c, B:13:0x004a, B:14:0x015e, B:25:0x0064, B:29:0x00b6, B:30:0x00a7, B:33:0x00be, B:35:0x00ca, B:37:0x00d0, B:41:0x00dd, B:44:0x0112, B:46:0x0127, B:47:0x0146, B:49:0x0151, B:51:0x0157, B:52:0x015b, B:53:0x0135, B:54:0x00f6, B:56:0x0101), top: B:4:0x002c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0127 A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:5:0x002c, B:13:0x004a, B:14:0x015e, B:25:0x0064, B:29:0x00b6, B:30:0x00a7, B:33:0x00be, B:35:0x00ca, B:37:0x00d0, B:41:0x00dd, B:44:0x0112, B:46:0x0127, B:47:0x0146, B:49:0x0151, B:51:0x0157, B:52:0x015b, B:53:0x0135, B:54:0x00f6, B:56:0x0101), top: B:4:0x002c, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135 A[Catch: all -> 0x016c, TryCatch #1 {all -> 0x016c, blocks: (B:5:0x002c, B:13:0x004a, B:14:0x015e, B:25:0x0064, B:29:0x00b6, B:30:0x00a7, B:33:0x00be, B:35:0x00ca, B:37:0x00d0, B:41:0x00dd, B:44:0x0112, B:46:0x0127, B:47:0x0146, B:49:0x0151, B:51:0x0157, B:52:0x015b, B:53:0x0135, B:54:0x00f6, B:56:0x0101), top: B:4:0x002c, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzH(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        boolean z;
        zzaj zzajVar;
        zzer zzerVar;
        zzaz().zzg();
        zzB();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                this.zzt = false;
                zzac();
            }
        }
        zzej zzj = zzay().zzj();
        Integer valueOf = Integer.valueOf(bArr.length);
        zzj.zzb("onConfigFetched. Response size", valueOf);
        zzaj zzajVar2 = this.zze;
        zzak(zzajVar2);
        zzajVar2.zzw();
        try {
            zzaj zzajVar3 = this.zze;
            zzak(zzajVar3);
            zzg zzj2 = zzajVar3.zzj(str);
            if (i != 200 && i != 204) {
                if (i == 304) {
                    i = 304;
                }
                z = false;
                if (zzj2 == null) {
                    zzay().zzk().zzb("App does not exist in onConfigFetched. appId", zzel.zzn(str));
                } else {
                    if (!z && i != 404) {
                        zzj2.zzV(zzav().currentTimeMillis());
                        zzaj zzajVar4 = this.zze;
                        zzak(zzajVar4);
                        zzajVar4.zzE(zzj2);
                        zzay().zzj().zzc("Fetching config failed. code, error", Integer.valueOf(i), th);
                        zzfm zzfmVar = this.zzc;
                        zzak(zzfmVar);
                        zzfmVar.zzi(str);
                        this.zzk.zzd.zzb(zzav().currentTimeMillis());
                        if (i == 503 || i == 429) {
                            this.zzk.zzb.zzb(zzav().currentTimeMillis());
                        }
                        zzaf();
                    }
                    List<String> list = map != null ? map.get(HttpHeaders.LAST_MODIFIED) : null;
                    String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                    if (i != 404 && i != 304) {
                        zzfm zzfmVar2 = this.zzc;
                        zzak(zzfmVar2);
                        if (!zzfmVar2.zzq(str, bArr, str2)) {
                            zzajVar = this.zze;
                            zzak(zzajVar);
                            zzajVar.zzy();
                        }
                        zzj2.zzM(zzav().currentTimeMillis());
                        zzaj zzajVar5 = this.zze;
                        zzak(zzajVar5);
                        zzajVar5.zzE(zzj2);
                        if (i != 404) {
                            zzay().zzl().zzb("Config not found. Using empty config. appId", str);
                        } else {
                            zzay().zzj().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), valueOf);
                        }
                        zzerVar = this.zzd;
                        zzak(zzerVar);
                        if (zzerVar.zzc() || !zzai()) {
                            zzaf();
                        } else {
                            zzV();
                        }
                    }
                    zzfm zzfmVar3 = this.zzc;
                    zzak(zzfmVar3);
                    if (zzfmVar3.zze(str) == null) {
                        zzfm zzfmVar4 = this.zzc;
                        zzak(zzfmVar4);
                        if (!zzfmVar4.zzq(str, null, null)) {
                            zzajVar = this.zze;
                            zzak(zzajVar);
                            zzajVar.zzy();
                        }
                    }
                    zzj2.zzM(zzav().currentTimeMillis());
                    zzaj zzajVar52 = this.zze;
                    zzak(zzajVar52);
                    zzajVar52.zzE(zzj2);
                    if (i != 404) {
                    }
                    zzerVar = this.zzd;
                    zzak(zzerVar);
                    if (zzerVar.zzc()) {
                    }
                    zzaf();
                }
                zzaj zzajVar6 = this.zze;
                zzak(zzajVar6);
                zzajVar6.zzD();
                zzajVar = this.zze;
                zzak(zzajVar);
                zzajVar.zzy();
            }
            if (th == null) {
                z = true;
                if (zzj2 == null) {
                }
                zzaj zzajVar62 = this.zze;
                zzak(zzajVar62);
                zzajVar62.zzD();
                zzajVar = this.zze;
                zzak(zzajVar);
                zzajVar.zzy();
            }
            z = false;
            if (zzj2 == null) {
            }
            zzaj zzajVar622 = this.zze;
            zzak(zzajVar622);
            zzajVar622.zzD();
            zzajVar = this.zze;
            zzak(zzajVar);
            zzajVar.zzy();
        } catch (Throwable th2) {
            zzaj zzajVar7 = this.zze;
            zzak(zzajVar7);
            zzajVar7.zzy();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzI(boolean z) {
        zzaf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzJ(int i, Throwable th, byte[] bArr, String str) {
        zzaj zzajVar;
        long longValue;
        zzaz().zzg();
        zzB();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                this.zzu = false;
                zzac();
            }
        }
        List<Long> list = (List) Preconditions.checkNotNull(this.zzy);
        this.zzy = null;
        if (i != 200) {
            if (i == 204) {
                i = 204;
            }
            zzay().zzj().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.zzk.zzd.zzb(zzav().currentTimeMillis());
            if (i != 503 || i == 429) {
                this.zzk.zzb.zzb(zzav().currentTimeMillis());
            }
            zzaj zzajVar2 = this.zze;
            zzak(zzajVar2);
            zzajVar2.zzz(list);
            zzaf();
        }
        if (th == null) {
            try {
                this.zzk.zzc.zzb(zzav().currentTimeMillis());
                this.zzk.zzd.zzb(0L);
                zzaf();
                zzay().zzj().zzc("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                zzaj zzajVar3 = this.zze;
                zzak(zzajVar3);
                zzajVar3.zzw();
            } catch (SQLiteException e) {
                zzay().zzd().zzb("Database error while trying to delete uploaded bundles", e);
                this.zza = zzav().elapsedRealtime();
                zzay().zzj().zzb("Disable upload, time", Long.valueOf(this.zza));
            }
            try {
                for (Long l : list) {
                    try {
                        zzajVar = this.zze;
                        zzak(zzajVar);
                        longValue = l.longValue();
                        zzajVar.zzg();
                        zzajVar.zzY();
                    } catch (SQLiteException e2) {
                        List<Long> list2 = this.zzz;
                        if (list2 == null || !list2.contains(l)) {
                            throw e2;
                        }
                    }
                    try {
                        if (zzajVar.zzh().delete(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                            break;
                        }
                    } catch (SQLiteException e3) {
                        zzajVar.zzs.zzay().zzd().zzb("Failed to delete a bundle in a queue table", e3);
                        throw e3;
                        break;
                    }
                }
                zzaj zzajVar4 = this.zze;
                zzak(zzajVar4);
                zzajVar4.zzD();
                zzaj zzajVar5 = this.zze;
                zzak(zzajVar5);
                zzajVar5.zzy();
                this.zzz = null;
                zzer zzerVar = this.zzd;
                zzak(zzerVar);
                if (zzerVar.zzc() && zzai()) {
                    zzV();
                } else {
                    this.zzA = -1L;
                    zzaf();
                }
                this.zza = 0L;
            } catch (Throwable th2) {
                zzaj zzajVar6 = this.zze;
                zzak(zzajVar6);
                zzajVar6.zzy();
                throw th2;
            }
        }
        zzay().zzj().zzc("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
        this.zzk.zzd.zzb(zzav().currentTimeMillis());
        if (i != 503) {
        }
        this.zzk.zzb.zzb(zzav().currentTimeMillis());
        zzaj zzajVar22 = this.zze;
        zzak(zzajVar22);
        zzajVar22.zzz(list);
        zzaf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0574 A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0250 A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b8 A[Catch: SQLiteException -> 0x01cc, all -> 0x05a2, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x01cc, blocks: (B:36:0x0168, B:38:0x01b8), top: B:35:0x0168, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e3 A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x021b A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0241 A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0260 A[Catch: all -> 0x05a2, TRY_LEAVE, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03d4 A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0400 A[Catch: all -> 0x05a2, TRY_LEAVE, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04dd A[Catch: all -> 0x05a2, TryCatch #2 {all -> 0x05a2, blocks: (B:24:0x00a4, B:26:0x00b3, B:30:0x0118, B:32:0x012b, B:34:0x0141, B:36:0x0168, B:38:0x01b8, B:42:0x01cd, B:44:0x01e3, B:46:0x01ee, B:49:0x01ff, B:52:0x020d, B:55:0x0218, B:57:0x021b, B:58:0x023c, B:60:0x0241, B:62:0x0260, B:65:0x0274, B:67:0x029a, B:70:0x02a2, B:72:0x02b1, B:73:0x03a2, B:75:0x03d4, B:76:0x03d7, B:78:0x0400, B:83:0x04dd, B:84:0x04e0, B:85:0x0542, B:87:0x0550, B:88:0x0591, B:93:0x0417, B:96:0x0440, B:98:0x0448, B:100:0x0454, B:104:0x0467, B:106:0x0476, B:109:0x0482, B:111:0x049a, B:121:0x04ab, B:113:0x04bf, B:115:0x04c5, B:116:0x04cc, B:118:0x04d2, B:123:0x046e, B:128:0x042a, B:129:0x02c2, B:131:0x02ef, B:132:0x0300, B:134:0x0307, B:136:0x030d, B:138:0x0317, B:140:0x0321, B:142:0x0327, B:144:0x032d, B:146:0x0332, B:151:0x035a, B:155:0x035f, B:156:0x0373, B:157:0x0383, B:158:0x0393, B:159:0x04f7, B:161:0x052b, B:162:0x052e, B:163:0x0574, B:165:0x0578, B:166:0x0250, B:171:0x00c4, B:173:0x00c8, B:176:0x00d7, B:178:0x00f3, B:180:0x00fd, B:184:0x0108), top: B:23:0x00a4, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0417 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzK(zzp zzpVar) {
        String str;
        String str2;
        int i;
        zzg zzj;
        String str3;
        zzap zzn;
        boolean z;
        String str4;
        long zzc;
        String str5;
        PackageInfo packageInfo;
        String str6;
        String str7;
        String str8;
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfo2;
        boolean z2;
        boolean z3;
        String zzw;
        zzaj zzajVar;
        String zzt;
        int delete;
        zzaz().zzg();
        zzB();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        if (zzag(zzpVar)) {
            zzaj zzajVar2 = this.zze;
            zzak(zzajVar2);
            zzg zzj2 = zzajVar2.zzj(zzpVar.zza);
            if (zzj2 != null && TextUtils.isEmpty(zzj2.zzz()) && !TextUtils.isEmpty(zzpVar.zzb)) {
                zzj2.zzM(0L);
                zzaj zzajVar3 = this.zze;
                zzak(zzajVar3);
                zzajVar3.zzE(zzj2);
                zzfm zzfmVar = this.zzc;
                zzak(zzfmVar);
                zzfmVar.zzj(zzpVar.zza);
            }
            if (!zzpVar.zzh) {
                zzd(zzpVar);
                return;
            }
            long j = zzpVar.zzm;
            if (j == 0) {
                j = zzav().currentTimeMillis();
            }
            this.zzn.zzg().zzd();
            int i2 = zzpVar.zzn;
            if (i2 != 0 && i2 != 1) {
                zzay().zzk().zzc("Incorrect app type, assuming installed app. appId, appType", zzel.zzn(zzpVar.zza), Integer.valueOf(i2));
                i2 = 0;
            }
            zzaj zzajVar4 = this.zze;
            zzak(zzajVar4);
            zzajVar4.zzw();
            try {
                zzaj zzajVar5 = this.zze;
                zzak(zzajVar5);
                zzkx zzp = zzajVar5.zzp(zzpVar.zza, "_npa");
                if (zzp != null && !"auto".equals(zzp.zzb)) {
                    str = "_sysu";
                    str2 = "_sys";
                    i = 1;
                    zzaj zzajVar6 = this.zze;
                    zzak(zzajVar6);
                    zzj = zzajVar6.zzj((String) Preconditions.checkNotNull(zzpVar.zza));
                    if (zzj != null && zzv().zzam(zzpVar.zzb, zzj.zzz(), zzpVar.zzq, zzj.zzr())) {
                        zzay().zzk().zzb("New GMP App Id passed in. Removing cached database data. appId", zzel.zzn(zzj.zzt()));
                        zzajVar = this.zze;
                        zzak(zzajVar);
                        zzt = zzj.zzt();
                        zzajVar.zzY();
                        zzajVar.zzg();
                        Preconditions.checkNotEmpty(zzt);
                        try {
                            SQLiteDatabase zzh = zzajVar.zzh();
                            String[] strArr = new String[i];
                            strArr[0] = zzt;
                            delete = zzh.delete("events", "app_id=?", strArr) + zzh.delete("user_attributes", "app_id=?", strArr) + zzh.delete("conditional_properties", "app_id=?", strArr) + zzh.delete("apps", "app_id=?", strArr) + zzh.delete("raw_events", "app_id=?", strArr) + zzh.delete("raw_events_metadata", "app_id=?", strArr) + zzh.delete("event_filters", "app_id=?", strArr) + zzh.delete("property_filters", "app_id=?", strArr) + zzh.delete("audience_filter_values", "app_id=?", strArr) + zzh.delete("consent_settings", "app_id=?", strArr);
                            if (delete > 0) {
                                zzajVar.zzs.zzay().zzj().zzc("Deleted application data. app, records", zzt, Integer.valueOf(delete));
                            }
                        } catch (SQLiteException e) {
                            zzajVar.zzs.zzay().zzd().zzc("Error deleting application data. appId, error", zzel.zzn(zzt), e);
                        }
                        zzj = null;
                    }
                    if (zzj == null) {
                        if (zzj.zzb() != -2147483648L) {
                            str3 = "com.android.vending";
                            if (zzj.zzb() != zzpVar.zzj) {
                                z3 = true;
                                zzw = zzj.zzw();
                                if (((zzj.zzb() == -2147483648L || zzw == null || zzw.equals(zzpVar.zzc)) ? false : true) | z3) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("_pv", zzw);
                                    zzD(new zzat("_au", new zzar(bundle), "auto", j), zzpVar);
                                }
                            }
                        } else {
                            str3 = "com.android.vending";
                        }
                        z3 = false;
                        zzw = zzj.zzw();
                        if (((zzj.zzb() == -2147483648L || zzw == null || zzw.equals(zzpVar.zzc)) ? false : true) | z3) {
                        }
                    } else {
                        str3 = "com.android.vending";
                    }
                    zzd(zzpVar);
                    if (i2 != 0) {
                        zzaj zzajVar7 = this.zze;
                        zzak(zzajVar7);
                        zzn = zzajVar7.zzn(zzpVar.zza, "_f");
                        z = false;
                    } else {
                        zzaj zzajVar8 = this.zze;
                        zzak(zzajVar8);
                        zzn = zzajVar8.zzn(zzpVar.zza, "_v");
                        z = true;
                    }
                    if (zzn != null) {
                        long j2 = ((j / a.HOUR) + 1) * a.HOUR;
                        if (z) {
                            zzU(new zzkv("_fvt", j, Long.valueOf(j2), "auto"), zzpVar);
                            zzaz().zzg();
                            zzB();
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("_c", 1L);
                            bundle2.putLong("_r", 1L);
                            str4 = "_et";
                            bundle2.putLong(str4, 1L);
                            if (zzpVar.zzp) {
                                bundle2.putLong("_dac", 1L);
                            }
                            zzF(new zzat("_v", new zzar(bundle2), "auto", j), zzpVar);
                        } else {
                            zzU(new zzkv("_fot", j, Long.valueOf(j2), "auto"), zzpVar);
                            zzaz().zzg();
                            zzfd zzfdVar = (zzfd) Preconditions.checkNotNull(this.zzm);
                            String str9 = zzpVar.zza;
                            if (str9 != null && !str9.isEmpty()) {
                                zzfdVar.zza.zzaz().zzg();
                                if (!zzfdVar.zza()) {
                                    zzfdVar.zza.zzay().zzi().zza("Install Referrer Reporter is not available");
                                } else {
                                    zzfc zzfcVar = new zzfc(zzfdVar, str9);
                                    zzfdVar.zza.zzaz().zzg();
                                    Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                    String str10 = str3;
                                    intent.setComponent(new ComponentName(str10, "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                    PackageManager packageManager = zzfdVar.zza.zzau().getPackageManager();
                                    if (packageManager == null) {
                                        zzfdVar.zza.zzay().zzm().zza("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                    } else {
                                        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                                        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                                            zzfdVar.zza.zzay().zzi().zza("Play Service for fetching Install Referrer is unavailable on device");
                                        } else {
                                            ResolveInfo resolveInfo = queryIntentServices.get(0);
                                            if (resolveInfo.serviceInfo != null) {
                                                String str11 = resolveInfo.serviceInfo.packageName;
                                                if (resolveInfo.serviceInfo.name == null || !str10.equals(str11) || !zzfdVar.zza()) {
                                                    zzfdVar.zza.zzay().zzk().zza("Play Store version 8.3.73 or higher required for Install Referrer");
                                                } else {
                                                    try {
                                                        zzfdVar.zza.zzay().zzj().zzb("Install Referrer Service is", true != ConnectionTracker.getInstance().bindService(zzfdVar.zza.zzau(), new Intent(intent), zzfcVar, 1) ? "not available" : "available");
                                                    } catch (RuntimeException e2) {
                                                        zzfdVar.zza.zzay().zzd().zzb("Exception occurred while binding to Install Referrer Service", e2.getMessage());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                zzaz().zzg();
                                zzB();
                                Bundle bundle3 = new Bundle();
                                bundle3.putLong("_c", 1L);
                                bundle3.putLong("_r", 1L);
                                bundle3.putLong("_uwa", 0L);
                                bundle3.putLong("_pfo", 0L);
                                String str12 = str2;
                                bundle3.putLong(str12, 0L);
                                String str13 = str;
                                bundle3.putLong(str13, 0L);
                                bundle3.putLong("_et", 1L);
                                if (zzpVar.zzp) {
                                    bundle3.putLong("_dac", 1L);
                                }
                                String str14 = (String) Preconditions.checkNotNull(zzpVar.zza);
                                zzaj zzajVar9 = this.zze;
                                zzak(zzajVar9);
                                Preconditions.checkNotEmpty(str14);
                                zzajVar9.zzg();
                                zzajVar9.zzY();
                                zzc = zzajVar9.zzc(str14, "first_open_count");
                                if (this.zzn.zzau().getPackageManager() == null) {
                                    try {
                                        packageInfo = Wrappers.packageManager(this.zzn.zzau()).getPackageInfo(str14, 0);
                                        str5 = str13;
                                    } catch (PackageManager.NameNotFoundException e3) {
                                        str5 = str13;
                                        zzay().zzd().zzc("Package info is null, first open report might be inaccurate. appId", zzel.zzn(str14), e3);
                                        packageInfo = null;
                                    }
                                    if (packageInfo == null || packageInfo.firstInstallTime == 0) {
                                        str6 = str12;
                                        str7 = "_et";
                                        str8 = str5;
                                        applicationInfo = null;
                                    } else {
                                        str6 = str12;
                                        str7 = "_et";
                                        if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                            applicationInfo = null;
                                            if (!zzg().zzs(null, zzdy.zzah)) {
                                                bundle3.putLong("_uwa", 1L);
                                            } else if (zzc == 0) {
                                                bundle3.putLong("_uwa", 1L);
                                            }
                                            z2 = false;
                                        } else {
                                            applicationInfo = null;
                                            z2 = true;
                                        }
                                        str8 = str5;
                                        zzU(new zzkv("_fi", j, Long.valueOf(true != z2 ? 0L : 1L), "auto"), zzpVar);
                                    }
                                    try {
                                        applicationInfo2 = Wrappers.packageManager(this.zzn.zzau()).getApplicationInfo(str14, 0);
                                    } catch (PackageManager.NameNotFoundException e4) {
                                        zzay().zzd().zzc("Application info is null, first open report might be inaccurate. appId", zzel.zzn(str14), e4);
                                        applicationInfo2 = applicationInfo;
                                    }
                                    if (applicationInfo2 != null) {
                                        if ((applicationInfo2.flags & 1) != 0) {
                                            bundle3.putLong(str6, 1L);
                                        }
                                        if ((applicationInfo2.flags & 128) != 0) {
                                            bundle3.putLong(str8, 1L);
                                        }
                                    }
                                } else {
                                    zzay().zzd().zzb("PackageManager is null, first open report might be inaccurate. appId", zzel.zzn(str14));
                                    str7 = "_et";
                                }
                                if (zzc >= 0) {
                                    bundle3.putLong("_pfo", zzc);
                                }
                                zzF(new zzat("_f", new zzar(bundle3), "auto", j), zzpVar);
                                str4 = str7;
                            }
                            zzfdVar.zza.zzay().zzm().zza("Install Referrer Reporter was called with invalid app package name");
                            zzaz().zzg();
                            zzB();
                            Bundle bundle32 = new Bundle();
                            bundle32.putLong("_c", 1L);
                            bundle32.putLong("_r", 1L);
                            bundle32.putLong("_uwa", 0L);
                            bundle32.putLong("_pfo", 0L);
                            String str122 = str2;
                            bundle32.putLong(str122, 0L);
                            String str132 = str;
                            bundle32.putLong(str132, 0L);
                            bundle32.putLong("_et", 1L);
                            if (zzpVar.zzp) {
                            }
                            String str142 = (String) Preconditions.checkNotNull(zzpVar.zza);
                            zzaj zzajVar92 = this.zze;
                            zzak(zzajVar92);
                            Preconditions.checkNotEmpty(str142);
                            zzajVar92.zzg();
                            zzajVar92.zzY();
                            zzc = zzajVar92.zzc(str142, "first_open_count");
                            if (this.zzn.zzau().getPackageManager() == null) {
                            }
                            if (zzc >= 0) {
                            }
                            zzF(new zzat("_f", new zzar(bundle32), "auto", j), zzpVar);
                            str4 = str7;
                        }
                        if (!zzg().zzs(zzpVar.zza, zzdy.zzT)) {
                            Bundle bundle4 = new Bundle();
                            bundle4.putLong(str4, 1L);
                            bundle4.putLong("_fr", 1L);
                            zzF(new zzat("_e", new zzar(bundle4), "auto", j), zzpVar);
                        }
                    } else if (zzpVar.zzi) {
                        zzF(new zzat("_cd", new zzar(new Bundle()), "auto", j), zzpVar);
                    }
                    zzaj zzajVar10 = this.zze;
                    zzak(zzajVar10);
                    zzajVar10.zzD();
                }
                Boolean bool = zzpVar.zzr;
                if (bool != null) {
                    str = "_sysu";
                    str2 = "_sys";
                    i = 1;
                    zzkv zzkvVar = new zzkv("_npa", j, Long.valueOf(true != bool.booleanValue() ? 0L : 1L), "auto");
                    if (zzp == null || !zzp.zze.equals(zzkvVar.zzd)) {
                        zzU(zzkvVar, zzpVar);
                    }
                } else {
                    str = "_sysu";
                    str2 = "_sys";
                    i = 1;
                    if (zzp != null) {
                        zzO(new zzkv("_npa", j, null, "auto"), zzpVar);
                    }
                }
                zzaj zzajVar62 = this.zze;
                zzak(zzajVar62);
                zzj = zzajVar62.zzj((String) Preconditions.checkNotNull(zzpVar.zza));
                if (zzj != null) {
                    zzay().zzk().zzb("New GMP App Id passed in. Removing cached database data. appId", zzel.zzn(zzj.zzt()));
                    zzajVar = this.zze;
                    zzak(zzajVar);
                    zzt = zzj.zzt();
                    zzajVar.zzY();
                    zzajVar.zzg();
                    Preconditions.checkNotEmpty(zzt);
                    SQLiteDatabase zzh2 = zzajVar.zzh();
                    String[] strArr2 = new String[i];
                    strArr2[0] = zzt;
                    delete = zzh2.delete("events", "app_id=?", strArr2) + zzh2.delete("user_attributes", "app_id=?", strArr2) + zzh2.delete("conditional_properties", "app_id=?", strArr2) + zzh2.delete("apps", "app_id=?", strArr2) + zzh2.delete("raw_events", "app_id=?", strArr2) + zzh2.delete("raw_events_metadata", "app_id=?", strArr2) + zzh2.delete("event_filters", "app_id=?", strArr2) + zzh2.delete("property_filters", "app_id=?", strArr2) + zzh2.delete("audience_filter_values", "app_id=?", strArr2) + zzh2.delete("consent_settings", "app_id=?", strArr2);
                    if (delete > 0) {
                    }
                    zzj = null;
                }
                if (zzj == null) {
                }
                zzd(zzpVar);
                if (i2 != 0) {
                }
                if (zzn != null) {
                }
                zzaj zzajVar102 = this.zze;
                zzak(zzajVar102);
                zzajVar102.zzD();
            } finally {
                zzaj zzajVar11 = this.zze;
                zzak(zzajVar11);
                zzajVar11.zzy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzL() {
        this.zzr++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzM(zzab zzabVar) {
        zzp zzaa = zzaa((String) Preconditions.checkNotNull(zzabVar.zza));
        if (zzaa != null) {
            zzN(zzabVar, zzaa);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzN(zzab zzabVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzabVar);
        Preconditions.checkNotEmpty(zzabVar.zza);
        Preconditions.checkNotNull(zzabVar.zzc);
        Preconditions.checkNotEmpty(zzabVar.zzc.zzb);
        zzaz().zzg();
        zzB();
        if (zzag(zzpVar)) {
            if (zzpVar.zzh) {
                zzaj zzajVar = this.zze;
                zzak(zzajVar);
                zzajVar.zzw();
                try {
                    zzd(zzpVar);
                    String str = (String) Preconditions.checkNotNull(zzabVar.zza);
                    zzaj zzajVar2 = this.zze;
                    zzak(zzajVar2);
                    zzab zzk = zzajVar2.zzk(str, zzabVar.zzc.zzb);
                    if (zzk != null) {
                        zzay().zzc().zzc("Removing conditional user property", zzabVar.zza, this.zzn.zzj().zzf(zzabVar.zzc.zzb));
                        zzaj zzajVar3 = this.zze;
                        zzak(zzajVar3);
                        zzajVar3.zza(str, zzabVar.zzc.zzb);
                        if (zzk.zze) {
                            zzaj zzajVar4 = this.zze;
                            zzak(zzajVar4);
                            zzajVar4.zzB(str, zzabVar.zzc.zzb);
                        }
                        zzat zzatVar = zzabVar.zzk;
                        if (zzatVar != null) {
                            zzar zzarVar = zzatVar.zzb;
                            zzW((zzat) Preconditions.checkNotNull(zzv().zzz(str, ((zzat) Preconditions.checkNotNull(zzabVar.zzk)).zza, zzarVar != null ? zzarVar.zzc() : null, zzk.zzb, zzabVar.zzk.zzd, true, true)), zzpVar);
                        }
                    } else {
                        zzay().zzk().zzc("Conditional user property doesn't exist", zzel.zzn(zzabVar.zza), this.zzn.zzj().zzf(zzabVar.zzc.zzb));
                    }
                    zzaj zzajVar5 = this.zze;
                    zzak(zzajVar5);
                    zzajVar5.zzD();
                    return;
                } finally {
                    zzaj zzajVar6 = this.zze;
                    zzak(zzajVar6);
                    zzajVar6.zzy();
                }
            }
            zzd(zzpVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzO(zzkv zzkvVar, zzp zzpVar) {
        zzaz().zzg();
        zzB();
        if (zzag(zzpVar)) {
            if (!zzpVar.zzh) {
                zzd(zzpVar);
                return;
            }
            if (!"_npa".equals(zzkvVar.zzb) || zzpVar.zzr == null) {
                zzay().zzc().zzb("Removing user property", this.zzn.zzj().zzf(zzkvVar.zzb));
                zzaj zzajVar = this.zze;
                zzak(zzajVar);
                zzajVar.zzw();
                try {
                    zzd(zzpVar);
                    zzaj zzajVar2 = this.zze;
                    zzak(zzajVar2);
                    zzajVar2.zzB((String) Preconditions.checkNotNull(zzpVar.zza), zzkvVar.zzb);
                    zzaj zzajVar3 = this.zze;
                    zzak(zzajVar3);
                    zzajVar3.zzD();
                    zzay().zzc().zzb("User property removed", this.zzn.zzj().zzf(zzkvVar.zzb));
                    return;
                } finally {
                    zzaj zzajVar4 = this.zze;
                    zzak(zzajVar4);
                    zzajVar4.zzy();
                }
            }
            zzay().zzc().zza("Falling back to manifest metadata value for ad personalization");
            zzU(new zzkv("_npa", zzav().currentTimeMillis(), Long.valueOf(true != zzpVar.zzr.booleanValue() ? 0L : 1L), "auto"), zzpVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzP(zzp zzpVar) {
        if (this.zzy != null) {
            ArrayList arrayList = new ArrayList();
            this.zzz = arrayList;
            arrayList.addAll(this.zzy);
        }
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        String str = (String) Preconditions.checkNotNull(zzpVar.zza);
        Preconditions.checkNotEmpty(str);
        zzajVar.zzg();
        zzajVar.zzY();
        try {
            SQLiteDatabase zzh = zzajVar.zzh();
            String[] strArr = {str};
            int delete = zzh.delete("apps", "app_id=?", strArr) + zzh.delete("events", "app_id=?", strArr) + zzh.delete("user_attributes", "app_id=?", strArr) + zzh.delete("conditional_properties", "app_id=?", strArr) + zzh.delete("raw_events", "app_id=?", strArr) + zzh.delete("raw_events_metadata", "app_id=?", strArr) + zzh.delete(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, "app_id=?", strArr) + zzh.delete("audience_filter_values", "app_id=?", strArr) + zzh.delete("main_event_params", "app_id=?", strArr) + zzh.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                zzajVar.zzs.zzay().zzj().zzc("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            zzajVar.zzs.zzay().zzd().zzc("Error resetting analytics data. appId, error", zzel.zzn(str), e);
        }
        if (zzpVar.zzh) {
            zzK(zzpVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzQ() {
        zzaz().zzg();
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        zzajVar.zzA();
        if (this.zzk.zzc.zza() == 0) {
            this.zzk.zzc.zzb(zzav().currentTimeMillis());
        }
        zzaf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzR(zzab zzabVar) {
        zzp zzaa = zzaa((String) Preconditions.checkNotNull(zzabVar.zza));
        if (zzaa != null) {
            zzS(zzabVar, zzaa);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzS(zzab zzabVar, zzp zzpVar) {
        zzat zzatVar;
        Preconditions.checkNotNull(zzabVar);
        Preconditions.checkNotEmpty(zzabVar.zza);
        Preconditions.checkNotNull(zzabVar.zzb);
        Preconditions.checkNotNull(zzabVar.zzc);
        Preconditions.checkNotEmpty(zzabVar.zzc.zzb);
        zzaz().zzg();
        zzB();
        if (zzag(zzpVar)) {
            if (!zzpVar.zzh) {
                zzd(zzpVar);
                return;
            }
            zzab zzabVar2 = new zzab(zzabVar);
            boolean z = false;
            zzabVar2.zze = false;
            zzaj zzajVar = this.zze;
            zzak(zzajVar);
            zzajVar.zzw();
            try {
                zzaj zzajVar2 = this.zze;
                zzak(zzajVar2);
                zzab zzk = zzajVar2.zzk((String) Preconditions.checkNotNull(zzabVar2.zza), zzabVar2.zzc.zzb);
                if (zzk != null && !zzk.zzb.equals(zzabVar2.zzb)) {
                    zzay().zzk().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzn.zzj().zzf(zzabVar2.zzc.zzb), zzabVar2.zzb, zzk.zzb);
                }
                if (zzk == null || !zzk.zze) {
                    if (TextUtils.isEmpty(zzabVar2.zzf)) {
                        zzkv zzkvVar = zzabVar2.zzc;
                        zzabVar2.zzc = new zzkv(zzkvVar.zzb, zzabVar2.zzd, zzkvVar.zza(), zzabVar2.zzc.zzf);
                        zzabVar2.zze = true;
                        z = true;
                    }
                } else {
                    zzabVar2.zzb = zzk.zzb;
                    zzabVar2.zzd = zzk.zzd;
                    zzabVar2.zzh = zzk.zzh;
                    zzabVar2.zzf = zzk.zzf;
                    zzabVar2.zzi = zzk.zzi;
                    zzabVar2.zze = true;
                    zzkv zzkvVar2 = zzabVar2.zzc;
                    zzabVar2.zzc = new zzkv(zzkvVar2.zzb, zzk.zzc.zzc, zzkvVar2.zza(), zzk.zzc.zzf);
                }
                if (zzabVar2.zze) {
                    zzkv zzkvVar3 = zzabVar2.zzc;
                    zzkx zzkxVar = new zzkx((String) Preconditions.checkNotNull(zzabVar2.zza), zzabVar2.zzb, zzkvVar3.zzb, zzkvVar3.zzc, Preconditions.checkNotNull(zzkvVar3.zza()));
                    zzaj zzajVar3 = this.zze;
                    zzak(zzajVar3);
                    if (zzajVar3.zzN(zzkxVar)) {
                        zzay().zzc().zzd("User property updated immediately", zzabVar2.zza, this.zzn.zzj().zzf(zzkxVar.zzc), zzkxVar.zze);
                    } else {
                        zzay().zzd().zzd("(2)Too many active user properties, ignoring", zzel.zzn(zzabVar2.zza), this.zzn.zzj().zzf(zzkxVar.zzc), zzkxVar.zze);
                    }
                    if (z && (zzatVar = zzabVar2.zzi) != null) {
                        zzW(new zzat(zzatVar, zzabVar2.zzd), zzpVar);
                    }
                }
                zzaj zzajVar4 = this.zze;
                zzak(zzajVar4);
                if (zzajVar4.zzM(zzabVar2)) {
                    zzay().zzc().zzd("Conditional property added", zzabVar2.zza, this.zzn.zzj().zzf(zzabVar2.zzc.zzb), zzabVar2.zzc.zza());
                } else {
                    zzay().zzd().zzd("Too many conditional properties, ignoring", zzel.zzn(zzabVar2.zza), this.zzn.zzj().zzf(zzabVar2.zzc.zzb), zzabVar2.zzc.zza());
                }
                zzaj zzajVar5 = this.zze;
                zzak(zzajVar5);
                zzajVar5.zzD();
            } finally {
                zzaj zzajVar6 = this.zze;
                zzak(zzajVar6);
                zzajVar6.zzy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzT(String str, zzag zzagVar) {
        zzaz().zzg();
        zzB();
        this.zzB.put(str, zzagVar);
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzagVar);
        zzajVar.zzg();
        zzajVar.zzY();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzagVar.zzi());
        try {
            if (zzajVar.zzh().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                zzajVar.zzs.zzay().zzd().zzb("Failed to insert/update consent setting (got -1). appId", zzel.zzn(str));
            }
        } catch (SQLiteException e) {
            zzajVar.zzs.zzay().zzd().zzc("Error storing consent setting. appId, error", zzel.zzn(str), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzU(zzkv zzkvVar, zzp zzpVar) {
        long j;
        zzaz().zzg();
        zzB();
        if (zzag(zzpVar)) {
            if (!zzpVar.zzh) {
                zzd(zzpVar);
                return;
            }
            int zzl = zzv().zzl(zzkvVar.zzb);
            if (zzl != 0) {
                zzkz zzv = zzv();
                String str = zzkvVar.zzb;
                zzg();
                String zzC = zzv.zzC(str, 24, true);
                String str2 = zzkvVar.zzb;
                zzv().zzM(this.zzC, zzpVar.zza, zzl, "_ev", zzC, str2 != null ? str2.length() : 0);
                return;
            }
            int zzd = zzv().zzd(zzkvVar.zzb, zzkvVar.zza());
            if (zzd != 0) {
                zzkz zzv2 = zzv();
                String str3 = zzkvVar.zzb;
                zzg();
                String zzC2 = zzv2.zzC(str3, 24, true);
                Object zza = zzkvVar.zza();
                zzv().zzM(this.zzC, zzpVar.zza, zzd, "_ev", zzC2, (zza == null || !((zza instanceof String) || (zza instanceof CharSequence))) ? 0 : String.valueOf(zza).length());
                return;
            }
            Object zzB = zzv().zzB(zzkvVar.zzb, zzkvVar.zza());
            if (zzB == null) {
                return;
            }
            if ("_sid".equals(zzkvVar.zzb)) {
                long j2 = zzkvVar.zzc;
                String str4 = zzkvVar.zzf;
                String str5 = (String) Preconditions.checkNotNull(zzpVar.zza);
                zzaj zzajVar = this.zze;
                zzak(zzajVar);
                zzkx zzp = zzajVar.zzp(str5, "_sno");
                if (zzp != null) {
                    Object obj = zzp.zze;
                    if (obj instanceof Long) {
                        j = ((Long) obj).longValue();
                        zzU(new zzkv("_sno", j2, Long.valueOf(j + 1), str4), zzpVar);
                    }
                }
                if (zzp != null) {
                    zzay().zzk().zzb("Retrieved last session number from database does not contain a valid (long) value", zzp.zze);
                }
                zzaj zzajVar2 = this.zze;
                zzak(zzajVar2);
                zzap zzn = zzajVar2.zzn(str5, "_s");
                if (zzn != null) {
                    j = zzn.zzc;
                    zzay().zzj().zzb("Backfill the session number. Last used session number", Long.valueOf(j));
                } else {
                    j = 0;
                }
                zzU(new zzkv("_sno", j2, Long.valueOf(j + 1), str4), zzpVar);
            }
            zzkx zzkxVar = new zzkx((String) Preconditions.checkNotNull(zzpVar.zza), (String) Preconditions.checkNotNull(zzkvVar.zzf), zzkvVar.zzb, zzkvVar.zzc, zzB);
            zzay().zzj().zzc("Setting user property", this.zzn.zzj().zzf(zzkxVar.zzc), zzB);
            zzaj zzajVar3 = this.zze;
            zzak(zzajVar3);
            zzajVar3.zzw();
            try {
                zzna.zzc();
                if (this.zzn.zzf().zzs(null, zzdy.zzay) && "_id".equals(zzkxVar.zzc)) {
                    zzaj zzajVar4 = this.zze;
                    zzak(zzajVar4);
                    zzajVar4.zzB(zzpVar.zza, "_lair");
                }
                zzd(zzpVar);
                zzaj zzajVar5 = this.zze;
                zzak(zzajVar5);
                boolean zzN = zzajVar5.zzN(zzkxVar);
                zzaj zzajVar6 = this.zze;
                zzak(zzajVar6);
                zzajVar6.zzD();
                if (!zzN) {
                    zzay().zzd().zzc("Too many unique user properties are set. Ignoring user property", this.zzn.zzj().zzf(zzkxVar.zzc), zzkxVar.zze);
                    zzv().zzM(this.zzC, zzpVar.zza, 9, null, null, 0);
                }
            } finally {
                zzaj zzajVar7 = this.zze;
                zzak(zzajVar7);
                zzajVar7.zzy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x04d0, code lost:
    
        if (r3 != null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x04d2, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x04fa, code lost:
    
        if (android.text.TextUtils.isEmpty(r9) != false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x04fc, code lost:
    
        r0 = r22.zze;
        zzak(r0);
        r0 = r0.zzj(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0505, code lost:
    
        if (r0 == null) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0507, code lost:
    
        zzC(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x04db, code lost:
    
        if (r3 != null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x04f3, code lost:
    
        if (r3 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
    
        if (r11 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010a, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012d, code lost:
    
        r22.zzA = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0112, code lost:
    
        if (r11 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012a, code lost:
    
        if (r11 == null) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0277 A[Catch: all -> 0x0517, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x0517, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0034, B:12:0x003a, B:14:0x004a, B:16:0x0052, B:18:0x0058, B:20:0x0063, B:22:0x0073, B:24:0x007e, B:26:0x0091, B:28:0x00b0, B:30:0x00b6, B:32:0x00b9, B:34:0x00c5, B:35:0x00dc, B:37:0x00ed, B:39:0x00f3, B:46:0x010a, B:47:0x012d, B:58:0x0134, B:59:0x0137, B:64:0x0138, B:67:0x0160, B:70:0x0168, B:79:0x01a4, B:81:0x02a6, B:83:0x02ac, B:85:0x02b6, B:86:0x02ba, B:88:0x02c0, B:91:0x02d4, B:94:0x02dd, B:96:0x02e3, B:100:0x0308, B:101:0x02f8, B:104:0x0302, B:110:0x030b, B:112:0x0326, B:115:0x0333, B:117:0x0346, B:119:0x0380, B:121:0x0385, B:123:0x038d, B:124:0x0390, B:126:0x039c, B:128:0x03b2, B:131:0x03ba, B:133:0x03cb, B:134:0x03dc, B:136:0x03f7, B:138:0x0409, B:139:0x041e, B:141:0x0429, B:142:0x0432, B:144:0x0417, B:145:0x0475, B:170:0x0277, B:200:0x02a3, B:213:0x048c, B:214:0x048f, B:222:0x0490, B:230:0x04d2, B:231:0x04f6, B:233:0x04fc, B:235:0x0507, B:247:0x0513, B:248:0x0516), top: B:2:0x0010, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x048c A[Catch: all -> 0x0517, TryCatch #18 {all -> 0x0517, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0034, B:12:0x003a, B:14:0x004a, B:16:0x0052, B:18:0x0058, B:20:0x0063, B:22:0x0073, B:24:0x007e, B:26:0x0091, B:28:0x00b0, B:30:0x00b6, B:32:0x00b9, B:34:0x00c5, B:35:0x00dc, B:37:0x00ed, B:39:0x00f3, B:46:0x010a, B:47:0x012d, B:58:0x0134, B:59:0x0137, B:64:0x0138, B:67:0x0160, B:70:0x0168, B:79:0x01a4, B:81:0x02a6, B:83:0x02ac, B:85:0x02b6, B:86:0x02ba, B:88:0x02c0, B:91:0x02d4, B:94:0x02dd, B:96:0x02e3, B:100:0x0308, B:101:0x02f8, B:104:0x0302, B:110:0x030b, B:112:0x0326, B:115:0x0333, B:117:0x0346, B:119:0x0380, B:121:0x0385, B:123:0x038d, B:124:0x0390, B:126:0x039c, B:128:0x03b2, B:131:0x03ba, B:133:0x03cb, B:134:0x03dc, B:136:0x03f7, B:138:0x0409, B:139:0x041e, B:141:0x0429, B:142:0x0432, B:144:0x0417, B:145:0x0475, B:170:0x0277, B:200:0x02a3, B:213:0x048c, B:214:0x048f, B:222:0x0490, B:230:0x04d2, B:231:0x04f6, B:233:0x04fc, B:235:0x0507, B:247:0x0513, B:248:0x0516), top: B:2:0x0010, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0134 A[Catch: all -> 0x0517, TryCatch #18 {all -> 0x0517, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0034, B:12:0x003a, B:14:0x004a, B:16:0x0052, B:18:0x0058, B:20:0x0063, B:22:0x0073, B:24:0x007e, B:26:0x0091, B:28:0x00b0, B:30:0x00b6, B:32:0x00b9, B:34:0x00c5, B:35:0x00dc, B:37:0x00ed, B:39:0x00f3, B:46:0x010a, B:47:0x012d, B:58:0x0134, B:59:0x0137, B:64:0x0138, B:67:0x0160, B:70:0x0168, B:79:0x01a4, B:81:0x02a6, B:83:0x02ac, B:85:0x02b6, B:86:0x02ba, B:88:0x02c0, B:91:0x02d4, B:94:0x02dd, B:96:0x02e3, B:100:0x0308, B:101:0x02f8, B:104:0x0302, B:110:0x030b, B:112:0x0326, B:115:0x0333, B:117:0x0346, B:119:0x0380, B:121:0x0385, B:123:0x038d, B:124:0x0390, B:126:0x039c, B:128:0x03b2, B:131:0x03ba, B:133:0x03cb, B:134:0x03dc, B:136:0x03f7, B:138:0x0409, B:139:0x041e, B:141:0x0429, B:142:0x0432, B:144:0x0417, B:145:0x0475, B:170:0x0277, B:200:0x02a3, B:213:0x048c, B:214:0x048f, B:222:0x0490, B:230:0x04d2, B:231:0x04f6, B:233:0x04fc, B:235:0x0507, B:247:0x0513, B:248:0x0516), top: B:2:0x0010, inners: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ac A[Catch: all -> 0x0517, TryCatch #18 {all -> 0x0517, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0034, B:12:0x003a, B:14:0x004a, B:16:0x0052, B:18:0x0058, B:20:0x0063, B:22:0x0073, B:24:0x007e, B:26:0x0091, B:28:0x00b0, B:30:0x00b6, B:32:0x00b9, B:34:0x00c5, B:35:0x00dc, B:37:0x00ed, B:39:0x00f3, B:46:0x010a, B:47:0x012d, B:58:0x0134, B:59:0x0137, B:64:0x0138, B:67:0x0160, B:70:0x0168, B:79:0x01a4, B:81:0x02a6, B:83:0x02ac, B:85:0x02b6, B:86:0x02ba, B:88:0x02c0, B:91:0x02d4, B:94:0x02dd, B:96:0x02e3, B:100:0x0308, B:101:0x02f8, B:104:0x0302, B:110:0x030b, B:112:0x0326, B:115:0x0333, B:117:0x0346, B:119:0x0380, B:121:0x0385, B:123:0x038d, B:124:0x0390, B:126:0x039c, B:128:0x03b2, B:131:0x03ba, B:133:0x03cb, B:134:0x03dc, B:136:0x03f7, B:138:0x0409, B:139:0x041e, B:141:0x0429, B:142:0x0432, B:144:0x0417, B:145:0x0475, B:170:0x0277, B:200:0x02a3, B:213:0x048c, B:214:0x048f, B:222:0x0490, B:230:0x04d2, B:231:0x04f6, B:233:0x04fc, B:235:0x0507, B:247:0x0513, B:248:0x0516), top: B:2:0x0010, inners: #15 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzV() {
        zzaj zzajVar;
        long zzz;
        Cursor cursor;
        Cursor cursor2;
        long j;
        Cursor cursor3;
        List emptyList;
        String str;
        String str2;
        byte[] byteArray;
        Cursor cursor4;
        zzaz().zzg();
        zzB();
        int i = 1;
        this.zzv = true;
        int i2 = 0;
        try {
            this.zzn.zzaw();
            Boolean zzj = this.zzn.zzt().zzj();
            if (zzj == null) {
                zzay().zzk().zza("Upload data called on the client side before use of service was decided");
                this.zzv = false;
            } else if (zzj.booleanValue()) {
                zzay().zzd().zza("Upload called in the client side when service should be used");
                this.zzv = false;
            } else if (this.zza > 0) {
                zzaf();
                this.zzv = false;
            } else {
                zzaz().zzg();
                if (this.zzy != null) {
                    zzay().zzj().zza("Uploading requested multiple times");
                    this.zzv = false;
                } else {
                    zzer zzerVar = this.zzd;
                    zzak(zzerVar);
                    if (zzerVar.zzc()) {
                        long currentTimeMillis = zzav().currentTimeMillis();
                        Cursor cursor5 = null;
                        Cursor cursor6 = null;
                        r9 = null;
                        r9 = null;
                        r9 = null;
                        String str3 = null;
                        int zze = zzg().zze(null, zzdy.zzP);
                        zzg();
                        long zzz2 = currentTimeMillis - zzaf.zzz();
                        for (int i3 = 0; i3 < zze && zzah(null, zzz2); i3++) {
                        }
                        long zza = this.zzk.zzc.zza();
                        if (zza != 0) {
                            zzay().zzc().zzb("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(currentTimeMillis - zza)));
                        }
                        zzaj zzajVar2 = this.zze;
                        zzak(zzajVar2);
                        String zzr = zzajVar2.zzr();
                        long j2 = -1;
                        if (TextUtils.isEmpty(zzr)) {
                            try {
                                this.zzA = -1L;
                                zzajVar = this.zze;
                                zzak(zzajVar);
                                zzg();
                                zzz = currentTimeMillis - zzaf.zzz();
                                zzajVar.zzg();
                                zzajVar.zzY();
                            } catch (Throwable th) {
                                th = th;
                                cursor5 = null;
                            }
                            try {
                                cursor = zzajVar.zzh().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(zzz)});
                                try {
                                    if (cursor.moveToFirst()) {
                                        str3 = cursor.getString(0);
                                    } else {
                                        zzajVar.zzs.zzay().zzj().zza("No expired configs for apps with pending events");
                                    }
                                } catch (SQLiteException e) {
                                    e = e;
                                    zzajVar.zzs.zzay().zzd().zzb("Error selecting expired configs", e);
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                cursor = null;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor5 != null) {
                                    cursor5.close();
                                }
                                throw th;
                            }
                        } else {
                            if (this.zzA == -1) {
                                zzaj zzajVar3 = this.zze;
                                zzak(zzajVar3);
                                try {
                                    cursor4 = zzajVar3.zzh().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    try {
                                        try {
                                            if (cursor4.moveToFirst()) {
                                                j2 = cursor4.getLong(0);
                                            }
                                        } catch (SQLiteException e3) {
                                            e = e3;
                                            zzajVar3.zzs.zzay().zzd().zzb("Error querying raw events", e);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor6 = cursor4;
                                        if (cursor6 != null) {
                                            cursor6.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    cursor4 = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (cursor6 != null) {
                                    }
                                    throw th;
                                }
                            }
                            int zze2 = zzg().zze(zzr, zzdy.zzf);
                            int max = Math.max(0, zzg().zze(zzr, zzdy.zzg));
                            zzaj zzajVar4 = this.zze;
                            zzak(zzajVar4);
                            zzajVar4.zzg();
                            zzajVar4.zzY();
                            Preconditions.checkArgument(zze2 > 0);
                            Preconditions.checkArgument(max > 0);
                            Preconditions.checkNotEmpty(zzr);
                            try {
                                try {
                                    cursor3 = zzajVar4.zzh().query(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, new String[]{"rowid", "data", com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT}, "app_id=?", new String[]{zzr}, null, null, "rowid", String.valueOf(zze2));
                                    try {
                                        if (cursor3.moveToFirst()) {
                                            ArrayList arrayList = new ArrayList();
                                            int i4 = 0;
                                            while (true) {
                                                long j3 = cursor3.getLong(i2);
                                                try {
                                                    byte[] blob = cursor3.getBlob(i);
                                                    zzku zzkuVar = zzajVar4.zzf.zzi;
                                                    zzak(zzkuVar);
                                                    try {
                                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                        byte[] bArr = new byte[1024];
                                                        j = currentTimeMillis;
                                                        while (true) {
                                                            try {
                                                                try {
                                                                    int read = gZIPInputStream.read(bArr);
                                                                    if (read <= 0) {
                                                                        break;
                                                                    } else {
                                                                        byteArrayOutputStream.write(bArr, 0, read);
                                                                    }
                                                                } catch (IOException e5) {
                                                                    e = e5;
                                                                    try {
                                                                        zzkuVar.zzs.zzay().zzd().zzb("Failed to ungzip content", e);
                                                                        throw e;
                                                                        break;
                                                                    } catch (IOException e6) {
                                                                        e = e6;
                                                                        zzajVar4.zzs.zzay().zzd().zzc("Failed to unzip queued bundle. appId", zzel.zzn(zzr), e);
                                                                        if (cursor3.moveToNext()) {
                                                                            break;
                                                                        }
                                                                        currentTimeMillis = j;
                                                                        i = 1;
                                                                        i2 = 0;
                                                                        if (cursor3 != null) {
                                                                        }
                                                                        emptyList = arrayList;
                                                                        if (!emptyList.isEmpty()) {
                                                                        }
                                                                        this.zzv = false;
                                                                        zzac();
                                                                    }
                                                                }
                                                            } catch (SQLiteException e7) {
                                                                e = e7;
                                                                zzajVar4.zzs.zzay().zzd().zzc("Error querying bundles. appId", zzel.zzn(zzr), e);
                                                                emptyList = Collections.emptyList();
                                                                if (cursor3 != null) {
                                                                    cursor3.close();
                                                                }
                                                                if (!emptyList.isEmpty()) {
                                                                }
                                                                this.zzv = false;
                                                                zzac();
                                                            }
                                                        }
                                                        gZIPInputStream.close();
                                                        byteArrayInputStream.close();
                                                        byteArray = byteArrayOutputStream.toByteArray();
                                                    } catch (IOException e8) {
                                                        e = e8;
                                                        j = currentTimeMillis;
                                                    }
                                                } catch (IOException e9) {
                                                    e = e9;
                                                    j = currentTimeMillis;
                                                }
                                                if (!arrayList.isEmpty() && byteArray.length + i4 > max) {
                                                    break;
                                                }
                                                try {
                                                    com.google.android.gms.internal.measurement.zzfx zzfxVar = (com.google.android.gms.internal.measurement.zzfx) zzku.zzl(com.google.android.gms.internal.measurement.zzfy.zzu(), byteArray);
                                                    if (!cursor3.isNull(2)) {
                                                        zzfxVar.zzac(cursor3.getInt(2));
                                                    }
                                                    i4 += byteArray.length;
                                                    arrayList.add(Pair.create(zzfxVar.zzaA(), Long.valueOf(j3)));
                                                } catch (IOException e10) {
                                                    zzajVar4.zzs.zzay().zzd().zzc("Failed to merge queued bundle. appId", zzel.zzn(zzr), e10);
                                                }
                                                if (cursor3.moveToNext() || i4 > max) {
                                                    break;
                                                    break;
                                                } else {
                                                    currentTimeMillis = j;
                                                    i = 1;
                                                    i2 = 0;
                                                }
                                            }
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            emptyList = arrayList;
                                        } else {
                                            emptyList = Collections.emptyList();
                                            if (cursor3 != null) {
                                                cursor3.close();
                                            }
                                            j = currentTimeMillis;
                                        }
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                        j = currentTimeMillis;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    cursor2 = cursor4;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e12) {
                                e = e12;
                                j = currentTimeMillis;
                                cursor3 = null;
                            } catch (Throwable th6) {
                                th = th6;
                                cursor2 = null;
                                if (cursor2 != null) {
                                }
                                throw th;
                            }
                            if (!emptyList.isEmpty()) {
                                if (zzh(zzr).zzj()) {
                                    Iterator it = emptyList.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            str2 = null;
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.zzfy zzfyVar = (com.google.android.gms.internal.measurement.zzfy) ((Pair) it.next()).first;
                                        if (!TextUtils.isEmpty(zzfyVar.zzL())) {
                                            str2 = zzfyVar.zzL();
                                            break;
                                        }
                                    }
                                    if (str2 != null) {
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= emptyList.size()) {
                                                break;
                                            }
                                            com.google.android.gms.internal.measurement.zzfy zzfyVar2 = (com.google.android.gms.internal.measurement.zzfy) ((Pair) emptyList.get(i5)).first;
                                            if (!TextUtils.isEmpty(zzfyVar2.zzL()) && !zzfyVar2.zzL().equals(str2)) {
                                                emptyList = emptyList.subList(0, i5);
                                                break;
                                            }
                                            i5++;
                                        }
                                    }
                                }
                                com.google.android.gms.internal.measurement.zzfv zza2 = com.google.android.gms.internal.measurement.zzfw.zza();
                                int size = emptyList.size();
                                ArrayList arrayList2 = new ArrayList(emptyList.size());
                                boolean z = zzg().zzt(zzr) && zzh(zzr).zzj();
                                boolean zzj2 = zzh(zzr).zzj();
                                boolean zzk = zzh(zzr).zzk();
                                int i6 = 0;
                                while (i6 < size) {
                                    com.google.android.gms.internal.measurement.zzfx zzbv = ((com.google.android.gms.internal.measurement.zzfy) ((Pair) emptyList.get(i6)).first).zzbv();
                                    arrayList2.add((Long) ((Pair) emptyList.get(i6)).second);
                                    zzg().zzh();
                                    zzbv.zzah(43042L);
                                    long j4 = j;
                                    zzbv.zzag(j4);
                                    this.zzn.zzaw();
                                    zzbv.zzad(false);
                                    if (!z) {
                                        zzbv.zzo();
                                    }
                                    if (!zzj2) {
                                        zzbv.zzu();
                                        zzbv.zzr();
                                    }
                                    if (!zzk) {
                                        zzbv.zzm();
                                    }
                                    if (zzg().zzs(zzr, zzdy.zzV)) {
                                        byte[] zzbs = zzbv.zzaA().zzbs();
                                        zzku zzkuVar2 = this.zzi;
                                        zzak(zzkuVar2);
                                        zzbv.zzG(zzkuVar2.zzd(zzbs));
                                    }
                                    zza2.zza(zzbv);
                                    i6++;
                                    j = j4;
                                }
                                long j5 = j;
                                if (Log.isLoggable(zzay().zzq(), 2)) {
                                    zzku zzkuVar3 = this.zzi;
                                    zzak(zzkuVar3);
                                    str = zzkuVar3.zzm(zza2.zzaA());
                                } else {
                                    str = null;
                                }
                                zzak(this.zzi);
                                byte[] zzbs2 = zza2.zzaA().zzbs();
                                zzg();
                                String zza3 = zzdy.zzp.zza(null);
                                try {
                                    URL url = new URL(zza3);
                                    Preconditions.checkArgument(!arrayList2.isEmpty());
                                    if (this.zzy != null) {
                                        zzay().zzd().zza("Set uploading progress before finishing the previous upload");
                                    } else {
                                        this.zzy = new ArrayList(arrayList2);
                                    }
                                    this.zzk.zzd.zzb(j5);
                                    zzay().zzj().zzd("Uploading data. app, uncompressed size, data", size > 0 ? zza2.zzb(0).zzy() : "?", Integer.valueOf(zzbs2.length), str);
                                    this.zzu = true;
                                    zzer zzerVar2 = this.zzd;
                                    zzak(zzerVar2);
                                    zzkl zzklVar = new zzkl(this, zzr);
                                    zzerVar2.zzg();
                                    zzerVar2.zzY();
                                    Preconditions.checkNotNull(url);
                                    Preconditions.checkNotNull(zzbs2);
                                    Preconditions.checkNotNull(zzklVar);
                                    zzerVar2.zzs.zzaz().zzo(new zzeq(zzerVar2, zzr, url, zzbs2, null, zzklVar));
                                } catch (MalformedURLException unused) {
                                    zzay().zzd().zzc("Failed to parse upload URL. Not uploading. appId", zzel.zzn(zzr), zza3);
                                }
                            }
                        }
                        this.zzv = false;
                    } else {
                        zzay().zzj().zza("Network not connected, ignoring upload request");
                        zzaf();
                        this.zzv = false;
                    }
                }
            }
            zzac();
        } catch (Throwable th7) {
            this.zzv = false;
            zzac();
            throw th7;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:299|(1:301)(1:332)|302|(2:304|(1:306)(7:307|308|(1:310)|51|(0)(0)|54|(0)(0)))|311|312|313|314|315|316|317|318|319|320|308|(0)|51|(0)(0)|54|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x07a0, code lost:
    
        if (r14.size() != 0) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x02b2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x02bf, code lost:
    
        r11.zzs.zzay().zzd().zzc("Error pruning currencies. appId", com.google.android.gms.measurement.internal.zzel.zzn(r10), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x02b4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x02b5, code lost:
    
        r33 = "metadata_fingerprint";
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x02b8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x02b9, code lost:
    
        r33 = "metadata_fingerprint";
        r21 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x053a A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0579 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x063f A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x064c A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0659 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0667 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0678 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06ab A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0703 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0745 A[Catch: all -> 0x0ae5, TRY_LEAVE, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x07a5 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x07c4 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0833 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0840 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0859 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x08f2 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0911 A[Catch: all -> 0x0ae5, TRY_LEAVE, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x09a3 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0a4e A[Catch: SQLiteException -> 0x0a69, all -> 0x0ae5, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x0a69, blocks: (B:219:0x0a3e, B:221:0x0a4e), top: B:218:0x0a3e, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x09af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x06e4 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05f2 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0346 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0193 A[Catch: all -> 0x0ae5, TRY_ENTER, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0211 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x02f9 A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03aa A[Catch: all -> 0x0ae5, TryCatch #4 {all -> 0x0ae5, blocks: (B:31:0x0124, B:33:0x0136, B:35:0x0142, B:36:0x014e, B:39:0x015c, B:41:0x0166, B:45:0x0172, B:51:0x0330, B:54:0x0366, B:56:0x03aa, B:58:0x03af, B:59:0x03c6, B:63:0x03d9, B:65:0x03f2, B:67:0x03f9, B:68:0x0410, B:73:0x043a, B:77:0x045d, B:78:0x0474, B:81:0x0485, B:84:0x04a2, B:85:0x04b6, B:87:0x04c0, B:89:0x04cd, B:91:0x04d3, B:92:0x04dc, B:94:0x04ea, B:97:0x0502, B:101:0x053a, B:102:0x054f, B:104:0x0579, B:107:0x0591, B:110:0x05d4, B:111:0x0600, B:113:0x063f, B:114:0x0644, B:116:0x064c, B:117:0x0651, B:119:0x0659, B:120:0x065e, B:122:0x0667, B:123:0x066b, B:125:0x0678, B:126:0x067d, B:128:0x06ab, B:130:0x06b5, B:132:0x06bd, B:133:0x06c2, B:135:0x06cc, B:137:0x06d6, B:139:0x06de, B:140:0x06fb, B:142:0x0703, B:143:0x0706, B:145:0x071e, B:148:0x0726, B:149:0x073f, B:151:0x0745, B:154:0x0759, B:157:0x0765, B:160:0x0772, B:252:0x078c, B:163:0x079c, B:166:0x07a5, B:167:0x07a8, B:169:0x07c4, B:171:0x07d6, B:173:0x07da, B:175:0x07e5, B:176:0x07f0, B:178:0x0833, B:179:0x0838, B:181:0x0840, B:183:0x0849, B:184:0x084c, B:186:0x0859, B:188:0x0879, B:189:0x0884, B:191:0x08b9, B:192:0x08be, B:193:0x08cb, B:195:0x08d1, B:197:0x08db, B:198:0x08e8, B:200:0x08f2, B:201:0x08ff, B:202:0x090b, B:204:0x0911, B:207:0x0941, B:209:0x0987, B:210:0x0991, B:211:0x099d, B:213:0x09a3, B:217:0x09f0, B:219:0x0a3e, B:221:0x0a4e, B:222:0x0ab2, B:227:0x0a66, B:229:0x0a6a, B:232:0x09af, B:234:0x09db, B:241:0x0a83, B:242:0x0a9a, B:246:0x0a9d, B:257:0x06e4, B:259:0x06ee, B:261:0x06f6, B:262:0x05f2, B:266:0x051f, B:270:0x0346, B:271:0x034d, B:273:0x0353, B:276:0x035f, B:281:0x0186, B:284:0x0193, B:286:0x01aa, B:292:0x01cb, B:295:0x020b, B:297:0x0211, B:299:0x021f, B:301:0x022b, B:302:0x0235, B:304:0x0240, B:307:0x0247, B:308:0x02ee, B:310:0x02f9, B:311:0x0275, B:313:0x0292, B:316:0x0299, B:319:0x02aa, B:320:0x02d2, B:324:0x02bf, B:332:0x0230, B:334:0x01d9, B:339:0x0201), top: B:30:0x0124, inners: #2, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzW(zzat zzatVar, zzp zzpVar) {
        boolean z;
        String zzg;
        String str;
        long longValue;
        String str2;
        String str3;
        zzkx zzkxVar;
        zzaj zzajVar;
        zzar zzarVar;
        long j;
        long intValue;
        long j2;
        zzao zzaoVar;
        zzap zzn;
        zzap zzc;
        com.google.android.gms.internal.measurement.zzfx zzu;
        long j3;
        long j4;
        Map<String, String> zzc2;
        ArrayList arrayList;
        zzag zzc3;
        zzg zzj;
        List<zzkx> zzu2;
        int i;
        zzaj zzajVar2;
        zzaj zzajVar3;
        zzaq zzaqVar;
        int i2;
        ContentValues contentValues;
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        long nanoTime = System.nanoTime();
        zzaz().zzg();
        zzB();
        String str4 = zzpVar.zza;
        zzak(this.zzi);
        if (!zzku.zzB(zzatVar, zzpVar)) {
            return;
        }
        if (!zzpVar.zzh) {
            zzd(zzpVar);
            return;
        }
        zzfm zzfmVar = this.zzc;
        zzak(zzfmVar);
        if (zzfmVar.zzo(str4, zzatVar.zza)) {
            zzay().zzk().zzc("Dropping blocked event. appId", zzel.zzn(str4), this.zzn.zzj().zzd(zzatVar.zza));
            zzfm zzfmVar2 = this.zzc;
            zzak(zzfmVar2);
            if (!zzfmVar2.zzm(str4)) {
                zzfm zzfmVar3 = this.zzc;
                zzak(zzfmVar3);
                if (!zzfmVar3.zzp(str4)) {
                    if ("_err".equals(zzatVar.zza)) {
                        return;
                    }
                    zzv().zzM(this.zzC, str4, 11, "_ev", zzatVar.zza, 0);
                    return;
                }
            }
            zzaj zzajVar4 = this.zze;
            zzak(zzajVar4);
            zzg zzj2 = zzajVar4.zzj(str4);
            if (zzj2 != null) {
                long abs = Math.abs(zzav().currentTimeMillis() - Math.max(zzj2.zzl(), zzj2.zzc()));
                zzg();
                if (abs > zzdy.zzy.zza(null).longValue()) {
                    zzay().zzc().zza("Fetching config for blocked app");
                    zzC(zzj2);
                    return;
                }
                return;
            }
            return;
        }
        zzem zzb2 = zzem.zzb(zzatVar);
        zzv().zzL(zzb2, zzg().zzd(str4));
        zzat zza = zzb2.zza();
        if (Log.isLoggable(zzay().zzq(), 2)) {
            zzay().zzj().zzb("Logging event", this.zzn.zzj().zzc(zza));
        }
        zzaj zzajVar5 = this.zze;
        zzak(zzajVar5);
        zzajVar5.zzw();
        try {
            zzd(zzpVar);
            zzna.zzc();
            if (!zzg().zzs(null, zzdy.zzay) && zzg().zzs(null, zzdy.zzaz)) {
                zzaj zzajVar6 = this.zze;
                zzak(zzajVar6);
                zzajVar6.zzB(zzpVar.zza, "_lair");
            }
            if (!FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(zza.zza) && !FirebaseAnalytics.Event.PURCHASE.equals(zza.zza) && !FirebaseAnalytics.Event.REFUND.equals(zza.zza)) {
                z = false;
                if (!"_iap".equals(zza.zza)) {
                    if (!z) {
                        str2 = "metadata_fingerprint";
                        str3 = "_err";
                        boolean zzah = zzkz.zzah(zza.zza);
                        boolean equals = str3.equals(zza.zza);
                        zzv();
                        zzarVar = zza.zzb;
                        if (zzarVar == null) {
                            j = 0;
                        } else {
                            zzaq zzaqVar2 = new zzaq(zzarVar);
                            j = 0;
                            while (zzaqVar2.hasNext()) {
                                if (zzarVar.zzf(zzaqVar2.next()) instanceof Parcelable[]) {
                                    j += ((Parcelable[]) r13).length;
                                }
                            }
                        }
                        zzaj zzajVar7 = this.zze;
                        zzak(zzajVar7);
                        zzah zzm = zzajVar7.zzm(zza(), str4, j + 1, true, zzah, false, equals, false);
                        long j5 = zzm.zzb;
                        zzg();
                        intValue = j5 - zzdy.zzj.zza(null).intValue();
                        if (intValue > 0) {
                            if (intValue % 1000 == 1) {
                                zzay().zzd().zzc("Data loss. Too many events logged. appId, count", zzel.zzn(str4), Long.valueOf(zzm.zzb));
                            }
                            zzaj zzajVar8 = this.zze;
                            zzak(zzajVar8);
                            zzajVar8.zzD();
                            return;
                        }
                        if (zzah) {
                            long j6 = zzm.zza;
                            zzg();
                            long intValue2 = j6 - zzdy.zzl.zza(null).intValue();
                            if (intValue2 > 0) {
                                if (intValue2 % 1000 == 1) {
                                    zzay().zzd().zzc("Data loss. Too many public events logged. appId, count", zzel.zzn(str4), Long.valueOf(zzm.zza));
                                }
                                zzv().zzM(this.zzC, str4, 16, "_ev", zza.zza, 0);
                                zzaj zzajVar9 = this.zze;
                                zzak(zzajVar9);
                                zzajVar9.zzD();
                                return;
                            }
                        }
                        if (equals) {
                            long max = zzm.zzd - Math.max(0, Math.min(1000000, zzg().zze(zzpVar.zza, zzdy.zzk)));
                            if (max > 0) {
                                if (max == 1) {
                                    zzay().zzd().zzc("Too many error events logged. appId, count", zzel.zzn(str4), Long.valueOf(zzm.zzd));
                                }
                                zzaj zzajVar10 = this.zze;
                                zzak(zzajVar10);
                                zzajVar10.zzD();
                                return;
                            }
                        }
                        Bundle zzc4 = zza.zzb.zzc();
                        zzv().zzN(zzc4, "_o", zza.zzc);
                        if (zzv().zzad(str4)) {
                            zzv().zzN(zzc4, "_dbg", 1L);
                            zzv().zzN(zzc4, "_r", 1L);
                        }
                        if ("_s".equals(zza.zza)) {
                            zzaj zzajVar11 = this.zze;
                            zzak(zzajVar11);
                            zzkx zzp = zzajVar11.zzp(zzpVar.zza, "_sno");
                            if (zzp != null && (zzp.zze instanceof Long)) {
                                zzv().zzN(zzc4, "_sno", zzp.zze);
                            }
                        }
                        zzaj zzajVar12 = this.zze;
                        zzak(zzajVar12);
                        Preconditions.checkNotEmpty(str4);
                        zzajVar12.zzg();
                        zzajVar12.zzY();
                        try {
                            try {
                                j2 = zzajVar12.zzh().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, zzajVar12.zzs.zzf().zze(str4, zzdy.zzo))))});
                            } catch (SQLiteException e) {
                                e = e;
                                zzajVar12.zzs.zzay().zzd().zzc("Error deleting over the limit events. appId", zzel.zzn(str4), e);
                                j2 = 0;
                                if (j2 > 0) {
                                }
                                zzaoVar = new zzao(this.zzn, zza.zzc, str4, zza.zza, zza.zzd, 0L, zzc4);
                                zzaj zzajVar13 = this.zze;
                                zzak(zzajVar13);
                                zzn = zzajVar13.zzn(str4, zzaoVar.zzb);
                                if (zzn != null) {
                                }
                                zzaj zzajVar14 = this.zze;
                                zzak(zzajVar14);
                                zzajVar14.zzF(zzc);
                                zzaz().zzg();
                                zzB();
                                Preconditions.checkNotNull(zzaoVar);
                                Preconditions.checkNotNull(zzpVar);
                                Preconditions.checkNotEmpty(zzaoVar.zza);
                                Preconditions.checkArgument(zzaoVar.zza.equals(zzpVar.zza));
                                zzu = com.google.android.gms.internal.measurement.zzfy.zzu();
                                zzu.zzaa(1);
                                zzu.zzW(com.facebook.appevents.codeless.internal.Constants.PLATFORM);
                                if (!TextUtils.isEmpty(zzpVar.zza)) {
                                }
                                if (!TextUtils.isEmpty(zzpVar.zzd)) {
                                }
                                if (!TextUtils.isEmpty(zzpVar.zzc)) {
                                }
                                j3 = zzpVar.zzj;
                                if (j3 != -2147483648L) {
                                }
                                zzu.zzS(zzpVar.zze);
                                if (!TextUtils.isEmpty(zzpVar.zzb)) {
                                }
                                zzu.zzI(zzh((String) Preconditions.checkNotNull(zzpVar.zza)).zzc(zzag.zzb(zzpVar.zzv)).zzi());
                                zzot.zzc();
                                if (!zzg().zzs(zzpVar.zza, zzdy.zzad)) {
                                }
                                j4 = zzpVar.zzf;
                                if (j4 != 0) {
                                }
                                zzu.zzM(zzpVar.zzs);
                                zzku zzkuVar = this.zzi;
                                zzak(zzkuVar);
                                zzc2 = zzdy.zzc(zzkuVar.zzf.zzn.zzau());
                                if (zzc2 != null) {
                                    arrayList = new ArrayList();
                                    int intValue3 = zzdy.zzO.zza(null).intValue();
                                    while (r9.hasNext()) {
                                    }
                                }
                                arrayList = null;
                                if (arrayList != null) {
                                }
                                zzc3 = zzh((String) Preconditions.checkNotNull(zzpVar.zza)).zzc(zzag.zzb(zzpVar.zzv));
                                if (zzc3.zzj()) {
                                }
                                this.zzn.zzg().zzu();
                                zzu.zzK(Build.MODEL);
                                this.zzn.zzg().zzu();
                                zzu.zzV(Build.VERSION.RELEASE);
                                zzu.zzaf((int) this.zzn.zzg().zzb());
                                zzu.zzaj(this.zzn.zzg().zzc());
                                if (!zzg().zzs(null, zzdy.zzan)) {
                                }
                                if (this.zzn.zzJ()) {
                                }
                                zzaj zzajVar15 = this.zze;
                                zzak(zzajVar15);
                                zzj = zzajVar15.zzj(zzpVar.zza);
                                if (zzj == null) {
                                }
                                if (zzc3.zzk()) {
                                    zzu.zzB((String) Preconditions.checkNotNull(zzj.zzu()));
                                }
                                if (!TextUtils.isEmpty(zzj.zzx())) {
                                }
                                zzaj zzajVar16 = this.zze;
                                zzak(zzajVar16);
                                zzu2 = zzajVar16.zzu(zzpVar.zza);
                                while (i < zzu2.size()) {
                                }
                                zzajVar2 = this.zze;
                                zzak(zzajVar2);
                                com.google.android.gms.internal.measurement.zzfy zzfyVar = (com.google.android.gms.internal.measurement.zzfy) zzu.zzaA();
                                zzajVar2.zzg();
                                zzajVar2.zzY();
                                Preconditions.checkNotNull(zzfyVar);
                                Preconditions.checkNotEmpty(zzfyVar.zzy());
                                byte[] zzbs = zzfyVar.zzbs();
                                zzku zzkuVar2 = zzajVar2.zzf.zzi;
                                zzak(zzkuVar2);
                                long zzd = zzkuVar2.zzd(zzbs);
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("app_id", zzfyVar.zzy());
                                String str5 = str2;
                                contentValues2.put(str5, Long.valueOf(zzd));
                                contentValues2.put(TtmlNode.TAG_METADATA, zzbs);
                                try {
                                    zzajVar2.zzh().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                                    zzajVar3 = this.zze;
                                    zzak(zzajVar3);
                                    zzaqVar = new zzaq(zzaoVar.zzf);
                                    while (true) {
                                        if (!zzaqVar.hasNext()) {
                                        }
                                    }
                                    i2 = 1;
                                    zzajVar3.zzg();
                                    zzajVar3.zzY();
                                    Preconditions.checkNotNull(zzaoVar);
                                    Preconditions.checkNotEmpty(zzaoVar.zza);
                                    zzku zzkuVar3 = zzajVar3.zzf.zzi;
                                    zzak(zzkuVar3);
                                    byte[] zzbs2 = zzkuVar3.zzj(zzaoVar).zzbs();
                                    contentValues = new ContentValues();
                                    contentValues.put("app_id", zzaoVar.zza);
                                    contentValues.put("name", zzaoVar.zzb);
                                    contentValues.put("timestamp", Long.valueOf(zzaoVar.zzd));
                                    contentValues.put(str5, Long.valueOf(zzd));
                                    contentValues.put("data", zzbs2);
                                    contentValues.put("realtime", Integer.valueOf(i2));
                                    try {
                                        if (zzajVar3.zzh().insert("raw_events", null, contentValues) != -1) {
                                        }
                                    } catch (SQLiteException e2) {
                                        zzajVar3.zzs.zzay().zzd().zzc("Error storing raw event. appId", zzel.zzn(zzaoVar.zza), e2);
                                    }
                                    zzaj zzajVar17 = this.zze;
                                    zzak(zzajVar17);
                                    zzajVar17.zzD();
                                    zzaj zzajVar18 = this.zze;
                                    zzak(zzajVar18);
                                    zzajVar18.zzy();
                                    zzaf();
                                    zzay().zzj().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - nanoTime) + 500000) / 1000000));
                                    return;
                                } catch (SQLiteException e3) {
                                    zzajVar2.zzs.zzay().zzd().zzc("Error storing raw event metadata. appId", zzel.zzn(zzfyVar.zzy()), e3);
                                    throw e3;
                                }
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                        }
                        if (j2 > 0) {
                            zzay().zzk().zzc("Data lost. Too many events stored on disk, deleted. appId", zzel.zzn(str4), Long.valueOf(j2));
                        }
                        zzaoVar = new zzao(this.zzn, zza.zzc, str4, zza.zza, zza.zzd, 0L, zzc4);
                        zzaj zzajVar132 = this.zze;
                        zzak(zzajVar132);
                        zzn = zzajVar132.zzn(str4, zzaoVar.zzb);
                        if (zzn != null) {
                            zzaj zzajVar19 = this.zze;
                            zzak(zzajVar19);
                            if (zzajVar19.zzf(str4) >= zzg().zzb(str4) && zzah) {
                                zzay().zzd().zzd("Too many event names used, ignoring event. appId, name, supported count", zzel.zzn(str4), this.zzn.zzj().zzd(zzaoVar.zzb), Integer.valueOf(zzg().zzb(str4)));
                                zzv().zzM(this.zzC, str4, 8, null, null, 0);
                                return;
                            }
                            zzc = new zzap(str4, zzaoVar.zzb, 0L, 0L, 0L, zzaoVar.zzd, 0L, null, null, null, null);
                        } else {
                            zzaoVar = zzaoVar.zza(this.zzn, zzn.zzf);
                            zzc = zzn.zzc(zzaoVar.zzd);
                        }
                        zzaj zzajVar142 = this.zze;
                        zzak(zzajVar142);
                        zzajVar142.zzF(zzc);
                        zzaz().zzg();
                        zzB();
                        Preconditions.checkNotNull(zzaoVar);
                        Preconditions.checkNotNull(zzpVar);
                        Preconditions.checkNotEmpty(zzaoVar.zza);
                        Preconditions.checkArgument(zzaoVar.zza.equals(zzpVar.zza));
                        zzu = com.google.android.gms.internal.measurement.zzfy.zzu();
                        zzu.zzaa(1);
                        zzu.zzW(com.facebook.appevents.codeless.internal.Constants.PLATFORM);
                        if (!TextUtils.isEmpty(zzpVar.zza)) {
                            zzu.zzA(zzpVar.zza);
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzd)) {
                            zzu.zzC(zzpVar.zzd);
                        }
                        if (!TextUtils.isEmpty(zzpVar.zzc)) {
                            zzu.zzD(zzpVar.zzc);
                        }
                        j3 = zzpVar.zzj;
                        if (j3 != -2147483648L) {
                            zzu.zzE((int) j3);
                        }
                        zzu.zzS(zzpVar.zze);
                        if (!TextUtils.isEmpty(zzpVar.zzb)) {
                            zzu.zzR(zzpVar.zzb);
                        }
                        zzu.zzI(zzh((String) Preconditions.checkNotNull(zzpVar.zza)).zzc(zzag.zzb(zzpVar.zzv)).zzi());
                        zzot.zzc();
                        if (!zzg().zzs(zzpVar.zza, zzdy.zzad)) {
                            if (TextUtils.isEmpty(zzu.zzan()) && !TextUtils.isEmpty(zzpVar.zzu)) {
                                zzu.zzQ(zzpVar.zzu);
                            }
                            if (TextUtils.isEmpty(zzu.zzan()) && TextUtils.isEmpty(zzu.zzam()) && !TextUtils.isEmpty(zzpVar.zzq)) {
                                zzu.zzy(zzpVar.zzq);
                            }
                        } else if (TextUtils.isEmpty(zzu.zzan()) && !TextUtils.isEmpty(zzpVar.zzq)) {
                            zzu.zzy(zzpVar.zzq);
                        }
                        j4 = zzpVar.zzf;
                        if (j4 != 0) {
                            zzu.zzJ(j4);
                        }
                        zzu.zzM(zzpVar.zzs);
                        zzku zzkuVar4 = this.zzi;
                        zzak(zzkuVar4);
                        zzc2 = zzdy.zzc(zzkuVar4.zzf.zzn.zzau());
                        if (zzc2 != null && zzc2.size() != 0) {
                            arrayList = new ArrayList();
                            int intValue32 = zzdy.zzO.zza(null).intValue();
                            for (Map.Entry<String, String> entry : zzc2.entrySet()) {
                                if (entry.getKey().startsWith("measurement.id.")) {
                                    try {
                                        int parseInt = Integer.parseInt(entry.getValue());
                                        if (parseInt != 0) {
                                            arrayList.add(Integer.valueOf(parseInt));
                                            if (arrayList.size() >= intValue32) {
                                                zzkuVar4.zzs.zzay().zzk().zzb("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                                break;
                                            }
                                            continue;
                                        } else {
                                            continue;
                                        }
                                    } catch (NumberFormatException e5) {
                                        zzkuVar4.zzs.zzay().zzk().zzb("Experiment ID NumberFormatException", e5);
                                    }
                                }
                            }
                        }
                        arrayList = null;
                        if (arrayList != null) {
                            zzu.zzh(arrayList);
                        }
                        zzc3 = zzh((String) Preconditions.checkNotNull(zzpVar.zza)).zzc(zzag.zzb(zzpVar.zzv));
                        if (zzc3.zzj()) {
                            Pair<String, Boolean> zzd2 = this.zzk.zzd(zzpVar.zza, zzc3);
                            if (!TextUtils.isEmpty((CharSequence) zzd2.first) && zzpVar.zzo) {
                                zzu.zzab((String) zzd2.first);
                                if (zzd2.second != null) {
                                    zzu.zzU(((Boolean) zzd2.second).booleanValue());
                                }
                            }
                        }
                        this.zzn.zzg().zzu();
                        zzu.zzK(Build.MODEL);
                        this.zzn.zzg().zzu();
                        zzu.zzV(Build.VERSION.RELEASE);
                        zzu.zzaf((int) this.zzn.zzg().zzb());
                        zzu.zzaj(this.zzn.zzg().zzc());
                        if (!zzg().zzs(null, zzdy.zzan)) {
                            zzu.zzz(zzpVar.zzl);
                        }
                        if (this.zzn.zzJ()) {
                            zzu.zzal();
                            if (!TextUtils.isEmpty(null)) {
                                zzu.zzL(null);
                            }
                        }
                        zzaj zzajVar152 = this.zze;
                        zzak(zzajVar152);
                        zzj = zzajVar152.zzj(zzpVar.zza);
                        if (zzj == null) {
                            zzj = new zzg(this.zzn, zzpVar.zza);
                            zzj.zzI(zzw(zzc3));
                            zzj.zzW(zzpVar.zzk);
                            zzj.zzY(zzpVar.zzb);
                            if (zzc3.zzj()) {
                                zzj.zzag(this.zzk.zzf(zzpVar.zza));
                            }
                            zzj.zzac(0L);
                            zzj.zzad(0L);
                            zzj.zzab(0L);
                            zzj.zzK(zzpVar.zzc);
                            zzj.zzL(zzpVar.zzj);
                            zzj.zzJ(zzpVar.zzd);
                            zzj.zzZ(zzpVar.zze);
                            zzj.zzT(zzpVar.zzf);
                            zzj.zzae(zzpVar.zzh);
                            if (!zzg().zzs(null, zzdy.zzan)) {
                                zzj.zzH(zzpVar.zzl);
                            }
                            zzj.zzU(zzpVar.zzs);
                            zzaj zzajVar20 = this.zze;
                            zzak(zzajVar20);
                            zzajVar20.zzE(zzj);
                        }
                        if (zzc3.zzk() && !TextUtils.isEmpty(zzj.zzu())) {
                            zzu.zzB((String) Preconditions.checkNotNull(zzj.zzu()));
                        }
                        if (!TextUtils.isEmpty(zzj.zzx())) {
                            zzu.zzP((String) Preconditions.checkNotNull(zzj.zzx()));
                        }
                        zzaj zzajVar162 = this.zze;
                        zzak(zzajVar162);
                        zzu2 = zzajVar162.zzu(zzpVar.zza);
                        for (i = 0; i < zzu2.size(); i++) {
                            com.google.android.gms.internal.measurement.zzgg zzd3 = com.google.android.gms.internal.measurement.zzgh.zzd();
                            zzd3.zzf(zzu2.get(i).zzc);
                            zzd3.zzg(zzu2.get(i).zzd);
                            zzku zzkuVar5 = this.zzi;
                            zzak(zzkuVar5);
                            zzkuVar5.zzv(zzd3, zzu2.get(i).zze);
                            zzu.zzk(zzd3);
                        }
                        try {
                            zzajVar2 = this.zze;
                            zzak(zzajVar2);
                            com.google.android.gms.internal.measurement.zzfy zzfyVar2 = (com.google.android.gms.internal.measurement.zzfy) zzu.zzaA();
                            zzajVar2.zzg();
                            zzajVar2.zzY();
                            Preconditions.checkNotNull(zzfyVar2);
                            Preconditions.checkNotEmpty(zzfyVar2.zzy());
                            byte[] zzbs3 = zzfyVar2.zzbs();
                            zzku zzkuVar22 = zzajVar2.zzf.zzi;
                            zzak(zzkuVar22);
                            long zzd4 = zzkuVar22.zzd(zzbs3);
                            ContentValues contentValues22 = new ContentValues();
                            contentValues22.put("app_id", zzfyVar2.zzy());
                            String str52 = str2;
                            contentValues22.put(str52, Long.valueOf(zzd4));
                            contentValues22.put(TtmlNode.TAG_METADATA, zzbs3);
                            zzajVar2.zzh().insertWithOnConflict("raw_events_metadata", null, contentValues22, 4);
                            zzajVar3 = this.zze;
                            zzak(zzajVar3);
                            zzaqVar = new zzaq(zzaoVar.zzf);
                            while (true) {
                                if (!zzaqVar.hasNext()) {
                                    if ("_r".equals(zzaqVar.next())) {
                                        break;
                                    }
                                } else {
                                    zzfm zzfmVar4 = this.zzc;
                                    zzak(zzfmVar4);
                                    boolean zzn2 = zzfmVar4.zzn(zzaoVar.zza, zzaoVar.zzb);
                                    zzaj zzajVar21 = this.zze;
                                    zzak(zzajVar21);
                                    zzah zzl = zzajVar21.zzl(zza(), zzaoVar.zza, false, false, false, false, false);
                                    if (!zzn2 || zzl.zze >= zzg().zze(zzaoVar.zza, zzdy.zzn)) {
                                        i2 = 0;
                                    }
                                }
                            }
                            i2 = 1;
                            zzajVar3.zzg();
                            zzajVar3.zzY();
                            Preconditions.checkNotNull(zzaoVar);
                            Preconditions.checkNotEmpty(zzaoVar.zza);
                            zzku zzkuVar32 = zzajVar3.zzf.zzi;
                            zzak(zzkuVar32);
                            byte[] zzbs22 = zzkuVar32.zzj(zzaoVar).zzbs();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", zzaoVar.zza);
                            contentValues.put("name", zzaoVar.zzb);
                            contentValues.put("timestamp", Long.valueOf(zzaoVar.zzd));
                            contentValues.put(str52, Long.valueOf(zzd4));
                            contentValues.put("data", zzbs22);
                            contentValues.put("realtime", Integer.valueOf(i2));
                            if (zzajVar3.zzh().insert("raw_events", null, contentValues) != -1) {
                                zzajVar3.zzs.zzay().zzd().zzb("Failed to insert raw event (got -1). appId", zzel.zzn(zzaoVar.zza));
                            } else {
                                this.zza = 0L;
                            }
                        } catch (IOException e6) {
                            zzay().zzd().zzc("Data loss. Failed to insert raw event metadata. appId", zzel.zzn(zzu.zzal()), e6);
                        }
                        zzaj zzajVar172 = this.zze;
                        zzak(zzajVar172);
                        zzajVar172.zzD();
                        zzaj zzajVar182 = this.zze;
                        zzak(zzajVar182);
                        zzajVar182.zzy();
                        zzaf();
                        zzay().zzj().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - nanoTime) + 500000) / 1000000));
                        return;
                    }
                    z = true;
                }
                zzg = zza.zzb.zzg(FirebaseAnalytics.Param.CURRENCY);
                if (z) {
                    str = "_err";
                    longValue = zza.zzb.zze("value").longValue();
                } else {
                    double doubleValue = zza.zzb.zzd("value").doubleValue() * 1000000.0d;
                    if (doubleValue == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        str = "_err";
                        double longValue2 = zza.zzb.zze("value").longValue();
                        Double.isNaN(longValue2);
                        doubleValue = longValue2 * 1000000.0d;
                    } else {
                        str = "_err";
                    }
                    if (doubleValue > 9.223372036854776E18d || doubleValue < -9.223372036854776E18d) {
                        zzay().zzk().zzc("Data lost. Currency value is too big. appId", zzel.zzn(str4), Double.valueOf(doubleValue));
                        zzaj zzajVar22 = this.zze;
                        zzak(zzajVar22);
                        zzajVar22.zzD();
                        return;
                    }
                    longValue = Math.round(doubleValue);
                    if (FirebaseAnalytics.Event.REFUND.equals(zza.zza)) {
                        longValue = -longValue;
                    }
                }
                if (!TextUtils.isEmpty(zzg)) {
                    String upperCase = zzg.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        String valueOf = String.valueOf(upperCase);
                        String concat = valueOf.length() != 0 ? "_ltv_".concat(valueOf) : new String("_ltv_");
                        zzaj zzajVar23 = this.zze;
                        zzak(zzajVar23);
                        zzkx zzp2 = zzajVar23.zzp(str4, concat);
                        if (zzp2 != null) {
                            Object obj = zzp2.zze;
                            if (obj instanceof Long) {
                                str2 = "metadata_fingerprint";
                                str3 = str;
                                zzkxVar = new zzkx(str4, zza.zzc, concat, zzav().currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + longValue));
                                zzajVar = this.zze;
                                zzak(zzajVar);
                                if (!zzajVar.zzN(zzkxVar)) {
                                    zzay().zzd().zzd("Too many unique user properties are set. Ignoring user property. appId", zzel.zzn(str4), this.zzn.zzj().zzf(zzkxVar.zzc), zzkxVar.zze);
                                    zzv().zzM(this.zzC, str4, 9, null, null, 0);
                                }
                                boolean zzah2 = zzkz.zzah(zza.zza);
                                boolean equals2 = str3.equals(zza.zza);
                                zzv();
                                zzarVar = zza.zzb;
                                if (zzarVar == null) {
                                }
                                zzaj zzajVar72 = this.zze;
                                zzak(zzajVar72);
                                zzah zzm2 = zzajVar72.zzm(zza(), str4, j + 1, true, zzah2, false, equals2, false);
                                long j52 = zzm2.zzb;
                                zzg();
                                intValue = j52 - zzdy.zzj.zza(null).intValue();
                                if (intValue > 0) {
                                }
                            }
                        }
                        String str6 = str;
                        zzaj zzajVar24 = this.zze;
                        zzak(zzajVar24);
                        int zze = zzg().zze(str4, zzdy.zzD) - 1;
                        Preconditions.checkNotEmpty(str4);
                        zzajVar24.zzg();
                        zzajVar24.zzY();
                        SQLiteDatabase zzh = zzajVar24.zzh();
                        String str7 = str6;
                        String[] strArr = new String[3];
                        strArr[0] = str4;
                        strArr[1] = str4;
                        str2 = "metadata_fingerprint";
                        strArr[2] = String.valueOf(zze);
                        zzh.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                        str3 = str7;
                        zzkxVar = new zzkx(str4, zza.zzc, concat, zzav().currentTimeMillis(), Long.valueOf(longValue));
                        zzajVar = this.zze;
                        zzak(zzajVar);
                        if (!zzajVar.zzN(zzkxVar)) {
                        }
                        boolean zzah22 = zzkz.zzah(zza.zza);
                        boolean equals22 = str3.equals(zza.zza);
                        zzv();
                        zzarVar = zza.zzb;
                        if (zzarVar == null) {
                        }
                        zzaj zzajVar722 = this.zze;
                        zzak(zzajVar722);
                        zzah zzm22 = zzajVar722.zzm(zza(), str4, j + 1, true, zzah22, false, equals22, false);
                        long j522 = zzm22.zzb;
                        zzg();
                        intValue = j522 - zzdy.zzj.zza(null).intValue();
                        if (intValue > 0) {
                        }
                    }
                }
                str2 = "metadata_fingerprint";
                str3 = str;
                boolean zzah222 = zzkz.zzah(zza.zza);
                boolean equals222 = str3.equals(zza.zza);
                zzv();
                zzarVar = zza.zzb;
                if (zzarVar == null) {
                }
                zzaj zzajVar7222 = this.zze;
                zzak(zzajVar7222);
                zzah zzm222 = zzajVar7222.zzm(zza(), str4, j + 1, true, zzah222, false, equals222, false);
                long j5222 = zzm222.zzb;
                zzg();
                intValue = j5222 - zzdy.zzj.zza(null).intValue();
                if (intValue > 0) {
                }
            }
            z = true;
            if (!"_iap".equals(zza.zza)) {
            }
            zzg = zza.zzb.zzg(FirebaseAnalytics.Param.CURRENCY);
            if (z) {
            }
            if (!TextUtils.isEmpty(zzg)) {
            }
            str2 = "metadata_fingerprint";
            str3 = str;
            boolean zzah2222 = zzkz.zzah(zza.zza);
            boolean equals2222 = str3.equals(zza.zza);
            zzv();
            zzarVar = zza.zzb;
            if (zzarVar == null) {
            }
            zzaj zzajVar72222 = this.zze;
            zzak(zzajVar72222);
            zzah zzm2222 = zzajVar72222.zzm(zza(), str4, j + 1, true, zzah2222, false, equals2222, false);
            long j52222 = zzm2222.zzb;
            zzg();
            intValue = j52222 - zzdy.zzj.zza(null).intValue();
            if (intValue > 0) {
            }
        } finally {
            zzaj zzajVar25 = this.zze;
            zzak(zzajVar25);
            zzajVar25.zzy();
        }
    }

    final boolean zzX() {
        FileLock fileLock;
        zzaz().zzg();
        if (!zzg().zzs(null, zzdy.zzac) || (fileLock = this.zzw) == null || !fileLock.isValid()) {
            this.zze.zzs.zzf();
            try {
                FileChannel channel = new RandomAccessFile(new File(this.zzn.zzau().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
                this.zzx = channel;
                FileLock tryLock = channel.tryLock();
                this.zzw = tryLock;
                if (tryLock != null) {
                    zzay().zzj().zza("Storage concurrent access okay");
                    return true;
                }
                zzay().zzd().zza("Storage concurrent data access panic");
                return false;
            } catch (FileNotFoundException e) {
                zzay().zzd().zzb("Failed to acquire storage lock", e);
                return false;
            } catch (IOException e2) {
                zzay().zzd().zzb("Failed to access storage lock file", e2);
                return false;
            } catch (OverlappingFileLockException e3) {
                zzay().zzk().zzb("Storage lock already acquired", e3);
                return false;
            }
        }
        zzay().zzj().zza("Storage concurrent access okay");
        return true;
    }

    final long zza() {
        long currentTimeMillis = zzav().currentTimeMillis();
        zzjp zzjpVar = this.zzk;
        zzjpVar.zzY();
        zzjpVar.zzg();
        long zza = zzjpVar.zze.zza();
        if (zza == 0) {
            zza = zzjpVar.zzs.zzv().zzF().nextInt(86400000) + 1;
            zzjpVar.zze.zzb(zza);
        }
        return ((((currentTimeMillis + zza) / 1000) / 60) / 60) / 24;
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final Context zzau() {
        return this.zzn.zzau();
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final Clock zzav() {
        return ((zzfv) Preconditions.checkNotNull(this.zzn)).zzav();
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final zzaa zzaw() {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final zzel zzay() {
        return ((zzfv) Preconditions.checkNotNull(this.zzn)).zzay();
    }

    @Override // com.google.android.gms.measurement.internal.zzgq
    public final zzfs zzaz() {
        return ((zzfv) Preconditions.checkNotNull(this.zzn)).zzaz();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzg zzd(zzp zzpVar) {
        zzaz().zzg();
        zzB();
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        zzg zzj = zzajVar.zzj(zzpVar.zza);
        zzag zzc = zzh(zzpVar.zza).zzc(zzag.zzb(zzpVar.zzv));
        String zzf = zzc.zzj() ? this.zzk.zzf(zzpVar.zza) : "";
        if (zzj == null) {
            zzj = new zzg(this.zzn, zzpVar.zza);
            if (zzc.zzk()) {
                zzj.zzI(zzw(zzc));
            }
            if (zzc.zzj()) {
                zzj.zzag(zzf);
            }
        } else if (!zzc.zzj() || zzf == null || zzf.equals(zzj.zzB())) {
            if (TextUtils.isEmpty(zzj.zzu()) && zzc.zzk()) {
                zzj.zzI(zzw(zzc));
            }
        } else {
            zzj.zzag(zzf);
            zzj.zzI(zzw(zzc));
            zzna.zzc();
            if (zzg().zzs(null, zzdy.zzay) && !"00000000-0000-0000-0000-000000000000".equals(this.zzk.zzd(zzpVar.zza, zzc).first)) {
                zzaj zzajVar2 = this.zze;
                zzak(zzajVar2);
                if (zzajVar2.zzp(zzpVar.zza, "_id") != null) {
                    zzaj zzajVar3 = this.zze;
                    zzak(zzajVar3);
                    if (zzajVar3.zzp(zzpVar.zza, "_lair") == null) {
                        zzkx zzkxVar = new zzkx(zzpVar.zza, "auto", "_lair", zzav().currentTimeMillis(), 1L);
                        zzaj zzajVar4 = this.zze;
                        zzak(zzajVar4);
                        zzajVar4.zzN(zzkxVar);
                    }
                }
            }
        }
        zzj.zzY(zzpVar.zzb);
        zzj.zzF(zzpVar.zzq);
        zzot.zzc();
        if (zzg().zzs(zzj.zzt(), zzdy.zzad)) {
            zzj.zzX(zzpVar.zzu);
        }
        if (!TextUtils.isEmpty(zzpVar.zzk)) {
            zzj.zzW(zzpVar.zzk);
        }
        long j = zzpVar.zze;
        if (j != 0) {
            zzj.zzZ(j);
        }
        if (!TextUtils.isEmpty(zzpVar.zzc)) {
            zzj.zzK(zzpVar.zzc);
        }
        zzj.zzL(zzpVar.zzj);
        String str = zzpVar.zzd;
        if (str != null) {
            zzj.zzJ(str);
        }
        zzj.zzT(zzpVar.zzf);
        zzj.zzae(zzpVar.zzh);
        if (!TextUtils.isEmpty(zzpVar.zzg)) {
            zzj.zzaa(zzpVar.zzg);
        }
        if (!zzg().zzs(null, zzdy.zzan)) {
            zzj.zzH(zzpVar.zzl);
        }
        zzj.zzG(zzpVar.zzo);
        zzj.zzaf(zzpVar.zzr);
        zzj.zzU(zzpVar.zzs);
        if (zzj.zzak()) {
            zzaj zzajVar5 = this.zze;
            zzak(zzajVar5);
            zzajVar5.zzE(zzj);
        }
        return zzj;
    }

    public final zzz zzf() {
        zzz zzzVar = this.zzh;
        zzak(zzzVar);
        return zzzVar;
    }

    public final zzaf zzg() {
        return ((zzfv) Preconditions.checkNotNull(this.zzn)).zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzag zzh(String str) {
        String str2;
        zzaz().zzg();
        zzB();
        zzag zzagVar = this.zzB.get(str);
        if (zzagVar != null) {
            return zzagVar;
        }
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        Preconditions.checkNotNull(str);
        zzajVar.zzg();
        zzajVar.zzY();
        Cursor cursor = null;
        try {
            try {
                cursor = zzajVar.zzh().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursor.moveToFirst()) {
                    str2 = cursor.getString(0);
                } else {
                    if (cursor != null) {
                        cursor.close();
                    }
                    str2 = "G1";
                }
                zzag zzb2 = zzag.zzb(str2);
                zzT(str, zzb2);
                return zzb2;
            } catch (SQLiteException e) {
                zzajVar.zzs.zzay().zzd().zzc("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public final zzaj zzi() {
        zzaj zzajVar = this.zze;
        zzak(zzajVar);
        return zzajVar;
    }

    public final zzeg zzj() {
        return this.zzn.zzj();
    }

    public final zzer zzl() {
        zzer zzerVar = this.zzd;
        zzak(zzerVar);
        return zzerVar;
    }

    public final zzet zzm() {
        zzet zzetVar = this.zzf;
        if (zzetVar != null) {
            return zzetVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzfm zzo() {
        zzfm zzfmVar = this.zzc;
        zzak(zzfmVar);
        return zzfmVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfv zzq() {
        return this.zzn;
    }

    public final zzif zzr() {
        zzif zzifVar = this.zzj;
        zzak(zzifVar);
        return zzifVar;
    }

    public final zzjp zzs() {
        return this.zzk;
    }

    public final zzku zzu() {
        zzku zzkuVar = this.zzi;
        zzak(zzkuVar);
        return zzkuVar;
    }

    public final zzkz zzv() {
        return ((zzfv) Preconditions.checkNotNull(this.zzn)).zzv();
    }

    final String zzw(zzag zzagVar) {
        if (!zzagVar.zzk()) {
            return null;
        }
        byte[] bArr = new byte[16];
        zzv().zzF().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzx(zzp zzpVar) {
        try {
            return (String) zzaz().zzh(new zzkn(this, zzpVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzay().zzd().zzc("Failed to get app instance id. appId", zzel.zzn(zzpVar.zza), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzz(Runnable runnable) {
        zzaz().zzg();
        if (this.zzq == null) {
            this.zzq = new ArrayList();
        }
        this.zzq.add(runnable);
    }
}
