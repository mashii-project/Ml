package com.bytedance.apm.block;

import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BlockRecord.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    String f638b;

    /* renamed from: g, reason: collision with root package name */
    long f640g;
    long i;
    boolean m;
    long n;
    long o;
    StackTraceElement[] p;
    StackTraceElement[] q;
    String r;
    String s;
    String t;
    JSONObject u;
    JSONObject v;
    JSONObject w;
    JSONObject x;

    /* renamed from: a, reason: collision with root package name */
    boolean f637a = true;

    /* renamed from: c, reason: collision with root package name */
    boolean f639c = false;
    boolean d = false;
    boolean e = false;
    boolean f = false;
    long h = -1;
    boolean j = false;
    boolean k = false;
    volatile boolean l = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(long j, String str) {
        this.f640g = -1L;
        this.f640g = j;
        this.f638b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d a() {
        d dVar = new d(this.f640g, this.f638b);
        dVar.h = this.h;
        dVar.f637a = this.f637a;
        dVar.f639c = this.f639c;
        dVar.d = this.d;
        dVar.e = this.e;
        dVar.f = this.f;
        dVar.i = this.i;
        dVar.j = this.j;
        dVar.k = this.k;
        dVar.n = this.n;
        dVar.o = this.o;
        dVar.p = this.p;
        dVar.q = this.q;
        dVar.r = this.r;
        dVar.s = this.s;
        dVar.t = this.t;
        dVar.u = this.u;
        dVar.v = this.v;
        dVar.w = this.w;
        dVar.x = this.x;
        dVar.m = this.m;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, String str) {
        this.f640g = j;
        this.f638b = str;
        this.h = -1L;
        this.f637a = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f637a = true;
        this.f639c = false;
        this.d = false;
        this.e = false;
        this.f = false;
        this.i = 0L;
        this.j = false;
        this.l = false;
        this.k = false;
        this.m = false;
        this.n = 0L;
        this.o = 0L;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
    }
}
