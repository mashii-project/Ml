package com.bytedance.crash.runtime.assembly;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.runtime.p;
import com.bytedance.crash.util.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import org.apache.http.message.TokenParser;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ActivityDataManager.java */
/* loaded from: classes.dex */
public class a {
    public static final int LAUNCH_COLD = 1;
    public static final int LAUNCH_COLD_FIRST = 1;
    public static final int LAUNCH_COLD_SECOND = 2;
    public static final int LAUNCH_HOT = 3;
    public static final int LAUNCH_WARM = 4;
    public static final String NAME = "name";
    public static final String TIME = "time";

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2013a = true;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2014b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2015c = false;
    private static int d = 1;
    private static boolean e = false;
    private static long f = -1;
    private static volatile a z;
    private int B;
    private com.bytedance.crash.outer.a C;

    /* renamed from: g, reason: collision with root package name */
    private final Application f2016g;
    private String n;
    private long o;
    private String p;
    private long q;
    private String r;
    private long s;
    private String t;
    private long u;
    private String v;
    private long w;
    private boolean x;
    private final List<String> h = new ArrayList();
    private final List<Long> i = new ArrayList();
    private final List<String> j = new ArrayList();
    private final List<Long> k = new ArrayList();
    private final LinkedList<C0085a> l = new LinkedList<>();
    private ArrayList<WeakReference<Activity>> m = new ArrayList<>();
    private long y = -1;
    private int A = 50;

    static /* synthetic */ int i(a aVar) {
        int i = aVar.B;
        aVar.B = i + 1;
        return i;
    }

    static /* synthetic */ int n(a aVar) {
        int i = aVar.B;
        aVar.B = i - 1;
        return i;
    }

    public void setCustomActivity(com.bytedance.crash.outer.a aVar) {
        this.C = aVar;
    }

    private a(Application application) {
        this.f2016g = application;
        try {
            d();
        } catch (Throwable unused) {
        }
        com.bytedance.crash.util.a.setActivityImpl(new Callable<JSONArray>() { // from class: com.bytedance.crash.runtime.assembly.a.1
            @Override // java.util.concurrent.Callable
            public JSONArray call() {
                return a.getInstance().getActivityLife();
            }
        });
    }

    public static void markFirstLaunch() {
        e = true;
    }

    public static int getLaunchMode() {
        int i = d;
        return i == 1 ? e ? 2 : 1 : i;
    }

    public static long getLaunchTime() {
        return f;
    }

    public static a getInstance() {
        if (z == null) {
            synchronized (a.class) {
                if (z == null) {
                    z = new a(NpthBus.getApplication());
                }
            }
        }
        return z;
    }

    public long backgroundTime() {
        return SystemClock.uptimeMillis() - this.y;
    }

    public boolean isForeground() {
        return this.x;
    }

    public void setMaxCount(int i) {
        this.A = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final long j, final String str2, final int i) {
        n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.runtime.assembly.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C0085a a2 = a.this.a(str, str2, j);
                    a2.f2023b = str2;
                    a2.f2022a = str;
                    a2.f2024c = j;
                } catch (Throwable unused) {
                }
                p.addEvent("activityLifeCycle", str + '.' + str2 + '@' + Long.toHexString(i), j);
            }
        });
    }

    public ArrayList<WeakReference<Activity>> getAllActivities() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0085a a(String str, String str2, long j) {
        C0085a c0085a;
        if (this.l.size() >= this.A) {
            c0085a = this.l.poll();
            if (c0085a != null) {
                this.l.add(c0085a);
            }
        } else {
            c0085a = null;
        }
        if (c0085a != null) {
            return c0085a;
        }
        C0085a c0085a2 = new C0085a(str, str2, j);
        this.l.add(c0085a2);
        return c0085a2;
    }

    private void d() {
        if (Build.VERSION.SDK_INT < 14 || this.f2016g == null) {
            return;
        }
        this.f2016g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.crash.runtime.assembly.a.3
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                String activityName;
                a aVar = a.this;
                if (aVar.C != null) {
                    activityName = a.this.C.getActivityName(activity);
                } else {
                    activityName = activity.getClass().getName();
                }
                aVar.n = activityName;
                a.this.o = System.currentTimeMillis();
                boolean unused = a.f2014b = bundle != null;
                boolean unused2 = a.f2015c = true;
                a.this.h.add(a.this.n);
                a.this.i.add(Long.valueOf(a.this.o));
                a aVar2 = a.this;
                aVar2.a(aVar2.n, a.this.o, "onCreate", activity.hashCode());
                a.this.m.add(new WeakReference(activity));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                String activityName;
                a aVar = a.this;
                if (aVar.C != null) {
                    activityName = a.this.C.getActivityName(activity);
                } else {
                    activityName = activity.getClass().getName();
                }
                aVar.p = activityName;
                a.this.q = System.currentTimeMillis();
                a aVar2 = a.this;
                aVar2.a(aVar2.p, a.this.q, com.bytedance.apm.constant.a.ON_START, activity.hashCode());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                String activityName;
                a aVar = a.this;
                if (aVar.C != null) {
                    activityName = a.this.C.getActivityName(activity);
                } else {
                    activityName = activity.getClass().getName();
                }
                aVar.r = activityName;
                a.this.s = System.currentTimeMillis();
                a.i(a.this);
                if (!a.this.x) {
                    a.this.x = true;
                    if (a.f2013a) {
                        boolean unused = a.f2013a = false;
                        int unused2 = a.d = 1;
                        long unused3 = a.f = a.this.s;
                    }
                    if (a.this.r.equals(a.this.t)) {
                        if (!a.f2015c || a.f2014b) {
                            if (!a.f2015c) {
                                int unused4 = a.d = 3;
                                long unused5 = a.f = a.this.s;
                            }
                        } else {
                            int unused6 = a.d = 4;
                            long unused7 = a.f = a.this.s;
                        }
                    }
                }
                a aVar2 = a.this;
                aVar2.a(aVar2.r, a.this.s, "onResume", activity.hashCode());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                String activityName;
                a aVar = a.this;
                if (aVar.C != null) {
                    activityName = a.this.C.getActivityName(activity);
                } else {
                    activityName = activity.getClass().getName();
                }
                aVar.t = activityName;
                a.this.u = System.currentTimeMillis();
                a.n(a.this);
                if (a.this.B == 0) {
                    a.this.x = false;
                    boolean unused = a.f2015c = false;
                    a.this.y = SystemClock.uptimeMillis();
                } else if (a.this.B < 0) {
                    a.this.B = 0;
                    a.this.x = false;
                    boolean unused2 = a.f2015c = false;
                    a.this.y = SystemClock.uptimeMillis();
                }
                a aVar2 = a.this;
                aVar2.a(aVar2.t, a.this.u, "onPause", activity.hashCode());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                String activityName;
                a aVar = a.this;
                if (aVar.C != null) {
                    activityName = a.this.C.getActivityName(activity);
                } else {
                    activityName = activity.getClass().getName();
                }
                aVar.v = activityName;
                a.this.w = System.currentTimeMillis();
                a aVar2 = a.this;
                aVar2.a(aVar2.v, a.this.w, "onStop", activity.hashCode());
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                String activityName;
                if (a.this.C != null) {
                    activityName = a.this.C.getActivityName(activity);
                } else {
                    activityName = activity.getClass().getName();
                }
                String str = activityName;
                int indexOf = a.this.h.indexOf(str);
                if (indexOf > -1 && indexOf < a.this.h.size()) {
                    a.this.h.remove(indexOf);
                    a.this.i.remove(indexOf);
                }
                a.this.j.add(str);
                long currentTimeMillis = System.currentTimeMillis();
                a.this.k.add(Long.valueOf(currentTimeMillis));
                a.this.a(str, currentTimeMillis, "onDestroy", activity.hashCode());
            }
        });
    }

    private JSONArray a(List<String> list, List<Long> list2) {
        JSONArray jSONArray = new JSONArray();
        if (this.h != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                try {
                    jSONArray.put(a(list.get(i), list2.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray e() {
        return a(this.h, this.i);
    }

    private JSONArray f() {
        return a(this.j, this.k);
    }

    private JSONObject a(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        q.jsonPutWithCatch(jSONObject, "name", str);
        q.jsonPutWithCatch(jSONObject, "time", Long.valueOf(j));
        return jSONObject;
    }

    public JSONObject getActivityTrace() {
        JSONObject jSONObject = new JSONObject();
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LAST_CREATE_ACTIVITY, a(this.n, this.o));
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LAST_START_ACTIVITY, a(this.p, this.q));
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LAST_RESUME_ACTIVITY, a(this.r, this.s));
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LAST_PAUSE_ACTIVITY, a(this.t, this.u));
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LAST_STOP_ACTIVITY, a(this.v, this.w));
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.ALIVE_ACTIVITIES, e());
        q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.FINISH_ACTIVITIES, f());
        return jSONObject;
    }

    public String getLastResumeActivity() {
        return String.valueOf(this.r);
    }

    public JSONArray getActivityLife() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.l).iterator();
        while (it.hasNext()) {
            jSONArray.put(((C0085a) it.next()).toString());
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActivityDataManager.java */
    /* renamed from: com.bytedance.crash.runtime.assembly.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0085a {

        /* renamed from: a, reason: collision with root package name */
        String f2022a;

        /* renamed from: b, reason: collision with root package name */
        String f2023b;

        /* renamed from: c, reason: collision with root package name */
        long f2024c;

        C0085a(String str, String str2, long j) {
            this.f2023b = str2;
            this.f2024c = j;
            this.f2022a = str;
        }

        public String toString() {
            return com.bytedance.crash.util.e.getDateInstance().format(new Date(this.f2024c)) + " : " + this.f2022a + TokenParser.SP + this.f2023b;
        }
    }
}
