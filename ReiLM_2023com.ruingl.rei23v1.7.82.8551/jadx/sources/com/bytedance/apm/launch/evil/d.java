package com.bytedance.apm.launch.evil;

import android.os.Looper;
import android.os.Process;
import com.bytedance.apm.launch.i;
import com.bytedance.apm.util.ag;
import com.bytedance.apm6.perf.base.e;
import com.bytedance.crash.Constants;
import com.facebook.internal.ServerProtocol;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LaunchSleepDetector.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f897a = "MessageQueue.nativePollOnce";

    /* renamed from: b, reason: collision with root package name */
    private static final String f898b = "is_launch_sleep";

    /* renamed from: c, reason: collision with root package name */
    private static final String f899c = "/proc/%d/task/%d/status";
    private static final String d = "launch_sleep_detector";
    private static volatile boolean e = false;
    private static final long f = 10;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f900g;
    private static a h = a.NONE;
    private static long i = -1;
    private static long j = 0;
    private static String k = "";
    private static long l = 8000;
    private static long m = 0;
    private static ExecutorService n = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.apm.launch.evil.d.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(d.d);
            return thread;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LaunchSleepDetector.java */
    /* loaded from: classes.dex */
    public enum a {
        NONE,
        SLEEP,
        NOT_SLEEP,
        DISK_SLEEP
    }

    public static void startDetect() {
        if (i.getFirstActivityIntent() == null || e) {
            return;
        }
        e = true;
        final String format = String.format(Locale.US, f899c, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myPid()));
        n.execute(new Runnable() { // from class: com.bytedance.apm.launch.evil.d.2
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(10L);
                    } catch (Throwable unused) {
                    }
                    if (!d.e) {
                        return;
                    }
                    BufferedReader bufferedReader = null;
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(format), 100);
                        try {
                            a aVar = a.NONE;
                            long j2 = 0;
                            while (true) {
                                String readLine = bufferedReader2.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                if (readLine.contains("State:")) {
                                    if (readLine.contains("sleeping")) {
                                        aVar = a.SLEEP;
                                    } else if (readLine.contains("disk")) {
                                        aVar = a.DISK_SLEEP;
                                    } else {
                                        aVar = a.NOT_SLEEP;
                                    }
                                } else if (readLine.contains("nonvoluntary_ctxt_switches")) {
                                    j2 += Long.parseLong(readLine.substring(readLine.lastIndexOf(Constants.Split.TAB) + 1));
                                    break;
                                } else if (readLine.contains("voluntary_ctxt_switches")) {
                                    j2 += Long.parseLong(readLine.substring(readLine.lastIndexOf(Constants.Split.TAB) + 1));
                                }
                            }
                            if (aVar != d.h || aVar != a.SLEEP || j2 != d.i) {
                                if (d.f900g) {
                                    d.b(d.j, d.k);
                                    d.m += d.j;
                                    long unused2 = d.j = 0L;
                                    String unused3 = d.k = "";
                                }
                                boolean unused4 = d.f900g = false;
                            } else {
                                if (!d.f900g) {
                                    String unused5 = d.k = ag.getStackTraces(Looper.getMainLooper().getThread().getStackTrace());
                                    boolean unused6 = d.f900g = true;
                                }
                                if (d.k.contains(d.f897a)) {
                                    String unused7 = d.k = "";
                                }
                                d.j += 10;
                            }
                            a unused8 = d.h = aVar;
                            long unused9 = d.i = j2;
                            try {
                                bufferedReader2.close();
                            } catch (Throwable unused10) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            try {
                                com.bytedance.apm.launch.b.getInstance().logE("error to parse /proc/stats file: " + th.getLocalizedMessage());
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            } catch (Throwable th2) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable unused11) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        });
        com.bytedance.apm.thread.a.getDefaultMainHandler().postDelayed(new Runnable() { // from class: com.bytedance.apm.launch.evil.d.3
            @Override // java.lang.Runnable
            public void run() {
                d.stopDetect();
            }
        }, l);
    }

    public static void stopDetect() {
        if (e) {
            e = false;
            h = a.NONE;
            i = -1L;
            j = 0L;
            k = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final long j2, final String str) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.launch.evil.d.4
            @Override // java.lang.Runnable
            public void run() {
                if (j2 == 0 || str.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("timestamp", System.currentTimeMillis());
                    jSONObject.put("crash_time", System.currentTimeMillis());
                    jSONObject.put("is_main_process", com.bytedance.apm.c.isMainProcess());
                    jSONObject.put("process_name", com.bytedance.apm.c.getCurrentProcessName());
                    jSONObject.put("block_duration", j2);
                    jSONObject.put("stack", "SleepInfo:\n-Sleep Time " + j2 + "ms\n-Sleep Stack\n" + str + "\n");
                    jSONObject.put("event_type", "lag");
                    JSONObject perfFiltersJson = e.getInstance().getPerfFiltersJson();
                    perfFiltersJson.put("block_stack_type", "stack");
                    perfFiltersJson.put(d.f898b, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                    jSONObject.put("filters", perfFiltersJson);
                    com.bytedance.apm.launch.b.getInstance().logD("sleep report json: " + jSONObject);
                    com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("block_monitor", jSONObject));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        });
    }
}
