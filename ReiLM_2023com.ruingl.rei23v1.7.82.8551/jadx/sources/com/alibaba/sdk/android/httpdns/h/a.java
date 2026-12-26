package com.alibaba.sdk.android.httpdns.h;

import com.alibaba.sdk.android.httpdns.g.i;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.d.d f279a;

    /* renamed from: a, reason: collision with other field name */
    private InterfaceC0036a f54a;

    /* renamed from: a, reason: collision with other field name */
    private d f55a = new d();

    /* renamed from: a, reason: collision with other field name */
    private f f56a = new f();

    /* renamed from: com.alibaba.sdk.android.httpdns.h.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0036a {
        void c(boolean z);
    }

    public a(com.alibaba.sdk.android.httpdns.d.d dVar, InterfaceC0036a interfaceC0036a) {
        this.f279a = dVar;
        this.f54a = interfaceC0036a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        InterfaceC0036a interfaceC0036a;
        boolean z = !com.alibaba.sdk.android.httpdns.j.a.a(this.f279a.m18a().getRegion(), str);
        if (!this.f279a.m18a().b(str, strArr, iArr, strArr2, iArr2) || (interfaceC0036a = this.f54a) == null) {
            return;
        }
        interfaceC0036a.c(z);
    }

    public void h() {
        k(this.f279a.getRegion());
    }

    public void k(final String str) {
        String[] m40a = this.f55a.m40a(str);
        int[] a2 = this.f55a.a(str);
        String[] m41b = this.f55a.m41b(str);
        int[] b2 = this.f55a.b(str);
        if (m40a != null || m41b != null) {
            a(str, m40a, a2, m41b, b2);
        } else if (this.f56a.e(str)) {
            h.a(this.f279a, str, new i<g>() { // from class: com.alibaba.sdk.android.httpdns.h.a.1
                @Override // com.alibaba.sdk.android.httpdns.g.i
                public void a(g gVar) {
                    if (!gVar.i()) {
                        HttpDnsLog.i("disable service by server response " + gVar.toString());
                        a.this.f279a.setEnabled(false);
                        return;
                    }
                    if (!a.this.f279a.isEnabled()) {
                        a.this.f279a.setEnabled(true);
                    }
                    if (gVar.a() != null) {
                        a.this.a(str, gVar.a(), gVar.b(), gVar.e(), gVar.d());
                        a.this.f55a.b(str, gVar.a(), gVar.b(), gVar.e(), gVar.d());
                    }
                    a.this.f56a.end(str);
                }

                @Override // com.alibaba.sdk.android.httpdns.g.i
                public void b(Throwable th) {
                    HttpDnsLog.w("update server ips fail", th);
                    a.this.f56a.end(str);
                }
            });
        }
    }
}
