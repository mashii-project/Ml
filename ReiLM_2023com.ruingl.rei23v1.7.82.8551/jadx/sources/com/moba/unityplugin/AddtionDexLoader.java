package com.moba.unityplugin;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.os.Build;
import dalvik.system.DexClassLoader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class AddtionDexLoader {
    private static final String TAG = "MobaGame-AddtionDexLoader";
    private static final boolean mConfigUseNewMechanism = true;

    /* JADX WARN: Can't wrap try/catch for region: R(17:(9:288|289|290|291|292|293|(2:351|352)(1:295)|296|297)|(12:298|299|(3:301|302|303)(1:318)|304|305|306|(1:308)|(2:310|311)|(2:119|120)|127|128|(18:130|131|(1:133)|134|135|136|(1:138)|140|141|(1:143)(1:251)|144|145|(1:147)|148|(14:150|151|152|(2:246|247)(1:154)|155|(1:157)|158|(1:160)|187|(3:189|190|191)(1:244)|192|193|(1:195)|(1:238)(10:198|(2:200|201)(7:222|223|224|225|226|227|(1:229)(8:231|203|204|(1:206)(2:215|(1:217)(4:218|208|209|(1:211)))|207|208|209|(0)))|202|203|204|(0)(0)|207|208|209|(0)))(1:250)|(3:171|172|173)|180|(2:182|184)(1:186))(1:265))|319|(1:321)|(1:325)|(1:329)|330|(1:332)|333|334|(2:336|(2:338|(1:340))(2:341|(1:343)))|344|(0)|(0)|127|128|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(26:6|7|8|9|10|11|12|13|(3:(3:15|16|(1:18))|61|62)|20|21|22|23|24|26|27|28|(3:29|30|(6:32|33|34|35|(3:37|38|(2:40|41)(1:43))(1:468)|42)(1:472))|473|(2:436|437)|56|57|(2:428|429)|59|60|(15:(3:393|394|(18:396|397|398|(4:400|401|402|403)(1:417)|(15:407|(1:409)(1:411)|410|(23:68|69|70|71|72|73|74|75|76|(4:78|79|80|81)(1:383)|82|(1:84)(1:370)|85|(3:88|89|(3:91|(1:93)|(2:97|(1:99))))|106|107|(1:(1:115))(6:273|(1:275)|276|277|(2:279|(2:281|(1:283))(2:284|(1:286)))|(25:288|289|290|291|292|293|(2:351|352)(1:295)|296|297|(12:298|299|(3:301|302|303)(1:318)|304|305|306|(1:308)|(2:310|311)|(2:119|120)|127|128|(18:130|131|(1:133)|134|135|136|(1:138)|140|141|(1:143)(1:251)|144|145|(1:147)|148|(14:150|151|152|(2:246|247)(1:154)|155|(1:157)|158|(1:160)|187|(3:189|190|191)(1:244)|192|193|(1:195)|(1:238)(10:198|(2:200|201)(7:222|223|224|225|226|227|(1:229)(8:231|203|204|(1:206)(2:215|(1:217)(4:218|208|209|(1:211)))|207|208|209|(0)))|202|203|204|(0)(0)|207|208|209|(0)))(1:250)|(3:171|172|173)|180|(2:182|184)(1:186))(1:265))|319|(1:321)|(1:325)|(1:329)|330|(1:332)|333|334|(2:336|(2:338|(1:340))(2:341|(1:343)))|344|(0)|(0)|127|128|(0)(0)))|116|117|(0)|127|128|(0)(0))(1:392)|379|(3:88|89|(0))|106|107|(0)(0)|116|117|(0)|127|128|(0)(0))|66|(0)(0)|379|(0)|106|107|(0)(0)|116|117|(0)|127|128|(0)(0)))|65|66|(0)(0)|379|(0)|106|107|(0)(0)|116|117|(0)|127|128|(0)(0))(9:424|107|(0)(0)|116|117|(0)|127|128|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x04ee, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x04f4, code lost:
    
        if (com.moba.unityplugin.Utile.isDebug() != false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x04f6, code lost:
    
        r4 = new java.lang.StringBuilder();
        r6 = r23;
        r4.append(r6);
        r4.append(r0.toString());
        com.moba.unityplugin.Utile.LogError(com.moba.unityplugin.AddtionDexLoader.TAG, r4.toString());
        com.moba.unityplugin.Utile.toastMakeText(r31, r6 + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0141, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0142, code lost:
    
        r25 = r4;
        r4 = r0;
        r15 = r16;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x01ba, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x01bf, code lost:
    
        r8 = r0;
        r15 = r16;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x01bc, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x01bd, code lost:
    
        r23 = "Load, delete opt dir Throwable: ";
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0366 A[Catch: all -> 0x098a, TryCatch #33 {all -> 0x098a, blocks: (B:5:0x005f, B:60:0x0219, B:103:0x0360, B:105:0x0366, B:107:0x0380, B:110:0x038d, B:113:0x0397, B:115:0x039d, B:268:0x0951, B:270:0x0957, B:124:0x05a3, B:126:0x05a9, B:273:0x03a5, B:275:0x03ab, B:306:0x053e, B:308:0x0544, B:315:0x057a, B:317:0x0580, B:367:0x03d9, B:369:0x03df, B:433:0x01f6, B:435:0x01fc, B:452:0x01c3, B:454:0x01c9, B:487:0x00a8, B:489:0x00ae, B:498:0x0986, B:120:0x059d, B:429:0x01f0, B:311:0x0574, B:7:0x0067, B:128:0x05c1, B:260:0x091a, B:262:0x0920, B:277:0x03b0, B:279:0x03b6, B:281:0x03bc, B:283:0x03c2, B:284:0x03cb, B:286:0x03d1), top: B:4:0x005f, inners: #1, #18, #21, #30, #36, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x059d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x07f8 A[Catch: all -> 0x0918, TryCatch #43 {all -> 0x0918, blocks: (B:131:0x05c7, B:133:0x05d1, B:134:0x05e5, B:141:0x0635, B:143:0x063b, B:144:0x0656, B:147:0x0668, B:150:0x069c, B:171:0x0834, B:177:0x0859, B:179:0x085f, B:180:0x088f, B:182:0x0895, B:166:0x07eb, B:168:0x07f8, B:251:0x063e, B:254:0x05f7, B:256:0x0606, B:136:0x05e9, B:138:0x05ef, B:173:0x0847), top: B:130:0x05c7, outer: #36, inners: #19, #42 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0834 A[Catch: all -> 0x0918, TRY_LEAVE, TryCatch #43 {all -> 0x0918, blocks: (B:131:0x05c7, B:133:0x05d1, B:134:0x05e5, B:141:0x0635, B:143:0x063b, B:144:0x0656, B:147:0x0668, B:150:0x069c, B:171:0x0834, B:177:0x0859, B:179:0x085f, B:180:0x088f, B:182:0x0895, B:166:0x07eb, B:168:0x07f8, B:251:0x063e, B:254:0x05f7, B:256:0x0606, B:136:0x05e9, B:138:0x05ef, B:173:0x0847), top: B:130:0x05c7, outer: #36, inners: #19, #42 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0895 A[Catch: all -> 0x0918, TRY_LEAVE, TryCatch #43 {all -> 0x0918, blocks: (B:131:0x05c7, B:133:0x05d1, B:134:0x05e5, B:141:0x0635, B:143:0x063b, B:144:0x0656, B:147:0x0668, B:150:0x069c, B:171:0x0834, B:177:0x0859, B:179:0x085f, B:180:0x088f, B:182:0x0895, B:166:0x07eb, B:168:0x07f8, B:251:0x063e, B:254:0x05f7, B:256:0x0606, B:136:0x05e9, B:138:0x05ef, B:173:0x0847), top: B:130:0x05c7, outer: #36, inners: #19, #42 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0728 A[Catch: all -> 0x07cf, TryCatch #35 {all -> 0x07cf, blocks: (B:204:0x0722, B:206:0x0728, B:215:0x072f, B:217:0x073b), top: B:203:0x0722 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0748 A[Catch: all -> 0x07cb, TRY_LEAVE, TryCatch #34 {all -> 0x07cb, blocks: (B:209:0x0742, B:211:0x0748), top: B:208:0x0742 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x072f A[Catch: all -> 0x07cf, TryCatch #35 {all -> 0x07cf, blocks: (B:204:0x0722, B:206:0x0728, B:215:0x072f, B:217:0x073b), top: B:203:0x0722 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03a5 A[Catch: all -> 0x098a, TryCatch #33 {all -> 0x098a, blocks: (B:5:0x005f, B:60:0x0219, B:103:0x0360, B:105:0x0366, B:107:0x0380, B:110:0x038d, B:113:0x0397, B:115:0x039d, B:268:0x0951, B:270:0x0957, B:124:0x05a3, B:126:0x05a9, B:273:0x03a5, B:275:0x03ab, B:306:0x053e, B:308:0x0544, B:315:0x057a, B:317:0x0580, B:367:0x03d9, B:369:0x03df, B:433:0x01f6, B:435:0x01fc, B:452:0x01c3, B:454:0x01c9, B:487:0x00a8, B:489:0x00ae, B:498:0x0986, B:120:0x059d, B:429:0x01f0, B:311:0x0574, B:7:0x0067, B:128:0x05c1, B:260:0x091a, B:262:0x0920, B:277:0x03b0, B:279:0x03b6, B:281:0x03bc, B:283:0x03c2, B:284:0x03cb, B:286:0x03d1), top: B:4:0x005f, inners: #1, #18, #21, #30, #36, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0544 A[Catch: all -> 0x098a, TRY_LEAVE, TryCatch #33 {all -> 0x098a, blocks: (B:5:0x005f, B:60:0x0219, B:103:0x0360, B:105:0x0366, B:107:0x0380, B:110:0x038d, B:113:0x0397, B:115:0x039d, B:268:0x0951, B:270:0x0957, B:124:0x05a3, B:126:0x05a9, B:273:0x03a5, B:275:0x03ab, B:306:0x053e, B:308:0x0544, B:315:0x057a, B:317:0x0580, B:367:0x03d9, B:369:0x03df, B:433:0x01f6, B:435:0x01fc, B:452:0x01c3, B:454:0x01c9, B:487:0x00a8, B:489:0x00ae, B:498:0x0986, B:120:0x059d, B:429:0x01f0, B:311:0x0574, B:7:0x0067, B:128:0x05c1, B:260:0x091a, B:262:0x0920, B:277:0x03b0, B:279:0x03b6, B:281:0x03bc, B:283:0x03c2, B:284:0x03cb, B:286:0x03d1), top: B:4:0x005f, inners: #1, #18, #21, #30, #36, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0574 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x02ea A[Catch: all -> 0x0303, TRY_LEAVE, TryCatch #29 {all -> 0x0303, blocks: (B:375:0x02e4, B:377:0x02ea), top: B:374:0x02e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x01c9 A[Catch: all -> 0x098a, TRY_LEAVE, TryCatch #33 {all -> 0x098a, blocks: (B:5:0x005f, B:60:0x0219, B:103:0x0360, B:105:0x0366, B:107:0x0380, B:110:0x038d, B:113:0x0397, B:115:0x039d, B:268:0x0951, B:270:0x0957, B:124:0x05a3, B:126:0x05a9, B:273:0x03a5, B:275:0x03ab, B:306:0x053e, B:308:0x0544, B:315:0x057a, B:317:0x0580, B:367:0x03d9, B:369:0x03df, B:433:0x01f6, B:435:0x01fc, B:452:0x01c3, B:454:0x01c9, B:487:0x00a8, B:489:0x00ae, B:498:0x0986, B:120:0x059d, B:429:0x01f0, B:311:0x0574, B:7:0x0067, B:128:0x05c1, B:260:0x091a, B:262:0x0920, B:277:0x03b0, B:279:0x03b6, B:281:0x03bc, B:283:0x03c2, B:284:0x03cb, B:286:0x03d1), top: B:4:0x005f, inners: #1, #18, #21, #30, #36, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0135 A[EDGE_INSN: B:472:0x0135->B:473:0x0135 BREAK  A[LOOP:0: B:29:0x00f8->B:42:0x012e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x00ae A[Catch: all -> 0x098a, TRY_LEAVE, TryCatch #33 {all -> 0x098a, blocks: (B:5:0x005f, B:60:0x0219, B:103:0x0360, B:105:0x0366, B:107:0x0380, B:110:0x038d, B:113:0x0397, B:115:0x039d, B:268:0x0951, B:270:0x0957, B:124:0x05a3, B:126:0x05a9, B:273:0x03a5, B:275:0x03ab, B:306:0x053e, B:308:0x0544, B:315:0x057a, B:317:0x0580, B:367:0x03d9, B:369:0x03df, B:433:0x01f6, B:435:0x01fc, B:452:0x01c3, B:454:0x01c9, B:487:0x00a8, B:489:0x00ae, B:498:0x0986, B:120:0x059d, B:429:0x01f0, B:311:0x0574, B:7:0x0067, B:128:0x05c1, B:260:0x091a, B:262:0x0920, B:277:0x03b0, B:279:0x03b6, B:281:0x03bc, B:283:0x03c2, B:284:0x03cb, B:286:0x03d1), top: B:4:0x005f, inners: #1, #18, #21, #30, #36, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e A[Catch: all -> 0x01b3, TRY_LEAVE, TryCatch #15 {all -> 0x01b3, blocks: (B:48:0x0148, B:50:0x014e), top: B:47:0x0148 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0314 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x031c A[Catch: all -> 0x034a, TryCatch #32 {all -> 0x034a, blocks: (B:89:0x0316, B:91:0x031c, B:93:0x0326, B:95:0x033c, B:97:0x0342), top: B:88:0x0316 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void Load(Context context, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        Throwable th;
        String str6;
        String str7;
        Throwable th2;
        InputStream inputStream;
        InputStream inputStream2;
        String str8;
        InputStream inputStream3;
        String str9;
        String str10;
        File file;
        File file2;
        String str11;
        String str12;
        Throwable th3;
        String str13;
        boolean z;
        ApplicationInfo applicationInfo;
        Throwable th4;
        File file3;
        FileOutputStream fileOutputStream;
        File file4;
        long currentTimeMillis;
        byte[] bArr;
        ApplicationInfo applicationInfo2;
        String str14;
        File file5;
        long j;
        String str15;
        boolean z2;
        DexClassLoader dexClassLoader;
        Throwable th5;
        boolean z3;
        long currentTimeMillis2;
        Object pathList;
        Object dexElements;
        Object pathList2;
        Object combineArray;
        String readFromFile;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        InputStream open;
        InputStream inputStream4;
        Throwable th6;
        BufferedReader bufferedReader;
        Throwable th7;
        String str16;
        BufferedReader bufferedReader2;
        String str17;
        String readLine;
        String str18 = "";
        if (Utile.isDebug()) {
            str3 = "Load, ClassLoader Throwable: ";
            str4 = "Load, 2, exists outputApkFile Throwable: ";
            long id = Thread.currentThread().getId();
            StringBuilder sb = new StringBuilder();
            str2 = "Load, mk opt dir Throwable: ";
            sb.append("Load, context: ");
            sb.append(context);
            sb.append(", threadId: ");
            sb.append(id);
            sb.append(", apkName: ");
            sb.append(str);
            Utile.LogDebug(TAG, sb.toString());
        } else {
            str2 = "Load, mk opt dir Throwable: ";
            str3 = "Load, ClassLoader Throwable: ";
            str4 = "Load, 2, exists outputApkFile Throwable: ";
        }
        try {
            ApplicationInfo applicationInfo3 = context.getApplicationContext().getApplicationInfo();
            try {
                InputStream open2 = context.getApplicationContext().getAssets().open(str);
                try {
                    str5 = "Load, outputApkFile Throwable: ";
                    try {
                        str6 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                    } catch (Throwable th8) {
                        th = th8;
                        th = th;
                        str6 = str18;
                        if (Utile.isDebug()) {
                            str7 = str6;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            str7 = str6;
                            sb2.append("Load, versionName Throwable: ");
                            sb2.append(th.toString());
                            Utile.LogWarn(TAG, sb2.toString());
                        }
                        str6 = str7;
                        AssetManager assets = context.getApplicationContext().getAssets();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str);
                        String str19 = "Load, delete opt dir Throwable: ";
                        sb3.append(".md5");
                        open = assets.open(sb3.toString());
                        bufferedReader = new BufferedReader(new InputStreamReader(open));
                        String str20 = str18;
                        while (true) {
                            try {
                                readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                }
                                open = inputStream4;
                                bufferedReader = r26;
                            } catch (Throwable th9) {
                                th = th9;
                                inputStream4 = open;
                            }
                        }
                        inputStream4 = open;
                        if (bufferedReader != null) {
                        }
                        str16 = str20;
                        str9 = str16;
                        inputStream3 = inputStream4;
                        if (inputStream3 != null) {
                        }
                        str10 = "Load, can't delete opt dir";
                        file = new File(applicationInfo3.dataDir, str);
                        if (file.exists()) {
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    str5 = "Load, outputApkFile Throwable: ";
                }
                try {
                    try {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(TAG, "Load, outputApkVersion: " + str6);
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        if (Utile.isDebug()) {
                        }
                        str6 = str7;
                        AssetManager assets2 = context.getApplicationContext().getAssets();
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append(str);
                        String str192 = "Load, delete opt dir Throwable: ";
                        sb32.append(".md5");
                        open = assets2.open(sb32.toString());
                        bufferedReader = new BufferedReader(new InputStreamReader(open));
                        String str202 = str18;
                        while (true) {
                            readLine = bufferedReader.readLine();
                            if (readLine == null) {
                            }
                            open = inputStream4;
                            bufferedReader = r26;
                        }
                        inputStream4 = open;
                        if (bufferedReader != null) {
                        }
                        str16 = str202;
                        str9 = str16;
                        inputStream3 = inputStream4;
                        if (inputStream3 != null) {
                        }
                        str10 = "Load, can't delete opt dir";
                        file = new File(applicationInfo3.dataDir, str);
                        if (file.exists()) {
                        }
                    }
                } catch (Throwable th12) {
                    file2 = file;
                    str11 = "Load, can't delete outputApkFile";
                    str12 = "Load, outputApkVersion: ";
                    th3 = th12;
                }
                AssetManager assets22 = context.getApplicationContext().getAssets();
                StringBuilder sb322 = new StringBuilder();
                sb322.append(str);
                String str1922 = "Load, delete opt dir Throwable: ";
                sb322.append(".md5");
                open = assets22.open(sb322.toString());
                bufferedReader = new BufferedReader(new InputStreamReader(open));
                String str2022 = str18;
                while (true) {
                    readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    inputStream4 = open;
                    try {
                        BufferedReader bufferedReader3 = bufferedReader;
                        if (readLine.length() == 32) {
                            try {
                                str2022 = readLine.toLowerCase();
                                if (Utile.isDebug()) {
                                    Utile.LogDebug(TAG, "Load, outputApkFileMD5: " + str2022);
                                }
                            } catch (Throwable th13) {
                                th6 = th13;
                                bufferedReader = bufferedReader3;
                                try {
                                    if (Utile.isDebug()) {
                                        bufferedReader2 = bufferedReader;
                                        str17 = str2022;
                                    } else {
                                        bufferedReader2 = bufferedReader;
                                        StringBuilder sb4 = new StringBuilder();
                                        str17 = str2022;
                                        try {
                                            sb4.append("Load, read md5 file Throwable: ");
                                            sb4.append(th6.toString());
                                            Utile.LogWarn(TAG, sb4.toString());
                                        } catch (Throwable th14) {
                                            th2 = th14;
                                            inputStream = inputStream4;
                                            str2022 = str17;
                                            if (Utile.isDebug()) {
                                            }
                                            inputStream3 = inputStream2;
                                            str9 = str8;
                                            if (inputStream3 != null) {
                                            }
                                            str10 = "Load, can't delete opt dir";
                                            file = new File(applicationInfo3.dataDir, str);
                                            if (file.exists()) {
                                            }
                                        }
                                    }
                                    bufferedReader = bufferedReader2;
                                    str2022 = str17;
                                    if (bufferedReader != null) {
                                    }
                                    str16 = str2022;
                                    str9 = str16;
                                    inputStream3 = inputStream4;
                                } catch (Throwable th15) {
                                    th7 = th15;
                                    th2 = th7;
                                    inputStream = inputStream4;
                                    if (Utile.isDebug()) {
                                    }
                                    inputStream3 = inputStream2;
                                    str9 = str8;
                                    if (inputStream3 != null) {
                                    }
                                    str10 = "Load, can't delete opt dir";
                                    file = new File(applicationInfo3.dataDir, str);
                                    if (file.exists()) {
                                    }
                                }
                                if (inputStream3 != null) {
                                }
                                str10 = "Load, can't delete opt dir";
                                file = new File(applicationInfo3.dataDir, str);
                                if (file.exists()) {
                                }
                            }
                        }
                        open = inputStream4;
                        bufferedReader = bufferedReader3;
                    } catch (Throwable th16) {
                        th = th16;
                        th6 = th;
                        if (Utile.isDebug()) {
                        }
                        bufferedReader = bufferedReader2;
                        str2022 = str17;
                        if (bufferedReader != null) {
                        }
                        str16 = str2022;
                        str9 = str16;
                        inputStream3 = inputStream4;
                        if (inputStream3 != null) {
                        }
                        str10 = "Load, can't delete opt dir";
                        file = new File(applicationInfo3.dataDir, str);
                        if (file.exists()) {
                        }
                    }
                }
                inputStream4 = open;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th17) {
                        try {
                            if (Utile.isDebug()) {
                                StringBuilder sb5 = new StringBuilder();
                                str16 = str2022;
                                try {
                                    sb5.append("Load, close md5 file BufferedReader Throwable: ");
                                    sb5.append(th17.toString());
                                    Utile.LogWarn(TAG, sb5.toString());
                                } catch (Throwable th18) {
                                    th2 = th18;
                                    str2022 = str16;
                                    inputStream = inputStream4;
                                    if (Utile.isDebug()) {
                                        inputStream2 = inputStream;
                                        StringBuilder sb6 = new StringBuilder();
                                        str8 = str2022;
                                        sb6.append("Load, open md5 file Throwable: ");
                                        sb6.append(th2.toString());
                                        Utile.LogWarn(TAG, sb6.toString());
                                    } else {
                                        inputStream2 = inputStream;
                                        str8 = str2022;
                                    }
                                    inputStream3 = inputStream2;
                                    str9 = str8;
                                    if (inputStream3 != null) {
                                    }
                                    str10 = "Load, can't delete opt dir";
                                    file = new File(applicationInfo3.dataDir, str);
                                    if (file.exists()) {
                                    }
                                }
                            }
                        } catch (Throwable th19) {
                            th7 = th19;
                            th2 = th7;
                            inputStream = inputStream4;
                            if (Utile.isDebug()) {
                            }
                            inputStream3 = inputStream2;
                            str9 = str8;
                            if (inputStream3 != null) {
                            }
                            str10 = "Load, can't delete opt dir";
                            file = new File(applicationInfo3.dataDir, str);
                            if (file.exists()) {
                            }
                        }
                    }
                }
                str16 = str2022;
                str9 = str16;
                inputStream3 = inputStream4;
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                    } catch (Throwable th20) {
                        if (Utile.isDebug()) {
                            StringBuilder sb7 = new StringBuilder();
                            str10 = "Load, can't delete opt dir";
                            sb7.append("Load, close md5 file Throwable: ");
                            sb7.append(th20.toString());
                            Utile.LogWarn(TAG, sb7.toString());
                        }
                    }
                }
                str10 = "Load, can't delete opt dir";
                file = new File(applicationInfo3.dataDir, str);
                if (file.exists()) {
                    file2 = file;
                    str11 = "Load, can't delete outputApkFile";
                    str12 = "Load, outputApkVersion: ";
                    z = true;
                    File file6 = new File(applicationInfo3.dataDir, "opt");
                    if (!z) {
                    }
                    applicationInfo = applicationInfo3;
                    file3 = file2;
                    if (open2 != null) {
                    }
                    if (file3.exists()) {
                    }
                } else {
                    try {
                        if (str9 != null) {
                            try {
                            } catch (Throwable th21) {
                                str12 = "Load, outputApkVersion: ";
                                th3 = th21;
                                file2 = file;
                                str11 = "Load, can't delete outputApkFile";
                                str13 = str18;
                                z = true;
                                if (Utile.isDebug()) {
                                }
                                str18 = str13;
                                File file62 = new File(applicationInfo3.dataDir, "opt");
                                if (!z) {
                                }
                                applicationInfo = applicationInfo3;
                                file3 = file2;
                                if (open2 != null) {
                                }
                                if (file3.exists()) {
                                }
                            }
                            if (str9.length() == 32) {
                                readFromFile = Utile.readFromFile(context, "lastOutputApkFileMD5");
                                try {
                                    if (Utile.isDebug()) {
                                        StringBuilder sb8 = new StringBuilder();
                                        str12 = "Load, outputApkVersion: ";
                                        try {
                                            sb8.append("Load, lastOutputApkFileMD5: ");
                                            sb8.append(readFromFile);
                                            Utile.LogDebug(TAG, sb8.toString());
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th3 = th;
                                            file2 = file;
                                            str13 = readFromFile;
                                            str11 = "Load, can't delete outputApkFile";
                                            z = true;
                                            if (Utile.isDebug()) {
                                                Utile.LogWarn(TAG, "Load, 1, exists outputApkFile Throwable: " + th3.toString());
                                            }
                                            str18 = str13;
                                            File file622 = new File(applicationInfo3.dataDir, "opt");
                                            if (!z) {
                                            }
                                            applicationInfo = applicationInfo3;
                                            file3 = file2;
                                            if (open2 != null) {
                                            }
                                            if (file3.exists()) {
                                            }
                                        }
                                    } else {
                                        str12 = "Load, outputApkVersion: ";
                                    }
                                } catch (Throwable th23) {
                                    th = th23;
                                    str12 = "Load, outputApkVersion: ";
                                }
                                if (readFromFile != null && !readFromFile.isEmpty()) {
                                    if (readFromFile.toLowerCase().contentEquals(str9.toLowerCase())) {
                                        z4 = false;
                                        z5 = false;
                                    } else {
                                        z4 = false;
                                        z5 = true;
                                    }
                                    z6 = false;
                                    if (z4) {
                                        str11 = "Load, can't delete outputApkFile";
                                        try {
                                            long length = file.length();
                                            str13 = readFromFile;
                                            try {
                                                file2 = file;
                                                long available = open2.available();
                                                try {
                                                    if (Utile.isDebug()) {
                                                        StringBuilder sb9 = new StringBuilder();
                                                        z7 = z5;
                                                        try {
                                                            sb9.append("Load, apk file old size: ");
                                                            sb9.append(length);
                                                            sb9.append(", new size: ");
                                                            sb9.append(available);
                                                            Utile.LogDebug(TAG, sb9.toString());
                                                        } catch (Throwable th24) {
                                                            th = th24;
                                                            Throwable th25 = th;
                                                            try {
                                                                if (Utile.isDebug()) {
                                                                    Utile.LogWarn(TAG, "Load, apk file available Throwable: " + th25.toString());
                                                                }
                                                                z = z7;
                                                                if (z6) {
                                                                }
                                                            } catch (Throwable th26) {
                                                                th3 = th26;
                                                                z = z7;
                                                                if (Utile.isDebug()) {
                                                                }
                                                                str18 = str13;
                                                                File file6222 = new File(applicationInfo3.dataDir, "opt");
                                                                if (!z) {
                                                                }
                                                                applicationInfo = applicationInfo3;
                                                                file3 = file2;
                                                                if (open2 != null) {
                                                                }
                                                                if (file3.exists()) {
                                                                }
                                                            }
                                                            str18 = str13;
                                                            File file62222 = new File(applicationInfo3.dataDir, "opt");
                                                            if (!z) {
                                                            }
                                                            applicationInfo = applicationInfo3;
                                                            file3 = file2;
                                                            if (open2 != null) {
                                                            }
                                                            if (file3.exists()) {
                                                            }
                                                        }
                                                    } else {
                                                        z7 = z5;
                                                    }
                                                    z = length == available ? false : z7;
                                                    z6 = false;
                                                } catch (Throwable th27) {
                                                    th = th27;
                                                    z7 = z5;
                                                    Throwable th252 = th;
                                                    if (Utile.isDebug()) {
                                                    }
                                                    z = z7;
                                                    if (z6) {
                                                    }
                                                    str18 = str13;
                                                    File file622222 = new File(applicationInfo3.dataDir, "opt");
                                                    if (!z) {
                                                    }
                                                    applicationInfo = applicationInfo3;
                                                    file3 = file2;
                                                    if (open2 != null) {
                                                    }
                                                    if (file3.exists()) {
                                                    }
                                                }
                                            } catch (Throwable th28) {
                                                th = th28;
                                                file2 = file;
                                            }
                                        } catch (Throwable th29) {
                                            th = th29;
                                            file2 = file;
                                            str13 = readFromFile;
                                        }
                                        if (z6 && str6 != null) {
                                            try {
                                                if (!str6.isEmpty()) {
                                                    String readFromFile2 = Utile.readFromFile(context, "lastOutputApkVersion");
                                                    if (Utile.isDebug()) {
                                                        Utile.LogDebug(TAG, "Load, lastOutputApkVersion: " + readFromFile2);
                                                    }
                                                    if (readFromFile2 != null && !readFromFile2.isEmpty()) {
                                                        if (readFromFile2.contentEquals(str6)) {
                                                            z = false;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th30) {
                                                th3 = th30;
                                                if (Utile.isDebug()) {
                                                }
                                                str18 = str13;
                                                File file6222222 = new File(applicationInfo3.dataDir, "opt");
                                                if (!z) {
                                                }
                                                applicationInfo = applicationInfo3;
                                                file3 = file2;
                                                if (open2 != null) {
                                                }
                                                if (file3.exists()) {
                                                }
                                            }
                                        }
                                        str18 = str13;
                                        File file62222222 = new File(applicationInfo3.dataDir, "opt");
                                        if (!z) {
                                            if (str9 != null && str9.length() == 32 && (str18 == null || str18.isEmpty())) {
                                                Utile.writeToFile(context, "lastOutputApkFileMD5", str9);
                                            }
                                        } else {
                                            if (Utile.isDebug()) {
                                                Utile.LogDebug(TAG, "Load, use outputApkFile, try to delete...");
                                            }
                                            try {
                                                if (file2.exists()) {
                                                    if (!file2.delete()) {
                                                        if (Utile.isDebug()) {
                                                            String str21 = str11;
                                                            Utile.LogError(TAG, str21);
                                                            Utile.toastMakeText(context, str21);
                                                        }
                                                    } else if (Utile.isDebug()) {
                                                        Utile.LogDebug(TAG, "Load, delete outputApkFile");
                                                    }
                                                }
                                            } catch (Throwable th31) {
                                                if (Utile.isDebug()) {
                                                    Utile.LogError(TAG, "Load, delete outputApkFile Throwable: " + th31.toString());
                                                    Utile.toastMakeText(context, "Load, delete outputApkFile Throwable: " + th31.toString());
                                                }
                                            }
                                            if (open2 != null) {
                                                try {
                                                    file4 = new File(applicationInfo3.dataDir, str);
                                                    try {
                                                        fileOutputStream = new FileOutputStream(file4);
                                                        try {
                                                            if (Utile.isDebug()) {
                                                                try {
                                                                    currentTimeMillis = System.currentTimeMillis();
                                                                    Utile.LogDebug(TAG, "Load, copy apk file beign time: " + currentTimeMillis);
                                                                } catch (Throwable th32) {
                                                                    th4 = th32;
                                                                    applicationInfo = applicationInfo3;
                                                                    file3 = file4;
                                                                }
                                                            } else {
                                                                currentTimeMillis = 0;
                                                            }
                                                            bArr = new byte[8192];
                                                        } catch (Throwable th33) {
                                                            th = th33;
                                                            applicationInfo = applicationInfo3;
                                                        }
                                                    } catch (Throwable th34) {
                                                        applicationInfo = applicationInfo3;
                                                        th4 = th34;
                                                        file3 = file4;
                                                        fileOutputStream = null;
                                                        if (Utile.isDebug()) {
                                                        }
                                                        if (fileOutputStream != null) {
                                                        }
                                                        if (open2 != null) {
                                                        }
                                                        if (file3.exists()) {
                                                        }
                                                    }
                                                } catch (Throwable th35) {
                                                    applicationInfo = applicationInfo3;
                                                    th4 = th35;
                                                    file3 = file2;
                                                }
                                                while (true) {
                                                    int read = open2.read(bArr);
                                                    applicationInfo = applicationInfo3;
                                                    if (read == -1) {
                                                        break;
                                                    }
                                                    try {
                                                        fileOutputStream.write(bArr, 0, read);
                                                        applicationInfo3 = applicationInfo;
                                                    } catch (Throwable th36) {
                                                        th = th36;
                                                    }
                                                    th = th36;
                                                    th4 = th;
                                                    file3 = file4;
                                                    if (Utile.isDebug()) {
                                                        StringBuilder sb10 = new StringBuilder();
                                                        String str22 = str5;
                                                        sb10.append(str22);
                                                        sb10.append(th4.toString());
                                                        Utile.LogError(TAG, sb10.toString());
                                                        Utile.toastMakeText(context, str22 + th4.toString());
                                                    }
                                                    if (fileOutputStream != null) {
                                                        try {
                                                            fileOutputStream.close();
                                                        } catch (Throwable th37) {
                                                            if (Utile.isDebug()) {
                                                                Utile.LogWarn(TAG, "Load, close apkFileOutputStream Throwable: " + th37.toString());
                                                            }
                                                        }
                                                    }
                                                    if (open2 != null) {
                                                        try {
                                                            open2.close();
                                                        } catch (Throwable th38) {
                                                            if (Utile.isDebug()) {
                                                                Utile.LogWarn(TAG, "Load, close apkInputStream Throwable: " + th38.toString());
                                                            }
                                                        }
                                                    }
                                                    if (file3.exists()) {
                                                        return;
                                                    }
                                                    try {
                                                        boolean canUseNewMechanism = canUseNewMechanism(context);
                                                        if (Utile.isDebug()) {
                                                            Utile.LogDebug(TAG, "Load, useNewMechanism: " + canUseNewMechanism);
                                                        }
                                                        long currentTimeMillis3 = System.currentTimeMillis();
                                                        try {
                                                            if (!file62222222.exists()) {
                                                                file62222222.mkdir();
                                                            }
                                                            applicationInfo2 = applicationInfo;
                                                        } catch (Throwable th39) {
                                                            applicationInfo2 = applicationInfo;
                                                            File file7 = new File(applicationInfo2.dataDir);
                                                            if (Utile.isDebug()) {
                                                                StringBuilder sb11 = new StringBuilder();
                                                                String str23 = str2;
                                                                sb11.append(str23);
                                                                sb11.append(th39.toString());
                                                                Utile.LogError(TAG, sb11.toString());
                                                                Utile.toastMakeText(context, str23 + th39.toString());
                                                            }
                                                            file62222222 = file7;
                                                        }
                                                        if (Build.VERSION.SDK_INT > 8) {
                                                            str14 = applicationInfo2.nativeLibraryDir;
                                                        } else {
                                                            str14 = "/data/data/" + applicationInfo2.packageName + "/lib/";
                                                        }
                                                        ClassLoader classLoader = context.getApplicationContext().getClassLoader();
                                                        if (Utile.isDebug()) {
                                                            Utile.LogDebug(TAG, "Load, pathClassLoaderParent: " + classLoader.getParent().toString());
                                                            Utile.LogDebug(TAG, "Load, pathClassLoader: " + classLoader.toString());
                                                        }
                                                        if (canUseNewMechanism) {
                                                            dexClassLoader = new DexClassLoader(file3.getAbsolutePath(), file62222222.getAbsolutePath(), str14, classLoader);
                                                            try {
                                                                if (Utile.isDebug()) {
                                                                    try {
                                                                        currentTimeMillis2 = System.currentTimeMillis();
                                                                    } catch (Throwable th40) {
                                                                        th5 = th40;
                                                                        file5 = file62222222;
                                                                        j = currentTimeMillis3;
                                                                        str15 = str14;
                                                                        z3 = true;
                                                                        setNewMechanismError(context, th5.toString());
                                                                        if (Utile.isDebug()) {
                                                                        }
                                                                        z2 = z3;
                                                                        if (z2) {
                                                                        }
                                                                        if (Utile.isDebug()) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    currentTimeMillis2 = 0;
                                                                }
                                                                pathList = getPathList(classLoader);
                                                                if (pathList == null) {
                                                                    setNewMechanismError(context, "pathClassLoaderPathList is null");
                                                                }
                                                                dexElements = getDexElements(pathList);
                                                                if (dexElements == null) {
                                                                    setNewMechanismError(context, "pathClassLoaderDexElements is null");
                                                                }
                                                                pathList2 = getPathList(dexClassLoader);
                                                                if (pathList2 == null) {
                                                                    j = currentTimeMillis3;
                                                                    try {
                                                                        setNewMechanismError(context, "dexClassLoaderPathList is null");
                                                                    } catch (Throwable th41) {
                                                                        th5 = th41;
                                                                        file5 = file62222222;
                                                                        str15 = str14;
                                                                        z3 = true;
                                                                        setNewMechanismError(context, th5.toString());
                                                                        if (Utile.isDebug()) {
                                                                            Utile.LogError(TAG, "Load, merge dexElements Throwable: " + th5.toString());
                                                                            Utile.toastMakeText(context, "Load, merge dexElements Throwable: " + th5.toString());
                                                                        }
                                                                        z2 = z3;
                                                                        if (z2) {
                                                                        }
                                                                        if (Utile.isDebug()) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    j = currentTimeMillis3;
                                                                }
                                                            } catch (Throwable th42) {
                                                                th = th42;
                                                                file5 = file62222222;
                                                                j = currentTimeMillis3;
                                                            }
                                                            try {
                                                                Object dexElements2 = getDexElements(pathList2);
                                                                if (dexElements2 == null) {
                                                                    setNewMechanismError(context, "dexClassLoaderDexElements is null");
                                                                }
                                                                if (dexElements == null || dexElements2 == null) {
                                                                    file5 = file62222222;
                                                                    str15 = str14;
                                                                    z2 = true;
                                                                } else {
                                                                    Object combineArray2 = combineArray(dexElements2, dexElements);
                                                                    try {
                                                                        try {
                                                                            if (combineArray2 == null) {
                                                                                setNewMechanismError(context, "combineArray pathClassLoaderDexElements is null");
                                                                                file5 = file62222222;
                                                                                str15 = str14;
                                                                            } else {
                                                                                str15 = str14;
                                                                                try {
                                                                                    file5 = file62222222;
                                                                                    try {
                                                                                        if (!setField(pathList, pathList.getClass(), "dexElements", combineArray2)) {
                                                                                            setNewMechanismError(context, "set combineArray pathClassLoaderDexElements false");
                                                                                        } else {
                                                                                            z3 = false;
                                                                                            combineArray = combineArray(dexElements, dexElements2);
                                                                                            if (combineArray != null) {
                                                                                                setNewMechanismError(context, "combineArray dexClassLoaderDexElements is null");
                                                                                            } else if (!setField(pathList2, pathList2.getClass(), "dexElements", combineArray)) {
                                                                                                setNewMechanismError(context, "set combineArray dexClassLoaderDexElements false");
                                                                                            } else {
                                                                                                z2 = false;
                                                                                                if (Utile.isDebug()) {
                                                                                                    Utile.LogDebug(TAG, "Load, merge dexElements completed. deltaTime: " + (System.currentTimeMillis() - currentTimeMillis2) + " milliseconds");
                                                                                                    StringBuilder sb12 = new StringBuilder();
                                                                                                    sb12.append("Load, pathClassLoaderParent: ");
                                                                                                    sb12.append(classLoader.getParent().toString());
                                                                                                    Utile.LogDebug(TAG, sb12.toString());
                                                                                                    Utile.LogDebug(TAG, "Load, pathClassLoader: " + classLoader.toString());
                                                                                                    Utile.LogDebug(TAG, "Load, dexClassLoaderParent: " + dexClassLoader.getParent().toString());
                                                                                                    Utile.LogDebug(TAG, "Load, dexClassLoader: " + dexClassLoader.toString());
                                                                                                }
                                                                                            }
                                                                                            z2 = true;
                                                                                            if (Utile.isDebug()) {
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th43) {
                                                                                        th = th43;
                                                                                        th5 = th;
                                                                                        z3 = true;
                                                                                        setNewMechanismError(context, th5.toString());
                                                                                        if (Utile.isDebug()) {
                                                                                        }
                                                                                        z2 = z3;
                                                                                        if (z2) {
                                                                                        }
                                                                                        if (Utile.isDebug()) {
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th44) {
                                                                                    th = th44;
                                                                                    file5 = file62222222;
                                                                                }
                                                                            }
                                                                            if (Utile.isDebug()) {
                                                                            }
                                                                        } catch (Throwable th45) {
                                                                            th5 = th45;
                                                                            z3 = z2;
                                                                            setNewMechanismError(context, th5.toString());
                                                                            if (Utile.isDebug()) {
                                                                            }
                                                                            z2 = z3;
                                                                            if (z2) {
                                                                            }
                                                                            if (Utile.isDebug()) {
                                                                            }
                                                                        }
                                                                        combineArray = combineArray(dexElements, dexElements2);
                                                                        if (combineArray != null) {
                                                                        }
                                                                        z2 = true;
                                                                    } catch (Throwable th46) {
                                                                        th5 = th46;
                                                                    }
                                                                    z3 = true;
                                                                }
                                                            } catch (Throwable th47) {
                                                                th = th47;
                                                                file5 = file62222222;
                                                                str15 = str14;
                                                                th5 = th;
                                                                z3 = true;
                                                                setNewMechanismError(context, th5.toString());
                                                                if (Utile.isDebug()) {
                                                                }
                                                                z2 = z3;
                                                                if (z2) {
                                                                }
                                                                if (Utile.isDebug()) {
                                                                }
                                                            }
                                                        } else {
                                                            file5 = file62222222;
                                                            j = currentTimeMillis3;
                                                            str15 = str14;
                                                            z2 = true;
                                                            dexClassLoader = null;
                                                        }
                                                        if (z2) {
                                                            dexClassLoader = new DexClassLoader(file3.getAbsolutePath(), file5.getAbsolutePath(), str15, classLoader.getParent());
                                                            try {
                                                                Field declaredField = ClassLoader.class.getDeclaredField("parent");
                                                                declaredField.setAccessible(true);
                                                                declaredField.set(classLoader, dexClassLoader);
                                                            } catch (Throwable th48) {
                                                                if (Utile.isDebug()) {
                                                                    Utile.LogError(TAG, "Load, set parent Throwable: " + th48.toString());
                                                                    Utile.toastMakeText(context, "Load, set parent Throwable: " + th48.toString());
                                                                }
                                                            }
                                                        }
                                                        if (Utile.isDebug()) {
                                                            return;
                                                        }
                                                        Utile.LogDebug(TAG, "Load, load dex completed. deltaTime: " + (System.currentTimeMillis() - j) + " milliseconds");
                                                        StringBuilder sb13 = new StringBuilder();
                                                        sb13.append("Load, pathClassLoaderParent: ");
                                                        sb13.append(classLoader.getParent().toString());
                                                        Utile.LogDebug(TAG, sb13.toString());
                                                        Utile.LogDebug(TAG, "Load, pathClassLoader: " + classLoader.toString());
                                                        Utile.LogDebug(TAG, "Load, dexClassLoaderParent: " + dexClassLoader.getParent().toString());
                                                        Utile.LogDebug(TAG, "Load, dexClassLoader: " + dexClassLoader.toString());
                                                        return;
                                                    } catch (Throwable th49) {
                                                        if (Utile.isDebug()) {
                                                            StringBuilder sb14 = new StringBuilder();
                                                            String str24 = str3;
                                                            sb14.append(str24);
                                                            sb14.append(th49.toString());
                                                            Utile.LogError(TAG, sb14.toString());
                                                            Utile.toastMakeText(context, str24 + th49.toString());
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                fileOutputStream.flush();
                                                if (Utile.isDebug()) {
                                                    Utile.LogDebug(TAG, "Load, copy apk file delta time: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                                                }
                                                if (str6 != null && !str6.isEmpty()) {
                                                    Utile.writeToFile(context, "lastOutputApkVersion", str6);
                                                }
                                                if (str9 != null && str9.length() == 32) {
                                                    Utile.writeToFile(context, "lastOutputApkFileMD5", str9);
                                                }
                                                if (Utile.isDebug()) {
                                                    Utile.LogDebug(TAG, str12 + str6 + ", outputApkFileMD5: " + str9 + ", outputApkFile: " + file4.getAbsolutePath());
                                                }
                                                if (file62222222.exists()) {
                                                    if (!file62222222.delete()) {
                                                        if (Utile.isDebug()) {
                                                            String str25 = str10;
                                                            Utile.LogError(TAG, str25);
                                                            Utile.toastMakeText(context, str25);
                                                        }
                                                    } else if (Utile.isDebug()) {
                                                        Utile.LogDebug(TAG, "Load, delete opt dir");
                                                    }
                                                }
                                                file3 = file4;
                                                if (fileOutputStream != null) {
                                                }
                                                if (open2 != null) {
                                                }
                                                if (file3.exists()) {
                                                }
                                            }
                                        }
                                        applicationInfo = applicationInfo3;
                                        file3 = file2;
                                        if (open2 != null) {
                                        }
                                        if (file3.exists()) {
                                        }
                                    } else {
                                        file2 = file;
                                        str13 = readFromFile;
                                        str11 = "Load, can't delete outputApkFile";
                                        z7 = z5;
                                    }
                                    z = z7;
                                    if (z6) {
                                        if (!str6.isEmpty()) {
                                        }
                                    }
                                    str18 = str13;
                                    File file622222222 = new File(applicationInfo3.dataDir, "opt");
                                    if (!z) {
                                    }
                                    applicationInfo = applicationInfo3;
                                    file3 = file2;
                                    if (open2 != null) {
                                    }
                                    if (file3.exists()) {
                                    }
                                }
                                z4 = true;
                                z5 = true;
                                z6 = true;
                                if (z4) {
                                }
                                z = z7;
                                if (z6) {
                                }
                                str18 = str13;
                                File file6222222222 = new File(applicationInfo3.dataDir, "opt");
                                if (!z) {
                                }
                                applicationInfo = applicationInfo3;
                                file3 = file2;
                                if (open2 != null) {
                                }
                                if (file3.exists()) {
                                }
                            }
                        }
                        if (file3.exists()) {
                        }
                    } catch (Throwable th50) {
                        if (Utile.isDebug()) {
                            StringBuilder sb15 = new StringBuilder();
                            String str26 = str4;
                            sb15.append(str26);
                            sb15.append(th50.toString());
                            Utile.LogError(TAG, sb15.toString());
                            Utile.toastMakeText(context, str26 + th50.toString());
                            return;
                        }
                        return;
                    }
                    str12 = "Load, outputApkVersion: ";
                    readFromFile = str18;
                    z4 = true;
                    z5 = true;
                    z6 = true;
                    if (z4) {
                    }
                    z = z7;
                    if (z6) {
                    }
                    str18 = str13;
                    File file62222222222 = new File(applicationInfo3.dataDir, "opt");
                    if (!z) {
                    }
                    applicationInfo = applicationInfo3;
                    file3 = file2;
                    if (open2 != null) {
                    }
                }
            } catch (Throwable unused) {
                Utile.isDebug();
            }
        } catch (Throwable th51) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "Load, Throwable: " + th51.toString());
                Utile.toastMakeText(context, "Load, Throwable: " + th51.toString());
            }
        }
    }

    public static String getNewMechanismError(Context context) {
        return context == null ? "context == null" : Utile.readFromFile(context, "NewMechanismError");
    }

    private static void setNewMechanismError(Context context, String str) {
        if (context == null) {
            return;
        }
        Utile.writeToFile(context, "NewMechanismError", str);
    }

    private static boolean canUseNewMechanism(Context context) {
        if (context == null) {
            return false;
        }
        String newMechanismError = getNewMechanismError(context);
        return newMechanismError == null || newMechanismError.isEmpty();
    }

    private static Object getPathList(ClassLoader classLoader) {
        try {
            return getField(classLoader, Class.forName("dalvik.system.BaseDexClassLoader"), "pathList");
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return null;
            }
            Utile.LogError(TAG, "getPathList, Throwable: " + th.toString());
            return null;
        }
    }

    private static Object getDexElements(Object obj) {
        return getField(obj, obj.getClass(), "dexElements");
    }

    private static Object getField(Object obj, Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return null;
            }
            Utile.LogError(TAG, "getField, Throwable: " + th.toString());
            return null;
        }
    }

    private static boolean setField(Object obj, Class<?> cls, String str, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
            return true;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogError(TAG, "setField, Throwable: " + th.toString());
            return false;
        }
    }

    private static Object combineArray(Object obj, Object obj2) {
        Object obj3 = null;
        if (obj == null && obj2 == null) {
            return null;
        }
        if (obj == null) {
            return obj2;
        }
        if (obj2 == null) {
            return obj;
        }
        try {
            Class<?> componentType = obj.getClass().getComponentType();
            int length = Array.getLength(obj);
            int length2 = Array.getLength(obj2);
            obj3 = Array.newInstance(componentType, length + length2);
            System.arraycopy(obj, 0, obj3, 0, length);
            System.arraycopy(obj2, 0, obj3, length, length2);
            return obj3;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return obj3;
            }
            Utile.LogError(TAG, "combineArray, Throwable: " + th.toString());
            return obj3;
        }
    }
}
