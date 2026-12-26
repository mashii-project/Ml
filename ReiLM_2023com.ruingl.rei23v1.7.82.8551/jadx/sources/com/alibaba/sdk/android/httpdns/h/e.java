package com.alibaba.sdk.android.httpdns.h;

import com.alibaba.sdk.android.httpdns.g.g;

/* loaded from: classes.dex */
public class e implements g.a {

    /* renamed from: a, reason: collision with root package name */
    private b[] f283a;
    private int currentIndex = 0;

    public e(b[] bVarArr) {
        this.f283a = bVarArr;
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(com.alibaba.sdk.android.httpdns.g.d dVar) {
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(com.alibaba.sdk.android.httpdns.g.d dVar, Object obj) {
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(com.alibaba.sdk.android.httpdns.g.d dVar, Throwable th) {
        int i = this.currentIndex + 1;
        this.currentIndex = i;
        b[] bVarArr = this.f283a;
        if (i < bVarArr.length) {
            dVar.j(bVarArr[i].b());
            dVar.setPort(this.f283a[this.currentIndex].a(dVar.d()));
        }
    }
}
