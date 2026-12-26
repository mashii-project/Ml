package com.bytedance.apm.launch.evil;

import com.bytedance.apm.trace.f;
import com.bytedance.apm6.perf.base.e;
import com.bytedance.crash.Constants;
import com.bytedance.monitor.collector.o;
import com.facebook.internal.ServerProtocol;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LaunchLockDetector.java */
/* loaded from: classes.dex */
public class c {
    public static final String LAUNCH_LOCK_WITH_OWNER_KEY = "is_launch_lock";
    public static final String ONE_MIN_TAG = "is_launch_lock_one_min";

    /* renamed from: a, reason: collision with root package name */
    private static final String f887a = "&#&";

    /* renamed from: b, reason: collision with root package name */
    private static final String f888b = "raw_dump_info";

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f889c;

    public static void advanceReportOneMinLockData() {
        if (f889c) {
            return;
        }
        f889c = true;
        reportLockInfo(new f.a() { // from class: com.bytedance.apm.launch.evil.c.1
            @Override // com.bytedance.apm.trace.f.a
            public void lockTime(long j) {
                com.bytedance.apm.launch.b.getInstance().logD("lock time in one min: " + j);
            }
        }, true, ONE_MIN_TAG);
    }

    public static void reportLockInfoAfterOneMin() {
        if (com.bytedance.apm.launch.b.getInstance().getMonitorConfig().isDetectOneMinLock() && com.bytedance.apm.internal.a.getSwitch(8)) {
            com.bytedance.apm.thread.a.getDefaultMainHandler().postDelayed(new Runnable() { // from class: com.bytedance.apm.launch.evil.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (c.f889c) {
                        return;
                    }
                    boolean unused = c.f889c = true;
                    c.reportLockInfo(new f.a() { // from class: com.bytedance.apm.launch.evil.c.2.1
                        @Override // com.bytedance.apm.trace.f.a
                        public void lockTime(long j) {
                            com.bytedance.apm.launch.b.getInstance().logD("lock time in one min: " + j);
                        }
                    }, true, c.ONE_MIN_TAG);
                }
            }, 60000L);
        }
    }

    public static void reportLockInfo(final f.a aVar, boolean z, final String str) {
        if (z) {
            o.getInstance().closeLockStackFetch();
        }
        o.getInstance().dumpLockInfo(new o.b() { // from class: com.bytedance.apm.launch.evil.c.3
            @Override // com.bytedance.monitor.collector.o.b
            public void onData(List<String> list) {
                long j;
                if (list == null) {
                    return;
                }
                long j2 = -1;
                try {
                    j = -1;
                    for (String str2 : list) {
                        try {
                            try {
                                a parse = a.parse(str2);
                                if (parse != null) {
                                    if (j == -1) {
                                        j = 0;
                                    }
                                    j += parse.f894b;
                                    JSONObject b2 = c.b(parse, str2, str);
                                    if (b2 != null) {
                                        com.bytedance.apm.launch.b.getInstance().logD("lock report json: " + b2);
                                        com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("block_monitor", b2));
                                    }
                                }
                            } catch (Throwable th) {
                                com.bytedance.apm.launch.b.getInstance().logE("parse lock info failed: " + th.getLocalizedMessage());
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j2 = j;
                            com.bytedance.apm.launch.b.getInstance().logE("parse lock info failed: " + th.getLocalizedMessage());
                            j = j2;
                            aVar.lockTime(j);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                aVar.lockTime(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject b(a aVar, String str, String str2) {
        if (!aVar.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", aVar.f895c);
            jSONObject.put("crash_time", aVar.f895c);
            jSONObject.put("is_main_process", com.bytedance.apm.c.isMainProcess());
            jSONObject.put("process_name", com.bytedance.apm.c.getCurrentProcessName());
            jSONObject.put("block_duration", aVar.f894b);
            jSONObject.put(f888b, str);
            StringBuilder sb = new StringBuilder("LockInfo:\n");
            sb.append("-Lock Time ");
            sb.append(aVar.f894b);
            sb.append("ms\n");
            sb.append("-Block Stack \n");
            sb.append("at ");
            sb.append(aVar.d);
            sb.append("\n");
            if (!aVar.e.isEmpty()) {
                sb.append(aVar.e.replace(Constants.Split.TAB, ""));
                sb.append("\n");
            }
            sb.append("-Owner Thread: ");
            sb.append(aVar.f896g);
            sb.append("\n");
            if (aVar.f != null && !aVar.f.isEmpty()) {
                sb.append("-Owner Stack: \n");
                sb.append("-at ");
                sb.append(aVar.f);
                sb.append("\n");
            }
            jSONObject.put("stack", sb.toString());
            jSONObject.put("event_type", "lag");
            JSONObject perfFiltersJson = e.getInstance().getPerfFiltersJson();
            perfFiltersJson.put("block_stack_type", "stack");
            perfFiltersJson.put(str2, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            jSONObject.put("filters", perfFiltersJson);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LaunchLockDetector.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final String f893a = "monitor contention with owner";

        /* renamed from: b, reason: collision with root package name */
        private long f894b;

        /* renamed from: c, reason: collision with root package name */
        private long f895c;
        private String d;
        private String e;
        private String f;

        /* renamed from: g, reason: collision with root package name */
        private String f896g;

        private a() {
        }

        public static a parse(String str) {
            if (!str.isEmpty() && str.contains(c.f887a)) {
                String[] split = str.split(c.f887a);
                if (split.length != 4) {
                    return null;
                }
                String str2 = split[2];
                if (!str2.isEmpty() && str2.contains(f893a)) {
                    com.bytedance.apm.launch.b.getInstance().logD("raw: " + str);
                    a aVar = new a();
                    aVar.f895c = Long.parseLong(split[0]);
                    aVar.f894b = Long.parseLong(split[1]);
                    String substring = str2.substring(str2.indexOf(f893a));
                    aVar.f896g = substring.substring(30, substring.indexOf("(") - 1);
                    int indexOf = substring.indexOf(" at ");
                    if (indexOf != -1) {
                        String substring2 = substring.substring(indexOf + 5, substring.indexOf("waiters=", indexOf));
                        String substring3 = substring2.substring(substring2.indexOf(" "));
                        aVar.f = substring3.substring(1, substring3.indexOf("(")) + substring3.substring(substring3.indexOf(")") + 1, substring3.lastIndexOf(")") + 1);
                    }
                    String substring4 = substring.substring(substring.indexOf("blocking from") + 14);
                    String substring5 = substring4.substring(substring4.indexOf(" ") + 1);
                    aVar.d = substring5.substring(0, substring5.indexOf("(")) + substring5.substring(substring5.indexOf(")") + 1, substring5.lastIndexOf(")") + 1);
                    String str3 = split[3];
                    if (str3 != null && !str3.isEmpty() && str3.contains("at")) {
                        String substring6 = str3.substring(str3.indexOf("\n") + 1);
                        aVar.e = substring6.substring(substring6.indexOf("\n") + 1);
                    }
                    return aVar;
                }
            }
            return null;
        }

        boolean a() {
            return !this.d.isEmpty() && this.f894b >= 0;
        }

        public long getDuration() {
            return this.f894b;
        }

        public long getStartTime() {
            return this.f895c;
        }

        public String getBlockStackInfo() {
            return this.d;
        }

        public String getOwnerStackInfo() {
            return this.f;
        }

        public String getOwnerThreadName() {
            return this.f896g;
        }

        public String getCompleteBlockStackInfo() {
            return this.e;
        }

        public String toString() {
            return "LockItemInfo{duration=" + this.f894b + ", startTime=" + this.f895c + ", blockStackInfo='" + this.d + "', completeBlockStackInfo='" + this.e + "', ownerStackInfo='" + this.f + "', ownerThreadName='" + this.f896g + "'}";
        }
    }
}
