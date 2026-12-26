package com.bytedance.common.utility.concurrent;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: TTExecutors.java */
/* loaded from: classes.dex */
public class c {
    public static final int AVAILABLEPROCESSORS;
    public static final int CORE_POOL_SIZE_CPU;
    public static final int CORE_POOL_SIZE_NORMAL;
    public static final int CORE_POOL_SIZE_SCHEDULED = 3;
    public static final int CPU_COUNT;
    public static final int DOWNLOAD_THREAD_COUNT = 2;
    public static final int KEEP_ALIVE_SECONDS = 30;
    public static final int MAXIMUM_POOL_SIZE_CPU;
    public static final int MAXIMUM_POOL_SIZE_NORMAL;
    public static final int MAX_POOL_SIZE = 3;

    /* renamed from: a, reason: collision with root package name */
    private static ExecutorService f1717a;

    /* renamed from: b, reason: collision with root package name */
    private static ExecutorService f1718b;

    /* renamed from: c, reason: collision with root package name */
    private static ExecutorService f1719c;
    private static ScheduledExecutorService d;
    private static ExecutorService e;
    private static ExecutorService f;

    /* renamed from: g, reason: collision with root package name */
    private static final b f1720g;
    private static final b h;
    private static final b i;
    private static final b j;
    private static final b k;
    private static final a l;
    private static final BlockingQueue<Runnable> m;
    private static final BlockingQueue<Runnable> n;
    private static final BlockingQueue<Runnable> o;
    private static final RejectedExecutionHandler p;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        AVAILABLEPROCESSORS = availableProcessors;
        if (availableProcessors <= 0) {
            availableProcessors = 1;
        }
        CPU_COUNT = availableProcessors;
        int max = Math.max(2, Math.min(availableProcessors - 1, 6)) * 2;
        CORE_POOL_SIZE_NORMAL = max;
        int i2 = (max * 2) + 1;
        MAXIMUM_POOL_SIZE_NORMAL = i2;
        int max2 = Math.max(2, Math.min(availableProcessors - 1, 3));
        CORE_POOL_SIZE_CPU = max2;
        int i3 = (availableProcessors * 2) + 1;
        MAXIMUM_POOL_SIZE_CPU = i3;
        b bVar = new b("TTDefaultExecutors");
        f1720g = bVar;
        b bVar2 = new b("TTCpuExecutors");
        h = bVar2;
        b bVar3 = new b("TTScheduledExecutors");
        i = bVar3;
        b bVar4 = new b("TTDownLoadExecutors");
        j = bVar4;
        b bVar5 = new b("TTSerialExecutors");
        k = bVar5;
        a aVar = new a("TTBackgroundExecutors");
        l = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        m = linkedBlockingQueue;
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        n = linkedBlockingQueue2;
        LinkedBlockingQueue linkedBlockingQueue3 = new LinkedBlockingQueue();
        o = linkedBlockingQueue3;
        RejectedExecutionHandler rejectedExecutionHandler = new RejectedExecutionHandler() { // from class: com.bytedance.common.utility.concurrent.c.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                Executors.newCachedThreadPool().execute(runnable);
            }
        };
        p = rejectedExecutionHandler;
        d dVar = new d(max, i2, 30L, TimeUnit.SECONDS, linkedBlockingQueue, bVar, rejectedExecutionHandler);
        f1717a = dVar;
        dVar.allowCoreThreadTimeOut(true);
        d dVar2 = new d(max2, i3, 30L, TimeUnit.SECONDS, linkedBlockingQueue2, bVar2, rejectedExecutionHandler);
        f1718b = dVar2;
        dVar2.allowCoreThreadTimeOut(true);
        d = Executors.newScheduledThreadPool(3, bVar3);
        d dVar3 = new d(2, 2, 30L, TimeUnit.SECONDS, linkedBlockingQueue3, bVar4, rejectedExecutionHandler);
        f1719c = dVar3;
        dVar3.allowCoreThreadTimeOut(true);
        d dVar4 = new d(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), bVar5);
        e = dVar4;
        dVar4.allowCoreThreadTimeOut(true);
        d dVar5 = new d(0, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), aVar);
        f = dVar5;
        dVar5.allowCoreThreadTimeOut(true);
    }

    /* compiled from: TTExecutors.java */
    /* loaded from: classes.dex */
    private static class b implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private static final AtomicInteger f1725a = new AtomicInteger(1);

        /* renamed from: b, reason: collision with root package name */
        private final ThreadGroup f1726b;

        /* renamed from: c, reason: collision with root package name */
        private final AtomicInteger f1727c = new AtomicInteger(1);
        private final String d;

        b(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                this.f1726b = securityManager.getThreadGroup();
            } else {
                this.f1726b = Thread.currentThread().getThreadGroup();
            }
            this.d = str + "-" + f1725a.getAndIncrement() + "-Thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f1726b, runnable, this.d + this.f1727c.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* compiled from: TTExecutors.java */
    /* loaded from: classes.dex */
    private static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private static final AtomicInteger f1721a = new AtomicInteger(1);

        /* renamed from: b, reason: collision with root package name */
        private final ThreadGroup f1722b;

        /* renamed from: c, reason: collision with root package name */
        private final AtomicInteger f1723c = new AtomicInteger(1);
        private final String d;

        a(String str) {
            SecurityManager securityManager = System.getSecurityManager();
            this.f1722b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.d = str + "-" + f1721a.getAndIncrement() + "-Thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f1722b, runnable, this.d + this.f1723c.getAndIncrement(), 0L) { // from class: com.bytedance.common.utility.concurrent.c.a.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(10);
                    super.run();
                }
            };
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            return thread;
        }
    }

    public static ExecutorService getNormalExecutor() {
        return f1717a;
    }

    @Deprecated
    public static ExecutorService getDownLoadThreadPool() {
        return f1719c;
    }

    public static ScheduledExecutorService getScheduledThreadPool() {
        return d;
    }

    public static ExecutorService getCPUThreadPool() {
        return f1718b;
    }

    public static ExecutorService getIOThreadPool() {
        return f1719c;
    }

    public static ExecutorService getSerialThreadPool() {
        return e;
    }

    public static ExecutorService getBackgroundThreadPool() {
        return f;
    }

    public static void setNormalThreadPool(ExecutorService executorService) {
        f1717a = executorService;
    }

    public static void setCPUThreadPool(ExecutorService executorService) {
        f1718b = executorService;
    }

    public static void setIOThreadPool(ExecutorService executorService) {
        f1719c = executorService;
    }

    public static void setScheduledThreadPool(ScheduledExecutorService scheduledExecutorService) {
        d = scheduledExecutorService;
    }

    public static void setSerialThreadPool(ExecutorService executorService) {
        e = executorService;
    }

    public static void setBackgroundThreadPool(ExecutorService executorService) {
        f = executorService;
    }
}
