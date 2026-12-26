package com.bytedance.apm.launch.evil;

import com.bytedance.apm.util.ag;
import com.bytedance.apm6.perf.base.e;
import com.bytedance.monitor.collector.BinderMonitor;
import com.bytedance.monitor.collector.o;
import com.facebook.internal.ServerProtocol;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LaunchBinderDetector.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f881a = "is_launch_binder";

    public static long fetchLaunchBinderData() {
        long j = 0;
        if (com.bytedance.apm.launch.b.getInstance().getMonitorConfig().isDetectBinder() && com.bytedance.apm.internal.a.getSwitch(2)) {
            List<BinderMonitor.a> dumpBinderInfo = o.getInstance().dumpBinderInfo();
            if (dumpBinderInfo != null && !dumpBinderInfo.isEmpty()) {
                for (BinderMonitor.a aVar : dumpBinderInfo) {
                    long end = aVar.getEnd() - aVar.getBegin();
                    j += end;
                    a(end, a(aVar.getElements()));
                }
            }
            com.bytedance.apm.launch.b.getInstance().logD("binder cost when launch: " + j);
        }
        return j;
    }

    private static void a(final long j, final StackTraceElement[] stackTraceElementArr) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.launch.evil.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String stackTraces = ag.getStackTraces(stackTraceElementArr);
                    if (j != 0 && !stackTraces.isEmpty()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put("crash_time", System.currentTimeMillis());
                        jSONObject.put("is_main_process", com.bytedance.apm.c.isMainProcess());
                        jSONObject.put("process_name", com.bytedance.apm.c.getCurrentProcessName());
                        jSONObject.put("block_duration", j);
                        jSONObject.put("stack", "BinderInfo:\n-Binder Time " + j + "ms\n-Binder Stack\n" + stackTraces + "\n");
                        jSONObject.put("event_type", "lag");
                        JSONObject perfFiltersJson = e.getInstance().getPerfFiltersJson();
                        perfFiltersJson.put("block_stack_type", "stack");
                        perfFiltersJson.put(a.f881a, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                        jSONObject.put("filters", perfFiltersJson);
                        com.bytedance.apm.launch.b.getInstance().logD("binder report json: " + jSONObject);
                        com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("block_monitor", jSONObject));
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private static StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return stackTraceElementArr;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= stackTraceElementArr.length) {
                break;
            }
            if ("saveBinderInfo".equals(stackTraceElementArr[i2].getMethodName())) {
                i = i2;
                break;
            }
            i2++;
        }
        int i3 = i + 1;
        return i3 <= stackTraceElementArr.length ? (StackTraceElement[]) Arrays.copyOfRange(stackTraceElementArr, i3, stackTraceElementArr.length) : stackTraceElementArr;
    }
}
