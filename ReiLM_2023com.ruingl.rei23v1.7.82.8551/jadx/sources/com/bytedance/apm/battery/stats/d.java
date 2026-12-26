package com.bytedance.apm.battery.stats;

import android.app.PendingIntent;
import com.bytedance.apm.util.k;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: BatteryAlarmStatsImpl.java */
/* loaded from: classes.dex */
public class d extends c<com.bytedance.apm.battery.stats.info.a> implements com.bytedance.apm.battery.hook.d {
    private int[] d;
    private int e;
    private List<Long> f;

    /* renamed from: g, reason: collision with root package name */
    private int f628g;
    private final Object h;
    private final List<Long> i;

    @Override // com.bytedance.apm.battery.hook.d
    public String getInterfaceName() {
        return "android.app.IAlarmManager";
    }

    public d() {
        super("alarm");
        this.f = new ArrayList();
        this.h = new Object();
        this.i = new ArrayList();
    }

    @Override // com.bytedance.apm.battery.hook.d
    public void invoke(Object obj, Method method, Object[] objArr) {
        try {
            String name = method.getName();
            if ("set".equals(name)) {
                a(objArr);
            } else if ("remove".equals(name)) {
                b(objArr);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.apm.battery.stats.c, com.bytedance.apm.battery.stats.h
    public void onBack() {
        super.onBack();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.h) {
            this.f.add(Long.valueOf(currentTimeMillis));
        }
    }

    @Override // com.bytedance.apm.battery.stats.c, com.bytedance.apm.battery.stats.h
    public void onFront() {
        super.onFront();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.h) {
            this.f.add(Long.valueOf(currentTimeMillis));
        }
    }

    private void a(Object[] objArr) {
        com.bytedance.apm.battery.stats.info.a aVar = new com.bytedance.apm.battery.stats.info.a();
        boolean z = false;
        int i = 0;
        int i2 = -1;
        for (Object obj : objArr) {
            if ((obj instanceof Integer) && !z) {
                aVar.type = ((Integer) obj).intValue();
                z = true;
            } else if (obj instanceof Long) {
                if (i == 0) {
                    aVar.startTime = ((Long) obj).longValue();
                    aVar.startTime = aVar.getUTCTriggerAtMillis();
                } else if (i == 2) {
                    aVar.interval = ((Long) obj).longValue();
                }
                i++;
            } else if (obj instanceof PendingIntent) {
                PendingIntent pendingIntent = (PendingIntent) obj;
                aVar.intentInfo = k.parsePendingIntent(pendingIntent);
                i2 = pendingIntent.hashCode();
            }
        }
        if (i2 != -1) {
            aVar.endTime = aVar.interval == 0 ? aVar.startTime : -1L;
            if (com.bytedance.apm.battery.a.getInstance().isEnableTrace()) {
                aVar.threadName = Thread.currentThread().getName();
                aVar.elements = Thread.currentThread().getStackTrace();
            }
            this.f627c.put(Integer.valueOf(i2), aVar);
        }
    }

    private void b(Object[] objArr) {
        int hashCode = (objArr[0] == null || !(objArr[0] instanceof PendingIntent)) ? -1 : objArr[0].hashCode();
        com.bytedance.apm.battery.stats.info.a aVar = (com.bytedance.apm.battery.stats.info.a) this.f627c.get(Integer.valueOf(hashCode));
        if (aVar == null || aVar.interval <= 0) {
            return;
        }
        aVar.endTime = System.currentTimeMillis();
        this.f627c.put(Integer.valueOf(hashCode), aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.battery.stats.c
    public void a(long j, long j2) {
        this.e = 0;
        this.d = new int[2];
        this.i.add(Long.valueOf(j));
        synchronized (this.h) {
            this.i.addAll(this.f);
            this.f.clear();
        }
        this.i.add(Long.valueOf(j2));
        this.f628g = 1;
        while (this.f628g < this.i.size()) {
            super.a(this.i.get(this.f628g - 1).longValue(), this.i.get(this.f628g).longValue());
            this.f628g++;
        }
        int[] iArr = this.d;
        if (iArr[0] + iArr[1] != 0) {
            a(iArr, this.i.size());
        }
        this.i.clear();
        a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.battery.stats.c
    public void a(com.bytedance.apm.battery.stats.info.a aVar, long j, long j2) {
        int i = 1;
        if (aVar.interval > 0) {
            long j3 = aVar.startTime;
            if (j3 < j) {
                j3 = (aVar.interval + j) - ((j - aVar.startTime) % aVar.interval);
            }
            long j4 = aVar.endTime;
            if (j4 <= j2 && aVar.endTime > 0) {
                j2 = j4;
            }
            long j5 = j2 - j3;
            if (j5 <= 0) {
                return;
            } else {
                i = 1 + ((int) (j5 / aVar.interval));
            }
        } else if (j > aVar.startTime || aVar.startTime > j2) {
            return;
        }
        if (aVar.isWakeUpAlarm()) {
            int[] iArr = this.d;
            int i2 = this.f628g % 2;
            iArr[i2] = iArr[i2] + i;
            return;
        }
        this.e += i;
    }

    private void a() {
        long currentTimeMillis = System.currentTimeMillis();
        int[] iArr = this.d;
        double d = iArr[0];
        double d2 = iArr[1];
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d + d2;
        double d4 = currentTimeMillis - this.f625a;
        Double.isNaN(d4);
        double d5 = (d3 / d4) * 60000.0d * 10.0d;
        double d6 = this.e;
        double d7 = currentTimeMillis - this.f625a;
        Double.isNaN(d6);
        Double.isNaN(d7);
        double d8 = (d6 / d7) * 60000.0d * 10.0d;
        int i = d5 >= ((double) com.bytedance.apm.battery.config.a.getMaxWakeUpAlarmInvokeCount()) ? 49 : 0;
        if (d8 >= com.bytedance.apm.battery.config.a.getMaxNormalAlarmInvokeCount()) {
            i |= 50;
        }
        if (i == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.bytedance.apm.battery.config.d.BATTERY_ISSUE_TYPE, i).put(com.bytedance.apm.battery.config.d.KEY_WAKE_UP_COUNT, d5).put(com.bytedance.apm.battery.config.d.KEY_NORMAL_COUNT, d8);
            if (this.f627c != null && this.f627c.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f627c.values().iterator();
                while (it.hasNext()) {
                    jSONArray.put(((com.bytedance.apm.battery.stats.info.a) it.next()).toJson());
                }
                jSONObject.put("detail", jSONArray);
            }
            com.bytedance.apm.perf.b.wrapPerfException(jSONObject, "battery_trace");
            com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("battery_trace", jSONObject));
        } catch (Throwable unused) {
        }
    }

    private void a(int[] iArr, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if ((this.f626b && i % 2 == 0) || (!this.f626b && i % 2 == 1)) {
            com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(false, currentTimeMillis, getType(), iArr[0]));
            com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(true, currentTimeMillis, getType(), iArr[1]));
        } else {
            com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(true, currentTimeMillis, getType(), iArr[0]));
            com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(false, currentTimeMillis, getType(), iArr[1]));
        }
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void updateStatsRet(com.bytedance.apm.battery.internal.b bVar, com.bytedance.apm.entity.b bVar2) {
        if (getType().equals(bVar2.type)) {
            if (bVar2.isBack()) {
                bVar.addBackWakeUpAlarmCount(bVar2.getAccumulation());
            } else {
                bVar.addFrontWakeUpAlarmCount(bVar2.getAccumulation());
            }
        }
    }
}
