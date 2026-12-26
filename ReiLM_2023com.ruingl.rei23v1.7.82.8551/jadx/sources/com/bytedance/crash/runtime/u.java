package com.bytedance.crash.runtime;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.y;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: KeyEventRecorder.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static long f2120a = 5000;
    private static u e;

    /* renamed from: b, reason: collision with root package name */
    private File f2121b;

    /* renamed from: c, reason: collision with root package name */
    private String f2122c;
    private String d;
    private List<t> f;

    public static void a() {
        synchronized (u.class) {
            if (e == null) {
                e = new u();
            }
        }
    }

    private u() {
        y.i("KeyEventRecorder:init");
        this.f2121b = new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.e);
        this.f = new ArrayList();
        this.f2122c = String.valueOf(Process.myPid());
        this.d = com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext());
        b();
        e = this;
    }

    private void b() {
        try {
            File file = this.f2121b;
            if (file == null || !file.exists() || this.f2121b.length() < f2120a) {
                return;
            }
            com.bytedance.crash.util.m.deleteFile(this.f2121b);
        } catch (Throwable th) {
            com.bytedance.crash.util.m.deleteFile(this.f2121b);
            y.e(th);
        }
    }

    private void c() {
        try {
            int size = this.f.size() / 2;
            for (int i = 0; i < size; i++) {
                this.f.remove(i);
            }
        } catch (Throwable th) {
            com.bytedance.crash.util.m.deleteFile(this.f2121b);
            y.e(th);
        }
    }

    private void d() {
        try {
            File file = this.f2121b;
            if (file != null) {
                for (String str : com.bytedance.crash.util.m.readFile(file).split("\n")) {
                    String[] split = str.split("\\|");
                    if (split.length == 5) {
                        this.f.add(new t(Long.valueOf(split[0]).longValue(), split[1], split[2], split[3], split[4], ""));
                    } else if (split.length == 6) {
                        this.f.add(new t(Long.valueOf(split[0]).longValue(), split[1], split[2], split[3], split[4], split[5]));
                    }
                }
            }
        } catch (IOException e2) {
            com.bytedance.crash.util.m.deleteFile(this.f2121b);
            y.e(e2);
        }
    }

    private void e() {
        synchronized (this) {
            try {
                File file = this.f2121b;
                if (file != null) {
                    com.bytedance.crash.util.m.writeFile(file, toString(), false);
                }
            } catch (IOException e2) {
                com.bytedance.crash.util.m.deleteFile(this.f2121b);
                y.e(e2);
            }
        }
    }

    public String toString() {
        List<t> list = this.f;
        String str = "";
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.f.size(); i++) {
                str = str + this.f.get(i).toString();
            }
        }
        return str;
    }

    public static void a(String str, String str2) {
        u uVar = e;
        if (uVar != null) {
            uVar.b(str, str2);
        }
    }

    private void b(String str, String str2) {
        synchronized (this) {
            try {
            } catch (Throwable th) {
                y.e(th);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = this.f2121b;
            if (file != null && file.exists() && this.f2121b.length() >= f2120a) {
                y.i("KeyEventRecorder:buffer overflow");
                c();
                e();
            }
            t tVar = new t(str, this.f2122c, this.d, str2);
            if (f()) {
                y.i("KeyEventRecorder:add key event:" + tVar.toString());
                this.f.add(tVar);
                com.bytedance.crash.util.m.writeFile(this.f2121b, tVar.toString(), true);
            }
        }
    }

    private boolean f() {
        File file = new File(new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.CONFIG_DIR), "keyEventLock");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException unused) {
                return true;
            }
        }
        return !com.bytedance.crash.util.m.hasLock(file);
    }
}
