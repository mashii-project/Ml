package com.bytedance.apm.perf;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.apm.constant.p;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ThreadCollector.java */
/* loaded from: classes.dex */
public class j extends a {
    public static final String KEY_CPU_COUNT = "cpu_count";
    public static final String KEY_JAVA_THREAD_COUNT = "java_thread_count";
    public static final String KEY_THREAD_DETAIL = "thread_detail";
    public static final String KEY_THREAD_SCENE = "scene";
    public static final String KEY_TOTAL_THREAD_COUNT = "total_thread_count";
    private static final long d = 1200000;
    private static final int e = 300;
    private static final long f = 10;
    private long i = 600000;

    /* renamed from: c, reason: collision with root package name */
    private static final int f980c = Runtime.getRuntime().availableProcessors();

    /* renamed from: g, reason: collision with root package name */
    private static boolean f981g = false;
    private static int h = 300;
    private static boolean j = false;
    private static boolean k = false;

    @Override // com.bytedance.apm.perf.a
    protected boolean a() {
        return true;
    }

    public j() {
        this.f943a = "thread";
    }

    @Override // com.bytedance.apm.perf.a
    protected long b() {
        return this.i;
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.slardar.config.a
    public void onReady() {
        super.onReady();
        f981g = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        j = jSONObject.optInt("enable_thread_collect", 0) == 1;
        k = jSONObject.optInt("enable_upload", 0) == 1;
        h = jSONObject.optInt(p.PERF_KEY_THREAD_COUNT_INTERVAL, 300);
        this.i = jSONObject.optLong("collect_interval", 10L) * 60000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void onStart() {
        super.onStart();
        if (j && k && System.currentTimeMillis() - com.bytedance.apm.c.getInitTimeStamp() > 1200000) {
            i();
        }
    }

    private void i() {
        reportThreadCount(null, false);
    }

    public static int reportThreadCount(final String str, final boolean z) {
        int i;
        try {
            i = new File("/proc/self/task/").list().length;
        } catch (Throwable unused) {
            i = 0;
        }
        if (i == 0) {
            return 0;
        }
        final ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        while (threadGroup.getParent() != null) {
            threadGroup = threadGroup.getParent();
        }
        final int[] iArr = {threadGroup.activeCount()};
        final int i2 = i;
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.perf.j.1
            @Override // java.lang.Runnable
            public void run() {
                int[] iArr2;
                if (z || iArr[0] < j.h || !j.f981g) {
                    try {
                        JSONObject b2 = j.b(str, i2, iArr[0], null);
                        if (b2 != null) {
                            com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.f("thread", null, null, b2));
                            return;
                        }
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                int[] iArr3 = iArr;
                Thread[] threadArr = new Thread[iArr3[0] + (iArr3[0] / 2)];
                iArr3[0] = threadGroup.enumerate(threadArr);
                StringBuilder sb = new StringBuilder();
                int i3 = 0;
                while (true) {
                    iArr2 = iArr;
                    if (i3 >= iArr2[0]) {
                        try {
                            break;
                        } catch (Throwable unused3) {
                            return;
                        }
                    }
                    String name = threadArr[i3].getName();
                    if (!TextUtils.isEmpty(name)) {
                        sb.append(name);
                        sb.append(",");
                    }
                    i3++;
                }
                JSONObject b3 = j.b(str, i2, iArr2[0], sb.toString());
                if (b3 != null) {
                    com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.f("thread", null, null, b3));
                }
            }
        });
        return (i << 16) + iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject b(String str, int i, int i2, String str2) {
        JSONObject jSONObject = new JSONObject();
        if (i > 0) {
            try {
                jSONObject.put(KEY_TOTAL_THREAD_COUNT, i);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        jSONObject.put(KEY_JAVA_THREAD_COUNT, i2);
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("scene", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put(KEY_THREAD_DETAIL, str2);
        }
        jSONObject.put("is_main_process", com.bytedance.apm.c.isMainProcess());
        jSONObject.put(KEY_CPU_COUNT, f980c);
        jSONObject.put("process_name", com.bytedance.apm.c.getCurrentProcessName());
        return jSONObject;
    }
}
