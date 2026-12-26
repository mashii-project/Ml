package com.bytedance.apm6.consumer.slardar.send;

import com.bytedance.apm6.consumer.slardar.send.a;
import com.bytedance.apm6.consumer.slardar.send.b;
import com.bytedance.common.utility.l;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: LogSender.java */
/* loaded from: classes.dex */
public class d implements com.bytedance.apm6.consumer.slardar.weedout.d {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1324a = 30000;

    /* renamed from: b, reason: collision with root package name */
    private static final long f1325b = 120000;

    /* renamed from: c, reason: collision with root package name */
    private static final int f1326c = 10;
    private static final String i = "second_log_dir";
    private LinkedHashMap<f, ConcurrentLinkedQueue<b>> d;
    private com.bytedance.apm6.util.timetask.a e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f1327g;
    private long h;

    @Override // com.bytedance.apm6.consumer.slardar.weedout.d
    public String getName() {
        return i;
    }

    private d() {
        this.d = new LinkedHashMap<>();
        this.f = 30000L;
        this.f1327g = 0L;
        this.h = 1L;
    }

    public static d getInstance() {
        return a.f1329a;
    }

    public void init() {
        this.e = new com.bytedance.apm6.util.timetask.a(0L, 30000L) { // from class: com.bytedance.apm6.consumer.slardar.send.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (System.currentTimeMillis() - d.this.f1327g >= d.this.f) {
                    try {
                        d.this.a();
                    } catch (Throwable th) {
                        com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, com.bytedance.apm.constant.c.KEY_SEND, th);
                    }
                    d.this.f1327g = System.currentTimeMillis();
                }
            }
        };
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.IO).sendTask(this.e);
    }

    public void sendLog(List<com.bytedance.apm6.consumer.slardar.persistent.a> list, int i2) {
        boolean z;
        int i3;
        boolean z2;
        Iterator<f> it;
        boolean z3;
        long j;
        ConcurrentLinkedQueue<b> concurrentLinkedQueue;
        try {
            if (c.getInstance().g()) {
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "stop collect log");
                }
                long j2 = 0;
                long j3 = 0;
                for (com.bytedance.apm6.consumer.slardar.persistent.a aVar : list) {
                    j2 += aVar.getTotalCount();
                    j3 += aVar.getTotalBytes();
                }
                com.bytedance.apm6.consumer.slardar.send.b.a().a(j2, j3, System.currentTimeMillis(), b.EnumC0060b.SERVER_DROP);
                a(list);
                return;
            }
            Map<f, byte[]> serialize = g.serialize(list, i2);
            if (serialize == null) {
                a(list);
                return;
            }
            boolean isNetworkAvailable = l.isNetworkAvailable(com.bytedance.apm6.foundation.context.a.getContext());
            Iterator<f> it2 = serialize.keySet().iterator();
            boolean z4 = false;
            while (it2.hasNext()) {
                f next = it2.next();
                byte[] bArr = serialize.get(next);
                if (bArr != null) {
                    if (c.getInstance().d() && isNetworkAvailable) {
                        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                            com.bytedance.apm.doctor.b.sendBeginEvent(bArr);
                        }
                        z = e.getInstance(next).a(bArr);
                        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                            if (z4) {
                                com.bytedance.apm.doctor.b.sendSuccessEvent(bArr);
                            } else {
                                com.bytedance.apm.doctor.b.sendFailEvent(bArr);
                            }
                        }
                        this.f1327g = System.currentTimeMillis();
                        z4 |= z;
                        i3 = 1;
                    } else {
                        z = false;
                        i3 = 0;
                    }
                    if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                        com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "sendDirect:isReportLogEnable " + c.getInstance().d() + " :sendResult " + z);
                    }
                    if (z) {
                        z2 = isNetworkAvailable;
                        it = it2;
                        z3 = z4;
                    } else {
                        long a2 = c.getInstance().a(i3);
                        z3 = z4;
                        long currentTimeMillis = System.currentTimeMillis() + a2;
                        if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
                            z2 = isNetworkAvailable;
                            it = it2;
                            j = a2;
                            z = com.bytedance.apm6.consumer.slardar.send.a.a().a(bArr, next.getName(), i3, currentTimeMillis);
                        } else {
                            z2 = isNetworkAvailable;
                            it = it2;
                            j = a2;
                        }
                        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "saveFile:Result:" + z + ":isMaiProcess:" + com.bytedance.apm6.foundation.context.a.isMainProcess() + " :" + i3 + " " + j);
                        }
                        if (!z) {
                            if (this.d.containsKey(next)) {
                                concurrentLinkedQueue = this.d.get(next);
                            } else {
                                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                                concurrentLinkedQueue.add(new b(bArr, i3, currentTimeMillis));
                            }
                            if (concurrentLinkedQueue.size() > 10) {
                                concurrentLinkedQueue.poll();
                            }
                        }
                    }
                    z4 = z3;
                    isNetworkAvailable = z2;
                    it2 = it;
                }
            }
            if (z4) {
                d();
            }
            a(list);
        } catch (Throwable th) {
            com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "sendLog", th);
        }
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.d
    public void doWeedOut(long j) {
        File[] c2 = com.bytedance.apm6.consumer.slardar.send.a.a().c();
        if (c2 == null) {
            return;
        }
        for (File file : c2) {
            if (com.bytedance.apm6.consumer.slardar.send.a.c(file) <= j) {
                com.bytedance.apm6.util.d.deleteFile(file);
            }
        }
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.d
    public long getSize() {
        File[] c2 = com.bytedance.apm6.consumer.slardar.send.a.a().c();
        long j = 0;
        if (c2 == null) {
            return 0L;
        }
        for (File file : c2) {
            j += file.length();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (l.isNetworkAvailable(com.bytedance.apm6.foundation.context.a.getContext())) {
            if (c.getInstance().d()) {
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "trigger send.");
                }
                boolean b2 = b();
                if (com.bytedance.apm6.foundation.context.a.isMainProcess()) {
                    b2 = c();
                }
                if (b2) {
                    d();
                } else {
                    if (this.f < 120000) {
                        long j = this.h;
                        this.f = (j + 1) * 30000;
                        this.h = j + 1;
                    }
                    if (this.f > 120000) {
                        this.f = 120000L;
                    }
                }
            }
            if (!com.bytedance.apm6.foundation.context.a.isDebugMode() || c.getInstance().d()) {
                return;
            }
            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "report log disable");
        }
    }

    private boolean b() {
        if (this.d.isEmpty()) {
            return true;
        }
        boolean z = true;
        for (f fVar : this.d.keySet()) {
            ConcurrentLinkedQueue<b> concurrentLinkedQueue = this.d.get(fVar);
            if (concurrentLinkedQueue != null) {
                b bVar = null;
                for (Object obj : concurrentLinkedQueue.toArray()) {
                    b bVar2 = (b) obj;
                    if (bVar2.f1331b <= 0 || System.currentTimeMillis() - bVar2.f1332c > 0) {
                        bVar = bVar2;
                        break;
                    }
                }
                if (bVar == null && concurrentLinkedQueue.size() > 0) {
                    bVar = concurrentLinkedQueue.peek();
                }
                if (bVar != null) {
                    if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                        com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "sendMemory");
                    }
                    boolean a2 = e.getInstance(fVar).a(bVar.f1330a);
                    if (a2) {
                        concurrentLinkedQueue.remove(bVar);
                    } else {
                        bVar.f1331b++;
                        bVar.f1332c = c.getInstance().a(bVar.f1331b) + System.currentTimeMillis();
                    }
                    if (!a2) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    private boolean c() {
        boolean z = true;
        for (f fVar : g.getUploadType()) {
            File a2 = com.bytedance.apm6.consumer.slardar.send.a.a().a(fVar.getName());
            if (a2 != null && a2.exists()) {
                if (e.getInstance(fVar).a(com.bytedance.apm6.util.d.readFileToByteArray(a2))) {
                    if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                        com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "sendFile: success");
                    }
                    com.bytedance.apm6.consumer.slardar.send.a.a().a(a2);
                } else {
                    a.b b2 = com.bytedance.apm6.consumer.slardar.send.a.a().b(a2);
                    int retryCount = b2 != null ? b2.getRetryCount() + 1 : 0;
                    long a3 = c.getInstance().a(retryCount) + System.currentTimeMillis();
                    com.bytedance.apm6.consumer.slardar.send.a.a().a(a2, retryCount, a3);
                    if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                        com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "sendfile error retry count:" + a2.getName() + "  " + retryCount + " nextRetryTime:" + a3);
                    }
                    z = false;
                }
            }
        }
        return z;
    }

    private void d() {
        this.h = 1L;
        this.f = 30000L;
    }

    private void a(List<com.bytedance.apm6.consumer.slardar.persistent.a> list) {
        for (com.bytedance.apm6.consumer.slardar.persistent.a aVar : list) {
            try {
                if (aVar.getSource() != null) {
                    com.bytedance.apm6.util.d.deleteFile(aVar.getSource());
                }
            } catch (Exception unused) {
                com.bytedance.apm6.util.log.b.w(com.bytedance.apm6.consumer.slardar.b.TAG, "delete LogFile's source File failed. logFile=" + aVar.getSource());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LogSender.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        byte[] f1330a;

        /* renamed from: b, reason: collision with root package name */
        int f1331b;

        /* renamed from: c, reason: collision with root package name */
        long f1332c;

        b(byte[] bArr, int i, long j) {
            this.f1330a = bArr;
            this.f1331b = i;
            this.f1332c = j;
        }
    }

    /* compiled from: LogSender.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final d f1329a = new d();

        private a() {
        }
    }
}
