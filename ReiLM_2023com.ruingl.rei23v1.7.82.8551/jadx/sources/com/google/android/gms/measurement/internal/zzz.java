package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzoh;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@19.0.2 */
/* loaded from: classes2.dex */
public final class zzz extends zzki {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzt> zzc;
    private Long zzd;
    private Long zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzz(zzks zzksVar) {
        super(zzksVar);
    }

    private final zzt zzd(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzt zztVar = new zzt(this, this.zza, null);
        this.zzc.put(num, zztVar);
        return zztVar;
    }

    private final boolean zzf(int i, int i2) {
        zzt zztVar = this.zzc.get(Integer.valueOf(i));
        if (zztVar == null) {
            return false;
        }
        return zzt.zzb(zztVar).get(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(16:(6:19|20|21|22|23|(21:(7:25|26|27|28|(1:30)(3:488|(1:490)(1:492)|491)|31|(1:34)(1:33))|(1:36)|37|38|39|40|41|42|(3:44|(1:46)|47)(4:452|(6:453|454|455|456|457|(1:460)(1:459))|(1:462)|463)|48|(5:286|(3:288|(7:290|291|292|293|294|(1:346)|(3:296|(1:298)|299))|360)(1:451)|361|(10:364|(3:368|(4:371|(5:373|374|(1:376)(1:380)|377|378)(1:381)|379|369)|382)|383|(3:387|(4:390|(3:395|396|397)|398|388)|401)|402|(3:404|(6:407|(2:409|(3:411|412|413))(1:416)|414|415|413|405)|417)|418|(3:427|(8:430|(1:432)|433|(1:435)|436|(3:438|439|440)(1:442)|441|428)|443)|444|362)|450)|50|51|(3:176|(4:179|(9:181|(1:183)(1:283)|184|(13:186|187|188|189|190|191|192|193|194|195|196|(3:(9:198|199|200|201|202|(3:204|205|206)(1:252)|207|208|(1:211)(1:210))|(1:213)|214)(2:259|260)|215)(1:282)|216|(4:219|(3:237|238|239)(6:221|222|(2:223|(2:225|(1:227)(2:228|229))(2:235|236))|(1:231)|232|233)|234|217)|240|241|242)(1:284)|243|177)|285)|53|54|(3:56|(6:59|(10:61|62|63|64|65|(2:134|135)|(9:67|68|69|70|71|72|(1:74)|75|76)|(1:80)|81|82)(1:151)|83|(2:84|(2:86|(3:120|121|122)(8:88|(2:89|(4:91|(3:93|(1:95)(1:97)|96)|98|(1:1)(2:102|(1:104)(2:105|106)))(1:119))|113|(1:115)(1:117)|116|108|109|110))(0))|123|57)|152)|153|(9:156|157|158|159|160|161|(2:163|164)(1:166)|165|154)|174|175)(1:496))|41|42|(0)(0)|48|(0)|50|51|(0)|53|54|(0)|153|(1:154)|174|175) */
    /* JADX WARN: Can't wrap try/catch for region: R(26:1|(2:2|(2:4|(2:6|7)(1:512))(2:513|514))|8|(3:10|11|12)|16|(6:19|20|21|22|23|(21:(7:25|26|27|28|(1:30)(3:488|(1:490)(1:492)|491)|31|(1:34)(1:33))|(1:36)|37|38|39|40|41|42|(3:44|(1:46)|47)(4:452|(6:453|454|455|456|457|(1:460)(1:459))|(1:462)|463)|48|(5:286|(3:288|(7:290|291|292|293|294|(1:346)|(3:296|(1:298)|299))|360)(1:451)|361|(10:364|(3:368|(4:371|(5:373|374|(1:376)(1:380)|377|378)(1:381)|379|369)|382)|383|(3:387|(4:390|(3:395|396|397)|398|388)|401)|402|(3:404|(6:407|(2:409|(3:411|412|413))(1:416)|414|415|413|405)|417)|418|(3:427|(8:430|(1:432)|433|(1:435)|436|(3:438|439|440)(1:442)|441|428)|443)|444|362)|450)|50|51|(3:176|(4:179|(9:181|(1:183)(1:283)|184|(13:186|187|188|189|190|191|192|193|194|195|196|(3:(9:198|199|200|201|202|(3:204|205|206)(1:252)|207|208|(1:211)(1:210))|(1:213)|214)(2:259|260)|215)(1:282)|216|(4:219|(3:237|238|239)(6:221|222|(2:223|(2:225|(1:227)(2:228|229))(2:235|236))|(1:231)|232|233)|234|217)|240|241|242)(1:284)|243|177)|285)|53|54|(3:56|(6:59|(10:61|62|63|64|65|(2:134|135)|(9:67|68|69|70|71|72|(1:74)|75|76)|(1:80)|81|82)(1:151)|83|(2:84|(2:86|(3:120|121|122)(8:88|(2:89|(4:91|(3:93|(1:95)(1:97)|96)|98|(1:1)(2:102|(1:104)(2:105|106)))(1:119))|113|(1:115)(1:117)|116|108|109|110))(0))|123|57)|152)|153|(9:156|157|158|159|160|161|(2:163|164)(1:166)|165|154)|174|175)(1:496))|511|38|39|40|41|42|(0)(0)|48|(0)|50|51|(0)|53|54|(0)|153|(1:154)|174|175|(5:(0)|(0)|(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0a1a, code lost:
    
        if (r8 != false) goto L476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x08fb, code lost:
    
        if (r9 == null) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x08d7, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x08d5, code lost:
    
        if (r9 != null) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0753, code lost:
    
        if (r4 != null) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x071f, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x071d, code lost:
    
        if (r4 != null) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x02d9, code lost:
    
        if (r5 != null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x02db, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x030b, code lost:
    
        r1 = r13.keySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0317, code lost:
    
        if (r1.hasNext() == false) goto L500;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0319, code lost:
    
        r4 = ((java.lang.Integer) r1.next()).intValue();
        r5 = java.lang.Integer.valueOf(r4);
        r6 = (com.google.android.gms.internal.measurement.zzgd) r13.get(r5);
        r7 = (java.util.List) r0.get(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0333, code lost:
    
        if (r7 == null) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0339, code lost:
    
        if (r7.isEmpty() == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x033d, code lost:
    
        r17 = r0;
        r0 = r64.zzf.zzu().zzr(r6.zzk(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0351, code lost:
    
        if (r0.isEmpty() != false) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x03c1, code lost:
    
        r0 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0353, code lost:
    
        r5 = r6.zzbv();
        r5.zze();
        r5.zzb(r0);
        r19 = r1;
        r0 = r64.zzf.zzu().zzr(r6.zzn(), r7);
        r5.zzf();
        r5.zzd(r0);
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x037a, code lost:
    
        if (r0 >= r6.zza()) goto L507;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x038c, code lost:
    
        if (r7.contains(java.lang.Integer.valueOf(r6.zze(r0).zza())) == false) goto L509;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x038e, code lost:
    
        r5.zzg(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0391, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0394, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0399, code lost:
    
        if (r0 >= r6.zzc()) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x03ab, code lost:
    
        if (r7.contains(java.lang.Integer.valueOf(r6.zzi(r0).zzb())) == false) goto L512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x03ad, code lost:
    
        r5.zzh(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x03b0, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03b3, code lost:
    
        r3.put(java.lang.Integer.valueOf(r4), r5.zzaA());
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03cc, code lost:
    
        r0 = r17;
        r1 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x03c5, code lost:
    
        r17 = r0;
        r19 = r1;
        r3.put(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x02e3, code lost:
    
        if (r5 != null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0308, code lost:
    
        if (r5 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0228, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0229, code lost:
    
        r20 = "audience_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0230, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0231, code lost:
    
        r20 = "audience_id";
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x022c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x022d, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0156, code lost:
    
        if (r5 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0158, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x017a, code lost:
    
        if (r5 == null) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0a42  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd A[Catch: SQLiteException -> 0x0228, all -> 0x0ad6, TRY_LEAVE, TryCatch #13 {SQLiteException -> 0x0228, blocks: (B:42:0x01b7, B:44:0x01bd, B:452:0x01cb, B:453:0x01d0, B:455:0x01da, B:456:0x01ea, B:472:0x01f7), top: B:41:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x01cb A[Catch: SQLiteException -> 0x0228, all -> 0x0ad6, TRY_ENTER, TryCatch #13 {SQLiteException -> 0x0228, blocks: (B:42:0x01b7, B:44:0x01bd, B:452:0x01cb, B:453:0x01d0, B:455:0x01da, B:456:0x01ea, B:472:0x01f7), top: B:41:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0816  */
    /* JADX WARN: Type inference failed for: r4v41, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<com.google.android.gms.internal.measurement.zzfk> zza(String str, List<com.google.android.gms.internal.measurement.zzfo> list, List<com.google.android.gms.internal.measurement.zzgh> list2, Long l, Long l2) {
        int i;
        int i2;
        boolean z;
        Cursor cursor;
        Map map;
        String str2;
        Cursor cursor2;
        Map map2;
        Map map3;
        List<com.google.android.gms.internal.measurement.zzej> list3;
        String str3;
        String str4;
        Cursor cursor3;
        zzap zzapVar;
        zzv zzvVar;
        Iterator<com.google.android.gms.internal.measurement.zzfo> it;
        String str5;
        String str6;
        Map map4;
        Cursor cursor4;
        Cursor cursor5;
        String str7;
        ArrayMap arrayMap;
        List list4;
        Iterator<Integer> it2;
        com.google.android.gms.internal.measurement.zzes zzesVar;
        Cursor cursor6;
        Cursor cursor7;
        ArrayMap arrayMap2;
        Cursor cursor8;
        List list5;
        String str8 = "current_results";
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zza = str;
        this.zzb = new HashSet();
        this.zzc = new ArrayMap();
        this.zzd = l;
        this.zze = l2;
        Iterator<com.google.android.gms.internal.measurement.zzfo> it3 = list.iterator();
        while (true) {
            i = 0;
            i2 = 1;
            if (!it3.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(it3.next().zzh())) {
                z = true;
                break;
            }
        }
        zzoh.zzc();
        boolean zzs = this.zzs.zzf().zzs(this.zza, zzdy.zzY);
        zzoh.zzc();
        boolean zzs2 = this.zzs.zzf().zzs(this.zza, zzdy.zzX);
        if (z) {
            zzaj zzi = this.zzf.zzi();
            String str9 = this.zza;
            zzi.zzY();
            zzi.zzg();
            Preconditions.checkNotEmpty(str9);
            ContentValues contentValues = new ContentValues();
            ?? r5 = "current_session_count";
            contentValues.put("current_session_count", (Integer) 0);
            try {
                r5 = new String[]{str9};
                zzi.zzh().update("events", contentValues, "app_id = ?", r5);
                cursor = r5;
            } catch (SQLiteException e) {
                zzi.zzs.zzay().zzd().zzc("Error resetting session-scoped event counts. appId", zzel.zzn(str9), e);
                cursor = r5;
            }
        }
        Map emptyMap = Collections.emptyMap();
        String str10 = "Failed to merge filter. appId";
        String str11 = "Database error querying filters. appId";
        String str12 = "audience_id";
        try {
            if (zzs2 && zzs) {
                zzaj zzi2 = this.zzf.zzi();
                String str13 = this.zza;
                Preconditions.checkNotEmpty(str13);
                ArrayMap arrayMap3 = new ArrayMap();
                try {
                    try {
                        cursor8 = zzi2.zzh().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str13}, null, null, null);
                        try {
                        } catch (SQLiteException e2) {
                            e = e2;
                            zzi2.zzs.zzay().zzd().zzc("Database error querying filters. appId", zzel.zzn(str13), e);
                            emptyMap = Collections.emptyMap();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    cursor8 = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                    if (cursor != null) {
                    }
                    throw th;
                }
                if (cursor8.moveToFirst()) {
                    while (true) {
                        try {
                            com.google.android.gms.internal.measurement.zzej zzaA = ((com.google.android.gms.internal.measurement.zzei) zzku.zzl(com.google.android.gms.internal.measurement.zzej.zzc(), cursor8.getBlob(i2))).zzaA();
                            if (zzaA.zzo()) {
                                Integer valueOf = Integer.valueOf(cursor8.getInt(i));
                                List list6 = (List) arrayMap3.get(valueOf);
                                if (list6 == null) {
                                    list5 = new ArrayList();
                                    arrayMap3.put(valueOf, list5);
                                } else {
                                    list5 = list6;
                                }
                                list5.add(zzaA);
                            }
                        } catch (IOException e4) {
                            zzi2.zzs.zzay().zzd().zzc("Failed to merge filter. appId", zzel.zzn(str13), e4);
                        }
                        if (!cursor8.moveToNext()) {
                            break;
                        }
                        i = 0;
                        i2 = 1;
                    }
                    if (cursor8 != null) {
                        cursor8.close();
                    }
                    map = arrayMap3;
                    zzaj zzi3 = this.zzf.zzi();
                    String str14 = this.zza;
                    zzi3.zzY();
                    zzi3.zzg();
                    Preconditions.checkNotEmpty(str14);
                    cursor2 = zzi3.zzh().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str14}, null, null, null);
                    if (cursor2.moveToFirst()) {
                        Map emptyMap2 = Collections.emptyMap();
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        map2 = emptyMap2;
                        str2 = "audience_id";
                    } else {
                        ArrayMap arrayMap4 = new ArrayMap();
                        while (true) {
                            int i3 = cursor2.getInt(0);
                            try {
                                arrayMap4.put(Integer.valueOf(i3), ((com.google.android.gms.internal.measurement.zzgc) zzku.zzl(com.google.android.gms.internal.measurement.zzgd.zzf(), cursor2.getBlob(1))).zzaA());
                                arrayMap2 = arrayMap4;
                                str2 = str12;
                            } catch (IOException e5) {
                                arrayMap2 = arrayMap4;
                                str2 = str12;
                                try {
                                    zzi3.zzs.zzay().zzd().zzd("Failed to merge filter results. appId, audienceId, error", zzel.zzn(str14), Integer.valueOf(i3), e5);
                                } catch (SQLiteException e6) {
                                    e = e6;
                                    zzi3.zzs.zzay().zzd().zzc("Database error querying filter results. appId", zzel.zzn(str14), e);
                                    Map emptyMap3 = Collections.emptyMap();
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    map2 = emptyMap3;
                                    if (!map2.isEmpty()) {
                                    }
                                    String str15 = str11;
                                    String str16 = str10;
                                    String str17 = str2;
                                    zzu zzuVar = null;
                                    if (!list.isEmpty()) {
                                    }
                                    String str18 = str8;
                                    if (!list2.isEmpty()) {
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    Set<Integer> keySet = this.zzc.keySet();
                                    keySet.removeAll(this.zzb);
                                    it2 = keySet.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    return arrayList;
                                }
                            }
                            if (!cursor2.moveToNext()) {
                                break;
                            }
                            arrayMap4 = arrayMap2;
                            str12 = str2;
                        }
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        map2 = arrayMap2;
                    }
                    if (!map2.isEmpty()) {
                        HashSet hashSet = new HashSet(map2.keySet());
                        if (z) {
                            String str19 = this.zza;
                            Preconditions.checkNotEmpty(str19);
                            Preconditions.checkNotNull(map2);
                            ArrayMap arrayMap5 = new ArrayMap();
                            if (!map2.isEmpty()) {
                                zzaj zzi4 = this.zzf.zzi();
                                zzi4.zzY();
                                zzi4.zzg();
                                Preconditions.checkNotEmpty(str19);
                                Map arrayMap6 = new ArrayMap();
                                ?? zzh = zzi4.zzh();
                                try {
                                    try {
                                        cursor3 = zzh.rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str19, str19});
                                        try {
                                            if (!cursor3.moveToFirst()) {
                                                arrayMap6 = Collections.emptyMap();
                                            }
                                            do {
                                                Integer valueOf2 = Integer.valueOf(cursor3.getInt(0));
                                                List list7 = (List) arrayMap6.get(valueOf2);
                                                if (list7 == null) {
                                                    list7 = new ArrayList();
                                                    arrayMap6.put(valueOf2, list7);
                                                }
                                                list7.add(Integer.valueOf(cursor3.getInt(1)));
                                            } while (cursor3.moveToNext());
                                        } catch (SQLiteException e7) {
                                            e = e7;
                                            zzi4.zzs.zzay().zzd().zzc("Database error querying scoped filters. appId", zzel.zzn(str19), e);
                                            arrayMap6 = Collections.emptyMap();
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (zzh != 0) {
                                            zzh.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e8) {
                                    e = e8;
                                    cursor3 = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    zzh = 0;
                                    if (zzh != 0) {
                                    }
                                    throw th;
                                }
                            }
                            map3 = arrayMap5;
                        } else {
                            map3 = map2;
                        }
                        Iterator it4 = hashSet.iterator();
                        while (it4.hasNext()) {
                            int intValue = ((Integer) it4.next()).intValue();
                            com.google.android.gms.internal.measurement.zzgd zzgdVar = (com.google.android.gms.internal.measurement.zzgd) map3.get(Integer.valueOf(intValue));
                            BitSet bitSet = new BitSet();
                            BitSet bitSet2 = new BitSet();
                            ArrayMap arrayMap7 = new ArrayMap();
                            if (zzgdVar != null && zzgdVar.zza() != 0) {
                                for (com.google.android.gms.internal.measurement.zzfm zzfmVar : zzgdVar.zzj()) {
                                    if (zzfmVar.zzh()) {
                                        arrayMap7.put(Integer.valueOf(zzfmVar.zza()), zzfmVar.zzg() ? Long.valueOf(zzfmVar.zzb()) : null);
                                    }
                                }
                            }
                            ArrayMap arrayMap8 = new ArrayMap();
                            if (zzgdVar != null && zzgdVar.zzc() != 0) {
                                Iterator<com.google.android.gms.internal.measurement.zzgf> it5 = zzgdVar.zzm().iterator();
                                while (it5.hasNext()) {
                                    com.google.android.gms.internal.measurement.zzgf next = it5.next();
                                    if (next.zzi() && next.zza() > 0) {
                                        arrayMap8.put(Integer.valueOf(next.zzb()), Long.valueOf(next.zzc(next.zza() - 1)));
                                        map3 = map3;
                                        it5 = it5;
                                    }
                                }
                            }
                            Map map5 = map3;
                            if (zzgdVar != null) {
                                int i4 = 0;
                                while (i4 < zzgdVar.zzd() * 64) {
                                    if (zzku.zzw(zzgdVar.zzn(), i4)) {
                                        str3 = str11;
                                        str4 = str10;
                                        this.zzs.zzay().zzj().zzc("Filter already evaluated. audience ID, filter ID", Integer.valueOf(intValue), Integer.valueOf(i4));
                                        bitSet2.set(i4);
                                        if (zzku.zzw(zzgdVar.zzk(), i4)) {
                                            bitSet.set(i4);
                                            i4++;
                                            str11 = str3;
                                            str10 = str4;
                                        }
                                    } else {
                                        str3 = str11;
                                        str4 = str10;
                                    }
                                    arrayMap7.remove(Integer.valueOf(i4));
                                    i4++;
                                    str11 = str3;
                                    str10 = str4;
                                }
                            }
                            String str20 = str11;
                            String str21 = str10;
                            Integer valueOf3 = Integer.valueOf(intValue);
                            com.google.android.gms.internal.measurement.zzgd zzgdVar2 = (com.google.android.gms.internal.measurement.zzgd) map2.get(valueOf3);
                            if (zzs2 && zzs && (list3 = (List) map.get(valueOf3)) != null && this.zze != null && this.zzd != null) {
                                for (com.google.android.gms.internal.measurement.zzej zzejVar : list3) {
                                    int zzb = zzejVar.zzb();
                                    long longValue = this.zze.longValue() / 1000;
                                    if (zzejVar.zzm()) {
                                        longValue = this.zzd.longValue() / 1000;
                                    }
                                    Integer valueOf4 = Integer.valueOf(zzb);
                                    if (arrayMap7.containsKey(valueOf4)) {
                                        arrayMap7.put(valueOf4, Long.valueOf(longValue));
                                    }
                                    if (arrayMap8.containsKey(valueOf4)) {
                                        arrayMap8.put(valueOf4, Long.valueOf(longValue));
                                    }
                                }
                            }
                            this.zzc.put(Integer.valueOf(intValue), new zzt(this, this.zza, zzgdVar2, bitSet, bitSet2, arrayMap7, arrayMap8, null));
                            map2 = map2;
                            str11 = str20;
                            map = map;
                            map3 = map5;
                            str10 = str21;
                        }
                    }
                    String str152 = str11;
                    String str162 = str10;
                    String str172 = str2;
                    zzu zzuVar2 = null;
                    if (!list.isEmpty()) {
                        zzv zzvVar2 = new zzv(this, zzuVar2);
                        ArrayMap arrayMap9 = new ArrayMap();
                        Iterator<com.google.android.gms.internal.measurement.zzfo> it6 = list.iterator();
                        while (it6.hasNext()) {
                            com.google.android.gms.internal.measurement.zzfo next2 = it6.next();
                            com.google.android.gms.internal.measurement.zzfo zza = zzvVar2.zza(this.zza, next2);
                            if (zza != null) {
                                zzaj zzi5 = this.zzf.zzi();
                                String str22 = this.zza;
                                String zzh2 = zza.zzh();
                                zzap zzn = zzi5.zzn(str22, next2.zzh());
                                if (zzn == null) {
                                    zzi5.zzs.zzay().zzk().zzc("Event aggregate wasn't created during raw event logging. appId, event", zzel.zzn(str22), zzi5.zzs.zzj().zzd(zzh2));
                                    zzapVar = new zzap(str22, next2.zzh(), 1L, 1L, 1L, next2.zzd(), 0L, null, null, null, null);
                                } else {
                                    zzapVar = new zzap(zzn.zza, zzn.zzb, zzn.zzc + 1, zzn.zzd + 1, zzn.zze + 1, zzn.zzf, zzn.zzg, zzn.zzh, zzn.zzi, zzn.zzj, zzn.zzk);
                                }
                                this.zzf.zzi().zzF(zzapVar);
                                long j = zzapVar.zzc;
                                String zzh3 = zza.zzh();
                                Map map6 = (Map) arrayMap9.get(zzh3);
                                if (map6 == null) {
                                    zzaj zzi6 = this.zzf.zzi();
                                    String str23 = this.zza;
                                    zzi6.zzY();
                                    zzi6.zzg();
                                    Preconditions.checkNotEmpty(str23);
                                    Preconditions.checkNotEmpty(zzh3);
                                    ArrayMap arrayMap10 = new ArrayMap();
                                    SQLiteDatabase zzh4 = zzi6.zzh();
                                    zzvVar = zzvVar2;
                                    try {
                                        try {
                                            String[] strArr = new String[2];
                                            str7 = str172;
                                            try {
                                                strArr[0] = str7;
                                                strArr[1] = "data";
                                                it = it6;
                                                str5 = str8;
                                            } catch (SQLiteException e9) {
                                                e = e9;
                                                str172 = str7;
                                                it = it6;
                                                str5 = str8;
                                                str6 = str162;
                                                cursor5 = null;
                                                zzi6.zzs.zzay().zzd().zzc(str152, zzel.zzn(str23), e);
                                                map6 = Collections.emptyMap();
                                            }
                                            try {
                                                cursor5 = zzh4.query("event_filters", strArr, "app_id=? AND event_name=?", new String[]{str23, zzh3}, null, null, null);
                                            } catch (SQLiteException e10) {
                                                e = e10;
                                                str172 = str7;
                                                str6 = str162;
                                                cursor5 = null;
                                                zzi6.zzs.zzay().zzd().zzc(str152, zzel.zzn(str23), e);
                                                map6 = Collections.emptyMap();
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            cursor4 = null;
                                        }
                                    } catch (SQLiteException e11) {
                                        e = e11;
                                    }
                                    try {
                                        try {
                                            if (cursor5.moveToFirst()) {
                                                while (true) {
                                                    try {
                                                        com.google.android.gms.internal.measurement.zzej zzaA2 = ((com.google.android.gms.internal.measurement.zzei) zzku.zzl(com.google.android.gms.internal.measurement.zzej.zzc(), cursor5.getBlob(1))).zzaA();
                                                        Integer valueOf5 = Integer.valueOf(cursor5.getInt(0));
                                                        List list8 = (List) arrayMap10.get(valueOf5);
                                                        if (list8 == null) {
                                                            str172 = str7;
                                                            try {
                                                                list4 = new ArrayList();
                                                                arrayMap10.put(valueOf5, list4);
                                                            } catch (SQLiteException e12) {
                                                                e = e12;
                                                                str6 = str162;
                                                                zzi6.zzs.zzay().zzd().zzc(str152, zzel.zzn(str23), e);
                                                                map6 = Collections.emptyMap();
                                                            }
                                                        } else {
                                                            str172 = str7;
                                                            list4 = list8;
                                                        }
                                                        list4.add(zzaA2);
                                                        arrayMap = arrayMap10;
                                                        str6 = str162;
                                                    } catch (IOException e13) {
                                                        str172 = str7;
                                                        arrayMap = arrayMap10;
                                                        str6 = str162;
                                                        try {
                                                            zzi6.zzs.zzay().zzd().zzc(str6, zzel.zzn(str23), e13);
                                                        } catch (SQLiteException e14) {
                                                            e = e14;
                                                            zzi6.zzs.zzay().zzd().zzc(str152, zzel.zzn(str23), e);
                                                            map6 = Collections.emptyMap();
                                                        }
                                                    }
                                                    if (!cursor5.moveToNext()) {
                                                        break;
                                                    }
                                                    str162 = str6;
                                                    arrayMap10 = arrayMap;
                                                    str7 = str172;
                                                }
                                                if (cursor5 != null) {
                                                    cursor5.close();
                                                }
                                                map6 = arrayMap;
                                            } else {
                                                str172 = str7;
                                                str6 = str162;
                                                map6 = Collections.emptyMap();
                                            }
                                        } catch (SQLiteException e15) {
                                            e = e15;
                                            str172 = str7;
                                        }
                                        arrayMap9.put(zzh3, map6);
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor4 = cursor5;
                                        if (cursor4 != null) {
                                            cursor4.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    zzvVar = zzvVar2;
                                    it = it6;
                                    str5 = str8;
                                    str6 = str162;
                                }
                                Iterator it7 = map6.keySet().iterator();
                                while (it7.hasNext()) {
                                    int intValue2 = ((Integer) it7.next()).intValue();
                                    Set<Integer> set = this.zzb;
                                    Integer valueOf6 = Integer.valueOf(intValue2);
                                    if (set.contains(valueOf6)) {
                                        this.zzs.zzay().zzj().zzb("Skipping failed audience ID", valueOf6);
                                    } else {
                                        Iterator it8 = ((List) map6.get(valueOf6)).iterator();
                                        boolean z2 = true;
                                        while (true) {
                                            if (!it8.hasNext()) {
                                                map4 = map6;
                                                break;
                                            }
                                            com.google.android.gms.internal.measurement.zzej zzejVar2 = (com.google.android.gms.internal.measurement.zzej) it8.next();
                                            zzw zzwVar = new zzw(this, this.zza, intValue2, zzejVar2);
                                            map4 = map6;
                                            z2 = zzwVar.zzd(this.zzd, this.zze, zza, j, zzapVar, zzf(intValue2, zzejVar2.zzb()));
                                            if (!z2) {
                                                this.zzb.add(Integer.valueOf(intValue2));
                                                break;
                                            }
                                            zzd(Integer.valueOf(intValue2)).zzc(zzwVar);
                                            map6 = map4;
                                        }
                                        if (!z2) {
                                            this.zzb.add(Integer.valueOf(intValue2));
                                        }
                                        map6 = map4;
                                    }
                                }
                                it6 = it;
                                str162 = str6;
                                zzvVar2 = zzvVar;
                                str8 = str5;
                            }
                        }
                    }
                    String str182 = str8;
                    if (!list2.isEmpty()) {
                        ArrayMap arrayMap11 = new ArrayMap();
                        for (com.google.android.gms.internal.measurement.zzgh zzghVar : list2) {
                            String zzf = zzghVar.zzf();
                            Map map7 = (Map) arrayMap11.get(zzf);
                            if (map7 == null) {
                                zzaj zzi7 = this.zzf.zzi();
                                String str24 = this.zza;
                                zzi7.zzY();
                                zzi7.zzg();
                                Preconditions.checkNotEmpty(str24);
                                Preconditions.checkNotEmpty(zzf);
                                ArrayMap arrayMap12 = new ArrayMap();
                                try {
                                    cursor7 = zzi7.zzh().query("property_filters", new String[]{str172, "data"}, "app_id=? AND property_name=?", new String[]{str24, zzf}, null, null, null);
                                    try {
                                        try {
                                            if (!cursor7.moveToFirst()) {
                                                map7 = Collections.emptyMap();
                                            }
                                            do {
                                                try {
                                                    com.google.android.gms.internal.measurement.zzes zzaA3 = ((com.google.android.gms.internal.measurement.zzer) zzku.zzl(com.google.android.gms.internal.measurement.zzes.zzc(), cursor7.getBlob(1))).zzaA();
                                                    try {
                                                        Integer valueOf7 = Integer.valueOf(cursor7.getInt(0));
                                                        List list9 = (List) arrayMap12.get(valueOf7);
                                                        if (list9 == null) {
                                                            list9 = new ArrayList();
                                                            arrayMap12.put(valueOf7, list9);
                                                        }
                                                        list9.add(zzaA3);
                                                    } catch (SQLiteException e16) {
                                                        e = e16;
                                                        zzi7.zzs.zzay().zzd().zzc(str152, zzel.zzn(str24), e);
                                                        map7 = Collections.emptyMap();
                                                    }
                                                } catch (IOException e17) {
                                                    zzi7.zzs.zzay().zzd().zzc("Failed to merge filter", zzel.zzn(str24), e17);
                                                }
                                            } while (cursor7.moveToNext());
                                            if (cursor7 != null) {
                                                cursor7.close();
                                            }
                                            map7 = arrayMap12;
                                        } catch (SQLiteException e18) {
                                            e = e18;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        cursor6 = cursor7;
                                        if (cursor6 != null) {
                                            cursor6.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e19) {
                                    e = e19;
                                    cursor7 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor6 = null;
                                }
                                arrayMap11.put(zzf, map7);
                            }
                            Iterator it9 = map7.keySet().iterator();
                            while (true) {
                                if (it9.hasNext()) {
                                    int intValue3 = ((Integer) it9.next()).intValue();
                                    Set<Integer> set2 = this.zzb;
                                    Integer valueOf8 = Integer.valueOf(intValue3);
                                    if (set2.contains(valueOf8)) {
                                        this.zzs.zzay().zzj().zzb("Skipping failed audience ID", valueOf8);
                                        break;
                                    }
                                    Iterator it10 = ((List) map7.get(valueOf8)).iterator();
                                    boolean z3 = true;
                                    while (true) {
                                        if (!it10.hasNext()) {
                                            break;
                                        }
                                        zzesVar = (com.google.android.gms.internal.measurement.zzes) it10.next();
                                        if (Log.isLoggable(this.zzs.zzay().zzq(), 2)) {
                                            this.zzs.zzay().zzj().zzd("Evaluating filter. audience, filter, property", Integer.valueOf(intValue3), zzesVar.zzj() ? Integer.valueOf(zzesVar.zza()) : null, this.zzs.zzj().zzf(zzesVar.zze()));
                                            this.zzs.zzay().zzj().zzb("Filter definition", this.zzf.zzu().zzp(zzesVar));
                                        }
                                        if (!zzesVar.zzj() || zzesVar.zza() > 256) {
                                            break;
                                        }
                                        zzy zzyVar = new zzy(this, this.zza, intValue3, zzesVar);
                                        z3 = zzyVar.zzd(this.zzd, this.zze, zzghVar, zzf(intValue3, zzesVar.zza()));
                                        if (!z3) {
                                            this.zzb.add(Integer.valueOf(intValue3));
                                            break;
                                        }
                                        zzd(Integer.valueOf(intValue3)).zzc(zzyVar);
                                    }
                                    this.zzs.zzay().zzk().zzc("Invalid property filter ID. appId, id", zzel.zzn(this.zza), String.valueOf(zzesVar.zzj() ? Integer.valueOf(zzesVar.zza()) : null));
                                    this.zzb.add(Integer.valueOf(intValue3));
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Set<Integer> keySet2 = this.zzc.keySet();
                    keySet2.removeAll(this.zzb);
                    it2 = keySet2.iterator();
                    while (it2.hasNext()) {
                        int intValue4 = it2.next().intValue();
                        Map<Integer, zzt> map8 = this.zzc;
                        Integer valueOf9 = Integer.valueOf(intValue4);
                        zzt zztVar = map8.get(valueOf9);
                        Preconditions.checkNotNull(zztVar);
                        com.google.android.gms.internal.measurement.zzfk zza2 = zztVar.zza(intValue4);
                        arrayList2.add(zza2);
                        zzaj zzi8 = this.zzf.zzi();
                        String str25 = this.zza;
                        com.google.android.gms.internal.measurement.zzgd zzd = zza2.zzd();
                        zzi8.zzY();
                        zzi8.zzg();
                        Preconditions.checkNotEmpty(str25);
                        Preconditions.checkNotNull(zzd);
                        byte[] zzbs = zzd.zzbs();
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", str25);
                        String str26 = str172;
                        contentValues2.put(str26, valueOf9);
                        String str27 = str182;
                        contentValues2.put(str27, zzbs);
                        try {
                            try {
                                if (zzi8.zzh().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                                    zzi8.zzs.zzay().zzd().zzb("Failed to insert filter results (got -1). appId", zzel.zzn(str25));
                                }
                            } catch (SQLiteException e20) {
                                e = e20;
                                zzi8.zzs.zzay().zzd().zzc("Error storing filter results. appId", zzel.zzn(str25), e);
                                str182 = str27;
                                str172 = str26;
                            }
                        } catch (SQLiteException e21) {
                            e = e21;
                        }
                        str182 = str27;
                        str172 = str26;
                    }
                    return arrayList2;
                }
                emptyMap = Collections.emptyMap();
            }
            if (cursor2.moveToFirst()) {
            }
            if (!map2.isEmpty()) {
            }
            String str1522 = str11;
            String str1622 = str10;
            String str1722 = str2;
            zzu zzuVar22 = null;
            if (!list.isEmpty()) {
            }
            String str1822 = str8;
            if (!list2.isEmpty()) {
            }
            ArrayList arrayList22 = new ArrayList();
            Set<Integer> keySet22 = this.zzc.keySet();
            keySet22.removeAll(this.zzb);
            it2 = keySet22.iterator();
            while (it2.hasNext()) {
            }
            return arrayList22;
        } catch (Throwable th9) {
            th = th9;
            Cursor cursor9 = cursor2;
            if (cursor9 != null) {
                cursor9.close();
            }
            throw th;
        }
        map = emptyMap;
        zzaj zzi32 = this.zzf.zzi();
        String str142 = this.zza;
        zzi32.zzY();
        zzi32.zzg();
        Preconditions.checkNotEmpty(str142);
        cursor2 = zzi32.zzh().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str142}, null, null, null);
    }

    @Override // com.google.android.gms.measurement.internal.zzki
    protected final boolean zzb() {
        return false;
    }
}
