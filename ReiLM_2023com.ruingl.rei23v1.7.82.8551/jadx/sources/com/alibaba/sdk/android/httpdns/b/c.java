package com.alibaba.sdk.android.httpdns.b;

import android.content.SharedPreferences;
import com.bytedance.apm.constant.i;
import java.util.Arrays;

/* loaded from: classes.dex */
public class c extends b implements d {

    /* renamed from: a, reason: collision with root package name */
    private int f196a;

    /* renamed from: a, reason: collision with other field name */
    private long f2a;

    /* renamed from: a, reason: collision with other field name */
    private final com.alibaba.sdk.android.httpdns.d.d f3a;

    /* renamed from: b, reason: collision with root package name */
    private int f197b;

    /* renamed from: c, reason: collision with root package name */
    private int f198c;
    private int d;

    public c(com.alibaba.sdk.android.httpdns.d.d dVar) {
        super(dVar.m17a().m9a(), dVar.m17a().getPorts(), dVar.m17a().b(), dVar.m17a().a(), dVar.m17a().getRegion());
        this.f196a = 0;
        this.f197b = 0;
        this.f2a = 0L;
        this.f198c = 0;
        this.d = 0;
        this.f3a = dVar;
    }

    private boolean b(String str, int i) {
        String[] a2 = a();
        int[] ports = getPorts();
        if (a2 == null || !str.equals(a2[this.f197b])) {
            return false;
        }
        if (ports != null && ports[this.f197b] != i) {
            return false;
        }
        int i2 = this.f197b + 1;
        this.f197b = i2;
        if (i2 >= a2.length) {
            this.f197b = 0;
        }
        return this.f197b == this.f196a;
    }

    @Override // com.alibaba.sdk.android.httpdns.b.d
    public void a(SharedPreferences.Editor editor) {
        editor.putString("serverIps", com.alibaba.sdk.android.httpdns.j.a.a(a()));
        editor.putString("ports", com.alibaba.sdk.android.httpdns.j.a.a(getPorts()));
        editor.putInt(i.KEY_CURRENT_GALVANIC, this.f197b);
        editor.putInt("last", this.f196a);
        editor.putString("serverIpsIpv6", com.alibaba.sdk.android.httpdns.j.a.a(b()));
        editor.putString("portsIpv6", com.alibaba.sdk.android.httpdns.j.a.a(a()));
        editor.putInt("currentIpv6", this.d);
        editor.putInt("lastIpv6", this.f198c);
        editor.putLong("servers_last_updated_time", this.f2a);
        editor.putString("server_region", getRegion());
    }

    @Override // com.alibaba.sdk.android.httpdns.b.d
    public void a(SharedPreferences sharedPreferences) {
        a(sharedPreferences.getString("server_region", getRegion()), com.alibaba.sdk.android.httpdns.j.a.m43c(sharedPreferences.getString("serverIps", com.alibaba.sdk.android.httpdns.j.a.a(a()))), com.alibaba.sdk.android.httpdns.j.a.m42c(sharedPreferences.getString("ports", com.alibaba.sdk.android.httpdns.j.a.a(getPorts()))), com.alibaba.sdk.android.httpdns.j.a.m43c(sharedPreferences.getString("serverIpsIpv6", com.alibaba.sdk.android.httpdns.j.a.a(b()))), com.alibaba.sdk.android.httpdns.j.a.m42c(sharedPreferences.getString("portsIpv6", com.alibaba.sdk.android.httpdns.j.a.a(a()))));
        this.f197b = sharedPreferences.getInt(i.KEY_CURRENT_GALVANIC, 0);
        this.f196a = sharedPreferences.getInt("last", 0);
        this.d = sharedPreferences.getInt("currentIpv6", 0);
        this.f198c = sharedPreferences.getInt("lastIpv6", 0);
        this.f2a = sharedPreferences.getLong("servers_last_updated_time", 0L);
    }

    public boolean a() {
        return System.currentTimeMillis() - this.f2a >= 86400000;
    }

    public boolean a(String str, int i) {
        return b(str, i);
    }

    public int b() {
        int i;
        int[] a2 = a();
        return com.alibaba.sdk.android.httpdns.j.a.a((a2 == null || (i = this.d) >= a2.length || i < 0) ? -1 : a2[i], this.f3a.d());
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m10b() {
        int i;
        String[] a2 = a();
        if (a2 == null || (i = this.f197b) >= a2.length || i < 0) {
            return null;
        }
        return a2[i];
    }

    public boolean b(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        String b2 = com.alibaba.sdk.android.httpdns.j.a.b(str);
        if (strArr == null || strArr.length == 0) {
            strArr = this.f3a.m17a().m9a();
            iArr = this.f3a.m17a().getPorts();
        }
        if (strArr2 == null || strArr2.length == 0) {
            strArr2 = this.f3a.m17a().b();
            iArr2 = this.f3a.m17a().a();
        }
        boolean a2 = a(b2, strArr, iArr);
        boolean a3 = a(strArr2, iArr2);
        if (a2) {
            this.f196a = 0;
            this.f197b = 0;
        }
        if (a3) {
            this.f198c = 0;
            this.d = 0;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.a(strArr, iArr, this.f3a.m17a().m9a(), this.f3a.m17a().getPorts()) || !com.alibaba.sdk.android.httpdns.j.a.a(strArr2, iArr2, this.f3a.m17a().b(), this.f3a.m17a().a())) {
            this.f2a = System.currentTimeMillis();
            this.f3a.m20a();
        }
        return a2 || a3;
    }

    public String c() {
        int i;
        String[] b2 = b();
        if (b2 == null || (i = this.d) >= b2.length || i < 0) {
            return null;
        }
        return b2[i];
    }

    public boolean c(String str, int i) {
        String[] b2 = b();
        int[] a2 = a();
        if (b2 == null || !str.equals(b2[this.d])) {
            return false;
        }
        if (a2 != null && a2[this.d] != i) {
            return false;
        }
        int i2 = this.d + 1;
        this.d = i2;
        if (i2 >= b2.length) {
            this.d = 0;
        }
        return this.d == this.f198c;
    }

    public boolean d(String str, int i) {
        String[] a2 = a();
        int[] ports = getPorts();
        if (a2 == null || !a2[this.f197b].equals(str) || (ports != null && ports[this.f197b] != i)) {
            return false;
        }
        int i2 = this.f196a;
        int i3 = this.f197b;
        if (i2 == i3) {
            return true;
        }
        this.f196a = i3;
        this.f3a.m20a();
        return true;
    }

    public boolean e(String str, int i) {
        String[] b2 = b();
        int[] a2 = a();
        if (b2 == null || !b2[this.d].equals(str) || (a2 != null && a2[this.d] != i)) {
            return false;
        }
        int i2 = this.f198c;
        int i3 = this.d;
        if (i2 == i3) {
            return true;
        }
        this.f198c = i3;
        this.f3a.m20a();
        return true;
    }

    @Override // com.alibaba.sdk.android.httpdns.b.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f196a == cVar.f196a && this.f197b == cVar.f197b && this.f198c == cVar.f198c && this.d == cVar.d && this.f2a == cVar.f2a && this.f3a.equals(cVar.f3a);
    }

    public int getPort() {
        int i;
        int[] ports = getPorts();
        return com.alibaba.sdk.android.httpdns.j.a.a((ports == null || (i = this.f197b) >= ports.length || i < 0) ? -1 : ports[i], this.f3a.d());
    }

    @Override // com.alibaba.sdk.android.httpdns.b.b
    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f3a, Integer.valueOf(this.f196a), Integer.valueOf(this.f197b), Integer.valueOf(this.f198c), Integer.valueOf(this.d), Long.valueOf(this.f2a)});
    }
}
