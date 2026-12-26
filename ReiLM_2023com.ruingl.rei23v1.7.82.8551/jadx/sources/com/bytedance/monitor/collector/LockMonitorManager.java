package com.bytedance.monitor.collector;

import android.os.Looper;
import android.os.Process;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class LockMonitorManager {
    private static final int DEFAULT_SIZE = 100;
    private static final String DELIMITER = "&#&";
    private static final String LOCK_THREAD_NAME = "lock_handler_time";
    private static final String STACK_THREAD_NAME = "lock_stack_fetch";
    private static int bufferSize = 100;
    private static volatile String lastJavaStack;
    private static volatile boolean openFetchStack;
    private static int position;
    private static a[] buffer = new a[100];
    private static ExecutorService sLockHandler = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.monitor.collector.LockMonitorManager.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(LockMonitorManager.LOCK_THREAD_NAME);
            return thread;
        }
    });
    private static ExecutorService sStackFetcher = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bytedance.monitor.collector.LockMonitorManager.2
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            Process.setThreadPriority(-20);
            thread.setName(LockMonitorManager.STACK_THREAD_NAME);
            return thread;
        }
    });
    private static BlockingQueue<String> sStackBlockingQueue = new LinkedBlockingQueue();

    public static void setOpenFetchStack(boolean z) {
        openFetchStack = z;
        if (z) {
            return;
        }
        lastJavaStack = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private long f2481a;

        /* renamed from: b, reason: collision with root package name */
        private long f2482b;

        /* renamed from: c, reason: collision with root package name */
        private String f2483c;
        private String d;

        private a(long j, long j2, String str, String str2) {
            this.f2481a = j;
            this.f2482b = j2;
            this.f2483c = str2;
            this.d = str;
        }

        static void a(String str) {
            String str2;
            if (str != null && !str.isEmpty()) {
                try {
                    String[] split = str.split(LockMonitorManager.DELIMITER);
                    if (split.length != 3) {
                        return;
                    }
                    if (LockMonitorManager.openFetchStack) {
                        synchronized (LockMonitorManager.sStackBlockingQueue) {
                            String str3 = (String) LockMonitorManager.sStackBlockingQueue.poll(200L, TimeUnit.MILLISECONDS);
                            if (str3 != null || LockMonitorManager.lastJavaStack == null) {
                                String unused = LockMonitorManager.lastJavaStack = str3;
                            } else {
                                str3 = LockMonitorManager.lastJavaStack;
                            }
                            str2 = str3;
                            if (!LockMonitorManager.sStackBlockingQueue.isEmpty()) {
                                LockMonitorManager.sStackBlockingQueue.clear();
                            }
                        }
                        if (str2 != null) {
                            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.monitor.collector.LockMonitorManager.a.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    LockMonitorManager.put(a.this);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.monitor.collector.LockMonitorManager.a.2
                        @Override // java.lang.Runnable
                        public void run() {
                            LockMonitorManager.put(a.this);
                        }
                    });
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void put(a aVar) {
        if (aVar == null) {
            return;
        }
        a[] aVarArr = buffer;
        int i = position;
        aVarArr[i] = aVar;
        position = (i + 1) % bufferSize;
    }

    private static void nativePut(final String str) {
        sLockHandler.execute(new Runnable() { // from class: com.bytedance.monitor.collector.LockMonitorManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.a(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private static void nativeGetJavaStack() {
        if (openFetchStack) {
            sStackFetcher.execute(new Runnable() { // from class: com.bytedance.monitor.collector.LockMonitorManager.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String stackToString = s.stackToString(Looper.getMainLooper().getThread().getStackTrace());
                        synchronized (LockMonitorManager.sStackBlockingQueue) {
                            if (LockMonitorManager.sStackBlockingQueue.size() != 0) {
                                LockMonitorManager.sStackBlockingQueue.clear();
                            }
                            LockMonitorManager.sStackBlockingQueue.put(stackToString);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public static List<String> dumpLockInfo() {
        a aVar;
        LinkedList linkedList = new LinkedList();
        int i = 0;
        while (true) {
            int i2 = bufferSize;
            if (i >= i2 || (aVar = buffer[(((position + i2) - i) - 1) % i2]) == null) {
                break;
            }
            linkedList.add(aVar.f2481a + DELIMITER + aVar.f2482b + DELIMITER + aVar.d + DELIMITER + aVar.f2483c + DELIMITER);
            i++;
        }
        return linkedList;
    }
}
