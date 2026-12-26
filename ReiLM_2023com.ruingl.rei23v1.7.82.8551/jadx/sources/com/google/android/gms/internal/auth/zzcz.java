package com.google.android.gms.internal.auth;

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

/* compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* loaded from: classes2.dex */
public abstract class zzcz<T> {
    public static final /* synthetic */ int zzd = 0;

    @Nullable
    private static volatile zzcy zze = null;
    private static volatile boolean zzf = false;
    final zzcx zzb;
    final String zzc;
    private final T zzj;
    private volatile int zzk = -1;
    private volatile T zzl;
    private final boolean zzm;
    private static final Object zza = new Object();
    private static final AtomicReference<Collection<zzcz<?>>> zzg = new AtomicReference<>();
    private static final zzdb zzh = new zzdb(new Object() { // from class: com.google.android.gms.internal.auth.zzcr
    }, null);
    private static final AtomicInteger zzi = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zzcz(zzcx zzcxVar, String str, Object obj, boolean z, zzct zzctVar) {
        if (zzcxVar.zzb != null) {
            this.zzb = zzcxVar;
            this.zzc = str;
            this.zzj = obj;
            this.zzm = true;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzd() {
        zzi.incrementAndGet();
    }

    public static void zze(final Context context) {
        if (zze == null) {
            Object obj = zza;
            synchronized (obj) {
                if (zze == null) {
                    synchronized (obj) {
                        zzcy zzcyVar = zze;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzcyVar == null || zzcyVar.zza() != context) {
                            zzcg.zzd();
                            zzda.zzc();
                            zzcn.zze();
                            zze = new zzcd(context, zzdk.zza(new zzdg() { // from class: com.google.android.gms.internal.auth.zzcs
                                @Override // com.google.android.gms.internal.auth.zzdg
                                public final Object zza() {
                                    zzde zzc;
                                    zzde zzc2;
                                    Context context2 = context;
                                    int i = zzcz.zzd;
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                                        return zzde.zzc();
                                    }
                                    if (zzcc.zza() && !context2.isDeviceProtectedStorage()) {
                                        context2 = context2.createDeviceProtectedStorageContext();
                                    }
                                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        StrictMode.allowThreadDiskWrites();
                                        try {
                                            File file = new File(context2.getDir("phenotype_hermetic", 0), "overrides.txt");
                                            zzc = file.exists() ? zzde.zzd(file) : zzde.zzc();
                                        } catch (RuntimeException e) {
                                            Log.e("HermeticFileOverrides", "no data dir", e);
                                            zzc = zzde.zzc();
                                        }
                                        if (zzc.zzb()) {
                                            File file2 = (File) zzc.zza();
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
                                                    zzco zzcoVar = new zzco(hashMap);
                                                    bufferedReader.close();
                                                    zzc2 = zzde.zzd(zzcoVar);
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
                                            zzc2 = zzde.zzc();
                                        }
                                        return zzc2;
                                    } finally {
                                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                                    }
                                }
                            }));
                            zzi.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    abstract T zza(Object obj);

    public final String zzc() {
        String str = this.zzb.zzd;
        return this.zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:25:0x006f, B:26:0x0069, B:30:0x00ea, B:32:0x00fa, B:34:0x0110, B:35:0x0113, B:36:0x0117, B:37:0x00be, B:39:0x00c4, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00d6, B:49:0x0074, B:51:0x007a, B:53:0x0088, B:55:0x00ad, B:57:0x00b7, B:59:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:25:0x006f, B:26:0x0069, B:30:0x00ea, B:32:0x00fa, B:34:0x0110, B:35:0x0113, B:36:0x0117, B:37:0x00be, B:39:0x00c4, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00d6, B:49:0x0074, B:51:0x007a, B:53:0x0088, B:55:0x00ad, B:57:0x00b7, B:59:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8 A[Catch: all -> 0x0124, TryCatch #0 {, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x003d, B:20:0x0049, B:22:0x0052, B:24:0x0064, B:25:0x006f, B:26:0x0069, B:30:0x00ea, B:32:0x00fa, B:34:0x0110, B:35:0x0113, B:36:0x0117, B:37:0x00be, B:39:0x00c4, B:42:0x00da, B:44:0x00e0, B:46:0x00e8, B:47:0x00d6, B:49:0x0074, B:51:0x007a, B:53:0x0088, B:55:0x00ad, B:57:0x00b7, B:59:0x009f, B:60:0x011c, B:61:0x0121, B:62:0x0122), top: B:11:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T zzb() {
        zzck zza2;
        Object zzb;
        T zza3;
        String str;
        zzde<zzco> zza4;
        if (this.zzm || this.zzc != null) {
            int i = zzi.get();
            if (this.zzk < i) {
                synchronized (this) {
                    if (this.zzk < i) {
                        zzcy zzcyVar = zze;
                        if (zzcyVar != null) {
                            zzcx zzcxVar = this.zzb;
                            boolean z = zzcxVar.zzf;
                            boolean z2 = zzcxVar.zzg;
                            String zzb2 = zzcn.zza(zzcyVar.zza()).zzb("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
                            if (zzb2 == null || !zzcb.zzc.matcher(zzb2).matches()) {
                                if (this.zzb.zzb != null) {
                                    if (zzcp.zza(zzcyVar.zza(), this.zzb.zzb)) {
                                        boolean z3 = this.zzb.zzh;
                                        zza2 = zzcg.zza(zzcyVar.zza().getContentResolver(), this.zzb.zzb);
                                    } else {
                                        zza2 = null;
                                    }
                                } else {
                                    Context zza5 = zzcyVar.zza();
                                    String str2 = this.zzb.zza;
                                    zza2 = zzda.zza(zza5, null);
                                }
                                if (zza2 != null && (zzb = zza2.zzb(zzc())) != null) {
                                    zza3 = zza(zzb);
                                    if (zza3 != null) {
                                        zzcx zzcxVar2 = this.zzb;
                                        if (!zzcxVar2.zze) {
                                            zzdd<Context, Boolean> zzddVar = zzcxVar2.zzi;
                                            zzcn zza6 = zzcn.zza(zzcyVar.zza());
                                            zzcx zzcxVar3 = this.zzb;
                                            if (zzcxVar3.zze) {
                                                str = null;
                                            } else {
                                                String str3 = zzcxVar3.zzc;
                                                str = this.zzc;
                                            }
                                            String zzb3 = zza6.zzb(str);
                                            if (zzb3 != null) {
                                                zza3 = zza(zzb3);
                                                if (zza3 == null) {
                                                    zza3 = this.zzj;
                                                }
                                            }
                                        }
                                        zza3 = null;
                                        if (zza3 == null) {
                                        }
                                    }
                                    zza4 = zzcyVar.zzb().zza();
                                    if (zza4.zzb()) {
                                        zzco zza7 = zza4.zza();
                                        zzcx zzcxVar4 = this.zzb;
                                        Uri uri = zzcxVar4.zzb;
                                        String str4 = zzcxVar4.zza;
                                        String zza8 = zza7.zza(uri, null, zzcxVar4.zzd, this.zzc);
                                        zza3 = zza8 == null ? this.zzj : zza(zza8);
                                    }
                                    this.zzl = zza3;
                                    this.zzk = i;
                                }
                            } else if (Log.isLoggable("PhenotypeFlag", 3)) {
                                String valueOf = String.valueOf(zzc());
                                Log.d("PhenotypeFlag", valueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(valueOf) : new String("Bypass reading Phenotype values for flag: "));
                            }
                            zza3 = null;
                            if (zza3 != null) {
                            }
                            zza4 = zzcyVar.zzb().zza();
                            if (zza4.zzb()) {
                            }
                            this.zzl = zza3;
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
}
