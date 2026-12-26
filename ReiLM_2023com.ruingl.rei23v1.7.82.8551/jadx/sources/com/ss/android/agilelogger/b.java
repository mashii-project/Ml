package com.ss.android.agilelogger;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: ALogConfig.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private Context f3615a;

    /* renamed from: b, reason: collision with root package name */
    private int f3616b;

    /* renamed from: c, reason: collision with root package name */
    private int f3617c;
    private int d;
    private String e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3618g;
    private boolean h;
    private int i;
    private String j;
    private boolean k;
    private boolean l;

    private b() {
    }

    public Context getContext() {
        return this.f3615a;
    }

    public void setContext(Context context) {
        this.f3615a = context;
    }

    public int getLogFileExpDays() {
        return this.f3616b;
    }

    public void setLogFileExpDays(int i) {
        this.f3616b = i;
    }

    public int getMaxDirSize() {
        return this.f3617c;
    }

    public void setMaxDirSize(int i) {
        this.f3617c = i;
    }

    public int getPerSize() {
        return this.d;
    }

    public void setPerSize(int i) {
        this.d = i;
    }

    public String getBufferDirPath() {
        return this.e;
    }

    public void setBufferDirPath(String str) {
        this.e = str;
    }

    public String getLogDirPath() {
        return this.f;
    }

    public void setLogDirPath(String str) {
        this.f = str;
    }

    public boolean isCompress() {
        return this.f3618g;
    }

    public void setCompress(boolean z) {
        this.f3618g = z;
    }

    public boolean isEncrypt() {
        return this.h;
    }

    public void setEncrypt(boolean z) {
        this.h = z;
    }

    public int getLevel() {
        return this.i;
    }

    public void setLevel(int i) {
        this.i = i;
    }

    public String getPubKey() {
        return this.j;
    }

    public void setPubKey(String str) {
        this.j = str;
    }

    public boolean isMainThreadSpeedUp() {
        return this.k;
    }

    public void setMainThreadSpeedUp(boolean z) {
        this.k = z;
    }

    public void setOffloadMainThreadWrite(boolean z) {
        this.l = z;
    }

    public boolean isOffloadMainThreadWrite() {
        return this.l;
    }

    /* compiled from: ALogConfig.java */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Context f3619a;
        private String e;
        private String f;

        /* renamed from: b, reason: collision with root package name */
        private int f3620b = 14;

        /* renamed from: c, reason: collision with root package name */
        private int f3621c = 20971520;
        private int d = 2097152;

        /* renamed from: g, reason: collision with root package name */
        private boolean f3622g = true;
        private boolean h = true;
        private int i = 3;
        private String j = "fecbb32b759120b672045f74edc41d159b6a426ffc863b9e0be9ad4be12824546f549959b838993a430344f15197221e87bd362298814c75f5068148b980306f";
        private boolean k = true;
        private boolean l = false;

        public a(Context context) {
            if (context == null) {
                throw new RuntimeException("context must not be null");
            }
            Context applicationContext = context.getApplicationContext();
            this.f3619a = applicationContext != null ? applicationContext : context;
        }

        public a setLogFileExpDays(int i) {
            this.f3620b = i;
            return this;
        }

        public a setMaxDirSize(int i) {
            this.f3621c = i;
            return this;
        }

        public a setPerSize(int i) {
            this.d = i;
            return this;
        }

        public a setBufferDirPath(String str) {
            this.e = str;
            return this;
        }

        public a setLogDirPath(String str) {
            this.f = str;
            return this;
        }

        public a setCompress(boolean z) {
            this.f3622g = z;
            return this;
        }

        public a setEncrypt(boolean z) {
            this.h = z;
            return this;
        }

        public a setLevel(int i) {
            this.i = i;
            return this;
        }

        public a setPubKey(String str) {
            this.j = str;
            return this;
        }

        public a setMainThreadSpeedUp(boolean z) {
            this.k = z;
            return this;
        }

        public a setOffloadMainThreadWrite(boolean z) {
            this.l = z;
            return this;
        }

        public b build() {
            b bVar = new b();
            bVar.setContext(this.f3619a);
            bVar.setLogFileExpDays(this.f3620b);
            bVar.setMaxDirSize(this.f3621c);
            bVar.setPerSize(this.d);
            bVar.setBufferDirPath(TextUtils.isEmpty(this.e) ? com.ss.android.agilelogger.utils.a.getBufferDirPath(this.f3619a) : this.e);
            bVar.setLogDirPath(TextUtils.isEmpty(this.f) ? com.ss.android.agilelogger.utils.a.getDefaultLogDir(this.f3619a).getAbsolutePath() : this.f);
            bVar.setCompress(this.f3622g);
            bVar.setEncrypt(this.h);
            bVar.setLevel(this.i);
            bVar.setPubKey(this.j);
            bVar.setMainThreadSpeedUp(this.k);
            bVar.setOffloadMainThreadWrite(this.l);
            return bVar;
        }
    }
}
