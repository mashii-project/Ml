package com.bytedance.gameprotect;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f2447a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2448b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2449c;
    private int d;
    private long e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f2450g;
    private int h;
    private long i;
    private boolean j;
    private int k;
    private long l;
    private int m;
    private boolean n;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        private int f2451a;

        /* renamed from: b, reason: collision with root package name */
        private int f2452b;

        /* renamed from: c, reason: collision with root package name */
        private int f2453c;
        private int d;
        private int e;
        private long f;

        /* renamed from: g, reason: collision with root package name */
        private float f2454g;

        public b(t tVar, int i, int i2, int i3, int i4, long j, float f, int i5) {
            this.f2451a = i;
            this.f2452b = i2;
            this.f2453c = i3;
            this.d = i4;
            this.f = j;
            this.f2454g = f;
            this.e = i5;
        }

        public int a() {
            return this.f2451a;
        }

        public int b() {
            return this.f2452b;
        }

        public long c() {
            return this.f;
        }

        public int d() {
            return this.e;
        }

        public float e() {
            return this.f2454g;
        }

        public int f() {
            return this.f2453c;
        }

        public int g() {
            return this.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private View.OnTouchListener f2455a;

        public c(View.OnTouchListener onTouchListener) {
            this.f2455a = onTouchListener;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (t.this.b(motionEvent)) {
                t.this.a(motionEvent);
            }
            View.OnTouchListener onTouchListener = this.f2455a;
            if (onTouchListener != null) {
                return onTouchListener.onTouch(view, motionEvent);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    private enum d {
        INSTANCE;


        /* renamed from: a, reason: collision with root package name */
        private final t f2459a = new t();

        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public t a() {
            return this.f2459a;
        }
    }

    private t() {
        this.f2447a = new ArrayList(100);
        this.f2448b = false;
        this.f2449c = false;
        this.d = 8;
        this.e = 1800000L;
        this.f = 100;
        this.f2450g = 0;
        this.h = 0;
        this.i = 0L;
        this.j = true;
        this.k = 1;
        this.l = 0L;
        this.m = 0;
        this.n = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MotionEvent motionEvent) {
        int i = this.m + 1;
        this.m = i;
        if (i == 1) {
            this.i = System.currentTimeMillis();
        }
        synchronized (this.f2447a) {
            this.f2447a.add(new b(this, motionEvent.getAction(), motionEvent.getDeviceId(), (int) motionEvent.getX(), (int) motionEvent.getY(), motionEvent.getEventTime(), motionEvent.getPressure(), motionEvent.getHistorySize()));
        }
        if (this.m >= this.f) {
            c(motionEvent);
        }
    }

    private void a(View view, String str, String str2, String str3) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod(str2, new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(view, new Object[0]);
            Field declaredField = Class.forName(str).getDeclaredField(str3);
            declaredField.setAccessible(true);
            declaredField.set(invoke, new c((View.OnTouchListener) declaredField.get(invoke)));
        } catch (Throwable unused) {
        }
    }

    public static t b() {
        return d.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2 && !this.f2449c) {
            return false;
        }
        boolean z = this.j;
        if (z && this.m < this.f) {
            return true;
        }
        if (z || this.k >= this.d || motionEvent.getEventTime() - this.l <= this.e) {
            return false;
        }
        this.j = true;
        this.k++;
        return true;
    }

    private void c(MotionEvent motionEvent) {
        this.j = false;
        this.l = motionEvent.getEventTime();
        this.m = 0;
        this.n = true;
    }

    public Object a() {
        String str;
        HashMap hashMap = new HashMap();
        if (this.n) {
            this.n = false;
            str = "ok";
        } else {
            str = "unOk";
        }
        hashMap.put("result", str);
        return hashMap;
    }

    public boolean a(String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        if (this.f2448b) {
            return false;
        }
        this.f2448b = true;
        this.f2449c = z;
        if (i > 0) {
            this.d = i;
        }
        if (i2 > 0) {
            this.e = i2 * 60 * 1000;
        }
        if (i3 > 0 && i3 < 7) {
            this.f = i3 * 50;
        }
        DisplayMetrics d2 = com.bytedance.gameprotect.c.d();
        if (d2 != null) {
            this.f2450g = d2.widthPixels;
            this.h = d2.heightPixels;
        }
        View a2 = com.bytedance.gameprotect.c.a(str);
        if (a2 == null) {
            return false;
        }
        a(a2, str2, str3, str4);
        return true;
    }

    public Object c() {
        HashMap hashMap = new HashMap();
        hashMap.put("CollectTimes", String.valueOf(this.k));
        hashMap.put("FirstEventTime", String.valueOf(this.i));
        hashMap.put("WidthPixels", String.valueOf(this.f2450g));
        hashMap.put("HeightPixels", String.valueOf(this.h));
        return hashMap;
    }

    public Object d() {
        HashMap hashMap = new HashMap();
        synchronized (this.f2447a) {
            if (this.f2447a.size() > 0) {
                b bVar = (b) this.f2447a.get(0);
                hashMap.put("Action", String.valueOf(bVar.a()));
                hashMap.put("X", String.valueOf(bVar.f()));
                hashMap.put("Y", String.valueOf(bVar.g()));
                hashMap.put("HistorySize", String.valueOf(bVar.d()));
                hashMap.put("EventTime", String.valueOf(bVar.c()));
                hashMap.put("DeviceId", String.valueOf(bVar.b()));
                hashMap.put("Pressure", String.valueOf(bVar.e()));
                this.f2447a.remove(0);
            }
        }
        return hashMap;
    }
}
