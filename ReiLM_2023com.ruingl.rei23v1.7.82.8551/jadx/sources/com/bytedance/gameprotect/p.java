package com.bytedance.gameprotect;

import org.json.JSONObject;
import tt.g.p.f.n.a0;
import tt.g.p.f.n.z;

/* loaded from: classes.dex */
public class p {

    /* loaded from: classes.dex */
    public class b implements z {

        /* renamed from: a, reason: collision with root package name */
        private final String f2442a = Integer.toString(a0.a());

        public b(p pVar) {
        }

        @Override // tt.g.p.f.n.z
        public void a(int i, JSONObject jSONObject) {
            if (jSONObject != null) {
                o.a(i, this.f2442a, jSONObject.toString());
            }
        }
    }

    /* loaded from: classes.dex */
    private enum c {
        INSTANCE;


        /* renamed from: a, reason: collision with root package name */
        private final p f2445a = new p();

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public p a() {
            return this.f2445a;
        }
    }

    private p() {
        try {
            a0.a(new b(this));
        } catch (Exception unused) {
        }
    }

    public static p a() {
        return c.INSTANCE.a();
    }
}
