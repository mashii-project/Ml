package com.benchmark.port;

import android.os.Bundle;
import com.benchmark.settings.StrategySettings;
import com.benchmark.strategy.BXStrategyPublish;

/* loaded from: classes.dex */
public interface IByteBenchStrategy {
    boolean containsKey(String str);

    Boolean getDeviceFeature(BTCFeature[] bTCFeatureArr, Bundle bundle);

    int getRepoName();

    StrategySettings getSettings();

    int init(StrategySettings strategySettings);

    boolean isInit();

    <T extends IBTCStrategy> T obtain(Class<T> cls);

    boolean obtainBoolStrategy(String str, boolean z);

    boolean obtainBoolStrategy(String str, boolean z, boolean z2);

    boolean obtainBoolStrategy(String str, boolean z, BXFeatureParam[] bXFeatureParamArr, boolean z2);

    float obtainFloatStrategy(String str, float f);

    float obtainFloatStrategy(String str, float f, boolean z);

    float obtainFloatStrategy(String str, float f, BXFeatureParam[] bXFeatureParamArr, boolean z);

    int obtainInStrategy(String str, int i, boolean z);

    int obtainIntStrategy(String str, int i);

    int obtainIntStrategy(String str, int i, BXFeatureParam[] bXFeatureParamArr, boolean z);

    long obtainLongStrategy(String str, long j);

    long obtainLongStrategy(String str, long j, boolean z);

    long obtainLongStrategy(String str, long j, BXFeatureParam[] bXFeatureParamArr, boolean z);

    boolean obtainStaticBoolStrategy(String str, boolean z);

    float obtainStaticFloatStrategy(String str, float f);

    int obtainStaticIntStrategy(String str, int i);

    long obtainStaticLongStrategy(String str, long j);

    String obtainStaticStrStrategy(String str, String str2);

    String obtainStrStrategy(String str, String str2);

    String obtainStrStrategy(String str, String str2, boolean z);

    String obtainStrStrategy(String str, String str2, BXFeatureParam[] bXFeatureParamArr, boolean z);

    boolean registerBoolStrategy(BXStrategyPublish<Boolean> bXStrategyPublish);

    boolean registerFloatStrategy(BXStrategyPublish<Float> bXStrategyPublish);

    boolean registerIntStrategy(BXStrategyPublish<Integer> bXStrategyPublish);

    boolean registerLongStrategy(BXStrategyPublish<Long> bXStrategyPublish);

    boolean registerStrStrategy(BXStrategyPublish<String> bXStrategyPublish);

    void release();

    void unregisterStrategy(String str);
}
