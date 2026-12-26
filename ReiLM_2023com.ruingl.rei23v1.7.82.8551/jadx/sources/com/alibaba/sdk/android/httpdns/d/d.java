package com.alibaba.sdk.android.httpdns.d;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.just.agentweb.DefaultWebClient;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class d implements com.alibaba.sdk.android.httpdns.b.d {

    /* renamed from: b, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.b.a f210b;

    /* renamed from: b, reason: collision with other field name */
    private boolean f12b;

    /* renamed from: c, reason: collision with root package name */
    private String f211c;
    private Context context;
    private boolean enabled = true;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.b.b f8a = new com.alibaba.sdk.android.httpdns.b.b(com.alibaba.sdk.android.httpdns.a.f185a, com.alibaba.sdk.android.httpdns.j.b.i, com.alibaba.sdk.android.httpdns.a.f186b, com.alibaba.sdk.android.httpdns.j.b.i, "sg");

    /* renamed from: b, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.b.b f11b = new com.alibaba.sdk.android.httpdns.b.b(com.alibaba.sdk.android.httpdns.a.d, com.alibaba.sdk.android.httpdns.j.b.i, com.alibaba.sdk.android.httpdns.a.f187c, com.alibaba.sdk.android.httpdns.j.b.i, "sg");
    private String d = DefaultWebClient.HTTP_SCHEME;
    private String region = "sg";
    private int timeout = 15000;

    /* renamed from: c, reason: collision with other field name */
    private boolean f13c = false;

    /* renamed from: d, reason: collision with other field name */
    private boolean f14d = false;

    /* renamed from: a, reason: collision with root package name */
    private HttpDnsSettings.NetworkDetector f209a = null;
    protected ExecutorService worker = com.alibaba.sdk.android.httpdns.j.c.m44c();

    /* renamed from: a, reason: collision with other field name */
    protected ExecutorService f10a = com.alibaba.sdk.android.httpdns.j.c.d();

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.b.c f9a = new com.alibaba.sdk.android.httpdns.b.c(this);

    public d(Context context, String str) {
        this.context = context;
        this.f211c = str;
        com.alibaba.sdk.android.httpdns.b.a aVar = new com.alibaba.sdk.android.httpdns.b.a();
        aVar.a(context, this);
        this.f210b = aVar;
    }

    public HttpDnsSettings.NetworkDetector a() {
        return this.f209a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public com.alibaba.sdk.android.httpdns.b.b m17a() {
        return this.f8a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public com.alibaba.sdk.android.httpdns.b.c m18a() {
        return this.f9a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public ExecutorService m19a() {
        return this.worker;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m20a() {
        com.alibaba.sdk.android.httpdns.b.a aVar = this.f210b;
        if (aVar != null) {
            aVar.b(this.context, this);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.b.d
    public void a(SharedPreferences.Editor editor) {
        editor.putBoolean("enable", this.enabled);
    }

    @Override // com.alibaba.sdk.android.httpdns.b.d
    public void a(SharedPreferences sharedPreferences) {
        this.enabled = sharedPreferences.getBoolean("enable", true);
    }

    public void a(HttpDnsSettings.NetworkDetector networkDetector) {
        this.f209a = networkDetector;
    }

    public boolean a(String str) {
        if (this.region.equals(str)) {
            return false;
        }
        this.region = str;
        m20a();
        return true;
    }

    public boolean a(boolean z) {
        String str = this.d;
        this.d = z ? "https://" : DefaultWebClient.HTTP_SCHEME;
        if (!this.d.equals(str)) {
            m20a();
        }
        return !this.d.equals(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public com.alibaba.sdk.android.httpdns.b.d[] m21a() {
        return new com.alibaba.sdk.android.httpdns.b.d[]{this, this.f9a};
    }

    public com.alibaba.sdk.android.httpdns.b.b b() {
        return this.f11b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public ExecutorService m22b() {
        return this.f10a;
    }

    public void b(boolean z) {
        this.f12b = z;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m23b() {
        return com.alibaba.sdk.android.httpdns.j.a.a(this.region, this.f9a.getRegion());
    }

    public boolean c() {
        return this.f8a.a(this.f9a);
    }

    public String d() {
        return this.d;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m24d() {
        return this.f14d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.enabled == dVar.enabled && this.timeout == dVar.timeout && this.f12b == dVar.f12b && this.f13c == dVar.f13c && this.f14d == dVar.f14d && com.alibaba.sdk.android.httpdns.j.a.equals(this.context, dVar.context) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f8a, dVar.f8a) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f11b, dVar.f11b) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f9a, dVar.f9a) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f211c, dVar.f211c) && com.alibaba.sdk.android.httpdns.j.a.equals(this.d, dVar.d) && com.alibaba.sdk.android.httpdns.j.a.equals(this.region, dVar.region) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f210b, dVar.f210b) && com.alibaba.sdk.android.httpdns.j.a.equals(this.worker, dVar.worker) && com.alibaba.sdk.android.httpdns.j.a.equals(this.f10a, dVar.f10a);
    }

    public String getAccountId() {
        return this.f211c;
    }

    public Context getContext() {
        return this.context;
    }

    public String getRegion() {
        return this.region;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.context, Boolean.valueOf(this.enabled), this.f8a, this.f11b, this.f9a, this.f211c, this.d, this.region, Integer.valueOf(this.timeout), Boolean.valueOf(this.f12b), Boolean.valueOf(this.f13c), Boolean.valueOf(this.f14d), this.f210b, this.worker, this.f10a});
    }

    public boolean isEnabled() {
        return (!this.enabled || this.f12b || this.f13c) ? false : true;
    }

    public void setEnabled(boolean z) {
        if (this.enabled != z) {
            this.enabled = z;
            m20a();
        }
    }

    public void setTimeout(int i) {
        if (this.timeout != i) {
            this.timeout = i;
            m20a();
        }
    }
}
