package com.bytedance.crash.upload;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.entity.a;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.y;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventUploadQueue.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2161a = 30;

    /* renamed from: b, reason: collision with root package name */
    private static final int f2162b = 30000;

    /* renamed from: c, reason: collision with root package name */
    private static final int f2163c = 100;
    private static final long d = 180000;

    /* renamed from: g, reason: collision with root package name */
    private static volatile j f2164g;
    private volatile boolean i;
    private static final com.bytedance.crash.util.t<a, com.bytedance.crash.entity.d> e = new com.bytedance.crash.util.t<a, com.bytedance.crash.entity.d>() { // from class: com.bytedance.crash.upload.j.1
        @Override // com.bytedance.crash.util.t
        public List<com.bytedance.crash.entity.d> newList() {
            return new LinkedList();
        }
    };
    private static final HashMap<a, HashMap<String, LinkedList<com.bytedance.crash.entity.d>>> f = new HashMap<>();
    private static final Object k = com.bytedance.crash.entity.c.DEFAULT_TOKEN;
    private final Runnable j = new Runnable() { // from class: com.bytedance.crash.upload.j.2
        @Override // java.lang.Runnable
        public void run() {
            if (NpthCore.isStopUpload()) {
                return;
            }
            j.c();
            j.this.e();
            j.this.h.postDelayed(j.this.j, 30000L);
        }
    };
    private final com.bytedance.crash.runtime.s h = com.bytedance.crash.runtime.n.getDefaultHandler();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventUploadQueue.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        static final int f2173a = 0;

        /* renamed from: b, reason: collision with root package name */
        static final int f2174b = 1;
        private static final HashMap<Integer, a> e = new HashMap<>();

        /* renamed from: c, reason: collision with root package name */
        final Object f2175c;
        final int d;

        a(Object obj, int i) {
            this.f2175c = obj;
            this.d = i;
        }

        public static a get(Object obj, com.bytedance.crash.entity.d dVar) {
            int a2 = a(obj, dVar);
            HashMap<Integer, a> hashMap = e;
            a aVar = hashMap.get(Integer.valueOf(a2));
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a(obj, a(dVar));
            hashMap.put(Integer.valueOf(a2), aVar2);
            return aVar2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.d != aVar.d) {
                return false;
            }
            return this.f2175c.equals(aVar.f2175c);
        }

        public int hashCode() {
            return (this.f2175c.hashCode() * 31) + this.d;
        }

        static int a(com.bytedance.crash.entity.d dVar) {
            return dVar.isEvent() ? 1 : 0;
        }

        static int a(Object obj, com.bytedance.crash.entity.d dVar) {
            return (obj.hashCode() * 31) + a(dVar);
        }
    }

    private j() {
    }

    public static j getInstance() {
        if (f2164g == null) {
            synchronized (j.class) {
                if (f2164g == null) {
                    f2164g = new j();
                }
            }
        }
        return f2164g;
    }

    public static void enqueue(final com.bytedance.crash.entity.d dVar) {
        if (NpthCore.isStopUpload()) {
            return;
        }
        Handler handler = com.bytedance.crash.runtime.n.getDefaultHandler().getHandler();
        if (handler == null || handler.getLooper() != Looper.myLooper()) {
            com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.upload.j.3
                @Override // java.lang.Runnable
                public void run() {
                    j.enqueue(j.k, com.bytedance.crash.entity.d.this);
                }
            });
        } else {
            enqueue(k, dVar);
        }
    }

    public static void enqueue(final Object obj, final com.bytedance.crash.entity.d dVar) {
        Object obj2;
        if (NpthCore.isStopUpload() || NpthCore.isStopEnsure()) {
            return;
        }
        if (obj == null) {
            obj = k;
        }
        if (t.a(com.bytedance.crash.entity.c.getAidByToken(obj), dVar.a())) {
            return;
        }
        Handler handler = com.bytedance.crash.runtime.n.getDefaultHandler().getHandler();
        if (handler == null || handler.getLooper() != Looper.myLooper()) {
            com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.upload.j.4
                @Override // java.lang.Runnable
                public void run() {
                    j.enqueue(obj, dVar);
                }
            });
            return;
        }
        if (!NpthCore.isInit() || (obj == (obj2 = k) && !com.bytedance.crash.runtime.b.isInited() && System.currentTimeMillis() - NpthBus.getAppStartTime() < d)) {
            b(obj, dVar);
            return;
        }
        if (obj != obj2 && (!com.bytedance.crash.runtime.config.a.isInited(com.bytedance.crash.entity.c.getAidByToken(obj)) || n.a(com.bytedance.crash.entity.c.getAidByToken(obj)))) {
            com.bytedance.crash.upload.a.fetchAidSync(obj);
        }
        c();
        String optString = dVar.getJson().optString("log_type");
        if ("service_monitor".equals(optString)) {
            String optString2 = dVar.getJson().optString("service");
            if (!TextUtils.isEmpty(optString2) && com.bytedance.crash.runtime.b.getServiceNameSwitchToken(obj, optString2)) {
                y.i("EventUploadQueue", "serviceName " + optString2 + " enqueue success");
                a(obj, dVar);
                return;
            }
            y.i("EventUploadQueue", "serviceName " + optString2 + " not sampled");
            return;
        }
        String optString3 = dVar.getJson().optString("message");
        String md5 = TextUtils.isEmpty(optString3) ? null : com.bytedance.crash.util.h.getMd5(optString3);
        String optString4 = dVar.getJson().optString(com.bytedance.crash.entity.b.STACK_MD5);
        if (!com.bytedance.crash.runtime.g.get().checkEnableExceptionBeforeSampled(optString4, md5)) {
            y.w("exception has been discard (enqueue) due to exceed limit: " + optString);
            return;
        }
        if (!TextUtils.isEmpty(optString) && com.bytedance.crash.runtime.b.getLogTypeSwitchToken(obj, optString)) {
            if (!com.bytedance.crash.runtime.b.getExceptionMessageSwitchToken(obj, optString3)) {
                y.i("exception has been discard (enqueue) due to message not sampled: " + optString3);
                return;
            }
            if (!com.bytedance.crash.runtime.g.get().checkEnableExceptionAfterSampled(optString4, md5)) {
                y.w("exception has been discard (enqueue) due to exceed limit: " + optString);
                return;
            }
            y.i("EventUploadQueue", "logType " + optString + " message " + optString3 + " enqueue success");
            a(obj, dVar);
            return;
        }
        y.i("EventUploadQueue", "logType " + optString + " not sampled");
    }

    private static void a(Object obj, com.bytedance.crash.entity.d dVar) {
        List<com.bytedance.crash.entity.d> list = e.getList(a.get(obj, dVar));
        list.add(dVar);
        int size = list.size();
        boolean z = size >= 30;
        y.d("[enqueue] size=" + size);
        if (z) {
            d();
        }
    }

    private static void b(Object obj, com.bytedance.crash.entity.d dVar) {
        LinkedList<com.bytedance.crash.entity.d> linkedList;
        try {
            String string = dVar.getJson().getString("log_type");
            HashMap<a, HashMap<String, LinkedList<com.bytedance.crash.entity.d>>> hashMap = f;
            synchronized (hashMap) {
                HashMap<String, LinkedList<com.bytedance.crash.entity.d>> hashMap2 = hashMap.get(a.get(obj, dVar));
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(a.get(obj, dVar), hashMap2);
                }
                linkedList = hashMap2.get(string);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    hashMap2.put(string, linkedList);
                }
            }
            linkedList.add(dVar);
            if (linkedList.size() > 100) {
                linkedList.poll();
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        HashMap hashMap;
        HashMap<a, HashMap<String, LinkedList<com.bytedance.crash.entity.d>>> hashMap2 = f;
        if (!hashMap2.isEmpty() && NpthCore.isInit()) {
            if (com.bytedance.crash.runtime.b.isInited() || System.currentTimeMillis() - NpthBus.getAppStartTime() >= d) {
                synchronized (hashMap2) {
                    hashMap = new HashMap(hashMap2);
                    hashMap2.clear();
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    Iterator it = ((HashMap) entry.getValue()).entrySet().iterator();
                    while (it.hasNext()) {
                        LinkedList linkedList = (LinkedList) ((Map.Entry) it.next()).getValue();
                        while (!linkedList.isEmpty()) {
                            try {
                                com.bytedance.crash.entity.d dVar = (com.bytedance.crash.entity.d) linkedList.poll();
                                if (dVar != null) {
                                    enqueue(((a) entry.getKey()).f2175c, dVar);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        }
    }

    private static void d() {
        if (NpthCore.isInit() && !NpthCore.isStopUpload()) {
            try {
                com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.upload.j.5
                    @Override // java.lang.Runnable
                    public void run() {
                        j.getInstance().e();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public void start() {
        if (e.isEmpty()) {
            this.h.postDelayed(this.j, 30000L);
        } else {
            this.h.post(this.j);
        }
    }

    public void end() {
        this.h.removeCallbacks(this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        JSONArray allDataByToken;
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.i = true;
            LinkedList linkedList = new LinkedList();
            for (Map.Entry<a, com.bytedance.crash.entity.d> entry : e.entrySet()) {
                List list = (List) entry.getValue();
                Object obj = entry.getKey().f2175c;
                final int i = entry.getKey().d;
                while (!list.isEmpty()) {
                    for (int i2 = 0; i2 < 30; i2++) {
                        try {
                            if (list.isEmpty()) {
                                break;
                            }
                            linkedList.add(list.remove(0));
                        } catch (Throwable th) {
                            y.w(th);
                        }
                    }
                    if (linkedList.isEmpty()) {
                        break;
                    }
                    com.bytedance.crash.entity.b assemblyCrash = com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(linkedList);
                    if (assemblyCrash != null) {
                        y.i("upload events");
                        if (obj == k) {
                            allDataByToken = null;
                        } else if (i == 0) {
                            allDataByToken = com.bytedance.crash.entity.c.getAllAidOnlyDataByToken(obj);
                        } else {
                            allDataByToken = com.bytedance.crash.entity.c.getAllDataByToken(obj);
                        }
                        e.upload(assemblyCrash.getJson(), allDataByToken, new a.InterfaceC0080a() { // from class: com.bytedance.crash.upload.j.6
                            @Override // com.bytedance.crash.entity.a.InterfaceC0080a
                            public boolean upload(JSONObject jSONObject) {
                                String commonParamsUrl;
                                f fVar = f.getInstance();
                                if (i == 1) {
                                    commonParamsUrl = g.getCommonParamsUrl(NpthBus.getConfigManager().getEventUploadUrl(), jSONObject.optJSONObject("header"));
                                } else {
                                    commonParamsUrl = g.getCommonParamsUrl(NpthBus.getConfigManager().getExceptionUploadUrl(), jSONObject.optJSONObject("header"));
                                }
                                fVar.uploadEvent(commonParamsUrl, jSONObject);
                                return true;
                            }
                        });
                    }
                    com.bytedance.crash.runtime.g.get().writeCrashTimesFile();
                    linkedList.clear();
                }
            }
            this.i = false;
        }
    }

    public static void uploadOne(com.bytedance.crash.entity.d dVar, Object obj) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(dVar);
        e.upload(com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(linkedList).getJson(), obj == k ? null : com.bytedance.crash.entity.c.getAllAidOnlyDataByToken(obj), new a.InterfaceC0080a() { // from class: com.bytedance.crash.upload.j.7
            @Override // com.bytedance.crash.entity.a.InterfaceC0080a
            public boolean upload(JSONObject jSONObject) {
                f.getInstance().uploadEvent(g.getCommonParamsUrl(NpthBus.getConfigManager().getExceptionUploadUrl(), jSONObject.optJSONObject("header")), jSONObject);
                return true;
            }
        });
    }

    public static void a(com.bytedance.crash.entity.d dVar, Object obj, final long j, final File file) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(dVar);
        e.upload(com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(linkedList).getJson(), obj == k ? null : com.bytedance.crash.entity.c.getAllAidOnlyDataByToken(obj), new a.InterfaceC0080a() { // from class: com.bytedance.crash.upload.j.8
            @Override // com.bytedance.crash.entity.a.InterfaceC0080a
            public boolean upload(JSONObject jSONObject) {
                g.uploadNativeCrashLog("ensure_zip", NpthBus.getConfigManager().getExceptionZipUploadUrl(), jSONObject.toString(), new m.b(file, true), new m.b(n.getConfigDir(), false), com.bytedance.crash.runtime.p.processTrackFiles(j));
                return true;
            }
        });
    }
}
