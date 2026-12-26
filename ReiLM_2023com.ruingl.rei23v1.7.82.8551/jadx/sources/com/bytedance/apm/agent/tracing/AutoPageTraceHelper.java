package com.bytedance.apm.agent.tracing;

import android.text.TextUtils;
import com.bytedance.apm.constant.r;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AutoPageTraceHelper {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f443a;

    /* renamed from: b, reason: collision with root package name */
    private static final HashSet<String> f444b = new HashSet<>(32);

    /* renamed from: c, reason: collision with root package name */
    private static final ConcurrentLinkedQueue<c> f445c = new ConcurrentLinkedQueue<>();
    private static long d = 20000;

    public static void setMaxValidTimeMs(long j) {
        d = j;
    }

    public static void onTrace(String str, String str2, boolean z) {
        if (TextUtils.equals("onCreate", str2)) {
            if (z) {
                if (!f443a) {
                    a.launcherActivityOnCreateStart(str);
                }
                ConcurrentLinkedQueue<c> concurrentLinkedQueue = f445c;
                if (concurrentLinkedQueue.size() > 50) {
                    concurrentLinkedQueue.poll();
                }
                concurrentLinkedQueue.add(new c(str, System.currentTimeMillis()));
                return;
            }
            if (!f443a) {
                a.launcherActivityOnCreateEnd();
            }
            c peek = f445c.peek();
            if (peek != null) {
                peek.onCreateEndTs = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (TextUtils.equals("onResume", str2)) {
            if (z) {
                if (!f443a) {
                    a.launcherActivityOnResumeStart(str);
                }
                c peek2 = f445c.peek();
                if (peek2 != null) {
                    peek2.onResumeStartTs = System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (!f443a) {
                a.launcherActivityOnResumeEnd();
            }
            c peek3 = f445c.peek();
            if (peek3 != null) {
                peek3.onResumeEndTs = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (!TextUtils.equals(com.bytedance.apm.constant.a.ON_WINDOW_FOCUS_CHANGED, str2)) {
            if (TextUtils.equals(com.bytedance.apm.constant.a.ON_START, str2)) {
                if (z) {
                    if (f443a) {
                        return;
                    }
                    a.launcherActivityOnStartStart(str);
                    return;
                } else {
                    if (f443a) {
                        return;
                    }
                    a.launcherActivityOnStartEnd(str);
                    return;
                }
            }
            return;
        }
        if (z) {
            if (!f443a) {
                a.launcherActivityOnWindowFocusChangedStart(str);
                f443a = true;
            }
            c peek4 = f445c.peek();
            if (peek4 == null || peek4.onWindowFocusTs != 0) {
                return;
            }
            peek4.onWindowFocusTs = System.currentTimeMillis();
            if (com.bytedance.apm.trace.mapping.a.queryViewId(str) == null) {
                com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.agent.tracing.AutoPageTraceHelper.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AutoPageTraceHelper.b();
                    }
                });
            }
        }
    }

    public static void reportViewIdStats(long j, String str) {
        c peek = f445c.peek();
        if (peek == null || !TextUtils.equals(str, peek.pageName)) {
            return;
        }
        peek.onViewShowTs = j;
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.agent.tracing.AutoPageTraceHelper.2
            @Override // java.lang.Runnable
            public void run() {
                AutoPageTraceHelper.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011d A[Catch: Exception -> 0x0130, TryCatch #0 {Exception -> 0x0130, blocks: (B:3:0x0006, B:5:0x000f, B:7:0x0019, B:9:0x0021, B:15:0x0029, B:17:0x0037, B:19:0x0082, B:20:0x0094, B:22:0x00b0, B:24:0x00be, B:29:0x00e4, B:32:0x00f7, B:34:0x011d, B:35:0x0126, B:39:0x00ca, B:41:0x00d8), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b() {
        try {
            int size = f445c.size();
            for (int i = 0; i < size; i++) {
                ConcurrentLinkedQueue<c> concurrentLinkedQueue = f445c;
                c peek = concurrentLinkedQueue.peek();
                if (peek == null) {
                    return;
                }
                if (peek.onWindowFocusTs == 0 && peek.onViewShowTs == 0) {
                    return;
                }
                c poll = concurrentLinkedQueue.poll();
                if (!poll.isCreateAndResumeValid()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "onCreate");
                jSONObject.put("start", poll.onCreateStartTs);
                jSONObject.put("end", poll.onCreateEndTs);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", "onResume");
                jSONObject2.put("start", poll.onResumeStartTs);
                jSONObject2.put("end", poll.onResumeEndTs);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", com.bytedance.apm.constant.a.ON_WINDOW_FOCUS_CHANGED);
                jSONObject3.put("start", poll.onWindowFocusTs);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                jSONArray.put(jSONObject2);
                jSONArray.put(jSONObject3);
                if (poll.onViewShowTs > 0) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("name", "viewShow");
                    jSONObject4.put("start", poll.onViewShowTs);
                    jSONArray.put(jSONObject4);
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("name", r.PAGE_LOAD_STATS_NAME);
                jSONObject5.put("page_type", "activity");
                jSONObject5.put("start", poll.onCreateStartTs);
                if (poll.onViewShowTs > 0) {
                    jSONObject5.put("end", poll.onViewShowTs);
                    if (poll.onViewShowTs - poll.onCreateStartTs >= 0) {
                        if (poll.onViewShowTs - poll.onCreateStartTs > d) {
                        }
                        jSONObject5.put(r.STATS_KEY_SPANS, jSONArray);
                        HashSet<String> hashSet = f444b;
                        int i2 = !hashSet.contains(poll.pageName) ? 2 : 1;
                        hashSet.add(poll.pageName);
                        jSONObject5.put("launch_mode", i2);
                        jSONObject5.put(r.START_STATS_KEY_COLLECT_FROM, 1);
                        jSONObject5.put(r.PAGE_STATS_KEY_PAGE_NAME, poll.pageName);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("trace", jSONObject5);
                        if (com.bytedance.apm.logging.a.isFeedbackALogEnabled()) {
                            com.bytedance.apm.logging.a.feedbackI("PageLoadTrace", jSONObject5.toString());
                        }
                        com.bytedance.apm.agent.monitor.a.monitorPerformance("page_load_trace", null, null, jSONObject6);
                    }
                } else {
                    jSONObject5.put("end", poll.onWindowFocusTs);
                    if (poll.onWindowFocusTs - poll.onCreateStartTs >= 0) {
                        if (poll.onWindowFocusTs - poll.onCreateStartTs > d) {
                        }
                        jSONObject5.put(r.STATS_KEY_SPANS, jSONArray);
                        HashSet<String> hashSet2 = f444b;
                        if (!hashSet2.contains(poll.pageName)) {
                        }
                        hashSet2.add(poll.pageName);
                        jSONObject5.put("launch_mode", i2);
                        jSONObject5.put(r.START_STATS_KEY_COLLECT_FROM, 1);
                        jSONObject5.put(r.PAGE_STATS_KEY_PAGE_NAME, poll.pageName);
                        JSONObject jSONObject62 = new JSONObject();
                        jSONObject62.put("trace", jSONObject5);
                        if (com.bytedance.apm.logging.a.isFeedbackALogEnabled()) {
                        }
                        com.bytedance.apm.agent.monitor.a.monitorPerformance("page_load_trace", null, null, jSONObject62);
                    }
                }
            }
        } catch (Exception e) {
            if (com.bytedance.apm.c.isDebugMode()) {
                e.printStackTrace();
            }
        }
    }
}
