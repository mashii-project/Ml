package com.google.android.gms.internal.auth;

import com.google.android.gms.drive.DriveFile;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* loaded from: classes2.dex */
public final class zzft<T> implements zzgb<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzgz.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfq zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfe zzl;
    private final zzgp<?, ?> zzm;
    private final zzeh<?> zzn;
    private final zzfv zzo;
    private final zzfl zzp;

    /* JADX WARN: Multi-variable type inference failed */
    private zzft(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzfq zzfqVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzfv zzfvVar, zzfe zzfeVar, zzgp<?, ?> zzgpVar, zzeh<?> zzehVar, zzfl zzflVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzh = zzfqVar;
        this.zzi = z2;
        this.zzj = iArr3;
        this.zzk = i3;
        this.zzo = i4;
        this.zzl = zzfvVar;
        this.zzm = zzfeVar;
        this.zzn = zzgpVar;
        this.zzg = i2;
        this.zzp = zzehVar;
    }

    private static Field zzA(Class<?> cls, String str) {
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

    private final void zzB(T t, T t2, int i) {
        long zzv = zzv(i) & 1048575;
        if (zzG(t2, i)) {
            Object zzf = zzgz.zzf(t, zzv);
            Object zzf2 = zzgz.zzf(t2, zzv);
            if (zzf != null && zzf2 != null) {
                zzgz.zzp(t, zzv, zzev.zzg(zzf, zzf2));
                zzD(t, i);
            } else if (zzf2 != null) {
                zzgz.zzp(t, zzv, zzf2);
                zzD(t, i);
            }
        }
    }

    private final void zzC(T t, T t2, int i) {
        int zzv = zzv(i);
        int i2 = this.zzc[i];
        long j = zzv & 1048575;
        if (zzJ(t2, i2, i)) {
            Object zzf = zzJ(t, i2, i) ? zzgz.zzf(t, j) : null;
            Object zzf2 = zzgz.zzf(t2, j);
            if (zzf != null && zzf2 != null) {
                zzgz.zzp(t, j, zzev.zzg(zzf, zzf2));
                zzE(t, i2, i);
            } else if (zzf2 != null) {
                zzgz.zzp(t, j, zzf2);
                zzE(t, i2, i);
            }
        }
    }

    private final void zzD(T t, int i) {
        int zzs = zzs(i);
        long j = 1048575 & zzs;
        if (j == 1048575) {
            return;
        }
        zzgz.zzn(t, j, (1 << (zzs >>> 20)) | zzgz.zzc(t, j));
    }

    private final void zzE(T t, int i, int i2) {
        zzgz.zzn(t, zzs(i2) & 1048575, i);
    }

    private final boolean zzF(T t, T t2, int i) {
        return zzG(t, i) == zzG(t2, i);
    }

    private final boolean zzG(T t, int i) {
        int zzs = zzs(i);
        long j = zzs & 1048575;
        if (j != 1048575) {
            return (zzgz.zzc(t, j) & (1 << (zzs >>> 20))) != 0;
        }
        int zzv = zzv(i);
        long j2 = zzv & 1048575;
        switch (zzu(zzv)) {
            case 0:
                return zzgz.zza(t, j2) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return zzgz.zzb(t, j2) != 0.0f;
            case 2:
                return zzgz.zzd(t, j2) != 0;
            case 3:
                return zzgz.zzd(t, j2) != 0;
            case 4:
                return zzgz.zzc(t, j2) != 0;
            case 5:
                return zzgz.zzd(t, j2) != 0;
            case 6:
                return zzgz.zzc(t, j2) != 0;
            case 7:
                return zzgz.zzt(t, j2);
            case 8:
                Object zzf = zzgz.zzf(t, j2);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzeb) {
                    return !zzeb.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgz.zzf(t, j2) != null;
            case 10:
                return !zzeb.zzb.equals(zzgz.zzf(t, j2));
            case 11:
                return zzgz.zzc(t, j2) != 0;
            case 12:
                return zzgz.zzc(t, j2) != 0;
            case 13:
                return zzgz.zzc(t, j2) != 0;
            case 14:
                return zzgz.zzd(t, j2) != 0;
            case 15:
                return zzgz.zzc(t, j2) != 0;
            case 16:
                return zzgz.zzd(t, j2) != 0;
            case 17:
                return zzgz.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzH(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzG(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzI(Object obj, int i, zzgb zzgbVar) {
        return zzgbVar.zzi(zzgz.zzf(obj, i & 1048575));
    }

    private final boolean zzJ(T t, int i, int i2) {
        return zzgz.zzc(t, (long) (zzs(i2) & 1048575)) == i;
    }

    static zzgq zzc(Object obj) {
        zzeq zzeqVar = (zzeq) obj;
        zzgq zzgqVar = zzeqVar.zzc;
        if (zzgqVar != zzgq.zza()) {
            return zzgqVar;
        }
        zzgq zzc = zzgq.zzc();
        zzeqVar.zzc = zzc;
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzft<T> zzj(Class<T> cls, zzfn zzfnVar, zzfv zzfvVar, zzfe zzfeVar, zzgp<?, ?> zzgpVar, zzeh<?> zzehVar, zzfl zzflVar) {
        if (zzfnVar instanceof zzga) {
            return zzk((zzga) zzfnVar, zzfvVar, zzfeVar, zzgpVar, zzehVar, zzflVar);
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
    static <T> zzft<T> zzk(zzga zzgaVar, zzfv zzfvVar, zzfe zzfeVar, zzgp<?, ?> zzgpVar, zzeh<?> zzehVar, zzfl zzflVar) {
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
        Field zzA;
        char charAt12;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field zzA2;
        Object obj2;
        Field zzA3;
        int i26;
        char charAt13;
        int i27;
        char charAt14;
        int i28;
        char charAt15;
        int i29;
        char charAt16;
        boolean z = zzgaVar.zzc() == 2;
        String zzd = zzgaVar.zzd();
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
        Object[] zze = zzgaVar.zze();
        Class<?> cls2 = zzgaVar.zza().getClass();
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
                        zzA2 = (Field) obj;
                    } else {
                        zzA2 = zzA(cls2, (String) obj);
                        zze[i81] = zzA2;
                    }
                    iArr2 = iArr3;
                    i17 = charAt;
                    int objectFieldOffset2 = (int) unsafe.objectFieldOffset(zzA2);
                    int i82 = i81 + 1;
                    obj2 = zze[i82];
                    if (!(obj2 instanceof Field)) {
                        zzA3 = (Field) obj2;
                    } else {
                        zzA3 = zzA(cls2, (String) obj2);
                        zze[i82] = zzA3;
                    }
                    int objectFieldOffset3 = (int) unsafe.objectFieldOffset(zzA3);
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
                int objectFieldOffset22 = (int) unsafe.objectFieldOffset(zzA2);
                int i822 = i812 + 1;
                obj2 = zze[i822];
                if (!(obj2 instanceof Field)) {
                }
                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(zzA3);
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
                Field zzA4 = zzA(cls2, (String) zze[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i84 = i62 / 3;
                    objArr2[i84 + i84 + 1] = zzA4.getType();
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
                            objectFieldOffset = (int) unsafe.objectFieldOffset(zzA4);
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
                                    zzA = (Field) obj3;
                                } else {
                                    zzA = zzA(cls2, (String) obj3);
                                    zze[i94] = zzA;
                                }
                                cls = cls2;
                                i21 = (int) unsafe.objectFieldOffset(zzA);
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
                    objectFieldOffset = (int) unsafe.objectFieldOffset(zzA4);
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
                objectFieldOffset = (int) unsafe.objectFieldOffset(zzA4);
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
        return new zzft<>(iArr3, objArr2, charAt, i4, zzgaVar.zza(), z, false, iArr, charAt3, i59, zzfvVar, zzfeVar, zzgpVar, zzehVar, zzflVar, null);
    }

    private static <T> int zzl(T t, long j) {
        return ((Integer) zzgz.zzf(t, j)).intValue();
    }

    private final <K, V> int zzm(T t, byte[] bArr, int i, int i2, int i3, long j, zzdp zzdpVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzz = zzz(i3);
        Object object = unsafe.getObject(t, j);
        if (!((zzfk) object).zze()) {
            zzfk<K, V> zzb2 = zzfk.zza().zzb();
            zzfl.zza(zzb2, object);
            unsafe.putObject(t, j, zzb2);
        }
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0023. Please report as an issue. */
    private final int zzn(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzdp zzdpVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzdq.zzn(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzdq.zzb(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzm = zzdq.zzm(bArr, i, zzdpVar);
                    unsafe.putObject(t, j, Long.valueOf(zzdpVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return zzm;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zzj = zzdq.zzj(bArr, i, zzdpVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzdpVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return zzj;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzdq.zzn(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzdq.zzb(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    int zzm2 = zzdq.zzm(bArr, i, zzdpVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzdpVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return zzm2;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int zzj2 = zzdq.zzj(bArr, i, zzdpVar);
                    int i9 = zzdpVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & DriveFile.MODE_WRITE_ONLY) == 0 || zzhd.zzd(bArr, zzj2, zzj2 + i9)) {
                        unsafe.putObject(t, j, new String(bArr, zzj2, i9, zzev.zza));
                        zzj2 += i9;
                    } else {
                        throw zzew.zzb();
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzj2;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int zzd = zzdq.zzd(zzy(i8), bArr, i, i2, zzdpVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzdpVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzev.zzg(object, zzdpVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzd;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    int zza2 = zzdq.zza(bArr, i, zzdpVar);
                    unsafe.putObject(t, j, zzdpVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return zza2;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int zzj3 = zzdq.zzj(bArr, i, zzdpVar);
                    int i10 = zzdpVar.zza;
                    zzet zzx = zzx(i8);
                    if (zzx == null || zzx.zza()) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzc(t).zzf(i3, Long.valueOf(i10));
                    }
                    return zzj3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    int zzj4 = zzdq.zzj(bArr, i, zzdpVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzee.zzb(zzdpVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return zzj4;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    int zzm3 = zzdq.zzm(bArr, i, zzdpVar);
                    unsafe.putObject(t, j, Long.valueOf(zzee.zzc(zzdpVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return zzm3;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    int zzc = zzdq.zzc(zzy(i8), bArr, i, i2, (i3 & (-8)) | 4, zzdpVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzdpVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzev.zzg(object2, zzdpVar.zzc));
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
    private final int zzo(T t, byte[] bArr, int i, int i2, zzdp zzdpVar) throws IOException {
        byte b2;
        int i3;
        int zzq;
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
        zzft<T> zzftVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i14 = i2;
        zzdp zzdpVar2 = zzdpVar;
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
                i3 = zzdq.zzk(b3, bArr2, i22, zzdpVar2);
                b2 = zzdpVar2.zza;
            } else {
                b2 = b3;
                i3 = i22;
            }
            int i23 = b2 >>> 3;
            int i24 = b2 & 7;
            if (i23 > i18) {
                zzq = zzftVar.zzr(i23, i19 / 3);
            } else {
                zzq = zzftVar.zzq(i23);
            }
            int i25 = zzq;
            if (i25 == i15) {
                i4 = i3;
                i5 = i23;
                unsafe = unsafe4;
                i6 = 0;
            } else {
                int i26 = zzftVar.zzc[i25 + 1];
                int zzu = zzu(i26);
                Unsafe unsafe5 = unsafe4;
                long j = i26 & i16;
                if (zzu <= 17) {
                    int i27 = zzftVar.zzc[i25 + 2];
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
                    switch (zzu) {
                        case 0:
                            i7 = i12;
                            i5 = i23;
                            if (i24 != 1) {
                                i4 = i3;
                                unsafe = unsafe2;
                                i6 = i7;
                                break;
                            } else {
                                zzgz.zzl(t2, j, Double.longBitsToDouble(zzdq.zzn(bArr2, i3)));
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
                                zzgz.zzm(t2, j, Float.intBitsToFloat(zzdq.zzb(bArr2, i3)));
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
                                zzm = zzdq.zzm(bArr2, i3, zzdpVar2);
                                unsafe2.putLong(t, j, zzdpVar2.zzb);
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
                                i17 = zzdq.zzj(bArr2, i3, zzdpVar2);
                                unsafe2.putInt(t2, j, zzdpVar2.zza);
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
                                unsafe2.putLong(t, j, zzdq.zzn(bArr2, i3));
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
                                unsafe2.putInt(t2, j, zzdq.zzb(bArr2, i3));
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
                                i17 = zzdq.zzm(bArr2, i3, zzdpVar2);
                                zzgz.zzk(t2, j, zzdpVar2.zzb != 0);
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
                                    i17 = zzdq.zzg(bArr2, i3, zzdpVar2);
                                } else {
                                    i17 = zzdq.zzh(bArr2, i3, zzdpVar2);
                                }
                                unsafe2.putObject(t2, j, zzdpVar2.zzc);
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
                                i17 = zzdq.zzd(zzftVar.zzy(i7), bArr2, i3, i13, zzdpVar2);
                                Object object = unsafe2.getObject(t2, j);
                                if (object == null) {
                                    unsafe2.putObject(t2, j, zzdpVar2.zzc);
                                } else {
                                    unsafe2.putObject(t2, j, zzev.zzg(object, zzdpVar2.zzc));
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
                                i17 = zzdq.zza(bArr2, i3, zzdpVar2);
                                unsafe2.putObject(t2, j, zzdpVar2.zzc);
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
                                i17 = zzdq.zzj(bArr2, i3, zzdpVar2);
                                unsafe2.putInt(t2, j, zzdpVar2.zza);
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
                                i17 = zzdq.zzj(bArr2, i3, zzdpVar2);
                                unsafe2.putInt(t2, j, zzee.zzb(zzdpVar2.zza));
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
                                zzm = zzdq.zzm(bArr2, i3, zzdpVar2);
                                i7 = i12;
                                i5 = i23;
                                unsafe2.putLong(t, j, zzee.zzc(zzdpVar2.zzb));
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
                    if (zzu != 27) {
                        if (zzu <= 49) {
                            int i31 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            i17 = zzp(t, bArr, i3, i2, b2, i5, i24, i7, i26, zzu, j, zzdpVar);
                        } else {
                            i8 = i3;
                            i9 = i20;
                            i10 = i21;
                            unsafe = unsafe2;
                            i6 = i7;
                            if (zzu != 50) {
                                i17 = zzn(t, bArr, i8, i2, b2, i5, i24, i26, zzu, j, i6, zzdpVar);
                            } else if (i24 == 2) {
                                i17 = zzm(t, bArr, i8, i2, i6, j, zzdpVar);
                            }
                        }
                        unsafe4 = unsafe;
                        i16 = 1048575;
                        i15 = -1;
                    } else if (i24 == 2) {
                        zzeu zzeuVar = (zzeu) unsafe2.getObject(t2, j);
                        if (!zzeuVar.zzc()) {
                            int size = zzeuVar.size();
                            zzeuVar = zzeuVar.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(t2, j, zzeuVar);
                        }
                        i17 = zzdq.zze(zzftVar.zzy(i7), b2, bArr, i3, i2, zzeuVar, zzdpVar);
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
            i17 = zzdq.zzi(b2, bArr, i4, i2, zzc(t), zzdpVar);
            zzftVar = this;
            t2 = t;
            bArr2 = bArr;
            i14 = i2;
            zzdpVar2 = zzdpVar;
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
        throw zzew.zzd();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0037. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    private final int zzp(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzdp zzdpVar) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int zzj;
        int i12 = i;
        Unsafe unsafe = zzb;
        zzeu zzeuVar = (zzeu) unsafe.getObject(t, j2);
        if (!zzeuVar.zzc()) {
            int size = zzeuVar.size();
            zzeuVar = zzeuVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzeuVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzef zzefVar = (zzef) zzeuVar;
                    int zzj2 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i13 = zzdpVar.zza + zzj2;
                    while (zzj2 < i13) {
                        zzefVar.zze(Double.longBitsToDouble(zzdq.zzn(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i13) {
                        return zzj2;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 1) {
                    zzef zzefVar2 = (zzef) zzeuVar;
                    zzefVar2.zze(Double.longBitsToDouble(zzdq.zzn(bArr, i)));
                    while (true) {
                        i8 = i12 + 8;
                        if (i8 < i2) {
                            i12 = zzdq.zzj(bArr, i8, zzdpVar);
                            if (i3 == zzdpVar.zza) {
                                zzefVar2.zze(Double.longBitsToDouble(zzdq.zzn(bArr, i12)));
                            }
                        }
                    }
                    return i8;
                }
                return i12;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzem zzemVar = (zzem) zzeuVar;
                    int zzj3 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i14 = zzdpVar.zza + zzj3;
                    while (zzj3 < i14) {
                        zzemVar.zze(Float.intBitsToFloat(zzdq.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i14) {
                        return zzj3;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 5) {
                    zzem zzemVar2 = (zzem) zzeuVar;
                    zzemVar2.zze(Float.intBitsToFloat(zzdq.zzb(bArr, i)));
                    while (true) {
                        i9 = i12 + 4;
                        if (i9 < i2) {
                            i12 = zzdq.zzj(bArr, i9, zzdpVar);
                            if (i3 == zzdpVar.zza) {
                                zzemVar2.zze(Float.intBitsToFloat(zzdq.zzb(bArr, i12)));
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
                    zzff zzffVar = (zzff) zzeuVar;
                    int zzj4 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i15 = zzdpVar.zza + zzj4;
                    while (zzj4 < i15) {
                        zzj4 = zzdq.zzm(bArr, zzj4, zzdpVar);
                        zzffVar.zze(zzdpVar.zzb);
                    }
                    if (zzj4 == i15) {
                        return zzj4;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzff zzffVar2 = (zzff) zzeuVar;
                    int zzm = zzdq.zzm(bArr, i12, zzdpVar);
                    zzffVar2.zze(zzdpVar.zzb);
                    while (zzm < i2) {
                        int zzj5 = zzdq.zzj(bArr, zzm, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return zzm;
                        }
                        zzm = zzdq.zzm(bArr, zzj5, zzdpVar);
                        zzffVar2.zze(zzdpVar.zzb);
                    }
                    return zzm;
                }
                return i12;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzdq.zzf(bArr, i12, zzeuVar, zzdpVar);
                }
                if (i5 == 0) {
                    return zzdq.zzl(i3, bArr, i, i2, zzeuVar, zzdpVar);
                }
                return i12;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzff zzffVar3 = (zzff) zzeuVar;
                    int zzj6 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i16 = zzdpVar.zza + zzj6;
                    while (zzj6 < i16) {
                        zzffVar3.zze(zzdq.zzn(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i16) {
                        return zzj6;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 1) {
                    zzff zzffVar4 = (zzff) zzeuVar;
                    zzffVar4.zze(zzdq.zzn(bArr, i));
                    while (true) {
                        i10 = i12 + 8;
                        if (i10 < i2) {
                            i12 = zzdq.zzj(bArr, i10, zzdpVar);
                            if (i3 == zzdpVar.zza) {
                                zzffVar4.zze(zzdq.zzn(bArr, i12));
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
                    zzer zzerVar = (zzer) zzeuVar;
                    int zzj7 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i17 = zzdpVar.zza + zzj7;
                    while (zzj7 < i17) {
                        zzerVar.zze(zzdq.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i17) {
                        return zzj7;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 5) {
                    zzer zzerVar2 = (zzer) zzeuVar;
                    zzerVar2.zze(zzdq.zzb(bArr, i));
                    while (true) {
                        i11 = i12 + 4;
                        if (i11 < i2) {
                            i12 = zzdq.zzj(bArr, i11, zzdpVar);
                            if (i3 == zzdpVar.zza) {
                                zzerVar2.zze(zzdq.zzb(bArr, i12));
                            }
                        }
                    }
                    return i11;
                }
                return i12;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzdr zzdrVar = (zzdr) zzeuVar;
                    zzj = zzdq.zzj(bArr, i12, zzdpVar);
                    int i18 = zzdpVar.zza + zzj;
                    while (zzj < i18) {
                        zzj = zzdq.zzm(bArr, zzj, zzdpVar);
                        zzdrVar.zze(zzdpVar.zzb != 0);
                    }
                    if (zzj != i18) {
                        throw zzew.zzf();
                    }
                    return zzj;
                }
                if (i5 == 0) {
                    zzdr zzdrVar2 = (zzdr) zzeuVar;
                    int zzm2 = zzdq.zzm(bArr, i12, zzdpVar);
                    zzdrVar2.zze(zzdpVar.zzb != 0);
                    while (zzm2 < i2) {
                        int zzj8 = zzdq.zzj(bArr, zzm2, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzdq.zzm(bArr, zzj8, zzdpVar);
                        zzdrVar2.zze(zzdpVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i12;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        i12 = zzdq.zzj(bArr, i12, zzdpVar);
                        int i19 = zzdpVar.zza;
                        if (i19 < 0) {
                            throw zzew.zzc();
                        }
                        if (i19 == 0) {
                            zzeuVar.add("");
                        } else {
                            int i20 = i12 + i19;
                            if (!zzhd.zzd(bArr, i12, i20)) {
                                throw zzew.zzb();
                            }
                            zzeuVar.add(new String(bArr, i12, i19, zzev.zza));
                            i12 = i20;
                        }
                        while (i12 < i2) {
                            int zzj9 = zzdq.zzj(bArr, i12, zzdpVar);
                            if (i3 == zzdpVar.zza) {
                                i12 = zzdq.zzj(bArr, zzj9, zzdpVar);
                                int i21 = zzdpVar.zza;
                                if (i21 < 0) {
                                    throw zzew.zzc();
                                }
                                if (i21 == 0) {
                                    zzeuVar.add("");
                                } else {
                                    int i22 = i12 + i21;
                                    if (zzhd.zzd(bArr, i12, i22)) {
                                        zzeuVar.add(new String(bArr, i12, i21, zzev.zza));
                                        i12 = i22;
                                    } else {
                                        throw zzew.zzb();
                                    }
                                }
                            }
                        }
                    } else {
                        i12 = zzdq.zzj(bArr, i12, zzdpVar);
                        int i23 = zzdpVar.zza;
                        if (i23 < 0) {
                            throw zzew.zzc();
                        }
                        if (i23 == 0) {
                            zzeuVar.add("");
                        } else {
                            zzeuVar.add(new String(bArr, i12, i23, zzev.zza));
                            i12 += i23;
                        }
                        while (i12 < i2) {
                            int zzj10 = zzdq.zzj(bArr, i12, zzdpVar);
                            if (i3 == zzdpVar.zza) {
                                i12 = zzdq.zzj(bArr, zzj10, zzdpVar);
                                int i24 = zzdpVar.zza;
                                if (i24 < 0) {
                                    throw zzew.zzc();
                                }
                                if (i24 == 0) {
                                    zzeuVar.add("");
                                } else {
                                    zzeuVar.add(new String(bArr, i12, i24, zzev.zza));
                                    i12 += i24;
                                }
                            }
                        }
                    }
                }
                return i12;
            case 27:
                if (i5 == 2) {
                    return zzdq.zze(zzy(i6), i3, bArr, i, i2, zzeuVar, zzdpVar);
                }
                return i12;
            case 28:
                if (i5 == 2) {
                    int zzj11 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i25 = zzdpVar.zza;
                    if (i25 < 0) {
                        throw zzew.zzc();
                    }
                    if (i25 > bArr.length - zzj11) {
                        throw zzew.zzf();
                    }
                    if (i25 == 0) {
                        zzeuVar.add(zzeb.zzb);
                    } else {
                        zzeuVar.add(zzeb.zzk(bArr, zzj11, i25));
                        zzj11 += i25;
                    }
                    while (zzj11 < i2) {
                        int zzj12 = zzdq.zzj(bArr, zzj11, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return zzj11;
                        }
                        zzj11 = zzdq.zzj(bArr, zzj12, zzdpVar);
                        int i26 = zzdpVar.zza;
                        if (i26 >= 0) {
                            if (i26 > bArr.length - zzj11) {
                                throw zzew.zzf();
                            }
                            if (i26 == 0) {
                                zzeuVar.add(zzeb.zzb);
                            } else {
                                zzeuVar.add(zzeb.zzk(bArr, zzj11, i26));
                                zzj11 += i26;
                            }
                        } else {
                            throw zzew.zzc();
                        }
                    }
                    return zzj11;
                }
                return i12;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        zzj = zzdq.zzl(i3, bArr, i, i2, zzeuVar, zzdpVar);
                    }
                    return i12;
                }
                zzj = zzdq.zzf(bArr, i12, zzeuVar, zzdpVar);
                zzeq zzeqVar = (zzeq) t;
                zzgq zzgqVar = zzeqVar.zzc;
                if (zzgqVar == zzgq.zza()) {
                    zzgqVar = null;
                }
                Object zzd = zzgd.zzd(i4, zzeuVar, zzx(i6), zzgqVar, this.zzm);
                if (zzd != null) {
                    zzeqVar.zzc = (zzgq) zzd;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzer zzerVar3 = (zzer) zzeuVar;
                    int zzj13 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i27 = zzdpVar.zza + zzj13;
                    while (zzj13 < i27) {
                        zzj13 = zzdq.zzj(bArr, zzj13, zzdpVar);
                        zzerVar3.zze(zzee.zzb(zzdpVar.zza));
                    }
                    if (zzj13 == i27) {
                        return zzj13;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzer zzerVar4 = (zzer) zzeuVar;
                    int zzj14 = zzdq.zzj(bArr, i12, zzdpVar);
                    zzerVar4.zze(zzee.zzb(zzdpVar.zza));
                    while (zzj14 < i2) {
                        int zzj15 = zzdq.zzj(bArr, zzj14, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return zzj14;
                        }
                        zzj14 = zzdq.zzj(bArr, zzj15, zzdpVar);
                        zzerVar4.zze(zzee.zzb(zzdpVar.zza));
                    }
                    return zzj14;
                }
                return i12;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzff zzffVar5 = (zzff) zzeuVar;
                    int zzj16 = zzdq.zzj(bArr, i12, zzdpVar);
                    int i28 = zzdpVar.zza + zzj16;
                    while (zzj16 < i28) {
                        zzj16 = zzdq.zzm(bArr, zzj16, zzdpVar);
                        zzffVar5.zze(zzee.zzc(zzdpVar.zzb));
                    }
                    if (zzj16 == i28) {
                        return zzj16;
                    }
                    throw zzew.zzf();
                }
                if (i5 == 0) {
                    zzff zzffVar6 = (zzff) zzeuVar;
                    int zzm3 = zzdq.zzm(bArr, i12, zzdpVar);
                    zzffVar6.zze(zzee.zzc(zzdpVar.zzb));
                    while (zzm3 < i2) {
                        int zzj17 = zzdq.zzj(bArr, zzm3, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzdq.zzm(bArr, zzj17, zzdpVar);
                        zzffVar6.zze(zzee.zzc(zzdpVar.zzb));
                    }
                    return zzm3;
                }
                return i12;
            default:
                if (i5 == 3) {
                    zzgb zzy = zzy(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int zzc = zzdq.zzc(zzy, bArr, i, i2, i29, zzdpVar);
                    zzeuVar.add(zzdpVar.zzc);
                    while (zzc < i2) {
                        int zzj18 = zzdq.zzj(bArr, zzc, zzdpVar);
                        if (i3 != zzdpVar.zza) {
                            return zzc;
                        }
                        zzc = zzdq.zzc(zzy, bArr, zzj18, i2, i29, zzdpVar);
                        zzeuVar.add(zzdpVar.zzc);
                    }
                    return zzc;
                }
                return i12;
        }
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzt(i, 0);
    }

    private final int zzr(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzt(i, i2);
    }

    private final int zzs(int i) {
        return this.zzc[i + 2];
    }

    private final int zzt(int i, int i2) {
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

    private static int zzu(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzv(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzw(T t, long j) {
        return ((Long) zzgz.zzf(t, j)).longValue();
    }

    private final zzet zzx(int i) {
        int i2 = i / 3;
        return (zzet) this.zzd[i2 + i2 + 1];
    }

    private final zzgb zzy(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgb zzgbVar = (zzgb) this.zzd[i3];
        if (zzgbVar != null) {
            return zzgbVar;
        }
        zzgb<T> zzb2 = zzfy.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001a. Please report as an issue. */
    @Override // com.google.android.gms.internal.auth.zzgb
    public final int zza(T t) {
        int i;
        int zzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int zzv = zzv(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & zzv;
            int i5 = 37;
            switch (zzu(zzv)) {
                case 0:
                    i = i2 * 53;
                    zzc = zzev.zzc(Double.doubleToLongBits(zzgz.zza(t, j)));
                    i2 = i + zzc;
                    break;
                case 1:
                    i = i2 * 53;
                    zzc = Float.floatToIntBits(zzgz.zzb(t, j));
                    i2 = i + zzc;
                    break;
                case 2:
                    i = i2 * 53;
                    zzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 3:
                    i = i2 * 53;
                    zzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 4:
                    i = i2 * 53;
                    zzc = zzgz.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 5:
                    i = i2 * 53;
                    zzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 6:
                    i = i2 * 53;
                    zzc = zzgz.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 7:
                    i = i2 * 53;
                    zzc = zzev.zza(zzgz.zzt(t, j));
                    i2 = i + zzc;
                    break;
                case 8:
                    i = i2 * 53;
                    zzc = ((String) zzgz.zzf(t, j)).hashCode();
                    i2 = i + zzc;
                    break;
                case 9:
                    Object zzf = zzgz.zzf(t, j);
                    if (zzf != null) {
                        i5 = zzf.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    zzc = zzgz.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 11:
                    i = i2 * 53;
                    zzc = zzgz.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 12:
                    i = i2 * 53;
                    zzc = zzgz.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 13:
                    i = i2 * 53;
                    zzc = zzgz.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 14:
                    i = i2 * 53;
                    zzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 15:
                    i = i2 * 53;
                    zzc = zzgz.zzc(t, j);
                    i2 = i + zzc;
                    break;
                case 16:
                    i = i2 * 53;
                    zzc = zzev.zzc(zzgz.zzd(t, j));
                    i2 = i + zzc;
                    break;
                case 17:
                    Object zzf2 = zzgz.zzf(t, j);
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
                    zzc = zzgz.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 50:
                    i = i2 * 53;
                    zzc = zzgz.zzf(t, j).hashCode();
                    i2 = i + zzc;
                    break;
                case 51:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zzc(Double.doubleToLongBits(((Double) zzgz.zzf(t, j)).doubleValue()));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = Float.floatToIntBits(((Float) zzgz.zzf(t, j)).floatValue());
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zzc(zzw(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zzc(zzw(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzl(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zzc(zzw(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzl(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zza(((Boolean) zzgz.zzf(t, j)).booleanValue());
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = ((String) zzgz.zzf(t, j)).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzgz.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzgz.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzl(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzl(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzl(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zzc(zzw(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzl(t, j);
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzev.zzc(zzw(t, j));
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzJ(t, i4, i3)) {
                        i = i2 * 53;
                        zzc = zzgz.zzf(t, j).hashCode();
                        i2 = i + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return (i2 * 53) + this.zzm.zza(t).hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0322, code lost:
    
        if (r0 != r2) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0324, code lost:
    
        r15 = r28;
        r14 = r29;
        r12 = r30;
        r13 = r32;
        r11 = r33;
        r9 = r34;
        r1 = r18;
        r2 = r19;
        r3 = r20;
        r5 = r22;
        r6 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x033c, code lost:
    
        r7 = r33;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0366, code lost:
    
        if (r0 != r15) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0388, code lost:
    
        if (r0 != r15) goto L111;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0089. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzb(T t, byte[] bArr, int i, int i2, int i3, zzdp zzdpVar) throws IOException {
        Unsafe unsafe;
        int i4;
        T t2;
        int i5;
        int zzq;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int zzm;
        zzft<T> zzftVar = this;
        T t3 = t;
        byte[] bArr2 = bArr;
        int i18 = i2;
        int i19 = i3;
        zzdp zzdpVar2 = zzdpVar;
        Unsafe unsafe2 = zzb;
        int i20 = i;
        int i21 = 0;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        while (true) {
            if (i20 < i18) {
                int i26 = i20 + 1;
                byte b2 = bArr2[i20];
                if (b2 < 0) {
                    int zzk = zzdq.zzk(b2, bArr2, i26, zzdpVar2);
                    i5 = zzdpVar2.zza;
                    i26 = zzk;
                } else {
                    i5 = b2;
                }
                int i27 = i5 >>> 3;
                int i28 = i5 & 7;
                if (i27 > i22) {
                    zzq = zzftVar.zzr(i27, i23 / 3);
                } else {
                    zzq = zzftVar.zzq(i27);
                }
                if (zzq == -1) {
                    i6 = i27;
                    i7 = i26;
                    i8 = i5;
                    i9 = i24;
                    unsafe = unsafe2;
                    i4 = i19;
                    i10 = 0;
                } else {
                    int i29 = zzftVar.zzc[zzq + 1];
                    int zzu = zzu(i29);
                    i6 = i27;
                    int i30 = i5;
                    long j = i29 & 1048575;
                    if (zzu <= 17) {
                        int i31 = zzftVar.zzc[zzq + 2];
                        int i32 = 1 << (i31 >>> 20);
                        int i33 = i31 & 1048575;
                        if (i33 != i25) {
                            if (i25 != 1048575) {
                                unsafe2.putInt(t3, i25, i24);
                            }
                            i24 = unsafe2.getInt(t3, i33);
                            i14 = i33;
                        } else {
                            i14 = i25;
                        }
                        int i34 = i24;
                        switch (zzu) {
                            case 0:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                i7 = i26;
                                if (i28 == 1) {
                                    zzgz.zzl(t3, j, Double.longBitsToDouble(zzdq.zzn(bArr2, i7)));
                                    i20 = i7 + 8;
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                i7 = i26;
                                if (i28 == 5) {
                                    zzgz.zzm(t3, j, Float.intBitsToFloat(zzdq.zzb(bArr2, i7)));
                                    i20 = i7 + 4;
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                i7 = i26;
                                if (i28 == 0) {
                                    zzm = zzdq.zzm(bArr2, i7, zzdpVar2);
                                    unsafe2.putLong(t, j, zzdpVar2.zzb);
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i20 = zzm;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                i7 = i26;
                                if (i28 == 0) {
                                    i20 = zzdq.zzj(bArr2, i7, zzdpVar2);
                                    unsafe2.putInt(t3, j, zzdpVar2.zza);
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 1) {
                                    unsafe2.putLong(t, j, zzdq.zzn(bArr2, i26));
                                    i20 = i26 + 8;
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 5) {
                                    unsafe2.putInt(t3, j, zzdq.zzb(bArr2, i26));
                                    i20 = i26 + 4;
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 0) {
                                    i20 = zzdq.zzm(bArr2, i26, zzdpVar2);
                                    zzgz.zzk(t3, j, zzdpVar2.zzb != 0);
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 2) {
                                    if ((i29 & DriveFile.MODE_WRITE_ONLY) == 0) {
                                        i20 = zzdq.zzg(bArr2, i26, zzdpVar2);
                                    } else {
                                        i20 = zzdq.zzh(bArr2, i26, zzdpVar2);
                                    }
                                    unsafe2.putObject(t3, j, zzdpVar2.zzc);
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 9:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 2) {
                                    i20 = zzdq.zzd(zzftVar.zzy(i15), bArr2, i26, i18, zzdpVar2);
                                    if ((i34 & i32) == 0) {
                                        unsafe2.putObject(t3, j, zzdpVar2.zzc);
                                    } else {
                                        unsafe2.putObject(t3, j, zzev.zzg(unsafe2.getObject(t3, j), zzdpVar2.zzc));
                                    }
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 10:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 2) {
                                    i20 = zzdq.zza(bArr2, i26, zzdpVar2);
                                    unsafe2.putObject(t3, j, zzdpVar2.zzc);
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 12:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 != 0) {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                } else {
                                    i20 = zzdq.zzj(bArr2, i26, zzdpVar2);
                                    int i35 = zzdpVar2.zza;
                                    zzet zzx = zzftVar.zzx(i15);
                                    if (zzx == null || zzx.zza()) {
                                        unsafe2.putInt(t3, j, i35);
                                        i24 = i34 | i32;
                                        i25 = i16;
                                        i23 = i15;
                                        i21 = i17;
                                        i22 = i6;
                                        i19 = i3;
                                        break;
                                    } else {
                                        zzc(t).zzf(i17, Long.valueOf(i35));
                                        i24 = i34;
                                        i23 = i15;
                                        i21 = i17;
                                        i22 = i6;
                                        i25 = i16;
                                        i19 = i3;
                                    }
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                if (i28 == 0) {
                                    i20 = zzdq.zzj(bArr2, i26, zzdpVar2);
                                    unsafe2.putInt(t3, j, zzee.zzb(zzdpVar2.zza));
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            case 16:
                                if (i28 == 0) {
                                    bArr2 = bArr;
                                    zzm = zzdq.zzm(bArr2, i26, zzdpVar2);
                                    i15 = zzq;
                                    i16 = i14;
                                    i17 = i30;
                                    unsafe2.putLong(t, j, zzee.zzc(zzdpVar2.zzb));
                                    i24 = i34 | i32;
                                    i25 = i16;
                                    i20 = zzm;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i15 = zzq;
                                    i16 = i14;
                                    i17 = i30;
                                    i7 = i26;
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                            default:
                                i15 = zzq;
                                i16 = i14;
                                i17 = i30;
                                i7 = i26;
                                if (i28 == 3) {
                                    i20 = zzdq.zzc(zzftVar.zzy(i15), bArr, i7, i2, (i6 << 3) | 4, zzdpVar);
                                    if ((i34 & i32) == 0) {
                                        unsafe2.putObject(t3, j, zzdpVar2.zzc);
                                    } else {
                                        unsafe2.putObject(t3, j, zzev.zzg(unsafe2.getObject(t3, j), zzdpVar2.zzc));
                                    }
                                    i24 = i34 | i32;
                                    bArr2 = bArr;
                                    i25 = i16;
                                    i18 = i2;
                                    i23 = i15;
                                    i21 = i17;
                                    i22 = i6;
                                    i19 = i3;
                                    break;
                                } else {
                                    i4 = i3;
                                    i9 = i34;
                                    i10 = i15;
                                    unsafe = unsafe2;
                                    i8 = i17;
                                    i25 = i16;
                                    break;
                                }
                        }
                    } else {
                        int i36 = zzq;
                        int i37 = i26;
                        if (zzu != 27) {
                            i10 = i36;
                            i9 = i24;
                            i11 = i25;
                            if (zzu <= 49) {
                                unsafe = unsafe2;
                                i13 = i30;
                                i20 = zzp(t, bArr, i37, i2, i30, i6, i28, i10, i29, zzu, j, zzdpVar);
                            } else {
                                i12 = i37;
                                unsafe = unsafe2;
                                i13 = i30;
                                if (zzu != 50) {
                                    i20 = zzn(t, bArr, i12, i2, i13, i6, i28, i29, zzu, j, i10, zzdpVar);
                                } else if (i28 == 2) {
                                    i20 = zzm(t, bArr, i12, i2, i10, j, zzdpVar);
                                }
                            }
                        } else if (i28 == 2) {
                            zzeu zzeuVar = (zzeu) unsafe2.getObject(t3, j);
                            if (!zzeuVar.zzc()) {
                                int size = zzeuVar.size();
                                zzeuVar = zzeuVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(t3, j, zzeuVar);
                            }
                            i21 = i30;
                            i20 = zzdq.zze(zzftVar.zzy(i36), i21, bArr, i37, i2, zzeuVar, zzdpVar);
                            bArr2 = bArr;
                            i18 = i2;
                            i22 = i6;
                            i23 = i36;
                            i24 = i24;
                            i25 = i25;
                            i19 = i3;
                        } else {
                            i10 = i36;
                            i9 = i24;
                            i11 = i25;
                            i12 = i37;
                            unsafe = unsafe2;
                            i13 = i30;
                        }
                        i4 = i3;
                        i7 = i12;
                        i8 = i13;
                        i25 = i11;
                    }
                }
                if (i8 != i4 || i4 == 0) {
                    i20 = zzdq.zzi(i8, bArr, i7, i2, zzc(t), zzdpVar);
                    zzftVar = this;
                    t3 = t;
                    bArr2 = bArr;
                    i18 = i2;
                    zzdpVar2 = zzdpVar;
                    i19 = i4;
                    i21 = i8;
                    i22 = i6;
                    i23 = i10;
                    i24 = i9;
                    unsafe2 = unsafe;
                } else {
                    i20 = i7;
                    i21 = i8;
                    i24 = i9;
                }
            } else {
                unsafe = unsafe2;
                i4 = i19;
            }
        }
        if (i25 != 1048575) {
            long j2 = i25;
            t2 = t;
            unsafe.putInt(t2, j2, i24);
        } else {
            t2 = t;
        }
        for (int i38 = this.zzj; i38 < this.zzk; i38++) {
            int i39 = this.zzi[i38];
            int i40 = this.zzc[i39];
            Object zzf = zzgz.zzf(t2, zzv(i39) & 1048575);
            if (zzf != null && zzx(i39) != null) {
                throw null;
            }
        }
        if (i4 == 0) {
            if (i20 != i2) {
                throw zzew.zzd();
            }
        } else if (i20 > i2 || i21 != i4) {
            throw zzew.zzd();
        }
        return i20;
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final T zzd() {
        return (T) ((zzeq) this.zzg).zzj(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final void zze(T t) {
        int i;
        int i2 = this.zzj;
        while (true) {
            i = this.zzk;
            if (i2 >= i) {
                break;
            }
            long zzv = zzv(this.zzi[i2]) & 1048575;
            Object zzf = zzgz.zzf(t, zzv);
            if (zzf != null) {
                ((zzfk) zzf).zzc();
                zzgz.zzp(t, zzv, zzf);
            }
            i2++;
        }
        int length = this.zzi.length;
        while (i < length) {
            this.zzl.zza(t, this.zzi[i]);
            i++;
        }
        this.zzm.zze(t);
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final void zzg(T t, byte[] bArr, int i, int i2, zzdp zzdpVar) throws IOException {
        if (this.zzh) {
            zzo(t, bArr, i, i2, zzdpVar);
        } else {
            zzb(t, bArr, i, i2, 0, zzdpVar);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.zzgb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzh(T t, T t2) {
        int i;
        boolean zzh;
        int length = this.zzc.length;
        while (i < length) {
            int zzv = zzv(i);
            long j = zzv & 1048575;
            switch (zzu(zzv)) {
                case 0:
                    i = (zzF(t, t2, i) && Double.doubleToLongBits(zzgz.zza(t, j)) == Double.doubleToLongBits(zzgz.zza(t2, j))) ? i + 3 : 0;
                    return false;
                case 1:
                    if (zzF(t, t2, i) && Float.floatToIntBits(zzgz.zzb(t, j)) == Float.floatToIntBits(zzgz.zzb(t2, j))) {
                    }
                    return false;
                case 2:
                    if (zzF(t, t2, i) && zzgz.zzd(t, j) == zzgz.zzd(t2, j)) {
                    }
                    return false;
                case 3:
                    if (zzF(t, t2, i) && zzgz.zzd(t, j) == zzgz.zzd(t2, j)) {
                    }
                    return false;
                case 4:
                    if (zzF(t, t2, i) && zzgz.zzc(t, j) == zzgz.zzc(t2, j)) {
                    }
                    return false;
                case 5:
                    if (zzF(t, t2, i) && zzgz.zzd(t, j) == zzgz.zzd(t2, j)) {
                    }
                    return false;
                case 6:
                    if (zzF(t, t2, i) && zzgz.zzc(t, j) == zzgz.zzc(t2, j)) {
                    }
                    return false;
                case 7:
                    if (zzF(t, t2, i) && zzgz.zzt(t, j) == zzgz.zzt(t2, j)) {
                    }
                    return false;
                case 8:
                    if (zzF(t, t2, i) && zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                    }
                    return false;
                case 9:
                    if (zzF(t, t2, i) && zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                    }
                    return false;
                case 10:
                    if (zzF(t, t2, i) && zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                    }
                    return false;
                case 11:
                    if (zzF(t, t2, i) && zzgz.zzc(t, j) == zzgz.zzc(t2, j)) {
                    }
                    return false;
                case 12:
                    if (zzF(t, t2, i) && zzgz.zzc(t, j) == zzgz.zzc(t2, j)) {
                    }
                    return false;
                case 13:
                    if (zzF(t, t2, i) && zzgz.zzc(t, j) == zzgz.zzc(t2, j)) {
                    }
                    return false;
                case 14:
                    if (zzF(t, t2, i) && zzgz.zzd(t, j) == zzgz.zzd(t2, j)) {
                    }
                    return false;
                case 15:
                    if (zzF(t, t2, i) && zzgz.zzc(t, j) == zzgz.zzc(t2, j)) {
                    }
                    return false;
                case 16:
                    if (zzF(t, t2, i) && zzgz.zzd(t, j) == zzgz.zzd(t2, j)) {
                    }
                    return false;
                case 17:
                    if (zzF(t, t2, i) && zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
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
                    zzh = zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j));
                    if (zzh) {
                        return false;
                    }
                case 50:
                    zzh = zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j));
                    if (zzh) {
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
                    long zzs = zzs(i) & 1048575;
                    if (zzgz.zzc(t, zzs) == zzgz.zzc(t2, zzs) && zzgd.zzh(zzgz.zzf(t, j), zzgz.zzf(t2, j))) {
                    }
                    return false;
                default:
            }
        }
        return this.zzm.zza(t).equals(this.zzm.zza(t2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzgb
    public final boolean zzi(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzj) {
            int i6 = this.zzi[i5];
            int i7 = this.zzc[i6];
            int zzv = zzv(i6);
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
            if ((268435456 & zzv) != 0 && !zzH(t, i6, i, i2, i10)) {
                return false;
            }
            int zzu = zzu(zzv);
            if (zzu != 9 && zzu != 17) {
                if (zzu != 27) {
                    if (zzu == 60 || zzu == 68) {
                        if (zzJ(t, i7, i6) && !zzI(t, zzv, zzy(i6))) {
                            return false;
                        }
                    } else if (zzu != 49) {
                        if (zzu == 50 && !((zzfk) zzgz.zzf(t, zzv & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzgz.zzf(t, zzv & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgb zzy = zzy(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzy.zzi(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (zzH(t, i6, i, i2, i10) && !zzI(t, zzv, zzy(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgb
    public final void zzf(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzv = zzv(i);
            long j = 1048575 & zzv;
            int i2 = this.zzc[i];
            switch (zzu(zzv)) {
                case 0:
                    if (zzG(t2, i)) {
                        zzgz.zzl(t, j, zzgz.zza(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzG(t2, i)) {
                        zzgz.zzm(t, j, zzgz.zzb(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzG(t2, i)) {
                        zzgz.zzk(t, j, zzgz.zzt(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzG(t2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzB(t, t2, i);
                    break;
                case 10:
                    if (zzG(t2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzG(t2, i)) {
                        zzgz.zzn(t, j, zzgz.zzc(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzG(t2, i)) {
                        zzgz.zzo(t, j, zzgz.zzd(t2, j));
                        zzD(t, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzB(t, t2, i);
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
                    this.zzl.zzb(t, t2, j);
                    break;
                case 50:
                    zzgd.zzi(this.zzp, t, t2, j);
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
                    if (zzJ(t2, i2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzE(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzC(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzJ(t2, i2, i)) {
                        zzgz.zzp(t, j, zzgz.zzf(t2, j));
                        zzE(t, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzC(t, t2, i);
                    break;
            }
        }
        zzgd.zzf(this.zzm, t, t2);
    }
}
