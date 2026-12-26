package com.bytedance.crash.runtime.assembly;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICommonParams;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.af;
import com.bytedance.crash.util.q;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: BaseAssembly.java */
/* loaded from: classes.dex */
public abstract class b {
    public static final String INTERFACE_ERR_INFO = "Code err:\n";

    /* renamed from: a, reason: collision with root package name */
    protected CrashType f2025a;

    /* renamed from: b, reason: collision with root package name */
    protected Context f2026b;

    /* renamed from: c, reason: collision with root package name */
    protected ICommonParams f2027c = NpthBus.getCommonParams().getCommonParams();
    protected com.bytedance.crash.runtime.assembly.a d;
    protected BatteryWatcher e;

    /* compiled from: BaseAssembly.java */
    /* loaded from: classes.dex */
    public interface a {
        com.bytedance.crash.entity.b afterAssembly(int i, com.bytedance.crash.entity.b bVar, boolean z);

        com.bytedance.crash.entity.b beforeAssembly(int i, com.bytedance.crash.entity.b bVar);

        void onException(Throwable th);
    }

    private void e(com.bytedance.crash.entity.b bVar) {
    }

    void a(com.bytedance.crash.entity.b bVar) {
    }

    boolean a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bytedance.crash.entity.b assemblyCrashBody(com.bytedance.crash.entity.b bVar) {
        return bVar;
    }

    boolean b() {
        return true;
    }

    int priorCount() {
        return 6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(CrashType crashType, Context context, com.bytedance.crash.runtime.assembly.a aVar, BatteryWatcher batteryWatcher) {
        this.f2025a = crashType;
        this.f2026b = context;
        this.d = aVar;
        this.e = batteryWatcher;
    }

    public com.bytedance.crash.entity.b assemblyCrashBody(com.bytedance.crash.entity.b bVar, a aVar, boolean z) {
        if (bVar == null) {
            bVar = new com.bytedance.crash.entity.b();
        }
        com.bytedance.crash.entity.b bVar2 = bVar;
        for (int i = 0; i < priorCount(); i++) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (aVar != null) {
                try {
                    bVar2 = aVar.beforeAssembly(i, bVar2);
                } catch (Throwable th) {
                    aVar.onException(th);
                }
            }
            try {
                bVar2 = assemblyCrashBodyInner(i, bVar2);
            } catch (Throwable th2) {
                if (aVar != null) {
                    aVar.onException(th2);
                }
            }
            if (aVar != null) {
                try {
                    boolean z2 = true;
                    if (i != priorCount() - 1) {
                        z2 = false;
                    }
                    bVar2 = aVar.afterAssembly(i, bVar2, z2);
                } catch (Throwable th3) {
                    aVar.onException(th3);
                }
                if (z) {
                    if (i != 0) {
                        bVar.expandCustom(bVar2.getJson());
                    } else {
                        bVar = bVar2;
                    }
                    bVar2 = new com.bytedance.crash.entity.b();
                }
            }
            bVar.addCustom("step_cost_" + i, String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
        }
        return assemblyCrashBody(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bytedance.crash.entity.b assemblyCrashBodyInner(int i, com.bytedance.crash.entity.b bVar) {
        if (bVar == null) {
            bVar = new com.bytedance.crash.entity.b();
        }
        if (i == 0) {
            b(bVar);
        } else if (i == 1) {
            c(bVar);
            f(bVar);
        } else if (i == 2) {
            packP2(bVar);
        } else if (i == 4) {
            e(bVar);
        } else if (i == 5) {
            d(bVar);
        }
        return bVar;
    }

    private void b(com.bytedance.crash.entity.b bVar) {
        bVar.setMiniAppInfo(NpthBus.getMiniAppId(), NpthBus.getMiniAppVersion());
        if (NpthBus.isCurrentMiniAppProcess()) {
            bVar.put("is_mp", 1);
        }
        bVar.setPluginInfo(this.f2027c);
        bVar.setSdkInfo(NpthBus.getSdkInfo());
        bVar.put("inner_sdk", NpthBus.getInnerSDKInfo());
        bVar.put("process_name", com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()));
    }

    private void c(com.bytedance.crash.entity.b bVar) {
        com.bytedance.crash.runtime.assembly.a aVar;
        if (!com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext())) {
            bVar.put(com.bytedance.crash.entity.b.REMOTE_PROCESS, 1);
        }
        bVar.put("pid", Integer.valueOf(Process.myPid()));
        bVar.setAppStartTime(NpthBus.getAppStartTime(), NpthBus.getAppStartUpTime());
        if (a() && (aVar = this.d) != null) {
            bVar.setActivityTrace(aVar);
        }
        try {
            bVar.setPatchInfo(this.f2027c.getPatchInfo());
        } catch (Throwable th) {
            try {
                bVar.setPatchInfo(Collections.singletonList(INTERFACE_ERR_INFO + ae.getExceptionStack(th)));
            } catch (Throwable unused) {
            }
        }
        String business = NpthBus.getBusiness();
        if (business != null) {
            bVar.put(com.bytedance.crash.entity.b.BUSINESS, business);
        }
        bVar.put(com.bytedance.crash.entity.b.IS_BACKGROUND, Boolean.valueOf(com.bytedance.crash.util.b.isApplicationBackground(this.f2026b)));
    }

    private void d(com.bytedance.crash.entity.b bVar) {
        if (b()) {
            bVar.setStorageInfo(af.getStorageData(this.f2026b));
        }
    }

    public com.bytedance.crash.entity.b packP2(com.bytedance.crash.entity.b bVar) {
        bVar.setSessionId(NpthBus.getCommonParams().getSessionId());
        BatteryWatcher batteryWatcher = this.e;
        bVar.put("battery", Integer.valueOf(batteryWatcher == null ? 0 : batteryWatcher.getBatterLevel()));
        bVar.setFilters(NpthBus.getCallCenter().getTagMap());
        bVar.addFilter(com.bytedance.crash.entity.b.ALOG_INITED, String.valueOf(com.bytedance.crash.alog.a.getInstance().isInit()));
        return bVar;
    }

    private void f(com.bytedance.crash.entity.b bVar) {
        List<AttachUserData> attachUserData = NpthBus.getCallCenter().getAttachUserData(this.f2025a);
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = bVar.getJson().optJSONObject("custom");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            bVar.put("custom", optJSONObject);
        }
        if (attachUserData != null) {
            for (int i = 0; i < attachUserData.size(); i++) {
                try {
                    AttachUserData attachUserData2 = attachUserData.get(i);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    com.bytedance.crash.entity.b.putJson(optJSONObject, attachUserData2.getUserData(this.f2025a));
                    hashMap.put("custom_cost_" + attachUserData2.getClass().getName() + "_" + hashMap.size(), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
                } catch (Throwable th) {
                    com.bytedance.crash.entity.b.putErr(optJSONObject, th);
                }
            }
        }
        q.jsonPutWithCatch(optJSONObject, com.bytedance.crash.entity.b.FD_COUNT, Integer.valueOf(NativeTools.get().getFDCount()));
        for (Map.Entry entry : hashMap.entrySet()) {
            q.jsonPutWithCatch(optJSONObject, (String) entry.getKey(), entry.getValue());
        }
    }
}
