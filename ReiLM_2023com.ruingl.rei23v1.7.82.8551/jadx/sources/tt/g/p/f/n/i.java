package tt.g.p.f.n;

import java.util.Map;

/* loaded from: classes3.dex */
public class i {

    /* loaded from: classes3.dex */
    static class a implements f {
        a() {
        }

        @Override // tt.g.p.f.n.f
        public void a(Exception exc) {
        }

        @Override // tt.g.p.f.n.f
        public void a(h hVar) {
        }
    }

    public static int a() {
        return 15000;
    }

    private static g a(String str, String str2, Map<String, Object> map, byte[] bArr, Map<String, Object> map2, Map<String, Object> map3) {
        g gVar = new g();
        if (bArr != null) {
            gVar.a(str2, bArr, map, map3);
        } else {
            gVar.a(str, str2, map, map2, map3);
        }
        return gVar;
    }

    public static void a(String str, String str2, Map<String, Object> map, byte[] bArr, Map<String, Object> map2, Map<String, Object> map3, f fVar) {
        if (fVar == null) {
            fVar = new a();
        }
        try {
            new e(a(str, str2, map, bArr, map2, map3), fVar).start();
        } catch (Exception e) {
            fVar.a(e);
        }
    }

    public static int b() {
        return 15000;
    }

    public static h b(String str, String str2, Map<String, Object> map, byte[] bArr, Map<String, Object> map2, Map<String, Object> map3) {
        g a2 = a(str, str2, map, bArr, map2, map3);
        a2.f();
        return a2.c();
    }
}
