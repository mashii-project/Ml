package net.aihelp.core.util.concurrent;

/* loaded from: classes3.dex */
public interface ApiExecutor {
    void awaitForSyncExecution();

    void runAsync(Runnable runnable);

    void runAsyncDelayed(Runnable runnable, long j);

    void runOnUiThread(Runnable runnable);

    void runSync(Runnable runnable);

    void runSyncDelayed(Runnable runnable, long j);
}
