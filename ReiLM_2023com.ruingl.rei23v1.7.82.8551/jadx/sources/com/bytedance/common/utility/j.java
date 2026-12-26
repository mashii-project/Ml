package com.bytedance.common.utility;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LooperPrinterUtils.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1749a = 5;

    /* renamed from: b, reason: collision with root package name */
    private static int f1750b = 5;

    /* renamed from: c, reason: collision with root package name */
    private static b f1751c;
    private static a d;
    private static boolean e;
    private static Printer f;

    /* compiled from: LooperPrinterUtils.java */
    /* loaded from: classes.dex */
    public interface a {
        void onDuration(long j);
    }

    private j() {
    }

    /* compiled from: LooperPrinterUtils.java */
    /* loaded from: classes.dex */
    static class b implements Printer {
        private static final char f = '>';

        /* renamed from: g, reason: collision with root package name */
        private static final char f1752g = '<';

        /* renamed from: a, reason: collision with root package name */
        List<Printer> f1753a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        List<Printer> f1754b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        List<Printer> f1755c = new ArrayList();
        boolean d = false;
        boolean e = false;

        b() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long currentTimeMillis = j.d != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.e) {
                for (Printer printer : this.f1755c) {
                    if (!this.f1753a.contains(printer)) {
                        this.f1753a.add(printer);
                    }
                }
                this.f1755c.clear();
                this.e = false;
            }
            if (this.f1753a.size() > j.f1750b) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.f1753a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.d) {
                for (Printer printer3 : this.f1754b) {
                    this.f1753a.remove(printer3);
                    this.f1755c.remove(printer3);
                }
                this.f1754b.clear();
                this.d = false;
            }
            if (j.d == null || currentTimeMillis <= 0) {
                return;
            }
            j.d.onDuration(System.currentTimeMillis() - currentTimeMillis);
        }
    }

    public static void init() {
        if (e) {
            return;
        }
        e = true;
        f1751c = new b();
        Printer c2 = c();
        f = c2;
        if (c2 != null) {
            f1751c.f1753a.add(f);
        }
        Looper.getMainLooper().setMessageLogging(f1751c);
    }

    public static void release() {
        if (e) {
            e = false;
            Looper.getMainLooper().setMessageLogging(f);
            f1751c = null;
        }
    }

    public static void addMessageLogging(Printer printer) {
        if (printer == null || f1751c.f1755c.contains(printer)) {
            return;
        }
        f1751c.f1755c.add(printer);
        f1751c.e = true;
    }

    public static void removeMessageLogging(Printer printer) {
        if (printer == null || f1751c.f1754b.contains(printer)) {
            return;
        }
        f1751c.f1754b.add(printer);
        f1751c.d = true;
    }

    private static Printer c() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void setMaxCount(int i) {
        f1750b = i;
    }

    public static List<Printer> getPrinters() {
        b bVar = f1751c;
        if (bVar != null) {
            return bVar.f1753a;
        }
        return null;
    }

    public static void setPrinterLisnter(a aVar) {
        d = aVar;
    }
}
