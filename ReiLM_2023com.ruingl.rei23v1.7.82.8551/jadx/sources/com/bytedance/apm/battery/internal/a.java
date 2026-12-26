package com.bytedance.apm.battery.internal;

import android.text.TextUtils;
import com.bytedance.apm.battery.stats.h;
import com.bytedance.apm.logging.e;
import com.bytedance.apm.util.m;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: BatteryDataManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f604a = "BatteryData";

    /* renamed from: g, reason: collision with root package name */
    private static final int f605g = 100;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f606b;

    /* renamed from: c, reason: collision with root package name */
    private String f607c;
    private String d;
    private com.bytedance.apm.battery.dao.tmp.a e;
    private final LinkedList<com.bytedance.apm.entity.b> f;

    private a() {
        this.f606b = false;
        this.f607c = "";
        this.f = new LinkedList<>();
    }

    public static a getInstance() {
        return C0047a.f611a;
    }

    /* compiled from: BatteryDataManager.java */
    /* renamed from: com.bytedance.apm.battery.internal.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0047a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f611a = new a();

        private C0047a() {
        }
    }

    public void setCurrentActivityName(String str) {
        this.f607c = str;
    }

    public void record(final com.bytedance.apm.entity.b bVar) {
        if (bVar == null) {
            return;
        }
        if (com.bytedance.apm.c.isDebugMode()) {
            e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "record batteryLog: " + bVar.toString());
        }
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.battery.internal.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.a(bVar);
            }
        });
    }

    public void handleReportAndHandleCache() {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.battery.internal.a.2
            @Override // java.lang.Runnable
            public void run() {
                LinkedList linkedList;
                a.this.a();
                a.this.f606b = true;
                synchronized (a.this.f) {
                    linkedList = new LinkedList(a.this.f);
                    a.this.f.clear();
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    a.this.record((com.bytedance.apm.entity.b) it.next());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.apm.entity.b bVar) {
        if (com.bytedance.apm.c.isDebugMode()) {
            e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "record batteryLog: " + bVar.toString() + " , mReportedInMainProcess: " + this.f606b);
        }
        if (this.f606b || !com.bytedance.apm.c.isMainProcess()) {
            if (TextUtils.isEmpty(this.d)) {
                this.d = String.valueOf(System.currentTimeMillis());
            }
            bVar.setMainProcess(com.bytedance.apm.c.isMainProcess());
            bVar.setProcessName(com.bytedance.apm.c.getCurrentProcessName());
            bVar.setStartUuid(this.d);
            if (TextUtils.isEmpty(bVar.getScene())) {
                bVar.setScene(this.f607c);
            }
            b(bVar);
            return;
        }
        bVar.setScene(this.f607c);
        synchronized (this.f) {
            if (this.f.size() > 100) {
                this.f.poll();
            }
            this.f.add(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        boolean z;
        if (com.bytedance.apm.c.isMainProcess()) {
            b bVar = new b();
            List<com.bytedance.apm.entity.b> a2 = a(true, 0L);
            if (m.isEmpty(a2)) {
                return;
            }
            try {
                z = a(bVar, a2);
            } catch (Exception unused) {
                z = false;
            }
            com.bytedance.apm.entity.b bVar2 = a2.get(a2.size() - 1);
            long id = bVar2.getId();
            long time = bVar2.getTime();
            if (!z) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.w(com.bytedance.apm.logging.b.TAG_BATTERY, "report main process data failed, clean data and stop calc data of other process");
                }
                a(id);
                return;
            }
            if (com.bytedance.apm.c.isDebugMode()) {
                e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "report main process data over, begin handle other process data");
            }
            List<com.bytedance.apm.entity.b> a3 = a(false, time);
            HashMap hashMap = new HashMap(4);
            for (com.bytedance.apm.entity.b bVar3 : a3) {
                String processName = bVar3.getProcessName();
                List list = (List) hashMap.get(processName);
                if (list != null) {
                    list.add(bVar3);
                } else {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(bVar3);
                    hashMap.put(processName, linkedList);
                }
            }
            try {
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    a(bVar, (List<com.bytedance.apm.entity.b>) it.next());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            bVar.b();
            a(id);
        }
    }

    private boolean a(b bVar, List<com.bytedance.apm.entity.b> list) {
        Map<String, h> batteryStatsMap = com.bytedance.apm.battery.a.getInstance().getBatteryStatsMap();
        StringBuilder sb = new StringBuilder();
        String str = null;
        for (com.bytedance.apm.entity.b bVar2 : list) {
            if (str == null || !str.equals(bVar2.getStartUuid())) {
                str = bVar2.getStartUuid();
                sb.append(str);
            }
            if (com.bytedance.apm.battery.config.c.BATTERY_GROUND_RECORD.equals(bVar2.type)) {
                if (bVar2.isFront()) {
                    bVar.b(bVar2.getAccumulation());
                } else {
                    bVar.a(bVar2.getAccumulation());
                }
            } else {
                h hVar = batteryStatsMap.get(bVar2.type);
                if (hVar != null) {
                    hVar.updateStatsRet(bVar, bVar2);
                }
            }
        }
        com.bytedance.apm.entity.b bVar3 = list.get(0);
        bVar.a(bVar3.isMainProcess());
        if (bVar.isMainProcess() && !(bVar.c() && bVar.d())) {
            bVar.a();
            if (com.bytedance.apm.c.isDebugMode()) {
                e.w(com.bytedance.apm.logging.b.TAG_BATTERY, "main process front or back duration is not valid, stop report ");
            }
            return false;
        }
        bVar.a(bVar3.getProcessName());
        bVar.b(sb.toString());
        return bVar.report(true);
    }

    private void b(com.bytedance.apm.entity.b bVar) {
        try {
            if (com.bytedance.apm.c.isDebugMode()) {
                e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "saveBatteryLog into db: " + bVar);
            }
            b().saveLog(bVar);
        } catch (Exception unused) {
        }
    }

    private List<com.bytedance.apm.entity.b> a(boolean z, long j) {
        try {
            return b().getLogs(z, j);
        } catch (Exception unused) {
            return Collections.emptyList();
        }
    }

    private void a(long j) {
        try {
            b().updateDeleteFlag(j);
        } catch (Exception unused) {
        }
    }

    private com.bytedance.apm.battery.dao.tmp.a b() {
        if (this.e == null) {
            this.e = com.bytedance.apm.battery.dao.tmp.a.getInstance();
        }
        return this.e;
    }

    public JSONObject getMainThreadBatteryData() {
        JSONObject jSONObject = new JSONObject();
        List<com.bytedance.apm.entity.b> a2 = a(true, 0L);
        if (m.isEmpty(a2)) {
            return jSONObject;
        }
        b bVar = new b();
        if (b(bVar, a2)) {
            try {
                JSONObject computeAndReturnJSONObject = bVar.computeAndReturnJSONObject(true);
                if (computeAndReturnJSONObject != null) {
                    return computeAndReturnJSONObject;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private boolean b(b bVar, List<com.bytedance.apm.entity.b> list) {
        Map<String, h> batteryStatsMap = com.bytedance.apm.battery.a.getInstance().getBatteryStatsMap();
        StringBuilder sb = new StringBuilder();
        String str = null;
        for (com.bytedance.apm.entity.b bVar2 : list) {
            if (str == null || !str.equals(bVar2.getStartUuid())) {
                str = bVar2.getStartUuid();
                sb.append(str);
            }
            if (com.bytedance.apm.battery.config.c.BATTERY_GROUND_RECORD.equals(bVar2.type)) {
                if (bVar2.isFront()) {
                    bVar.b(bVar2.getAccumulation());
                } else {
                    bVar.a(bVar2.getAccumulation());
                }
            } else {
                h hVar = batteryStatsMap.get(bVar2.type);
                if (hVar != null) {
                    hVar.updateStatsRet(bVar, bVar2);
                }
            }
        }
        com.bytedance.apm.entity.b bVar3 = list.get(0);
        bVar.a(bVar3.isMainProcess());
        bVar.a(bVar3.getProcessName());
        bVar.b(sb.toString());
        return true;
    }
}
