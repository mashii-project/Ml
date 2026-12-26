package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class cd {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3070a = new com.google.android.play.core.internal.ag("ExtractorTaskFinder");

    /* renamed from: b, reason: collision with root package name */
    private final ca f3071b;

    /* renamed from: c, reason: collision with root package name */
    private final au f3072c;
    private final bc d;
    private final com.google.android.play.core.common.a e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public cd(ca caVar, au auVar, bc bcVar, com.google.android.play.core.common.a aVar) {
        this.f3071b = caVar;
        this.f3072c = auVar;
        this.d = bcVar;
        this.e = aVar;
    }

    private final boolean b(bx bxVar, by byVar) {
        au auVar = this.f3072c;
        bw bwVar = bxVar.f3058c;
        return new cz(auVar, bwVar.f3053a, bxVar.f3057b, bwVar.f3054b, byVar.f3059a).l();
    }

    private static boolean c(by byVar) {
        int i = byVar.f;
        return i == 1 || i == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        if (r0 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cc a() {
        cc ccVar;
        int i;
        try {
            this.f3071b.a();
            ArrayList arrayList = new ArrayList();
            for (bx bxVar : this.f3071b.c().values()) {
                if (ck.h(bxVar.f3058c.f3055c)) {
                    arrayList.add(bxVar);
                }
            }
            bi biVar = null;
            if (!arrayList.isEmpty()) {
                if (this.e.a()) {
                    Map<String, Long> c2 = this.f3072c.c();
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            ccVar = null;
                            break;
                        }
                        bx bxVar2 = (bx) it.next();
                        Long l = c2.get(bxVar2.f3058c.f3053a);
                        if (l != null && bxVar2.f3058c.f3054b == l.longValue()) {
                            f3070a.a("Found promote pack task for session %s with pack %s.", Integer.valueOf(bxVar2.f3056a), bxVar2.f3058c.f3053a);
                            int i2 = bxVar2.f3056a;
                            String str = bxVar2.f3058c.f3053a;
                            this.f3072c.t(str);
                            int i3 = bxVar2.f3057b;
                            bw bwVar = bxVar2.f3058c;
                            ccVar = new cc(i2, str, null);
                            break;
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        ccVar = null;
                        break;
                    }
                    bx bxVar3 = (bx) it2.next();
                    try {
                        au auVar = this.f3072c;
                        bw bwVar2 = bxVar3.f3058c;
                        if (auVar.k(bwVar2.f3053a, bxVar3.f3057b, bwVar2.f3054b) == bxVar3.f3058c.e.size()) {
                            f3070a.a("Found final move task for session %s with pack %s.", Integer.valueOf(bxVar3.f3056a), bxVar3.f3058c.f3053a);
                            int i4 = bxVar3.f3056a;
                            bw bwVar3 = bxVar3.f3058c;
                            ccVar = new cq(i4, bwVar3.f3053a, bxVar3.f3057b, bwVar3.f3054b);
                            break;
                        }
                    } catch (IOException e) {
                        throw new bk(String.format("Failed to check number of completed merges for session %s, pack %s", Integer.valueOf(bxVar3.f3056a), bxVar3.f3058c.f3053a), e, bxVar3.f3056a);
                    }
                }
                if (ccVar == null) {
                    Iterator it3 = arrayList.iterator();
                    loop3: while (true) {
                        if (!it3.hasNext()) {
                            ccVar = null;
                            break;
                        }
                        bx bxVar4 = (bx) it3.next();
                        if (ck.h(bxVar4.f3058c.f3055c)) {
                            for (by byVar : bxVar4.f3058c.e) {
                                au auVar2 = this.f3072c;
                                bw bwVar4 = bxVar4.f3058c;
                                if (auVar2.i(bwVar4.f3053a, bxVar4.f3057b, bwVar4.f3054b, byVar.f3059a).exists()) {
                                    f3070a.a("Found merge task for session %s with pack %s and slice %s.", Integer.valueOf(bxVar4.f3056a), bxVar4.f3058c.f3053a, byVar.f3059a);
                                    int i5 = bxVar4.f3056a;
                                    bw bwVar5 = bxVar4.f3058c;
                                    ccVar = new cn(i5, bwVar5.f3053a, bxVar4.f3057b, bwVar5.f3054b, byVar.f3059a);
                                    break loop3;
                                }
                            }
                        }
                    }
                    if (ccVar == null) {
                        Iterator it4 = arrayList.iterator();
                        loop5: while (true) {
                            if (!it4.hasNext()) {
                                ccVar = null;
                                break;
                            }
                            bx bxVar5 = (bx) it4.next();
                            if (ck.h(bxVar5.f3058c.f3055c)) {
                                for (by byVar2 : bxVar5.f3058c.e) {
                                    if (b(bxVar5, byVar2)) {
                                        au auVar3 = this.f3072c;
                                        bw bwVar6 = bxVar5.f3058c;
                                        if (auVar3.h(bwVar6.f3053a, bxVar5.f3057b, bwVar6.f3054b, byVar2.f3059a).exists()) {
                                            f3070a.a("Found verify task for session %s with pack %s and slice %s.", Integer.valueOf(bxVar5.f3056a), bxVar5.f3058c.f3053a, byVar2.f3059a);
                                            int i6 = bxVar5.f3056a;
                                            bw bwVar7 = bxVar5.f3058c;
                                            String str2 = bwVar7.f3053a;
                                            int i7 = bxVar5.f3057b;
                                            long j = bwVar7.f3054b;
                                            String str3 = byVar2.f3059a;
                                            String str4 = byVar2.f3060b;
                                            long j2 = byVar2.f3061c;
                                            ccVar = new dc(i6, str2, i7, j, str3, str4);
                                            break loop5;
                                        }
                                    }
                                }
                            }
                        }
                        if (ccVar == null) {
                            Iterator it5 = arrayList.iterator();
                            loop7: while (true) {
                                if (!it5.hasNext()) {
                                    biVar = null;
                                    break;
                                }
                                bx bxVar6 = (bx) it5.next();
                                if (ck.h(bxVar6.f3058c.f3055c)) {
                                    Iterator<by> it6 = bxVar6.f3058c.e.iterator();
                                    while (it6.hasNext()) {
                                        by next = it6.next();
                                        if (!c(next)) {
                                            au auVar4 = this.f3072c;
                                            bw bwVar8 = bxVar6.f3058c;
                                            Iterator<by> it7 = it6;
                                            try {
                                                i = new cz(auVar4, bwVar8.f3053a, bxVar6.f3057b, bwVar8.f3054b, next.f3059a).k();
                                            } catch (IOException e2) {
                                                f3070a.b("Slice checkpoint corrupt, restarting extraction. %s", e2);
                                                i = 0;
                                            }
                                            if (i != -1 && next.d.get(i).f3052a) {
                                                f3070a.a("Found extraction task using compression format %s for session %s, pack %s, slice %s, chunk %s.", Integer.valueOf(next.e), Integer.valueOf(bxVar6.f3056a), bxVar6.f3058c.f3053a, next.f3059a, Integer.valueOf(i));
                                                InputStream a2 = this.d.a(bxVar6.f3056a, bxVar6.f3058c.f3053a, next.f3059a, i);
                                                int i8 = bxVar6.f3056a;
                                                bw bwVar9 = bxVar6.f3058c;
                                                String str5 = bwVar9.f3053a;
                                                int i9 = bxVar6.f3057b;
                                                long j3 = bwVar9.f3054b;
                                                String str6 = next.f3059a;
                                                int i10 = next.e;
                                                int size = next.d.size();
                                                bw bwVar10 = bxVar6.f3058c;
                                                biVar = new bi(i8, str5, i9, j3, str6, i10, i, size, bwVar10.d, bwVar10.f3055c, a2);
                                                break loop7;
                                            }
                                            it6 = it7;
                                        }
                                    }
                                }
                            }
                            if (biVar == null) {
                                Iterator it8 = arrayList.iterator();
                                loop9: while (true) {
                                    if (!it8.hasNext()) {
                                        ccVar = null;
                                        break;
                                    }
                                    bx bxVar7 = (bx) it8.next();
                                    if (ck.h(bxVar7.f3058c.f3055c)) {
                                        for (by byVar3 : bxVar7.f3058c.e) {
                                            if (c(byVar3) && byVar3.d.get(0).f3052a && !b(bxVar7, byVar3)) {
                                                f3070a.a("Found patch slice task using patch format %s for session %s, pack %s, slice %s.", Integer.valueOf(byVar3.f), Integer.valueOf(bxVar7.f3056a), bxVar7.f3058c.f3053a, byVar3.f3059a);
                                                InputStream a3 = this.d.a(bxVar7.f3056a, bxVar7.f3058c.f3053a, byVar3.f3059a, 0);
                                                int i11 = bxVar7.f3056a;
                                                String str7 = bxVar7.f3058c.f3053a;
                                                ccVar = new cw(i11, str7, this.f3072c.t(str7), this.f3072c.u(bxVar7.f3058c.f3053a), bxVar7.f3057b, bxVar7.f3058c.f3054b, byVar3.f, byVar3.f3059a, byVar3.f3061c, a3);
                                                break loop9;
                                            }
                                        }
                                    }
                                }
                                if (ccVar == null) {
                                    this.f3071b.b();
                                    return null;
                                }
                            }
                        }
                    }
                }
                return ccVar;
            }
            return biVar;
        } finally {
            this.f3071b.b();
        }
    }
}
