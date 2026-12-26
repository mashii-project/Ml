package com.alibaba.sdk.android.httpdns.j;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class c {
    private static int index;

    /* loaded from: classes.dex */
    private static class a implements ExecutorService {

        /* renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f287a;

        public a(ThreadPoolExecutor threadPoolExecutor) {
            this.f287a = threadPoolExecutor;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) {
            return this.f287a.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f287a.execute(runnable);
            } catch (Exception e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
            try {
                return this.f287a.invokeAll(collection);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
            try {
                return this.f287a.invokeAll(collection, j, timeUnit);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
            try {
                return (T) this.f287a.invokeAny(collection);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
            try {
                return (T) this.f287a.invokeAny(collection, j, timeUnit);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.f287a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.f287a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            this.f287a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            return this.f287a.shutdownNow();
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            try {
                return this.f287a.submit(runnable);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t) {
            try {
                return this.f287a.submit(runnable, t);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            try {
                return this.f287a.submit(callable);
            } catch (RejectedExecutionException e) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.e("too many request ?", e);
                }
                throw e;
            }
        }
    }

    public static ExecutorService a(final String str) {
        return new a(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new ThreadFactory() { // from class: com.alibaba.sdk.android.httpdns.j.c.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str + c.c());
                thread.setPriority(4);
                thread.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.c.a());
                return thread;
            }
        }, new ThreadPoolExecutor.AbortPolicy()));
    }

    static /* synthetic */ int c() {
        int i = index;
        index = i + 1;
        return i;
    }

    /* renamed from: c, reason: collision with other method in class */
    public static ExecutorService m44c() {
        return new a(new ThreadPoolExecutor(0, 10, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.alibaba.sdk.android.httpdns.j.c.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "httpdns" + c.c());
                thread.setPriority(4);
                thread.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.c.a());
                return thread;
            }
        }, new ThreadPoolExecutor.AbortPolicy()));
    }

    public static ExecutorService d() {
        return new a(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new ThreadFactory() { // from class: com.alibaba.sdk.android.httpdns.j.c.3
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "httpdns_db" + c.c());
                thread.setPriority(4);
                thread.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.c.a());
                return thread;
            }
        }, new ThreadPoolExecutor.AbortPolicy()));
    }
}
