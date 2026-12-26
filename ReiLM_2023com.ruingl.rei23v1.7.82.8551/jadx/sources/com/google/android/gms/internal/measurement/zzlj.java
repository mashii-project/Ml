package com.google.android.gms.internal.measurement;

import com.google.android.gms.drive.DriveFile;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@19.0.2 */
/* loaded from: classes2.dex */
public final class zzlj<T> implements zzlr<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzms.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlg zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzku zzm;
    private final zzmi<?, ?> zzn;
    private final zzjm<?> zzo;
    private final zzll zzp;
    private final zzlb zzq;

    /* JADX WARN: Multi-variable type inference failed */
    private zzlj(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzlg zzlgVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzll zzllVar, zzku zzkuVar, zzmi<?, ?> zzmiVar, zzjm<?> zzjmVar, zzlb zzlbVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = zzlgVar;
        boolean z3 = false;
        if (zzmiVar != 0 && zzmiVar.zzc((zzlg) i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = z2;
        this.zzk = iArr3;
        this.zzl = i3;
        this.zzp = i4;
        this.zzm = zzllVar;
        this.zzn = zzkuVar;
        this.zzo = zzmiVar;
        this.zzg = i2;
        this.zzq = zzjmVar;
    }

    private static int zzA(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzB(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzC(T t, long j) {
        return ((Long) zzms.zzf(t, j)).longValue();
    }

    private final zzkd zzD(int i) {
        int i2 = i / 3;
        return (zzkd) this.zzd[i2 + i2 + 1];
    }

    private final zzlr zzE(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzlr zzlrVar = (zzlr) this.zzd[i3];
        if (zzlrVar != null) {
            return zzlrVar;
        }
        zzlr<T> zzb2 = zzlo.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzF(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzG(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void zzH(T t, T t2, int i) {
        long zzB = zzB(i) & 1048575;
        if (zzM(t2, i)) {
            Object zzf = zzms.zzf(t, zzB);
            Object zzf2 = zzms.zzf(t2, zzB);
            if (zzf != null && zzf2 != null) {
                zzms.zzs(t, zzB, zzkh.zzg(zzf, zzf2));
                zzJ(t, i);
            } else if (zzf2 != null) {
                zzms.zzs(t, zzB, zzf2);
                zzJ(t, i);
            }
        }
    }

    private final void zzI(T t, T t2, int i) {
        int zzB = zzB(i);
        int i2 = this.zzc[i];
        long j = zzB & 1048575;
        if (zzP(t2, i2, i)) {
            Object zzf = zzP(t, i2, i) ? zzms.zzf(t, j) : null;
            Object zzf2 = zzms.zzf(t2, j);
            if (zzf != null && zzf2 != null) {
                zzms.zzs(t, j, zzkh.zzg(zzf, zzf2));
                zzK(t, i2, i);
            } else if (zzf2 != null) {
                zzms.zzs(t, j, zzf2);
                zzK(t, i2, i);
            }
        }
    }

    private final void zzJ(T t, int i) {
        int zzy = zzy(i);
        long j = 1048575 & zzy;
        if (j == 1048575) {
            return;
        }
        zzms.zzq(t, j, (1 << (zzy >>> 20)) | zzms.zzc(t, j));
    }

    private final void zzK(T t, int i, int i2) {
        zzms.zzq(t, zzy(i2) & 1048575, i);
    }

    private final boolean zzL(T t, T t2, int i) {
        return zzM(t, i) == zzM(t2, i);
    }

    private final boolean zzM(T t, int i) {
        int zzy = zzy(i);
        long j = zzy & 1048575;
        if (j != 1048575) {
            return (zzms.zzc(t, j) & (1 << (zzy >>> 20))) != 0;
        }
        int zzB = zzB(i);
        long j2 = zzB & 1048575;
        switch (zzA(zzB)) {
            case 0:
                return zzms.zza(t, j2) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return zzms.zzb(t, j2) != 0.0f;
            case 2:
                return zzms.zzd(t, j2) != 0;
            case 3:
                return zzms.zzd(t, j2) != 0;
            case 4:
                return zzms.zzc(t, j2) != 0;
            case 5:
                return zzms.zzd(t, j2) != 0;
            case 6:
                return zzms.zzc(t, j2) != 0;
            case 7:
                return zzms.zzw(t, j2);
            case 8:
                Object zzf = zzms.zzf(t, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zziy) {
                    return !zziy.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzms.zzf(t, j2) != null;
            case 10:
                return !zziy.zzb.equals(zzms.zzf(t, j2));
            case 11:
                return zzms.zzc(t, j2) != 0;
            case 12:
                return zzms.zzc(t, j2) != 0;
            case 13:
                return zzms.zzc(t, j2) != 0;
            case 14:
                return zzms.zzd(t, j2) != 0;
            case 15:
                return zzms.zzc(t, j2) != 0;
            case 16:
                return zzms.zzd(t, j2) != 0;
            case 17:
                return zzms.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzN(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzM(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzO(Object obj, int i, zzlr zzlrVar) {
        return zzlrVar.zzj(zzms.zzf(obj, i & 1048575));
    }

    private final boolean zzP(T t, int i, int i2) {
        return zzms.zzc(t, (long) (zzy(i2) & 1048575)) == i;
    }

    private static <T> boolean zzQ(T t, long j) {
        return ((Boolean) zzms.zzf(t, j)).booleanValue();
    }

    private final void zzR(T t, zzjh zzjhVar) throws IOException {
        int i;
        if (this.zzh) {
            this.zzo.zza(t);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < length) {
            int zzB = zzB(i3);
            int i6 = this.zzc[i3];
            int zzA = zzA(zzB);
            if (zzA <= 17) {
                int i7 = this.zzc[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = unsafe.getInt(t, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = zzB & i2;
            switch (zzA) {
                case 0:
                    if ((i4 & i) == 0) {
                        break;
                    } else {
                        zzjhVar.zzf(i6, zzms.zza(t, j));
                        continue;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzo(i6, zzms.zzb(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzt(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzJ(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzr(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzm(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzk(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzb(i6, zzms.zzw(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i4 & i) != 0) {
                        zzT(i6, unsafe.getObject(t, j), zzjhVar);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzv(i6, unsafe.getObject(t, j), zzE(i3));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzd(i6, (zziy) unsafe.getObject(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzH(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzi(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzw(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzy(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzA(i6, unsafe.getInt(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzC(i6, unsafe.getLong(t, j));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zzjhVar.zzq(i6, unsafe.getObject(t, j), zzE(i3));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zzlt.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 19:
                    zzlt.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 20:
                    zzlt.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 21:
                    zzlt.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 22:
                    zzlt.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 23:
                    zzlt.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 24:
                    zzlt.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 25:
                    zzlt.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    continue;
                case 26:
                    zzlt.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar);
                    break;
                case 27:
                    zzlt.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, zzE(i3));
                    break;
                case 28:
                    zzlt.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar);
                    break;
                case 29:
                    zzlt.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    break;
                case 30:
                    zzlt.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    break;
                case 31:
                    zzlt.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    break;
                case 32:
                    zzlt.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    break;
                case 33:
                    zzlt.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    break;
                case 34:
                    zzlt.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, false);
                    break;
                case 35:
                    zzlt.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 36:
                    zzlt.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 37:
                    zzlt.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 38:
                    zzlt.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 39:
                    zzlt.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 40:
                    zzlt.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 41:
                    zzlt.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 42:
                    zzlt.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 43:
                    zzlt.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 44:
                    zzlt.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 45:
                    zzlt.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 46:
                    zzlt.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 47:
                    zzlt.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 48:
                    zzlt.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, true);
                    break;
                case 49:
                    zzlt.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzjhVar, zzE(i3));
                    break;
                case 50:
                    zzS(zzjhVar, i6, unsafe.getObject(t, j), i3);
                    break;
                case 51:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzf(i6, zzn(t, j));
                        break;
                    }
                    break;
                case 52:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzo(i6, zzo(t, j));
                        break;
                    }
                    break;
                case 53:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzt(i6, zzC(t, j));
                        break;
                    }
                    break;
                case 54:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzJ(i6, zzC(t, j));
                        break;
                    }
                    break;
                case 55:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzr(i6, zzr(t, j));
                        break;
                    }
                    break;
                case 56:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzm(i6, zzC(t, j));
                        break;
                    }
                    break;
                case 57:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzk(i6, zzr(t, j));
                        break;
                    }
                    break;
                case 58:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzb(i6, zzQ(t, j));
                        break;
                    }
                    break;
                case 59:
                    if (zzP(t, i6, i3)) {
                        zzT(i6, unsafe.getObject(t, j), zzjhVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzv(i6, unsafe.getObject(t, j), zzE(i3));
                        break;
                    }
                    break;
                case 61:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzd(i6, (zziy) unsafe.getObject(t, j));
                        break;
                    }
                    break;
                case 62:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzH(i6, zzr(t, j));
                        break;
                    }
                    break;
                case 63:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzi(i6, zzr(t, j));
                        break;
                    }
                    break;
                case 64:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzw(i6, zzr(t, j));
                        break;
                    }
                    break;
                case 65:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzy(i6, zzC(t, j));
                        break;
                    }
                    break;
                case 66:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzA(i6, zzr(t, j));
                        break;
                    }
                    break;
                case 67:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzC(i6, zzC(t, j));
                        break;
                    }
                    break;
                case 68:
                    if (zzP(t, i6, i3)) {
                        zzjhVar.zzq(i6, unsafe.getObject(t, j), zzE(i3));
                        break;
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        zzmi<?, ?> zzmiVar = this.zzn;
        zzmiVar.zzi(zzmiVar.zzc(t), zzjhVar);
    }

    private final <K, V> void zzS(zzjh zzjhVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzT(int i, Object obj, zzjh zzjhVar) throws IOException {
        if (obj instanceof String) {
            zzjhVar.zzF(i, (String) obj);
        } else {
            zzjhVar.zzd(i, (zziy) obj);
        }
    }

    static zzmj zzd(Object obj) {
        zzjz zzjzVar = (zzjz) obj;
        zzmj zzmjVar = zzjzVar.zzc;
        if (zzmjVar != zzmj.zzc()) {
            return zzmjVar;
        }
        zzmj zze = zzmj.zze();
        zzjzVar.zzc = zze;
        return zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzlj<T> zzk(Class<T> cls, zzld zzldVar, zzll zzllVar, zzku zzkuVar, zzmi<?, ?> zzmiVar, zzjm<?> zzjmVar, zzlb zzlbVar) {
        if (zzldVar instanceof zzlq) {
            return zzl((zzlq) zzldVar, zzllVar, zzkuVar, zzmiVar, zzjmVar, zzlbVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> zzlj<T> zzl(zzlq zzlqVar, zzll zzllVar, zzku zzkuVar, zzmi<?, ?> zzmiVar, zzjm<?> zzjmVar, zzlb zzlbVar) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char charAt4;
        int i7;
        char charAt5;
        int i8;
        char charAt6;
        int i9;
        char charAt7;
        int i10;
        char charAt8;
        int i11;
        char charAt9;
        int i12;
        char charAt10;
        int i13;
        char charAt11;
        int i14;
        int i15;
        int i16;
        int[] iArr2;
        int i17;
        int i18;
        int i19;
        int objectFieldOffset;
        Object[] objArr;
        String str;
        Class<?> cls;
        int i20;
        int i21;
        int i22;
        Field zzG;
        char charAt12;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field zzG2;
        Object obj2;
        Field zzG3;
        int i26;
        char charAt13;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        int i29;
        char charAt16;
        boolean z = zzlqVar.zzc() == 2;
        String zzd = zzlqVar.zzd();
        int length = zzd.length();
        char c2 = 55296;
        if (zzd.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (zzd.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int charAt17 = zzd.charAt(i);
        if (charAt17 >= 55296) {
            int i32 = charAt17 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                charAt16 = zzd.charAt(i31);
                if (charAt16 < 55296) {
                    break;
                }
                i32 |= (charAt16 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            charAt17 = i32 | (charAt16 << i33);
            i31 = i29;
        }
        if (charAt17 == 0) {
            iArr = zza;
            i3 = 0;
            charAt = 0;
            i5 = 0;
            charAt2 = 0;
            i4 = 0;
            charAt3 = 0;
            i2 = 0;
        } else {
            int i34 = i31 + 1;
            int charAt18 = zzd.charAt(i31);
            if (charAt18 >= 55296) {
                int i35 = charAt18 & 8191;
                int i36 = 13;
                while (true) {
                    i13 = i34 + 1;
                    charAt11 = zzd.charAt(i34);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i35 |= (charAt11 & 8191) << i36;
                    i36 += 13;
                    i34 = i13;
                }
                charAt18 = i35 | (charAt11 << i36);
                i34 = i13;
            }
            int i37 = i34 + 1;
            int charAt19 = zzd.charAt(i34);
            if (charAt19 >= 55296) {
                int i38 = charAt19 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    charAt10 = zzd.charAt(i37);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i38 |= (charAt10 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                charAt19 = i38 | (charAt10 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            charAt = zzd.charAt(i37);
            if (charAt >= 55296) {
                int i41 = charAt & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    charAt9 = zzd.charAt(i40);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i41 |= (charAt9 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                charAt = i41 | (charAt9 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int charAt20 = zzd.charAt(i40);
            if (charAt20 >= 55296) {
                int i44 = charAt20 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    charAt8 = zzd.charAt(i43);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i44 |= (charAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                charAt20 = i44 | (charAt8 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            charAt2 = zzd.charAt(i43);
            if (charAt2 >= 55296) {
                int i47 = charAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    charAt7 = zzd.charAt(i46);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i47 |= (charAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                charAt2 = i47 | (charAt7 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            int charAt21 = zzd.charAt(i46);
            if (charAt21 >= 55296) {
                int i50 = charAt21 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    charAt6 = zzd.charAt(i49);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i50 |= (charAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                charAt21 = i50 | (charAt6 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            int charAt22 = zzd.charAt(i49);
            if (charAt22 >= 55296) {
                int i53 = charAt22 & 8191;
                int i54 = 13;
                while (true) {
                    i7 = i52 + 1;
                    charAt5 = zzd.charAt(i52);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i53 |= (charAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i7;
                }
                charAt22 = i53 | (charAt5 << i54);
                i52 = i7;
            }
            int i55 = i52 + 1;
            charAt3 = zzd.charAt(i52);
            if (charAt3 >= 55296) {
                int i56 = charAt3 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    charAt4 = zzd.charAt(i55);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i56 |= (charAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                charAt3 = i56 | (charAt4 << i57);
                i55 = i6;
            }
            iArr = new int[charAt3 + charAt21 + charAt22];
            i2 = charAt18 + charAt18 + charAt19;
            i3 = charAt18;
            i31 = i55;
            int i58 = charAt21;
            i4 = charAt20;
            i5 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] zze = zzlqVar.zze();
        Class<?> cls2 = zzlqVar.zza().getClass();
        int[] iArr3 = new int[charAt2 * 3];
        Object[] objArr2 = new Object[charAt2 + charAt2];
        int i59 = charAt3 + i5;
        int i60 = charAt3;
        int i61 = i59;
        int i62 = 0;
        int i63 = 0;
        while (i31 < length) {
            int i64 = i31 + 1;
            int charAt23 = zzd.charAt(i31);
            if (charAt23 >= c2) {
                int i65 = charAt23 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i28 = i66 + 1;
                    charAt15 = zzd.charAt(i66);
                    if (charAt15 < c2) {
                        break;
                    }
                    i65 |= (charAt15 & 8191) << i67;
                    i67 += 13;
                    i66 = i28;
                }
                charAt23 = i65 | (charAt15 << i67);
                i14 = i28;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int charAt24 = zzd.charAt(i14);
            if (charAt24 >= c2) {
                int i69 = charAt24 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    charAt14 = zzd.charAt(i70);
                    i15 = length;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i69 |= (charAt14 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                    length = i15;
                }
                charAt24 = i69 | (charAt14 << i71);
                i16 = i27;
            } else {
                i15 = length;
                i16 = i68;
            }
            int i72 = charAt24 & 255;
            int i73 = charAt3;
            if ((charAt24 & 1024) != 0) {
                iArr[i63] = i62;
                i63++;
            }
            if (i72 >= 51) {
                int i74 = i16 + 1;
                int charAt25 = zzd.charAt(i16);
                if (charAt25 >= 55296) {
                    int i75 = charAt25 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i26 = i76 + 1;
                        charAt13 = zzd.charAt(i76);
                        i18 = i4;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i75 |= (charAt13 & 8191) << i77;
                        i77 += 13;
                        i76 = i26;
                        i4 = i18;
                    }
                    charAt25 = i75 | (charAt13 << i77);
                    i24 = i26;
                } else {
                    i18 = i4;
                    i24 = i74;
                }
                int i78 = i72 - 51;
                i20 = i24;
                if (i78 == 9 || i78 == 17) {
                    int i79 = i62 / 3;
                    i25 = i2 + 1;
                    objArr2[i79 + i79 + 1] = zze[i2];
                } else {
                    if (i78 == 12 && !z) {
                        int i80 = i62 / 3;
                        i25 = i2 + 1;
                        objArr2[i80 + i80 + 1] = zze[i2];
                    }
                    int i81 = charAt25 + charAt25;
                    obj = zze[i81];
                    if (!(obj instanceof Field)) {
                        zzG2 = (Field) obj;
                    } else {
                        zzG2 = zzG(cls2, (String) obj);
                        zze[i81] = zzG2;
                    }
                    iArr2 = iArr3;
                    i17 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzG2);
                    int i82 = i81 + 1;
                    obj2 = zze[i82];
                    if (!(obj2 instanceof Field)) {
                        zzG3 = (Field) obj2;
                    } else {
                        zzG3 = zzG(cls2, (String) obj2);
                        zze[i82] = zzG3;
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzG3);
                    str = zzd;
                    cls = cls2;
                    i21 = objectFieldOffset3;
                    objArr = objArr2;
                    objectFieldOffset = objectFieldOffset2;
                    i22 = 0;
                }
                i2 = i25;
                int i812 = charAt25 + charAt25;
                obj = zze[i812];
                if (!(obj instanceof Field)) {
                }
                iArr2 = iArr3;
                i17 = charAt;
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzG2);
                int i822 = i812 + 1;
                obj2 = zze[i822];
                if (!(obj2 instanceof Field)) {
                }
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(zzG3);
                str = zzd;
                cls = cls2;
                i21 = objectFieldOffset32;
                objArr = objArr2;
                objectFieldOffset = objectFieldOffset22;
                i22 = 0;
            } else {
                iArr2 = iArr3;
                i17 = charAt;
                i18 = i4;
                int i83 = i2 + 1;
                Field zzG4 = zzG(cls2, (String) zze[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i84 = i62 / 3;
                    objArr2[i84 + i84 + 1] = zzG4.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        int i85 = i62 / 3;
                        i23 = i83 + 1;
                        objArr2[i85 + i85 + 1] = zze[i83];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        if (!z) {
                            int i86 = i62 / 3;
                            i23 = i83 + 1;
                            objArr2[i86 + i86 + 1] = zze[i83];
                        }
                    } else if (i72 == 50) {
                        int i87 = i60 + 1;
                        iArr[i60] = i62;
                        int i88 = i62 / 3;
                        int i89 = i88 + i88;
                        int i90 = i83 + 1;
                        objArr2[i89] = zze[i83];
                        if ((charAt24 & 2048) != 0) {
                            i83 = i90 + 1;
                            objArr2[i89 + 1] = zze[i90];
                            i60 = i87;
                        } else {
                            i60 = i87;
                            i19 = i90;
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzG4);
                            objArr = objArr2;
                            if ((charAt24 & 4096) == 4096 || i72 > 17) {
                                str = zzd;
                                cls = cls2;
                                i20 = i16;
                                i21 = 1048575;
                                i22 = 0;
                            } else {
                                int i91 = i16 + 1;
                                int charAt26 = zzd.charAt(i16);
                                if (charAt26 >= 55296) {
                                    int i92 = charAt26 & 8191;
                                    int i93 = 13;
                                    while (true) {
                                        i20 = i91 + 1;
                                        charAt12 = zzd.charAt(i91);
                                        if (charAt12 < 55296) {
                                            break;
                                        }
                                        i92 |= (charAt12 & 8191) << i93;
                                        i93 += 13;
                                        i91 = i20;
                                    }
                                    charAt26 = i92 | (charAt12 << i93);
                                } else {
                                    i20 = i91;
                                }
                                int i94 = i3 + i3 + (charAt26 / 32);
                                Object obj3 = zze[i94];
                                str = zzd;
                                if (obj3 instanceof Field) {
                                    zzG = (Field) obj3;
                                } else {
                                    zzG = zzG(cls2, (String) obj3);
                                    zze[i94] = zzG;
                                }
                                cls = cls2;
                                i21 = (int) unsafe.objectFieldOffset(zzG);
                                i22 = charAt26 % 32;
                            }
                            if (i72 >= 18 && i72 <= 49) {
                                iArr[i61] = objectFieldOffset;
                                i61++;
                            }
                            i2 = i19;
                        }
                    }
                    i19 = i23;
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzG4);
                    objArr = objArr2;
                    if ((charAt24 & 4096) == 4096) {
                    }
                    str = zzd;
                    cls = cls2;
                    i20 = i16;
                    i21 = 1048575;
                    i22 = 0;
                    if (i72 >= 18) {
                        iArr[i61] = objectFieldOffset;
                        i61++;
                    }
                    i2 = i19;
                }
                i19 = i83;
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzG4);
                objArr = objArr2;
                if ((charAt24 & 4096) == 4096) {
                }
                str = zzd;
                cls = cls2;
                i20 = i16;
                i21 = 1048575;
                i22 = 0;
                if (i72 >= 18) {
                }
                i2 = i19;
            }
            int i95 = i62 + 1;
            iArr2[i62] = charAt23;
            int i96 = i95 + 1;
            iArr2[i95] = ((charAt24 & 256) != 0 ? DriveFile.MODE_READ_ONLY : 0) | ((charAt24 & 512) != 0 ? DriveFile.MODE_WRITE_ONLY : 0) | (i72 << 20) | objectFieldOffset;
            i62 = i96 + 1;
            iArr2[i96] = (i22 << 20) | i21;
            cls2 = cls;
            charAt = i17;
            charAt3 = i73;
            i31 = i20;
            length = i15;
            objArr2 = objArr;
            zzd = str;
            iArr3 = iArr2;
            i4 = i18;
            c2 = 55296;
        }
        return new zzlj<>(iArr3, objArr2, charAt, i4, zzlqVar.zza(), z, false, iArr, charAt3, i59, zzllVar, zzkuVar, zzmiVar, zzjmVar, zzlbVar, null);
    }

    private static <T> double zzn(T t, long j) {
        return ((Double) zzms.zzf(t, j)).doubleValue();
    }

    private static <T> float zzo(T t, long j) {
        return ((Float) zzms.zzf(t, j)).floatValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003c. Please report as an issue. */
    private final int zzp(T t) {
        int i;
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzv;
        int zzA5;
        int zzA6;
        int zzd;
        int zzA7;
        int zzo;
        int zzz;
        int zzA8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int zzB2 = zzB(i6);
            int i7 = this.zzc[i6];
            int zzA9 = zzA(zzB2);
            if (zzA9 <= 17) {
                int i8 = this.zzc[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i5) {
                    i4 = unsafe.getInt(t, i9);
                    i5 = i9;
                }
            } else {
                i = 0;
            }
            long j = zzB2 & 1048575;
            switch (zzA9) {
                case 0:
                    if ((i4 & i) != 0) {
                        zzA = zzjg.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zzA2 = zzjg.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        zzA3 = zzjg.zzA(i7 << 3);
                        zzB = zzjg.zzB(j2);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        zzA3 = zzjg.zzA(i7 << 3);
                        zzB = zzjg.zzB(j3);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzv(i10);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zzA = zzjg.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zzA2 = zzjg.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zzA5 = zzjg.zzA(i7 << 3);
                        zzo = zzA5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i4 & i) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zziy) {
                            zzA6 = zzjg.zzA(i7 << 3);
                            zzd = ((zziy) object).zzd();
                            zzA7 = zzjg.zzA(zzd);
                            i2 = zzA6 + zzA7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzA4 = zzjg.zzA(i7 << 3);
                            zzv = zzjg.zzy((String) object);
                            i2 = zzA4 + zzv;
                            i3 += i2;
                        }
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zzo = zzlt.zzo(i7, unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zziy zziyVar = (zziy) unsafe.getObject(t, j);
                        zzA6 = zzjg.zzA(i7 << 3);
                        zzd = zziyVar.zzd();
                        zzA7 = zzjg.zzA(zzd);
                        i2 = zzA6 + zzA7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzA(i11);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzv(i12);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zzA2 = zzjg.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zzA = zzjg.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzA((i13 >> 31) ^ (i13 + i13));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzB((j4 >> 63) ^ (j4 + j4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zzo = zzjg.zzu(i7, (zzlg) unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzlt.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 19:
                    zzo = zzlt.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 20:
                    zzo = zzlt.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 21:
                    zzo = zzlt.zzx(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 22:
                    zzo = zzlt.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 23:
                    zzo = zzlt.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 24:
                    zzo = zzlt.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 25:
                    zzo = zzlt.zza(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 26:
                    zzo = zzlt.zzu(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 27:
                    zzo = zzlt.zzp(i7, (List) unsafe.getObject(t, j), zzE(i6));
                    i3 += zzo;
                    break;
                case 28:
                    zzo = zzlt.zzc(i7, (List) unsafe.getObject(t, j));
                    i3 += zzo;
                    break;
                case 29:
                    zzo = zzlt.zzv(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 30:
                    zzo = zzlt.zzd(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 31:
                    zzo = zzlt.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 32:
                    zzo = zzlt.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 33:
                    zzo = zzlt.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 34:
                    zzo = zzlt.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += zzo;
                    break;
                case 35:
                    zzv = zzlt.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzlt.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzlt.zzn((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzlt.zzy((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzlt.zzl((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzlt.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzlt.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzlt.zzb((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzlt.zzw((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzlt.zze((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzlt.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzlt.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzlt.zzr((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzlt.zzt((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i7);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzlt.zzj(i7, (List) unsafe.getObject(t, j), zzE(i6));
                    i3 += zzo;
                    break;
                case 50:
                    zzlb.zza(i7, unsafe.getObject(t, j), zzF(i6));
                    break;
                case 51:
                    if (zzP(t, i7, i6)) {
                        zzA = zzjg.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzP(t, i7, i6)) {
                        zzA2 = zzjg.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzP(t, i7, i6)) {
                        long zzC = zzC(t, j);
                        zzA3 = zzjg.zzA(i7 << 3);
                        zzB = zzjg.zzB(zzC);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzP(t, i7, i6)) {
                        long zzC2 = zzC(t, j);
                        zzA3 = zzjg.zzA(i7 << 3);
                        zzB = zzjg.zzB(zzC2);
                        zzo = zzA3 + zzB;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzP(t, i7, i6)) {
                        int zzr = zzr(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzv(zzr);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzP(t, i7, i6)) {
                        zzA = zzjg.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzP(t, i7, i6)) {
                        zzA2 = zzjg.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzP(t, i7, i6)) {
                        zzA5 = zzjg.zzA(i7 << 3);
                        zzo = zzA5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzP(t, i7, i6)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zziy) {
                            zzA6 = zzjg.zzA(i7 << 3);
                            zzd = ((zziy) object2).zzd();
                            zzA7 = zzjg.zzA(zzd);
                            i2 = zzA6 + zzA7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzA4 = zzjg.zzA(i7 << 3);
                            zzv = zzjg.zzy((String) object2);
                            i2 = zzA4 + zzv;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (zzP(t, i7, i6)) {
                        zzo = zzlt.zzo(i7, unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzP(t, i7, i6)) {
                        zziy zziyVar2 = (zziy) unsafe.getObject(t, j);
                        zzA6 = zzjg.zzA(i7 << 3);
                        zzd = zziyVar2.zzd();
                        zzA7 = zzjg.zzA(zzd);
                        i2 = zzA6 + zzA7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzP(t, i7, i6)) {
                        int zzr2 = zzr(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzA(zzr2);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzP(t, i7, i6)) {
                        int zzr3 = zzr(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzv(zzr3);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzP(t, i7, i6)) {
                        zzA2 = zzjg.zzA(i7 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzP(t, i7, i6)) {
                        zzA = zzjg.zzA(i7 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzP(t, i7, i6)) {
                        int zzr4 = zzr(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzA((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzP(t, i7, i6)) {
                        long zzC3 = zzC(t, j);
                        zzA4 = zzjg.zzA(i7 << 3);
                        zzv = zzjg.zzB((zzC3 >> 63) ^ (zzC3 + zzC3));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzP(t, i7, i6)) {
                        zzo = zzjg.zzu(i7, (zzlg) unsafe.getObject(t, j), zzE(i6));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzmi<?, ?> zzmiVar = this.zzn;
        int zza2 = i3 + zzmiVar.zza(zzmiVar.zzc(t));
        if (!this.zzh) {
            return zza2;
        }
        this.zzo.zza(t);
        throw null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0033. Please report as an issue. */
    private final int zzq(T t) {
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzv;
        int zzA5;
        int zzA6;
        int zzd;
        int zzA7;
        int zzo;
        int zzz;
        int zzA8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int zzB2 = zzB(i3);
            int zzA9 = zzA(zzB2);
            int i4 = this.zzc[i3];
            long j = zzB2 & 1048575;
            if (zzA9 >= zzjr.DOUBLE_LIST_PACKED.zza() && zzA9 <= zzjr.SINT64_LIST_PACKED.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (zzA9) {
                case 0:
                    if (zzM(t, i3)) {
                        zzA = zzjg.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzM(t, i3)) {
                        zzA2 = zzjg.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzM(t, i3)) {
                        long zzd2 = zzms.zzd(t, j);
                        zzA3 = zzjg.zzA(i4 << 3);
                        zzB = zzjg.zzB(zzd2);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzM(t, i3)) {
                        long zzd3 = zzms.zzd(t, j);
                        zzA3 = zzjg.zzA(i4 << 3);
                        zzB = zzjg.zzB(zzd3);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzM(t, i3)) {
                        int zzc = zzms.zzc(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzv(zzc);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzM(t, i3)) {
                        zzA = zzjg.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzM(t, i3)) {
                        zzA2 = zzjg.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzM(t, i3)) {
                        zzA5 = zzjg.zzA(i4 << 3);
                        zzo = zzA5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzM(t, i3)) {
                        break;
                    } else {
                        Object zzf = zzms.zzf(t, j);
                        if (zzf instanceof zziy) {
                            zzA6 = zzjg.zzA(i4 << 3);
                            zzd = ((zziy) zzf).zzd();
                            zzA7 = zzjg.zzA(zzd);
                            i = zzA6 + zzA7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzA4 = zzjg.zzA(i4 << 3);
                            zzv = zzjg.zzy((String) zzf);
                            i = zzA4 + zzv;
                            i2 += i;
                        }
                    }
                case 9:
                    if (zzM(t, i3)) {
                        zzo = zzlt.zzo(i4, zzms.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzM(t, i3)) {
                        zziy zziyVar = (zziy) zzms.zzf(t, j);
                        zzA6 = zzjg.zzA(i4 << 3);
                        zzd = zziyVar.zzd();
                        zzA7 = zzjg.zzA(zzd);
                        i = zzA6 + zzA7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzM(t, i3)) {
                        int zzc2 = zzms.zzc(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzA(zzc2);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzM(t, i3)) {
                        int zzc3 = zzms.zzc(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzv(zzc3);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzM(t, i3)) {
                        zzA2 = zzjg.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzM(t, i3)) {
                        zzA = zzjg.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzM(t, i3)) {
                        int zzc4 = zzms.zzc(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzA((zzc4 >> 31) ^ (zzc4 + zzc4));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzM(t, i3)) {
                        long zzd4 = zzms.zzd(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzB((zzd4 >> 63) ^ (zzd4 + zzd4));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzM(t, i3)) {
                        zzo = zzjg.zzu(i4, (zzlg) zzms.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzlt.zzh(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 19:
                    zzo = zzlt.zzf(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 20:
                    zzo = zzlt.zzm(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 21:
                    zzo = zzlt.zzx(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 22:
                    zzo = zzlt.zzk(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 23:
                    zzo = zzlt.zzh(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 24:
                    zzo = zzlt.zzf(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 25:
                    zzo = zzlt.zza(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 26:
                    zzo = zzlt.zzu(i4, (List) zzms.zzf(t, j));
                    i2 += zzo;
                    break;
                case 27:
                    zzo = zzlt.zzp(i4, (List) zzms.zzf(t, j), zzE(i3));
                    i2 += zzo;
                    break;
                case 28:
                    zzo = zzlt.zzc(i4, (List) zzms.zzf(t, j));
                    i2 += zzo;
                    break;
                case 29:
                    zzo = zzlt.zzv(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 30:
                    zzo = zzlt.zzd(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 31:
                    zzo = zzlt.zzf(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 32:
                    zzo = zzlt.zzh(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 33:
                    zzo = zzlt.zzq(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 34:
                    zzo = zzlt.zzs(i4, (List) zzms.zzf(t, j), false);
                    i2 += zzo;
                    break;
                case 35:
                    zzv = zzlt.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzlt.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzlt.zzn((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzlt.zzy((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzlt.zzl((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzlt.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzlt.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzlt.zzb((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzlt.zzw((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzlt.zze((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzlt.zzg((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzlt.zzi((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzlt.zzr((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzlt.zzt((List) unsafe.getObject(t, j));
                    if (zzv > 0) {
                        zzz = zzjg.zzz(i4);
                        zzA8 = zzjg.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzlt.zzj(i4, (List) zzms.zzf(t, j), zzE(i3));
                    i2 += zzo;
                    break;
                case 50:
                    zzlb.zza(i4, zzms.zzf(t, j), zzF(i3));
                    break;
                case 51:
                    if (zzP(t, i4, i3)) {
                        zzA = zzjg.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzP(t, i4, i3)) {
                        zzA2 = zzjg.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzP(t, i4, i3)) {
                        long zzC = zzC(t, j);
                        zzA3 = zzjg.zzA(i4 << 3);
                        zzB = zzjg.zzB(zzC);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzP(t, i4, i3)) {
                        long zzC2 = zzC(t, j);
                        zzA3 = zzjg.zzA(i4 << 3);
                        zzB = zzjg.zzB(zzC2);
                        i2 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzP(t, i4, i3)) {
                        int zzr = zzr(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzv(zzr);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzP(t, i4, i3)) {
                        zzA = zzjg.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzP(t, i4, i3)) {
                        zzA2 = zzjg.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzP(t, i4, i3)) {
                        zzA5 = zzjg.zzA(i4 << 3);
                        zzo = zzA5 + 1;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzP(t, i4, i3)) {
                        break;
                    } else {
                        Object zzf2 = zzms.zzf(t, j);
                        if (zzf2 instanceof zziy) {
                            zzA6 = zzjg.zzA(i4 << 3);
                            zzd = ((zziy) zzf2).zzd();
                            zzA7 = zzjg.zzA(zzd);
                            i = zzA6 + zzA7 + zzd;
                            i2 += i;
                            break;
                        } else {
                            zzA4 = zzjg.zzA(i4 << 3);
                            zzv = zzjg.zzy((String) zzf2);
                            i = zzA4 + zzv;
                            i2 += i;
                        }
                    }
                case 60:
                    if (zzP(t, i4, i3)) {
                        zzo = zzlt.zzo(i4, zzms.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzP(t, i4, i3)) {
                        zziy zziyVar2 = (zziy) zzms.zzf(t, j);
                        zzA6 = zzjg.zzA(i4 << 3);
                        zzd = zziyVar2.zzd();
                        zzA7 = zzjg.zzA(zzd);
                        i = zzA6 + zzA7 + zzd;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzP(t, i4, i3)) {
                        int zzr2 = zzr(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzA(zzr2);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzP(t, i4, i3)) {
                        int zzr3 = zzr(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzv(zzr3);
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzP(t, i4, i3)) {
                        zzA2 = zzjg.zzA(i4 << 3);
                        zzo = zzA2 + 4;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzP(t, i4, i3)) {
                        zzA = zzjg.zzA(i4 << 3);
                        zzo = zzA + 8;
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzP(t, i4, i3)) {
                        int zzr4 = zzr(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzA((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzP(t, i4, i3)) {
                        long zzC3 = zzC(t, j);
                        zzA4 = zzjg.zzA(i4 << 3);
                        zzv = zzjg.zzB((zzC3 >> 63) ^ (zzC3 + zzC3));
                        i = zzA4 + zzv;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzP(t, i4, i3)) {
                        zzo = zzjg.zzu(i4, (zzlg) zzms.zzf(t, j), zzE(i3));
                        i2 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzmi<?, ?> zzmiVar = this.zzn;
        return i2 + zzmiVar.zza(zzmiVar.zzc(t));
    }

    private static <T> int zzr(T t, long j) {
        return ((Integer) zzms.zzf(t, j)).intValue();
    }

    private final <K, V> int zzs(T t, byte[] bArr, int i, int i2, int i3, long j, zzik zzikVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzF = zzF(i3);
        Object object = unsafe.getObject(t, j);
        if (!((zzla) object).zze()) {
            zzla<K, V> zzb2 = zzla.zza().zzb();
            zzlb.zzb(zzb2, object);
            unsafe.putObject(t, j, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0023. Please report as an issue. */
    private final int zzt(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzik zzikVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzil.zzn(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzil.zzb(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzm = zzil.zzm(bArr, i, zzikVar);
                    unsafe.putObject(t, j, Long.valueOf(zzikVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return zzm;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zzj = zzil.zzj(bArr, i, zzikVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzikVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return zzj;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzil.zzn(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzil.zzb(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    int zzm2 = zzil.zzm(bArr, i, zzikVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzikVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return zzm2;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int zzj2 = zzil.zzj(bArr, i, zzikVar);
                    int i9 = zzikVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & DriveFile.MODE_WRITE_ONLY) == 0 || zzmx.zzf(bArr, zzj2, zzj2 + i9)) {
                        unsafe.putObject(t, j, new String(bArr, zzj2, i9, zzkh.zza));
                        zzj2 += i9;
                    } else {
                        throw zzkj.zzc();
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzj2;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int zzd = zzil.zzd(zzE(i8), bArr, i, i2, zzikVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzikVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzkh.zzg(object, zzikVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzd;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    int zza2 = zzil.zza(bArr, i, zzikVar);
                    unsafe.putObject(t, j, zzikVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return zza2;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int zzj3 = zzil.zzj(bArr, i, zzikVar);
                    int i10 = zzikVar.zza;
                    zzkd zzD = zzD(i8);
                    if (zzD == null || zzD.zza(i10)) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzd(t).zzh(i3, Long.valueOf(i10));
                    }
                    return zzj3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    int zzj4 = zzil.zzj(bArr, i, zzikVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzjc.zzb(zzikVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return zzj4;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    int zzm3 = zzil.zzm(bArr, i, zzikVar);
                    unsafe.putObject(t, j, Long.valueOf(zzjc.zzc(zzikVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return zzm3;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    int zzc = zzil.zzc(zzE(i8), bArr, i, i2, (i3 & (-8)) | 4, zzikVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzikVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzkh.zzg(object2, zzikVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzc;
                }
                return i;
            default:
                return i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x02a8, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02aa, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r19;
        r1 = r20;
        r6 = r24;
        r7 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02be, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02f1, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0314, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0097. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzu(T t, byte[] bArr, int i, int i2, zzik zzikVar) throws IOException {
        byte b2;
        int i3;
        int zzw;
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int i7;
        Unsafe unsafe2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int zzm;
        int i13;
        Unsafe unsafe3;
        zzlj<T> zzljVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i14 = i2;
        zzik zzikVar2 = zzikVar;
        Unsafe unsafe4 = zzb;
        int i15 = -1;
        int i16 = 1048575;
        int i17 = i;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 1048575;
        while (i17 < i14) {
            int i22 = i17 + 1;
            byte b3 = bArr2[i17];
            if (b3 < 0) {
                i3 = zzil.zzk(b3, bArr2, i22, zzikVar2);
                b2 = zzikVar2.zza;
            } else {
                b2 = b3;
                i3 = i22;
            }
            int i23 = b2 >>> 3;
            int i24 = b2 & 7;
            if (i23 > i18) {
                zzw = zzljVar.zzx(i23, i19 / 3);
            } else {
                zzw = zzljVar.zzw(i23);
            }
            int i25 = zzw;
            if (i25 == i15) {
                i4 = i3;
                i5 = i23;
                unsafe = unsafe4;
                i6 = 0;
            } else {
                int i26 = zzljVar.zzc[i25 + 1];
                int zzA = zzA(i26);
                Unsafe unsafe5 = unsafe4;
                long j = i26 & i16;
                if (zzA <= 17) {
                    int i27 = zzljVar.zzc[i25 + 2];
                    int i28 = 1 << (i27 >>> 20);
                    int i29 = i27 & 1048575;
                    if (i29 != i21) {
                        i11 = i26;
                        i12 = i25;
                        if (i21 != 1048575) {
                            long j2 = i21;
                            unsafe3 = unsafe5;
                            unsafe3.putInt(t2, j2, i20);
                        } else {
                            unsafe3 = unsafe5;
                        }
                        if (i29 != 1048575) {
                            i20 = unsafe3.getInt(t2, i29);
                        }
                        unsafe2 = unsafe3;
                        i21 = i29;
                    } else {
                        i11 = i26;
                        i12 = i25;
                        unsafe2 = unsafe5;
                    }
                    switch (zzA) {
                        case 0:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 1) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzms.zzo(t2, j, Double.longBitsToDouble(zzil.zzn(bArr2, i3)));
                                i17 = i3 + 8;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 1:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 5) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzms.zzp(t2, j, Float.intBitsToFloat(zzil.zzb(bArr2, i3)));
                                i17 = i3 + 4;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 2:
                        case 3:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzm = zzil.zzm(bArr2, i3, zzikVar2);
                                unsafe2.putLong(t, j, zzikVar2.zzb);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i17 = zzm;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 4:
                        case 11:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzil.zzj(bArr2, i3, zzikVar2);
                                unsafe2.putInt(t2, j, zzikVar2.zza);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 5:
                        case 14:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 1) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                unsafe2.putLong(t, j, zzil.zzn(bArr2, i3));
                                i17 = i3 + 8;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 6:
                        case 13:
                            i13 = i2;
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 5) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                unsafe2.putInt(t2, j, zzil.zzb(bArr2, i3));
                                i17 = i3 + 4;
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i30 = i7;
                                i14 = i13;
                                i19 = i30;
                                break;
                            }
                        case 7:
                            i13 = i2;
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzil.zzm(bArr2, i3, zzikVar2);
                                zzms.zzm(t2, j, zzikVar2.zzb != 0);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i302 = i7;
                                i14 = i13;
                                i19 = i302;
                                break;
                            }
                        case 8:
                            i13 = i2;
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 2) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                if ((i11 & DriveFile.MODE_WRITE_ONLY) == 0) {
                                    i17 = zzil.zzg(bArr2, i3, zzikVar2);
                                } else {
                                    i17 = zzil.zzh(bArr2, i3, zzikVar2);
                                }
                                unsafe2.putObject(t2, j, zzikVar2.zzc);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i3022 = i7;
                                i14 = i13;
                                i19 = i3022;
                                break;
                            }
                        case 9:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 2) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i13 = i2;
                                i17 = zzil.zzd(zzljVar.zzE(i7), bArr2, i3, i13, zzikVar2);
                                Object object = unsafe2.getObject(t2, j);
                                if (object == null) {
                                    unsafe2.putObject(t2, j, zzikVar2.zzc);
                                } else {
                                    unsafe2.putObject(t2, j, zzkh.zzg(object, zzikVar2.zzc));
                                }
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                int i30222 = i7;
                                i14 = i13;
                                i19 = i30222;
                                break;
                            }
                        case 10:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 2) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzil.zza(bArr2, i3, zzikVar2);
                                unsafe2.putObject(t2, j, zzikVar2.zzc);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 12:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzil.zzj(bArr2, i3, zzikVar2);
                                unsafe2.putInt(t2, j, zzikVar2.zza);
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 15:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 0) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                i17 = zzil.zzj(bArr2, i3, zzikVar2);
                                unsafe2.putInt(t2, j, zzjc.zzb(zzikVar2.zza));
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        case 16:
                            if (i24 != 0) {
                                i7 = i12;
                                i5 = i23;
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzm = zzil.zzm(bArr2, i3, zzikVar2);
                                i7 = i12;
                                i5 = i23;
                                unsafe2.putLong(t, j, zzjc.zzc(zzikVar2.zzb));
                                i20 |= i28;
                                unsafe4 = unsafe2;
                                i19 = i7;
                                i17 = zzm;
                                i18 = i5;
                                i16 = 1048575;
                                i15 = -1;
                                i14 = i2;
                                break;
                            }
                        default:
                            i7 = i12;
                            i5 = i23;
                            i4 = i3;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                    }
                } else {
                    i5 = i23;
                    i7 = i25;
                    unsafe2 = unsafe5;
                    if (zzA != 27) {
                        if (zzA <= 49) {
                            int i31 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            i17 = zzv(t, bArr, i3, i2, b2, i5, i24, i7, i26, zzA, j, zzikVar);
                        } else {
                            i8 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            if (zzA != 50) {
                                i17 = zzt(t, bArr, i8, i2, b2, i5, i24, i26, zzA, j, i6, zzikVar);
                            } else if (i24 == 2) {
                                i17 = zzs(t, bArr, i8, i2, i6, j, zzikVar);
                            }
                        }
                        unsafe4 = unsafe;
                        i16 = 1048575;
                        i15 = -1;
                    } else if (i24 == 2) {
                        zzkg zzkgVar = (zzkg) unsafe2.getObject(t2, j);
                        if (!zzkgVar.zzc()) {
                            int size = zzkgVar.size();
                            zzkgVar = zzkgVar.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(t2, j, zzkgVar);
                        }
                        i17 = zzil.zze(zzljVar.zzE(i7), b2, bArr, i3, i2, zzkgVar, zzikVar);
                        i20 = i20;
                        unsafe4 = unsafe2;
                        i19 = i7;
                        i18 = i5;
                        i16 = 1048575;
                        i15 = -1;
                        i14 = i2;
                    } else {
                        i8 = i3;
                        i9 = i20;
                        i10 = i21;
                        unsafe = unsafe2;
                        i6 = i7;
                    }
                    i4 = i8;
                    i20 = i9;
                    i21 = i10;
                }
            }
            i17 = zzil.zzi(b2, bArr, i4, i2, zzd(t), zzikVar);
            zzljVar = this;
            t2 = t;
            bArr2 = bArr;
            i14 = i2;
            zzikVar2 = zzikVar;
            i19 = i6;
            i18 = i5;
            unsafe4 = unsafe;
            i16 = 1048575;
            i15 = -1;
        }
        int i32 = i20;
        Unsafe unsafe6 = unsafe4;
        if (i21 != 1048575) {
            unsafe6.putInt(t, i21, i32);
        }
        if (i17 == i2) {
            return i17;
        }
        throw zzkj.zze();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0037. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zzv(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzik zzikVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int zzj;
        int i12 = i;
        Unsafe unsafe = zzb;
        zzkg zzkgVar = (zzkg) unsafe.getObject(t, j2);
        if (!zzkgVar.zzc()) {
            int size = zzkgVar.size();
            zzkgVar = zzkgVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzkgVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzji zzjiVar = (zzji) zzkgVar;
                    int zzj2 = zzil.zzj(bArr, i12, zzikVar);
                    int i13 = zzikVar.zza + zzj2;
                    while (zzj2 < i13) {
                        zzjiVar.zze(Double.longBitsToDouble(zzil.zzn(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i13) {
                        return zzj2;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 1) {
                    zzji zzjiVar2 = (zzji) zzkgVar;
                    zzjiVar2.zze(Double.longBitsToDouble(zzil.zzn(bArr, i)));
                    while (true) {
                        i8 = i12 + 8;
                        if (i8 < i2) {
                            i12 = zzil.zzj(bArr, i8, zzikVar);
                            if (i3 == zzikVar.zza) {
                                zzjiVar2.zze(Double.longBitsToDouble(zzil.zzn(bArr, i12)));
                            }
                        }
                    }
                    return i8;
                }
                return i12;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzjs zzjsVar = (zzjs) zzkgVar;
                    int zzj3 = zzil.zzj(bArr, i12, zzikVar);
                    int i14 = zzikVar.zza + zzj3;
                    while (zzj3 < i14) {
                        zzjsVar.zze(Float.intBitsToFloat(zzil.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i14) {
                        return zzj3;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 5) {
                    zzjs zzjsVar2 = (zzjs) zzkgVar;
                    zzjsVar2.zze(Float.intBitsToFloat(zzil.zzb(bArr, i)));
                    while (true) {
                        i9 = i12 + 4;
                        if (i9 < i2) {
                            i12 = zzil.zzj(bArr, i9, zzikVar);
                            if (i3 == zzikVar.zza) {
                                zzjsVar2.zze(Float.intBitsToFloat(zzil.zzb(bArr, i12)));
                            }
                        }
                    }
                    return i9;
                }
                return i12;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzkv zzkvVar = (zzkv) zzkgVar;
                    int zzj4 = zzil.zzj(bArr, i12, zzikVar);
                    int i15 = zzikVar.zza + zzj4;
                    while (zzj4 < i15) {
                        zzj4 = zzil.zzm(bArr, zzj4, zzikVar);
                        zzkvVar.zzg(zzikVar.zzb);
                    }
                    if (zzj4 == i15) {
                        return zzj4;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 0) {
                    zzkv zzkvVar2 = (zzkv) zzkgVar;
                    int zzm = zzil.zzm(bArr, i12, zzikVar);
                    zzkvVar2.zzg(zzikVar.zzb);
                    while (zzm < i2) {
                        int zzj5 = zzil.zzj(bArr, zzm, zzikVar);
                        if (i3 != zzikVar.zza) {
                            return zzm;
                        }
                        zzm = zzil.zzm(bArr, zzj5, zzikVar);
                        zzkvVar2.zzg(zzikVar.zzb);
                    }
                    return zzm;
                }
                return i12;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzil.zzf(bArr, i12, zzkgVar, zzikVar);
                }
                if (i5 == 0) {
                    return zzil.zzl(i3, bArr, i, i2, zzkgVar, zzikVar);
                }
                return i12;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzkv zzkvVar3 = (zzkv) zzkgVar;
                    int zzj6 = zzil.zzj(bArr, i12, zzikVar);
                    int i16 = zzikVar.zza + zzj6;
                    while (zzj6 < i16) {
                        zzkvVar3.zzg(zzil.zzn(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i16) {
                        return zzj6;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 1) {
                    zzkv zzkvVar4 = (zzkv) zzkgVar;
                    zzkvVar4.zzg(zzil.zzn(bArr, i));
                    while (true) {
                        i10 = i12 + 8;
                        if (i10 < i2) {
                            i12 = zzil.zzj(bArr, i10, zzikVar);
                            if (i3 == zzikVar.zza) {
                                zzkvVar4.zzg(zzil.zzn(bArr, i12));
                            }
                        }
                    }
                    return i10;
                }
                return i12;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzka zzkaVar = (zzka) zzkgVar;
                    int zzj7 = zzil.zzj(bArr, i12, zzikVar);
                    int i17 = zzikVar.zza + zzj7;
                    while (zzj7 < i17) {
                        zzkaVar.zzh(zzil.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i17) {
                        return zzj7;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 5) {
                    zzka zzkaVar2 = (zzka) zzkgVar;
                    zzkaVar2.zzh(zzil.zzb(bArr, i));
                    while (true) {
                        i11 = i12 + 4;
                        if (i11 < i2) {
                            i12 = zzil.zzj(bArr, i11, zzikVar);
                            if (i3 == zzikVar.zza) {
                                zzkaVar2.zzh(zzil.zzb(bArr, i12));
                            }
                        }
                    }
                    return i11;
                }
                return i12;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzim zzimVar = (zzim) zzkgVar;
                    zzj = zzil.zzj(bArr, i12, zzikVar);
                    int i18 = zzikVar.zza + zzj;
                    while (zzj < i18) {
                        zzj = zzil.zzm(bArr, zzj, zzikVar);
                        zzimVar.zze(zzikVar.zzb != 0);
                    }
                    if (zzj != i18) {
                        throw zzkj.zzf();
                    }
                    return zzj;
                }
                if (i5 == 0) {
                    zzim zzimVar2 = (zzim) zzkgVar;
                    int zzm2 = zzil.zzm(bArr, i12, zzikVar);
                    zzimVar2.zze(zzikVar.zzb != 0);
                    while (zzm2 < i2) {
                        int zzj8 = zzil.zzj(bArr, zzm2, zzikVar);
                        if (i3 != zzikVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzil.zzm(bArr, zzj8, zzikVar);
                        zzimVar2.zze(zzikVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i12;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        i12 = zzil.zzj(bArr, i12, zzikVar);
                        int i19 = zzikVar.zza;
                        if (i19 < 0) {
                            throw zzkj.zzd();
                        }
                        if (i19 == 0) {
                            zzkgVar.add("");
                        } else {
                            int i20 = i12 + i19;
                            if (!zzmx.zzf(bArr, i12, i20)) {
                                throw zzkj.zzc();
                            }
                            zzkgVar.add(new String(bArr, i12, i19, zzkh.zza));
                            i12 = i20;
                        }
                        while (i12 < i2) {
                            int zzj9 = zzil.zzj(bArr, i12, zzikVar);
                            if (i3 == zzikVar.zza) {
                                i12 = zzil.zzj(bArr, zzj9, zzikVar);
                                int i21 = zzikVar.zza;
                                if (i21 < 0) {
                                    throw zzkj.zzd();
                                }
                                if (i21 == 0) {
                                    zzkgVar.add("");
                                } else {
                                    int i22 = i12 + i21;
                                    if (zzmx.zzf(bArr, i12, i22)) {
                                        zzkgVar.add(new String(bArr, i12, i21, zzkh.zza));
                                        i12 = i22;
                                    } else {
                                        throw zzkj.zzc();
                                    }
                                }
                            }
                        }
                    } else {
                        i12 = zzil.zzj(bArr, i12, zzikVar);
                        int i23 = zzikVar.zza;
                        if (i23 < 0) {
                            throw zzkj.zzd();
                        }
                        if (i23 == 0) {
                            zzkgVar.add("");
                        } else {
                            zzkgVar.add(new String(bArr, i12, i23, zzkh.zza));
                            i12 += i23;
                        }
                        while (i12 < i2) {
                            int zzj10 = zzil.zzj(bArr, i12, zzikVar);
                            if (i3 == zzikVar.zza) {
                                i12 = zzil.zzj(bArr, zzj10, zzikVar);
                                int i24 = zzikVar.zza;
                                if (i24 < 0) {
                                    throw zzkj.zzd();
                                }
                                if (i24 == 0) {
                                    zzkgVar.add("");
                                } else {
                                    zzkgVar.add(new String(bArr, i12, i24, zzkh.zza));
                                    i12 += i24;
                                }
                            }
                        }
                    }
                }
                return i12;
            case 27:
                if (i5 == 2) {
                    return zzil.zze(zzE(i6), i3, bArr, i, i2, zzkgVar, zzikVar);
                }
                return i12;
            case 28:
                if (i5 == 2) {
                    int zzj11 = zzil.zzj(bArr, i12, zzikVar);
                    int i25 = zzikVar.zza;
                    if (i25 < 0) {
                        throw zzkj.zzd();
                    }
                    if (i25 > bArr.length - zzj11) {
                        throw zzkj.zzf();
                    }
                    if (i25 == 0) {
                        zzkgVar.add(zziy.zzb);
                    } else {
                        zzkgVar.add(zziy.zzl(bArr, zzj11, i25));
                        zzj11 += i25;
                    }
                    while (zzj11 < i2) {
                        int zzj12 = zzil.zzj(bArr, zzj11, zzikVar);
                        if (i3 != zzikVar.zza) {
                            return zzj11;
                        }
                        zzj11 = zzil.zzj(bArr, zzj12, zzikVar);
                        int i26 = zzikVar.zza;
                        if (i26 >= 0) {
                            if (i26 > bArr.length - zzj11) {
                                throw zzkj.zzf();
                            }
                            if (i26 == 0) {
                                zzkgVar.add(zziy.zzb);
                            } else {
                                zzkgVar.add(zziy.zzl(bArr, zzj11, i26));
                                zzj11 += i26;
                            }
                        } else {
                            throw zzkj.zzd();
                        }
                    }
                    return zzj11;
                }
                return i12;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        zzj = zzil.zzl(i3, bArr, i, i2, zzkgVar, zzikVar);
                    }
                    return i12;
                }
                zzj = zzil.zzf(bArr, i12, zzkgVar, zzikVar);
                zzjz zzjzVar = (zzjz) t;
                zzmj zzmjVar = zzjzVar.zzc;
                if (zzmjVar == zzmj.zzc()) {
                    zzmjVar = null;
                }
                Object zzC = zzlt.zzC(i4, zzkgVar, zzD(i6), zzmjVar, this.zzn);
                if (zzC != null) {
                    zzjzVar.zzc = (zzmj) zzC;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzka zzkaVar3 = (zzka) zzkgVar;
                    int zzj13 = zzil.zzj(bArr, i12, zzikVar);
                    int i27 = zzikVar.zza + zzj13;
                    while (zzj13 < i27) {
                        zzj13 = zzil.zzj(bArr, zzj13, zzikVar);
                        zzkaVar3.zzh(zzjc.zzb(zzikVar.zza));
                    }
                    if (zzj13 == i27) {
                        return zzj13;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 0) {
                    zzka zzkaVar4 = (zzka) zzkgVar;
                    int zzj14 = zzil.zzj(bArr, i12, zzikVar);
                    zzkaVar4.zzh(zzjc.zzb(zzikVar.zza));
                    while (zzj14 < i2) {
                        int zzj15 = zzil.zzj(bArr, zzj14, zzikVar);
                        if (i3 != zzikVar.zza) {
                            return zzj14;
                        }
                        zzj14 = zzil.zzj(bArr, zzj15, zzikVar);
                        zzkaVar4.zzh(zzjc.zzb(zzikVar.zza));
                    }
                    return zzj14;
                }
                return i12;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzkv zzkvVar5 = (zzkv) zzkgVar;
                    int zzj16 = zzil.zzj(bArr, i12, zzikVar);
                    int i28 = zzikVar.zza + zzj16;
                    while (zzj16 < i28) {
                        zzj16 = zzil.zzm(bArr, zzj16, zzikVar);
                        zzkvVar5.zzg(zzjc.zzc(zzikVar.zzb));
                    }
                    if (zzj16 == i28) {
                        return zzj16;
                    }
                    throw zzkj.zzf();
                }
                if (i5 == 0) {
                    zzkv zzkvVar6 = (zzkv) zzkgVar;
                    int zzm3 = zzil.zzm(bArr, i12, zzikVar);
                    zzkvVar6.zzg(zzjc.zzc(zzikVar.zzb));
                    while (zzm3 < i2) {
                        int zzj17 = zzil.zzj(bArr, zzm3, zzikVar);
                        if (i3 != zzikVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzil.zzm(bArr, zzj17, zzikVar);
                        zzkvVar6.zzg(zzjc.zzc(zzikVar.zzb));
                    }
                    return zzm3;
                }
                return i12;
            default:
                if (i5 == 3) {
                    zzlr zzE = zzE(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int zzc = zzil.zzc(zzE, bArr, i, i2, i29, zzikVar);
                    zzkgVar.add(zzikVar.zzc);
                    while (zzc < i2) {
                        int zzj18 = zzil.zzj(bArr, zzc, zzikVar);
                        if (i3 != zzikVar.zza) {
                            return zzc;
                        }
                        zzc = zzil.zzc(zzE, bArr, zzj18, i2, i29, zzikVar);
                        zzkgVar.add(zzikVar.zzc);
                    }
                    return zzc;
                }
                return i12;
        }
    }

    private final int zzw(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzz(i, 0);
    }

    private final int zzx(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzz(i, i2);
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private final int zzz(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final int zza(T t) {
        return this.zzi ? zzq(t) : zzp(t);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.measurement.zzlr
    public final int zzb(T t) {
        int i;
        int zzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzB = zzB(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzB;
            int i5 = 37;
            switch (zzA(zzB)) {
                case 0:
                    i = i2 * 53;
                    zzc = zzkh.zzc(Double.doubleToLongBits(zzms.zza(t, j)));
                    i2 = i + zzc;
                    break;
                case 1:
                    i = i2 * 53;
                    zzc = Float.floatToIntBits(zzms.zzb(t, j));
                    i2 = i + zzc;
                    break;
                case 2:
                    i = i2 * 53;
                    zzc = zzkh.zzc(zzms.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 3:
                    i = i2 * 53;
                    zzc = zzkh.zzc(zzms.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 4:
                    i = i2 * 53;
                    zzc = zzms.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 5:
                    i = i2 * 53;
                    zzc = zzkh.zzc(zzms.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 6:
                    i = i2 * 53;
                    zzc = zzms.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 7:
                    i = i2 * 53;
                    zzc = zzkh.zza(zzms.zzw(t, j));
                    i2 = i + zzc;
                    break;
                case 8:
                    i = i2 * 53;
                    zzc = ((String) zzms.zzf(t, j)).hashCode();
                    i2 = i + zzc;
                    break;
                case 9:
                    Object zzf = zzms.zzf(t, j);
                    if (zzf != null) {
                        i5 = zzf.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zzc = zzms.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 11:
                    i = i2 * 53;
                    zzc = zzms.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 12:
                    i = i2 * 53;
                    zzc = zzms.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 13:
                    i = i2 * 53;
                    zzc = zzms.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 14:
                    i = i2 * 53;
                    zzc = zzkh.zzc(zzms.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 15:
                    i = i2 * 53;
                    zzc = zzms.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 16:
                    i = i2 * 53;
                    zzc = zzkh.zzc(zzms.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 17:
                    Object zzf2 = zzms.zzf(t, j);
                    if (zzf2 != null) {
                        i5 = zzf2.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    zzc = zzms.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 50:
                    i = i2 * 53;
                    zzc = zzms.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 51:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zzc(Double.doubleToLongBits(zzn(t, j)));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = Float.floatToIntBits(zzo(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zza(zzQ(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = ((String) zzms.zzf(t, j)).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzms.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzms.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzr(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzkh.zzc(zzC(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzP(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzms.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.zzn.zzc(t).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zza(t);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0417, code lost:
    
        if (r6 == 1048575) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0419, code lost:
    
        r26.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x041f, code lost:
    
        r3 = r9.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0423, code lost:
    
        if (r3 >= r9.zzl) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0425, code lost:
    
        r4 = r9.zzj[r3];
        r5 = r9.zzc[r4];
        r5 = com.google.android.gms.internal.measurement.zzms.zzf(r12, r9.zzB(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0437, code lost:
    
        if (r5 != null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x043e, code lost:
    
        if (r9.zzD(r4) != null) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0443, code lost:
    
        r5 = (com.google.android.gms.internal.measurement.zzla) r5;
        r0 = (com.google.android.gms.internal.measurement.zzkz) r9.zzF(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x044b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0440, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x044c, code lost:
    
        if (r7 != 0) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0450, code lost:
    
        if (r0 != r32) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0457, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkj.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x045e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x045a, code lost:
    
        if (r0 > r32) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x045c, code lost:
    
        if (r1 != r7) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0464, code lost:
    
        throw com.google.android.gms.internal.measurement.zzkj.zze();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:113:0x008b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzc(T t, byte[] bArr, int i, int i2, int i3, zzik zzikVar) throws IOException {
        Unsafe unsafe;
        int i4;
        Object obj;
        zzlj<T> zzljVar;
        int i5;
        int zzw;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Object obj2;
        int i11;
        zzik zzikVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int zzm;
        int i16;
        int i17;
        int i18;
        zzlj<T> zzljVar2 = this;
        Object obj3 = t;
        byte[] bArr2 = bArr;
        int i19 = i2;
        int i20 = i3;
        zzik zzikVar3 = zzikVar;
        Unsafe unsafe2 = zzb;
        int i21 = i;
        int i22 = 0;
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1048575;
        while (true) {
            if (i21 < i19) {
                int i27 = i21 + 1;
                byte b2 = bArr2[i21];
                if (b2 < 0) {
                    int zzk = zzil.zzk(b2, bArr2, i27, zzikVar3);
                    i5 = zzikVar3.zza;
                    i27 = zzk;
                } else {
                    i5 = b2;
                }
                int i28 = i5 >>> 3;
                int i29 = i5 & 7;
                if (i28 > i23) {
                    zzw = zzljVar2.zzx(i28, i24 / 3);
                } else {
                    zzw = zzljVar2.zzw(i28);
                }
                if (zzw == -1) {
                    i6 = i28;
                    i7 = i27;
                    i8 = i5;
                    i9 = i25;
                    unsafe = unsafe2;
                    i4 = i20;
                    i10 = 0;
                } else {
                    int i30 = zzljVar2.zzc[zzw + 1];
                    int zzA = zzA(i30);
                    int i31 = i5;
                    long j = i30 & 1048575;
                    if (zzA <= 17) {
                        int i32 = zzljVar2.zzc[zzw + 2];
                        int i33 = 1 << (i32 >>> 20);
                        int i34 = i32 & 1048575;
                        if (i34 != i26) {
                            if (i26 != 1048575) {
                                unsafe2.putInt(obj3, i26, i25);
                            }
                            i25 = unsafe2.getInt(obj3, i34);
                            i12 = i34;
                        } else {
                            i12 = i26;
                        }
                        int i35 = i25;
                        switch (zzA) {
                            case 0:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                i7 = i27;
                                if (i29 != 1) {
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    zzms.zzo(obj3, j, Double.longBitsToDouble(zzil.zzn(bArr2, i7)));
                                    i21 = i7 + 8;
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 1:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                i7 = i27;
                                if (i29 != 5) {
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    zzms.zzp(obj3, j, Float.intBitsToFloat(zzil.zzb(bArr2, i7)));
                                    i21 = i7 + 4;
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                i7 = i27;
                                if (i29 != 0) {
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    zzm = zzil.zzm(bArr2, i7, zzikVar3);
                                    unsafe2.putLong(t, j, zzikVar3.zzb);
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i21 = zzm;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                i7 = i27;
                                if (i29 != 0) {
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zzj(bArr2, i7, zzikVar3);
                                    unsafe2.putInt(obj3, j, zzikVar3.zza);
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 1) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    unsafe2.putLong(t, j, zzil.zzn(bArr2, i27));
                                    i21 = i27 + 8;
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 5) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    unsafe2.putInt(obj3, j, zzil.zzb(bArr2, i27));
                                    i21 = i27 + 4;
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 7:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 0) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zzm(bArr2, i27, zzikVar3);
                                    zzms.zzm(obj3, j, zzikVar3.zzb != 0);
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 8:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 2) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    if ((i30 & DriveFile.MODE_WRITE_ONLY) == 0) {
                                        i21 = zzil.zzg(bArr2, i27, zzikVar3);
                                    } else {
                                        i21 = zzil.zzh(bArr2, i27, zzikVar3);
                                    }
                                    unsafe2.putObject(obj3, j, zzikVar3.zzc);
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 9:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 2) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zzd(zzljVar2.zzE(i13), bArr2, i27, i19, zzikVar3);
                                    if ((i35 & i33) == 0) {
                                        unsafe2.putObject(obj3, j, zzikVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j, zzkh.zzg(unsafe2.getObject(obj3, j), zzikVar3.zzc));
                                    }
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 10:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 2) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zza(bArr2, i27, zzikVar3);
                                    unsafe2.putObject(obj3, j, zzikVar3.zzc);
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 12:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 0) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zzj(bArr2, i27, zzikVar3);
                                    int i36 = zzikVar3.zza;
                                    zzkd zzD = zzljVar2.zzD(i13);
                                    if (zzD == null || zzD.zza(i36)) {
                                        unsafe2.putInt(obj3, j, i36);
                                        i25 = i35 | i33;
                                        i26 = i14;
                                        i24 = i13;
                                        i22 = i15;
                                        i23 = i28;
                                        i20 = i3;
                                    } else {
                                        zzd(t).zzh(i15, Long.valueOf(i36));
                                        i25 = i35;
                                        i24 = i13;
                                        i22 = i15;
                                        i23 = i28;
                                        i26 = i14;
                                        i20 = i3;
                                    }
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                if (i29 != 0) {
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zzj(bArr2, i27, zzikVar3);
                                    unsafe2.putInt(obj3, j, zzjc.zzb(zzikVar3.zza));
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            case 16:
                                if (i29 != 0) {
                                    i13 = zzw;
                                    i14 = i12;
                                    i15 = i31;
                                    i7 = i27;
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    bArr2 = bArr;
                                    zzm = zzil.zzm(bArr2, i27, zzikVar3);
                                    i14 = i12;
                                    i15 = i31;
                                    i13 = zzw;
                                    unsafe2.putLong(t, j, zzjc.zzc(zzikVar3.zzb));
                                    i25 = i35 | i33;
                                    i26 = i14;
                                    i21 = zzm;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                            default:
                                i13 = zzw;
                                i14 = i12;
                                i15 = i31;
                                i7 = i27;
                                if (i29 != 3) {
                                    i4 = i3;
                                    i10 = i13;
                                    unsafe = unsafe2;
                                    i8 = i15;
                                    i26 = i14;
                                    i6 = i28;
                                    i9 = i35;
                                    break;
                                } else {
                                    i21 = zzil.zzc(zzljVar2.zzE(i13), bArr, i7, i2, (i28 << 3) | 4, zzikVar);
                                    if ((i35 & i33) == 0) {
                                        unsafe2.putObject(obj3, j, zzikVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj3, j, zzkh.zzg(unsafe2.getObject(obj3, j), zzikVar3.zzc));
                                    }
                                    i25 = i35 | i33;
                                    bArr2 = bArr;
                                    i26 = i14;
                                    i19 = i2;
                                    i24 = i13;
                                    i22 = i15;
                                    i23 = i28;
                                    i20 = i3;
                                }
                        }
                    } else {
                        int i37 = zzw;
                        int i38 = i27;
                        if (zzA != 27) {
                            i9 = i25;
                            i16 = i26;
                            if (zzA <= 49) {
                                i6 = i28;
                                i10 = i37;
                                unsafe = unsafe2;
                                i18 = i31;
                                i21 = zzv(t, bArr, i38, i2, i31, i28, i29, i37, i30, zzA, j, zzikVar);
                                if (i21 != i38) {
                                    zzljVar2 = this;
                                    obj3 = t;
                                    bArr2 = bArr;
                                    i23 = i6;
                                    i19 = i2;
                                    i20 = i3;
                                    zzikVar3 = zzikVar;
                                    i24 = i10;
                                    i25 = i9;
                                    i26 = i16;
                                    i22 = i18;
                                    unsafe2 = unsafe;
                                } else {
                                    i4 = i3;
                                    i7 = i21;
                                    i26 = i16;
                                    i8 = i18;
                                }
                            } else {
                                i17 = i38;
                                i6 = i28;
                                i10 = i37;
                                unsafe = unsafe2;
                                i18 = i31;
                                if (zzA != 50) {
                                    i21 = zzt(t, bArr, i17, i2, i18, i6, i29, i30, zzA, j, i10, zzikVar);
                                    if (i21 != i17) {
                                        zzljVar2 = this;
                                        obj3 = t;
                                        bArr2 = bArr;
                                        i23 = i6;
                                        i19 = i2;
                                        i20 = i3;
                                        zzikVar3 = zzikVar;
                                        i24 = i10;
                                        i25 = i9;
                                        i26 = i16;
                                        i22 = i18;
                                        unsafe2 = unsafe;
                                    } else {
                                        i4 = i3;
                                        i7 = i21;
                                        i26 = i16;
                                        i8 = i18;
                                    }
                                } else if (i29 == 2) {
                                    i21 = zzs(t, bArr, i17, i2, i10, j, zzikVar);
                                    if (i21 != i17) {
                                        zzljVar2 = this;
                                        obj3 = t;
                                        bArr2 = bArr;
                                        i23 = i6;
                                        i19 = i2;
                                        i20 = i3;
                                        zzikVar3 = zzikVar;
                                        i24 = i10;
                                        i25 = i9;
                                        i26 = i16;
                                        i22 = i18;
                                        unsafe2 = unsafe;
                                    } else {
                                        i4 = i3;
                                        i7 = i21;
                                        i26 = i16;
                                        i8 = i18;
                                    }
                                }
                            }
                        } else if (i29 == 2) {
                            zzkg zzkgVar = (zzkg) unsafe2.getObject(obj3, j);
                            if (!zzkgVar.zzc()) {
                                int size = zzkgVar.size();
                                zzkgVar = zzkgVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj3, j, zzkgVar);
                            }
                            i22 = i31;
                            i21 = zzil.zze(zzljVar2.zzE(i37), i22, bArr, i38, i2, zzkgVar, zzikVar);
                            i19 = i2;
                            i24 = i37;
                            i23 = i28;
                            i25 = i25;
                            i26 = i26;
                            bArr2 = bArr;
                            i20 = i3;
                        } else {
                            i9 = i25;
                            i16 = i26;
                            i17 = i38;
                            i6 = i28;
                            i10 = i37;
                            unsafe = unsafe2;
                            i18 = i31;
                        }
                        i4 = i3;
                        i7 = i17;
                        i26 = i16;
                        i8 = i18;
                    }
                }
                if (i8 != i4 || i4 == 0) {
                    if (this.zzh) {
                        zzikVar2 = zzikVar;
                        if (zzikVar2.zzd != zzjl.zza()) {
                            i11 = i6;
                            if (zzikVar2.zzd.zzc(this.zzg, i11) == null) {
                                i21 = zzil.zzi(i8, bArr, i7, i2, zzd(t), zzikVar);
                                obj2 = t;
                                i19 = i2;
                                i22 = i8;
                                zzljVar2 = this;
                                zzikVar3 = zzikVar2;
                                i23 = i11;
                                obj3 = obj2;
                                i24 = i10;
                                i25 = i9;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i20 = i4;
                            } else {
                                throw null;
                            }
                        } else {
                            obj2 = t;
                            i11 = i6;
                        }
                    } else {
                        obj2 = t;
                        i11 = i6;
                        zzikVar2 = zzikVar;
                    }
                    i21 = zzil.zzi(i8, bArr, i7, i2, zzd(t), zzikVar);
                    i19 = i2;
                    i22 = i8;
                    zzljVar2 = this;
                    zzikVar3 = zzikVar2;
                    i23 = i11;
                    obj3 = obj2;
                    i24 = i10;
                    i25 = i9;
                    unsafe2 = unsafe;
                    bArr2 = bArr;
                    i20 = i4;
                } else {
                    zzljVar = this;
                    obj = t;
                    i21 = i7;
                    i22 = i8;
                    i25 = i9;
                }
            } else {
                unsafe = unsafe2;
                i4 = i20;
                obj = obj3;
                zzljVar = zzljVar2;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final T zze() {
        return (T) ((zzjz) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final void zzf(T t) {
        int i;
        int i2 = this.zzk;
        while (true) {
            i = this.zzl;
            if (i2 >= i) {
                break;
            }
            long zzB = zzB(this.zzj[i2]) & 1048575;
            Object zzf = zzms.zzf(t, zzB);
            if (zzf != null) {
                ((zzla) zzf).zzc();
                zzms.zzs(t, zzB, zzf);
            }
            i2++;
        }
        int length = this.zzj.length;
        while (i < length) {
            this.zzm.zza(t, this.zzj[i]);
            i++;
        }
        this.zzn.zzg(t);
        if (this.zzh) {
            this.zzo.zzb(t);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final void zzh(T t, byte[] bArr, int i, int i2, zzik zzikVar) throws IOException {
        if (this.zzi) {
            zzu(t, bArr, i, i2, zzikVar);
        } else {
            zzc(t, bArr, i, i2, 0, zzikVar);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzi(T t, T t2) {
        int i;
        boolean zzH;
        int length = this.zzc.length;
        while (i < length) {
            int zzB = zzB(i);
            long j = zzB & 1048575;
            switch (zzA(zzB)) {
                case 0:
                    i = (zzL(t, t2, i) && Double.doubleToLongBits(zzms.zza(t, j)) == Double.doubleToLongBits(zzms.zza(t2, j))) ? i + 3 : 0;
                    return false;
                case 1:
                    if (zzL(t, t2, i) && Float.floatToIntBits(zzms.zzb(t, j)) == Float.floatToIntBits(zzms.zzb(t2, j))) {
                    }
                    return false;
                case 2:
                    if (zzL(t, t2, i) && zzms.zzd(t, j) == zzms.zzd(t2, j)) {
                    }
                    return false;
                case 3:
                    if (zzL(t, t2, i) && zzms.zzd(t, j) == zzms.zzd(t2, j)) {
                    }
                    return false;
                case 4:
                    if (zzL(t, t2, i) && zzms.zzc(t, j) == zzms.zzc(t2, j)) {
                    }
                    return false;
                case 5:
                    if (zzL(t, t2, i) && zzms.zzd(t, j) == zzms.zzd(t2, j)) {
                    }
                    return false;
                case 6:
                    if (zzL(t, t2, i) && zzms.zzc(t, j) == zzms.zzc(t2, j)) {
                    }
                    return false;
                case 7:
                    if (zzL(t, t2, i) && zzms.zzw(t, j) == zzms.zzw(t2, j)) {
                    }
                    return false;
                case 8:
                    if (zzL(t, t2, i) && zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j))) {
                    }
                    return false;
                case 9:
                    if (zzL(t, t2, i) && zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j))) {
                    }
                    return false;
                case 10:
                    if (zzL(t, t2, i) && zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j))) {
                    }
                    return false;
                case 11:
                    if (zzL(t, t2, i) && zzms.zzc(t, j) == zzms.zzc(t2, j)) {
                    }
                    return false;
                case 12:
                    if (zzL(t, t2, i) && zzms.zzc(t, j) == zzms.zzc(t2, j)) {
                    }
                    return false;
                case 13:
                    if (zzL(t, t2, i) && zzms.zzc(t, j) == zzms.zzc(t2, j)) {
                    }
                    return false;
                case 14:
                    if (zzL(t, t2, i) && zzms.zzd(t, j) == zzms.zzd(t2, j)) {
                    }
                    return false;
                case 15:
                    if (zzL(t, t2, i) && zzms.zzc(t, j) == zzms.zzc(t2, j)) {
                    }
                    return false;
                case 16:
                    if (zzL(t, t2, i) && zzms.zzd(t, j) == zzms.zzd(t2, j)) {
                    }
                    return false;
                case 17:
                    if (zzL(t, t2, i) && zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j))) {
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzH = zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j));
                    if (zzH) {
                        return false;
                    }
                case 50:
                    zzH = zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j));
                    if (zzH) {
                    }
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzy = zzy(i) & 1048575;
                    if (zzms.zzc(t, zzy) == zzms.zzc(t2, zzy) && zzlt.zzH(zzms.zzf(t, j), zzms.zzf(t2, j))) {
                    }
                    return false;
                default:
            }
        }
        if (!this.zzn.zzc(t).equals(this.zzn.zzc(t2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(t);
        this.zzo.zza(t2);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlr
    public final boolean zzj(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzk) {
            int i6 = this.zzj[i5];
            int i7 = this.zzc[i6];
            int zzB = zzB(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(t, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & zzB) != 0 && !zzN(t, i6, i, i2, i10)) {
                return false;
            }
            int zzA = zzA(zzB);
            if (zzA != 9 && zzA != 17) {
                if (zzA != 27) {
                    if (zzA == 60 || zzA == 68) {
                        if (zzP(t, i7, i6) && !zzO(t, zzB, zzE(i6))) {
                            return false;
                        }
                    } else if (zzA != 49) {
                        if (zzA == 50 && !((zzla) zzms.zzf(t, zzB & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzms.zzf(t, zzB & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzlr zzE = zzE(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzE.zzj(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (zzN(t, i6, i, i2, i10) && !zzO(t, zzB, zzE(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final void zzm(T t, zzjh zzjhVar) throws IOException {
        if (!this.zzi) {
            zzR(t, zzjhVar);
            return;
        }
        if (!this.zzh) {
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzB = zzB(i);
                int i2 = this.zzc[i];
                switch (zzA(zzB)) {
                    case 0:
                        if (zzM(t, i)) {
                            zzjhVar.zzf(i2, zzms.zza(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzM(t, i)) {
                            zzjhVar.zzo(i2, zzms.zzb(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzM(t, i)) {
                            zzjhVar.zzt(i2, zzms.zzd(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzM(t, i)) {
                            zzjhVar.zzJ(i2, zzms.zzd(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzM(t, i)) {
                            zzjhVar.zzr(i2, zzms.zzc(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzM(t, i)) {
                            zzjhVar.zzm(i2, zzms.zzd(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzM(t, i)) {
                            zzjhVar.zzk(i2, zzms.zzc(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzM(t, i)) {
                            zzjhVar.zzb(i2, zzms.zzw(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzM(t, i)) {
                            zzT(i2, zzms.zzf(t, zzB & 1048575), zzjhVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (zzM(t, i)) {
                            zzjhVar.zzv(i2, zzms.zzf(t, zzB & 1048575), zzE(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzM(t, i)) {
                            zzjhVar.zzd(i2, (zziy) zzms.zzf(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzM(t, i)) {
                            zzjhVar.zzH(i2, zzms.zzc(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzM(t, i)) {
                            zzjhVar.zzi(i2, zzms.zzc(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzM(t, i)) {
                            zzjhVar.zzw(i2, zzms.zzc(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzM(t, i)) {
                            zzjhVar.zzy(i2, zzms.zzd(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzM(t, i)) {
                            zzjhVar.zzA(i2, zzms.zzc(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzM(t, i)) {
                            zzjhVar.zzC(i2, zzms.zzd(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzM(t, i)) {
                            zzjhVar.zzq(i2, zzms.zzf(t, zzB & 1048575), zzE(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzlt.zzL(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 19:
                        zzlt.zzP(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 20:
                        zzlt.zzS(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 21:
                        zzlt.zzaa(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 22:
                        zzlt.zzR(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 23:
                        zzlt.zzO(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 24:
                        zzlt.zzN(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 25:
                        zzlt.zzJ(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 26:
                        zzlt.zzY(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar);
                        break;
                    case 27:
                        zzlt.zzT(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, zzE(i));
                        break;
                    case 28:
                        zzlt.zzK(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar);
                        break;
                    case 29:
                        zzlt.zzZ(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 30:
                        zzlt.zzM(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 31:
                        zzlt.zzU(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 32:
                        zzlt.zzV(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 33:
                        zzlt.zzW(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 34:
                        zzlt.zzX(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, false);
                        break;
                    case 35:
                        zzlt.zzL(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 36:
                        zzlt.zzP(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 37:
                        zzlt.zzS(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 38:
                        zzlt.zzaa(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 39:
                        zzlt.zzR(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 40:
                        zzlt.zzO(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 41:
                        zzlt.zzN(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 42:
                        zzlt.zzJ(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 43:
                        zzlt.zzZ(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 44:
                        zzlt.zzM(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 45:
                        zzlt.zzU(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 46:
                        zzlt.zzV(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 47:
                        zzlt.zzW(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 48:
                        zzlt.zzX(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, true);
                        break;
                    case 49:
                        zzlt.zzQ(this.zzc[i], (List) zzms.zzf(t, zzB & 1048575), zzjhVar, zzE(i));
                        break;
                    case 50:
                        zzS(zzjhVar, i2, zzms.zzf(t, zzB & 1048575), i);
                        break;
                    case 51:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzf(i2, zzn(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzo(i2, zzo(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzt(i2, zzC(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzJ(i2, zzC(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzr(i2, zzr(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzm(i2, zzC(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzk(i2, zzr(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzb(i2, zzQ(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzP(t, i2, i)) {
                            zzT(i2, zzms.zzf(t, zzB & 1048575), zzjhVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzv(i2, zzms.zzf(t, zzB & 1048575), zzE(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzd(i2, (zziy) zzms.zzf(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzH(i2, zzr(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzi(i2, zzr(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzw(i2, zzr(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzy(i2, zzC(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzA(i2, zzr(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzC(i2, zzC(t, zzB & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzP(t, i2, i)) {
                            zzjhVar.zzq(i2, zzms.zzf(t, zzB & 1048575), zzE(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            zzmi<?, ?> zzmiVar = this.zzn;
            zzmiVar.zzi(zzmiVar.zzc(t), zzjhVar);
            return;
        }
        this.zzo.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final void zzg(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzB = zzB(i);
            long j = 1048575 & zzB;
            int i2 = this.zzc[i];
            switch (zzA(zzB)) {
                case 0:
                    if (zzM(t2, i)) {
                        zzms.zzo(t, j, zzms.zza(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzM(t2, i)) {
                        zzms.zzp(t, j, zzms.zzb(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzM(t2, i)) {
                        zzms.zzr(t, j, zzms.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzM(t2, i)) {
                        zzms.zzr(t, j, zzms.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzM(t2, i)) {
                        zzms.zzq(t, j, zzms.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzM(t2, i)) {
                        zzms.zzr(t, j, zzms.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzM(t2, i)) {
                        zzms.zzq(t, j, zzms.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzM(t2, i)) {
                        zzms.zzm(t, j, zzms.zzw(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzM(t2, i)) {
                        zzms.zzs(t, j, zzms.zzf(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(t, t2, i);
                    break;
                case 10:
                    if (zzM(t2, i)) {
                        zzms.zzs(t, j, zzms.zzf(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzM(t2, i)) {
                        zzms.zzq(t, j, zzms.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzM(t2, i)) {
                        zzms.zzq(t, j, zzms.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzM(t2, i)) {
                        zzms.zzq(t, j, zzms.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzM(t2, i)) {
                        zzms.zzr(t, j, zzms.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzM(t2, i)) {
                        zzms.zzq(t, j, zzms.zzc(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzM(t2, i)) {
                        zzms.zzr(t, j, zzms.zzd(t2, j));
                        zzJ(t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzm.zzb(t, t2, j);
                    break;
                case 50:
                    zzlt.zzI(this.zzq, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzP(t2, i2, i)) {
                        zzms.zzs(t, j, zzms.zzf(t2, j));
                        zzK(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzP(t2, i2, i)) {
                        zzms.zzs(t, j, zzms.zzf(t2, j));
                        zzK(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(t, t2, i);
                    break;
            }
        }
        zzlt.zzF(this.zzn, t, t2);
        if (this.zzh) {
            zzlt.zzE(this.zzo, t, t2);
        }
    }
}
