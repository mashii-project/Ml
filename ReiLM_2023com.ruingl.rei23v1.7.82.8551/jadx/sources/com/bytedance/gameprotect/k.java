package com.bytedance.gameprotect;

import java.util.Map;

/* loaded from: classes.dex */
public class k {

    /* loaded from: classes.dex */
    static class a implements tt.g.p.f.n.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f2438a;

        a(long j) {
            this.f2438a = j;
        }

        @Override // tt.g.p.f.n.f
        public void a(Exception exc) {
            o.a(this.f2438a, exc.toString());
        }

        @Override // tt.g.p.f.n.f
        public void a(tt.g.p.f.n.h hVar) {
            o.a(this.f2438a, String.valueOf(hVar.a()), hVar.b());
        }
    }

    /* loaded from: classes.dex */
    static class b implements tt.g.p.f.n.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f2439a;

        b(long j) {
            this.f2439a = j;
        }

        @Override // tt.g.p.f.n.f
        public void a(Exception exc) {
            o.a(this.f2439a, exc.toString());
        }

        @Override // tt.g.p.f.n.f
        public void a(tt.g.p.f.n.h hVar) {
            o.a(this.f2439a, String.valueOf(hVar.a()), hVar.b());
        }
    }

    public static Object a(long j, String str, Map<String, Object> map, Map<String, Object> map2) {
        if (e.a().b()) {
            return l.a(j, str, map, map2);
        }
        tt.g.p.f.n.i.a("GET", str, map, null, null, map2, new a(j));
        return 0;
    }

    public static Object a(long j, String str, byte[] bArr, Map<String, Object> map, Map<String, Object> map2) {
        if (e.a().b()) {
            return l.a(j, str, bArr, map, map2);
        }
        tt.g.p.f.n.i.a("POST", str, map, bArr, null, map2, new b(j));
        return 0;
    }

    public static Object a(String str, Map<String, Object> map, Map<String, Object> map2) {
        if (e.a().b()) {
            return l.a(-1L, str, map, map2);
        }
        try {
            return tt.g.p.f.n.i.b("GET", str, map, null, null, map2).b();
        } catch (Exception unused) {
            return "Exception occurred";
        }
    }

    public static Object a(String str, byte[] bArr, Map<String, Object> map, Map<String, Object> map2) {
        if (e.a().b()) {
            return l.a(-1L, str, bArr, map, map2);
        }
        try {
            return tt.g.p.f.n.i.b("POST", str, map, bArr, null, map2).b();
        } catch (Exception unused) {
            return "Exception occurred";
        }
    }
}
