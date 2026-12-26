package net.aihelp.core.util.concurrent;

/* loaded from: classes3.dex */
public class ApiExecutorFactory {
    public static ApiExecutor getHandlerExecutor() {
        return LazyHolder.HANDLER_EXECUTOR;
    }

    /* loaded from: classes3.dex */
    private static class LazyHolder {
        static final ApiExecutor HANDLER_EXECUTOR = new HandlerThreadExecutor("AIHelp-Worker-Thread");

        private LazyHolder() {
        }
    }
}
