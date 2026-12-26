package com.benchmark.port;

import com.benchmark.BTCHServiceManager;
import com.benchmark.ByteBenchConfiguration;
import com.benchmark.bytebench.BuildConfig;
import com.benchmark.center.BXAppLogCenter;
import com.benchmark.center.BXDebugToolsCenter;
import com.benchmark.center.BXNetTagCenter;
import com.benchmark.center.BXSladarCenter;
import com.benchmark.network.BXNetWorkController;
import com.benchmark.network.IByteBenchNetWorker;
import com.benchmark.tools.BTCListener;

/* loaded from: classes.dex */
public class ByteBench {
    private static ByteBenchConfiguration sConfiguration;
    private static volatile boolean sIsInit;

    public static String getNetworkPath() {
        return BuildConfig.BYTEBENCH_STRATEGY_PATH;
    }

    public static void setALogLevel(byte b2) {
    }

    public static void init(ByteBenchConfiguration byteBenchConfiguration) {
        if (sIsInit || byteBenchConfiguration == null) {
            return;
        }
        sConfiguration = byteBenchConfiguration;
        if (byteBenchConfiguration.isOpenDebugTools()) {
            initDebugTools();
        }
        sIsInit = true;
    }

    public static boolean isInit() {
        if (!sIsInit) {
            synchronized (ByteBench.class) {
                init(BTCHServiceManager.getConfigurationByService());
            }
        }
        return sIsInit;
    }

    public static ByteBenchConfiguration getConfiguration() {
        return sConfiguration;
    }

    public static void registerNetTagListener(BTCListener.BTCNetTagListener bTCNetTagListener) {
        BXNetTagCenter.setListener(bTCNetTagListener);
    }

    public static void registerAppLogListener(BTCListener.BTCAppLogListener bTCAppLogListener) {
        BXAppLogCenter.setListener(bTCAppLogListener);
    }

    public static void registerSlardarListener(BTCListener.BTCSlardarListener bTCSlardarListener) {
        BXSladarCenter.setListener(bTCSlardarListener);
    }

    public static void registerNetworkImp(IByteBenchNetWorker iByteBenchNetWorker) {
        BXNetWorkController.setNetWorkImp(iByteBenchNetWorker);
    }

    private static void initDebugTools() {
        BXDebugToolsCenter.initDebugTools();
    }
}
