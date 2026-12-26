package com.benchmark.port.nativePort;

import com.benchmark.center.BXAppLogCenter;
import com.benchmark.strategy.ByteBenchAppLogSamplingHelper;
import com.benchmark.tools.BXByteBenchLibsLoader;
import com.benchmark.tools.BXLogUtils;

/* loaded from: classes.dex */
public class ApplogUtilsInvoker {
    private static native void nativeInit();

    static {
        BXByteBenchLibsLoader.loadLibs();
        if (BXByteBenchLibsLoader.isLibsLoaded()) {
            return;
        }
        BXByteBenchLibsLoader.loadLibs();
    }

    public static void onNativeCallback_onAppLogJson(String str, String str2) {
        if (isInSampleList(str) && !ByteBenchAppLogSamplingHelper.isAppLogInSample(str)) {
            BXLogUtils.d("AppLogOpt", "Event: " + str + ", filter upload by sample");
            return;
        }
        BXAppLogCenter.onEventJsonString(str, str2);
        BXLogUtils.d("ApplogUtilsInvoker", "Event:" + str + ",json: " + str2);
    }

    private static boolean isInSampleList(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1204796109:
                if (str.equals(BXAppLogCenter.BYTEBENCH_STRATEGY_GETOPERATION_RESULT)) {
                    c2 = 0;
                    break;
                }
                break;
            case 1066706310:
                if (str.equals(BXAppLogCenter.BYTEBENCH_COLLECTION_REPORT_TASK)) {
                    c2 = 1;
                    break;
                }
                break;
            case 1600846586:
                if (str.equals("bytebench_strategy_request")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
                return true;
            default:
                return false;
        }
    }

    public static void Init() {
        if (BXByteBenchLibsLoader.isLibsLoaded()) {
            nativeInit();
        }
    }
}
