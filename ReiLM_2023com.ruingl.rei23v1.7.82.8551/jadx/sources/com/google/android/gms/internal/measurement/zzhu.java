package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@19.0.2 */
/* loaded from: classes2.dex */
public abstract class zzhu<T> {
    public static final /* synthetic */ int zzc = 0;

    @Nullable
    private static volatile zzhs zze = null;
    private static volatile boolean zzf = false;
    final zzhr zza;
    final String zzb;
    private final T zzj;
    private volatile int zzk = -1;
    private volatile T zzl;
    private final boolean zzm;
    private static final Object zzd = new Object();
    private static final AtomicReference<Collection<zzhu<?>>> zzg = new AtomicReference<>();
    private static final zzhw zzh = new zzhw(new Object() { // from class: com.google.android.gms.internal.measurement.zzhl
    }, null);
    private static final AtomicInteger zzi = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zzhu(zzhr zzhrVar, String str, Object obj, boolean z, zzht zzhtVar) {
        if (zzhrVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zza = zzhrVar;
        this.zzb = str;
        this.zzj = obj;
        this.zzm = true;
    }

    @Deprecated
    public static void zzd(final Context context) {
        synchronized (zzd) {
            zzhs zzhsVar = zze;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (zzhsVar == null || zzhsVar.zza() != context) {
                zzha.zze();
                zzhv.zzc();
                zzhh.zze();
                zze = new zzgx(context, zzif.zza(new zzib() { // from class: com.google.android.gms.internal.measurement.zzhm
                    @Override // com.google.android.gms.internal.measurement.zzib
                    public final Object zza() {
                        zzhz zzc2;
                        zzhz zzc3;
                        Context context2 = context;
                        int i = zzhu.zzc;
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                            return zzhz.zzc();
                        }
                        if (zzgw.zza() && !context2.isDeviceProtectedStorage()) {
                            context2 = context2.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(context2.getDir("phenotype_hermetic", 0), "overrides.txt");
                                zzc2 = file.exists() ? zzhz.zzd(file) : zzhz.zzc();
                            } catch (RuntimeException e) {
                                Log.e("HermeticFileOverrides", "no data dir", e);
                                zzc2 = zzhz.zzc();
                            }
                            if (zzc2.zzb()) {
                                File file2 = (File) zzc2.zza();
                                try {
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                    try {
                                        HashMap hashMap = new HashMap();
                                        HashMap hashMap2 = new HashMap();
                                        while (true) {
                                            String readLine = bufferedReader.readLine();
                                            if (readLine == null) {
                                                break;
                                            }
                                            String[] split = readLine.split(" ", 3);
                                            if (split.length != 3) {
                                                Log.e("HermeticFileOverrides", readLine.length() != 0 ? "Invalid: ".concat(readLine) : new String("Invalid: "));
                                            } else {
                                                String str3 = new String(split[0]);
                                                String decode = Uri.decode(new String(split[1]));
                                                String str4 = (String) hashMap2.get(split[2]);
                                                if (str4 == null) {
                                                    String str5 = new String(split[2]);
                                                    str4 = Uri.decode(str5);
                                                    if (str4.length() < 1024 || str4 == str5) {
                                                        hashMap2.put(str5, str4);
                                                    }
                                                }
                                                if (!hashMap.containsKey(str3)) {
                                                    hashMap.put(str3, new HashMap());
                                                }
                                                ((Map) hashMap.get(str3)).put(decode, str4);
                                            }
                                        }
                                        String valueOf = String.valueOf(file2);
                                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
                                        sb.append("Parsed ");
                                        sb.append(valueOf);
                                        Log.i("HermeticFileOverrides", sb.toString());
                                        zzhi zzhiVar = new zzhi(hashMap);
                                        bufferedReader.close();
                                        zzc3 = zzhz.zzd(zzhiVar);
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable unused) {
                                        }
                                        throw th;
                                    }
                                } catch (IOException e2) {
                                    throw new RuntimeException(e2);
                                }
                            } else {
                                zzc3 = zzhz.zzc();
                            }
                            return zzc3;
                        } finally {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    }
                }));
                zzi.incrementAndGet();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zze() {
        zzi.incrementAndGet();
    }

    abstract T zza(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:25:0x006f, B:26:0x0069, B:30:0x00ea, B:32:0x00fa, B:34:0x0110, B:35:0x0113, B:36:0x0117, B:37:0x00be, B:39:0x00c4, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00d6, B:49:0x0074, B:51:0x007a, B:53:0x0088, B:55:0x00ad, B:57:0x00b7, B:59:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:25:0x006f, B:26:0x0069, B:30:0x00ea, B:32:0x00fa, B:34:0x0110, B:35:0x0113, B:36:0x0117, B:37:0x00be, B:39:0x00c4, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00d6, B:49:0x0074, B:51:0x007a, B:53:0x0088, B:55:0x00ad, B:57:0x00b7, B:59:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:25:0x006f, B:26:0x0069, B:30:0x00ea, B:32:0x00fa, B:34:0x0110, B:35:0x0113, B:36:0x0117, B:37:0x00be, B:39:0x00c4, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00d6, B:49:0x0074, B:51:0x007a, B:53:0x0088, B:55:0x00ad, B:57:0x00b7, B:59:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:11:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T zzb() {
        zzhe zza;
        Object zzb;
        T zza2;
        String str;
        zzhz<zzhi> zza3;
        if (this.zzm || this.zzb != null) {
            int i = zzi.get();
            if (this.zzk < i) {
                synchronized (this) {
                    if (this.zzk < i) {
                        zzhs zzhsVar = zze;
                        if (zzhsVar != null) {
                            zzhr zzhrVar = this.zza;
                            boolean z = zzhrVar.zzf;
                            boolean z2 = zzhrVar.zzg;
                            String zzb2 = zzhh.zza(zzhsVar.zza()).zzb("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                            if (zzb2 == null || !zzgv.zzc.matcher(zzb2).matches()) {
                                if (this.zza.zzb != null) {
                                    if (zzhj.zza(zzhsVar.zza(), this.zza.zzb)) {
                                        boolean z3 = this.zza.zzh;
                                        zza = zzha.zza(zzhsVar.zza().getContentResolver(), this.zza.zzb);
                                    } else {
                                        zza = null;
                                    }
                                } else {
                                    Context zza4 = zzhsVar.zza();
                                    String str2 = this.zza.zza;
                                    zza = zzhv.zza(zza4, null);
                                }
                                if (zza != null && (zzb = zza.zzb(zzc())) != null) {
                                    zza2 = zza(zzb);
                                    if (zza2 != null) {
                                        zzhr zzhrVar2 = this.zza;
                                        if (!zzhrVar2.zze) {
                                            zzhy<Context, Boolean> zzhyVar = zzhrVar2.zzi;
                                            zzhh zza5 = zzhh.zza(zzhsVar.zza());
                                            zzhr zzhrVar3 = this.zza;
                                            if (zzhrVar3.zze) {
                                                str = null;
                                            } else {
                                                String str3 = zzhrVar3.zzc;
                                                str = this.zzb;
                                            }
                                            String zzb3 = zza5.zzb(str);
                                            if (zzb3 != null) {
                                                zza2 = zza(zzb3);
                                                if (zza2 == null) {
                                                    zza2 = this.zzj;
                                                }
                                            }
                                        }
                                        zza2 = null;
                                        if (zza2 == null) {
                                        }
                                    }
                                    zza3 = zzhsVar.zzb().zza();
                                    if (zza3.zzb()) {
                                        zzhi zza6 = zza3.zza();
                                        zzhr zzhrVar4 = this.zza;
                                        Uri uri = zzhrVar4.zzb;
                                        String str4 = zzhrVar4.zza;
                                        String zza7 = zza6.zza(uri, null, zzhrVar4.zzd, this.zzb);
                                        zza2 = zza7 == null ? this.zzj : zza(zza7);
                                    }
                                    this.zzl = zza2;
                                    this.zzk = i;
                                }
                            } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                                String valueOf = String.valueOf(zzc());
                                Log.d("PhenotypeFlag", valueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(valueOf) : new String("Bypass reading Phenotype values for flag: "));
                            }
                            zza2 = null;
                            if (zza2 != null) {
                            }
                            zza3 = zzhsVar.zzb().zza();
                            if (zza3.zzb()) {
                            }
                            this.zzl = zza2;
                            this.zzk = i;
                        } else {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                    }
                }
            }
            return this.zzl;
        }
        throw new NullPointerException("flagName must not be null");
    }

    public final String zzc() {
        String str = this.zza.zzd;
        return this.zzb;
    }
}
