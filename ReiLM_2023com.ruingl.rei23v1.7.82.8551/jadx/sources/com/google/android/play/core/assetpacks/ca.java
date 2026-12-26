package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ca {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3063a = new com.google.android.play.core.internal.ag("ExtractorSessionStoreView");

    /* renamed from: b, reason: collision with root package name */
    private final au f3064b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.internal.ca<t> f3065c;
    private final bo d;
    private final com.google.android.play.core.internal.ca<Executor> e;
    private final Map<Integer, bx> f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private final ReentrantLock f3066g = new ReentrantLock();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ca(au auVar, com.google.android.play.core.internal.ca<t> caVar, bo boVar, com.google.android.play.core.internal.ca<Executor> caVar2) {
        this.f3064b = auVar;
        this.f3065c = caVar;
        this.d = boVar;
        this.e = caVar2;
    }

    private final Map<String, bx> q(List<String> list) {
        return (Map) r(new bt(this, list, null));
    }

    private final <T> T r(bz<T> bzVar) {
        try {
            a();
            return bzVar.a();
        } finally {
            b();
        }
    }

    private final bx s(int i) {
        Map<Integer, bx> map = this.f;
        Integer valueOf = Integer.valueOf(i);
        bx bxVar = map.get(valueOf);
        if (bxVar != null) {
            return bxVar;
        }
        throw new bk(String.format("Could not find session %d while trying to get it", valueOf), i);
    }

    private static String t(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new bk("Session without pack received.");
        }
        return stringArrayList.get(0);
    }

    private static <T> List<T> u(List<T> list) {
        return list == null ? Collections.emptyList() : list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f3066g.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        this.f3066g.unlock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<Integer, bx> c() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean d(Bundle bundle) {
        return ((Boolean) r(new bq(this, bundle, null))).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean e(Bundle bundle) {
        return ((Boolean) r(new bq(this, bundle))).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(final String str, final int i, final long j) {
        r(new bz(this, str, i, j) { // from class: com.google.android.play.core.assetpacks.br

            /* renamed from: a, reason: collision with root package name */
            private final ca f3041a;

            /* renamed from: b, reason: collision with root package name */
            private final String f3042b;

            /* renamed from: c, reason: collision with root package name */
            private final int f3043c;
            private final long d;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f3041a = this;
                this.f3042b = str;
                this.f3043c = i;
                this.d = j;
            }

            @Override // com.google.android.play.core.assetpacks.bz
            public final Object a() {
                this.f3041a.m(this.f3042b, this.f3043c, this.d);
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i) {
        r(new bs(this, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<String, Integer> h(List<String> list) {
        return (Map) r(new bt(this, list));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Map i(List list) {
        int i;
        Map<String, bx> q = q(list);
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            final bx bxVar = q.get(str);
            if (bxVar == null) {
                i = 8;
            } else {
                if (ck.f(bxVar.f3058c.f3055c)) {
                    try {
                        bxVar.f3058c.f3055c = 6;
                        this.e.a().execute(new Runnable(this, bxVar) { // from class: com.google.android.play.core.assetpacks.bu

                            /* renamed from: a, reason: collision with root package name */
                            private final ca f3050a;

                            /* renamed from: b, reason: collision with root package name */
                            private final bx f3051b;

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f3050a = this;
                                this.f3051b = bxVar;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f3050a.g(this.f3051b.f3056a);
                            }
                        });
                        this.d.a(str);
                    } catch (bk unused) {
                        f3063a.d("Session %d with pack %s does not exist, no need to cancel.", Integer.valueOf(bxVar.f3056a), str);
                    }
                }
                i = bxVar.f3058c.f3055c;
            }
            hashMap.put(str, Integer.valueOf(i));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Map j(List list) {
        HashMap hashMap = new HashMap();
        for (bx bxVar : this.f.values()) {
            String str = bxVar.f3058c.f3053a;
            if (list.contains(str)) {
                bx bxVar2 = (bx) hashMap.get(str);
                if ((bxVar2 == null ? -1 : bxVar2.f3056a) < bxVar.f3056a) {
                    hashMap.put(str, bxVar);
                }
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean k(Bundle bundle) {
        boolean z;
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return true;
        }
        Map<Integer, bx> map = this.f;
        Integer valueOf = Integer.valueOf(i);
        if (!map.containsKey(valueOf)) {
            return true;
        }
        bx bxVar = this.f.get(valueOf);
        if (bxVar.f3058c.f3055c == 6) {
            z = false;
        } else {
            z = !ck.i(bxVar.f3058c.f3055c, bundle.getInt(com.google.android.play.core.internal.i.e("status", t(bundle))));
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean l(Bundle bundle) {
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return false;
        }
        Map<Integer, bx> map = this.f;
        Integer valueOf = Integer.valueOf(i);
        boolean z = true;
        if (map.containsKey(valueOf)) {
            bx s = s(i);
            int i2 = bundle.getInt(com.google.android.play.core.internal.i.e("status", s.f3058c.f3053a));
            if (ck.i(s.f3058c.f3055c, i2)) {
                f3063a.a("Found stale update for session %s with status %d.", valueOf, Integer.valueOf(s.f3058c.f3055c));
                bw bwVar = s.f3058c;
                String str = bwVar.f3053a;
                int i3 = bwVar.f3055c;
                if (i3 == 4) {
                    this.f3065c.a().f(i, str);
                } else if (i3 == 5) {
                    this.f3065c.a().g(i);
                } else if (i3 == 6) {
                    this.f3065c.a().b(Arrays.asList(str));
                }
            } else {
                s.f3058c.f3055c = i2;
                if (ck.g(i2)) {
                    g(i);
                    this.d.a(s.f3058c.f3053a);
                } else {
                    for (by byVar : s.f3058c.e) {
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(com.google.android.play.core.internal.i.f("chunk_intents", s.f3058c.f3053a, byVar.f3059a));
                        if (parcelableArrayList != null) {
                            for (int i4 = 0; i4 < parcelableArrayList.size(); i4++) {
                                if (parcelableArrayList.get(i4) != null && ((Intent) parcelableArrayList.get(i4)).getData() != null) {
                                    byVar.d.get(i4).f3052a = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String t = t(bundle);
            long j = bundle.getLong(com.google.android.play.core.internal.i.e("pack_version", t));
            int i5 = bundle.getInt(com.google.android.play.core.internal.i.e("status", t));
            long j2 = bundle.getLong(com.google.android.play.core.internal.i.e("total_bytes_to_download", t));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(com.google.android.play.core.internal.i.e("slice_ids", t));
            ArrayList arrayList = new ArrayList();
            for (String str2 : u(stringArrayList)) {
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(com.google.android.play.core.internal.i.f("chunk_intents", t, str2));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = u(parcelableArrayList2).iterator();
                while (it.hasNext()) {
                    if (((Intent) it.next()) == null) {
                        z = false;
                    }
                    arrayList2.add(new bv(z));
                    z = true;
                }
                String string = bundle.getString(com.google.android.play.core.internal.i.f("uncompressed_hash_sha256", t, str2));
                long j3 = bundle.getLong(com.google.android.play.core.internal.i.f("uncompressed_size", t, str2));
                int i6 = bundle.getInt(com.google.android.play.core.internal.i.f("patch_format", t, str2), 0);
                arrayList.add(i6 != 0 ? new by(str2, string, j3, arrayList2, 0, i6) : new by(str2, string, j3, arrayList2, bundle.getInt(com.google.android.play.core.internal.i.f("compression_format", t, str2), 0), 0));
                z = true;
            }
            this.f.put(Integer.valueOf(i), new bx(i, bundle.getInt("app_version_code"), new bw(t, j, i5, j2, arrayList)));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str, int i, long j) {
        bx bxVar = q(Arrays.asList(str)).get(str);
        if (bxVar == null || ck.g(bxVar.f3058c.f3055c)) {
            f3063a.b(String.format("Could not find pack %s while trying to complete it", str), new Object[0]);
        }
        this.f3064b.B(str, i, j);
        bxVar.f3058c.f3055c = 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(int i) {
        s(i).f3058c.f3055c = 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(int i) {
        bx s = s(i);
        if (!ck.g(s.f3058c.f3055c)) {
            throw new bk(String.format("Could not safely delete session %d because it is not in a terminal state.", Integer.valueOf(i)), i);
        }
        au auVar = this.f3064b;
        bw bwVar = s.f3058c;
        auVar.B(bwVar.f3053a, s.f3057b, bwVar.f3054b);
        bw bwVar2 = s.f3058c;
        int i2 = bwVar2.f3055c;
        if (i2 == 5 || i2 == 6) {
            this.f3064b.C(bwVar2.f3053a, s.f3057b, bwVar2.f3054b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p(int i) {
        r(new bs(this, i, null));
    }
}
