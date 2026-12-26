package com.bytedance.apm6.cpu.collect;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Process;
import android.util.Log;
import com.bytedance.apm6.cpu.a;
import com.bytedance.apm6.cpu.c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: CpuCollectManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final long f1360a = 300000;

    /* renamed from: b, reason: collision with root package name */
    private static final String f1361b = "true";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1362c = ",";
    private static final String d = "apm_cpu_front";
    private AtomicBoolean e;
    private d f;

    /* renamed from: g, reason: collision with root package name */
    private c f1363g;
    private SharedPreferences h;
    private com.bytedance.apm6.service.lifecycle.a i;
    private a.InterfaceC0061a j;
    private com.bytedance.watson.assist.api.c k;

    private b() {
        this.e = new AtomicBoolean(false);
        try {
            this.k = com.bytedance.watson.assist.api.b.create(com.bytedance.apm.c.getContext());
        } catch (Throwable unused) {
        }
        this.f1363g = new c(this.k);
        this.f = new d(this.f1363g, this.k);
    }

    /* compiled from: CpuCollectManager.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f1366a = new b();

        private a() {
        }
    }

    public static b getInstance() {
        return a.f1366a;
    }

    public void init() {
        if (this.e.compareAndSet(false, true)) {
            this.i = (com.bytedance.apm6.service.lifecycle.a) com.bytedance.apm6.service.d.getService(com.bytedance.apm6.service.lifecycle.a.class);
            this.h = com.bytedance.apm.core.e.getSharedPreferences(com.bytedance.apm6.foundation.context.a.getContext(), d);
            if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
                a();
                com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(new com.bytedance.apm6.util.timetask.a(300000L, 300000L) { // from class: com.bytedance.apm6.cpu.collect.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.a();
                    }
                });
            }
            this.h.edit().putString(com.bytedance.apm6.foundation.context.a.getCurrentProcessName(), Process.myPid() + f1362c + this.i.isForeground()).apply();
            this.i.register(new com.bytedance.apm6.service.lifecycle.c() { // from class: com.bytedance.apm6.cpu.collect.b.2
                @Override // com.bytedance.apm6.service.lifecycle.c
                public void onActivityCreated(Activity activity) {
                }

                @Override // com.bytedance.apm6.service.lifecycle.c
                public void onActivityPause(Activity activity) {
                }

                @Override // com.bytedance.apm6.service.lifecycle.c
                public void onActivityResume(Activity activity) {
                }

                @Override // com.bytedance.apm6.service.lifecycle.c
                public void onActivityStarted(Activity activity) {
                }

                @Override // com.bytedance.apm6.service.lifecycle.c
                public void onFront(Activity activity) {
                    b.this.h.edit().putString(com.bytedance.apm6.foundation.context.a.getCurrentProcessName(), Process.myPid() + b.f1362c + true).apply();
                }

                @Override // com.bytedance.apm6.service.lifecycle.c
                public void onBackground(Activity activity) {
                    b.this.h.edit().putString(com.bytedance.apm6.foundation.context.a.getCurrentProcessName(), Process.myPid() + b.f1362c + false).apply();
                }
            });
            com.bytedance.apm6.service.d.getService(com.bytedance.apm6.cpu.config.b.class);
        }
    }

    public boolean isFront() {
        boolean z;
        if (this.i.isForeground()) {
            this.h.edit().putString(com.bytedance.apm6.foundation.context.a.getCurrentProcessName(), Process.myPid() + f1362c + this.i.isForeground()).apply();
            return true;
        }
        Map<String, ?> all = this.h.getAll();
        if (all != null) {
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                if (((String) it.next().getValue()).split(f1362c)[1].equals("true")) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        c.a groupLevel = com.bytedance.apm6.cpu.c.getGroupLevel();
        return z || this.i.isForeground() || groupLevel == c.a.TOP_APP || groupLevel == c.a.FOREGROUND;
    }

    public a.InterfaceC0061a getDataListener() {
        return this.j;
    }

    public void setDataListener(a.InterfaceC0061a interfaceC0061a) {
        this.j = interfaceC0061a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        Map<String, ?> all = this.h.getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                try {
                    String key = entry.getKey();
                    File file = new File("/proc/" + ((String) entry.getValue()).split(f1362c)[0] + "/stat");
                    BufferedReader bufferedReader = null;
                    String str = "";
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file.getPath()), 100);
                        try {
                            str = bufferedReader2.readLine();
                            bufferedReader2.close();
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (!str.isEmpty()) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    if (!str.isEmpty()) {
                        this.h.edit().remove(key).apply();
                    } else {
                        String str2 = str.split(" ")[1];
                        if (!key.endsWith(str2.substring(1, str2.length() - 1))) {
                            this.h.edit().remove(key).apply();
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
        }
    }

    public void updateConfig(com.bytedance.apm6.cpu.config.a aVar) {
        if (aVar == null) {
            return;
        }
        f.onConfigReady();
        Log.i(com.bytedance.apm6.cpu.d.TAG, "config: " + aVar);
        this.f.a(aVar);
        if (aVar.isEnableUpload()) {
            this.f1363g.a(aVar);
        }
    }
}
