package com.benchmark.strategy;

import android.os.Bundle;
import com.benchmark.BXResult;
import com.benchmark.center.BXAppLogCenter;
import com.benchmark.center.BXDebugToolsCenter;
import com.benchmark.port.BTCFeature;
import com.benchmark.port.BXFeatureParam;
import com.benchmark.port.BXFeatureParamAdapter;
import com.benchmark.port.IBTCStrategy;
import com.benchmark.port.IByteBenchStrategy;
import com.benchmark.runtime.ByteBenchContext;
import com.benchmark.settings.StrategySettings;
import com.benchmark.strategy.nativePort.ByteBenchStrategyPort;
import com.benchmark.tools.BXLogUtils;
import com.bytedance.apm.constant.o;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.lang.reflect.Constructor;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ByteBenchStrategy implements IByteBenchStrategy {
    private static final String TAG = "ByteBenchStrategy";
    private static final Object sByteBenchLock = new Object();
    private JsonObject mExtraInfo;
    private int mOriginAppId;
    private StrategySettings mSettings;
    private ConcurrentHashMap<String, IBTCStrategy> mStrategyInstanceCache = new ConcurrentHashMap<>();
    private volatile boolean mInit = false;
    private volatile boolean mOpenRepo = false;
    private Gson mGson = new Gson();
    private ByteBenchStrategyPort mPort = new ByteBenchStrategyPort();

    public ByteBenchStrategy(int i) {
        this.mOriginAppId = i;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public int init(StrategySettings strategySettings) {
        if (!ByteBenchContext.getInstance().preInit()) {
            return BXResult.BXR_INVALID_STAT;
        }
        if (this.mInit) {
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.mSettings = strategySettings;
        if (strategySettings.getSecondAppId() > 0 && this.mSettings.getSecondAppId() != this.mOriginAppId) {
            BXLogUtils.e(TAG, "the settings's appid not equal to origin appid");
            return -100;
        }
        this.mInit = true;
        this.mPort.init(this.mSettings, this.mOriginAppId);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        BXLogUtils.i(TAG, "init cost: " + currentTimeMillis2 + "  the app id is: " + this.mOriginAppId);
        if (ByteBenchAppLogSamplingHelper.isAppLogInSample(BXAppLogCenter.BYTEBENCH_STRATEGY_INIT)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cost_time", currentTimeMillis2);
                jSONObject.put("strategy_origin_id", this.mOriginAppId);
                BXAppLogCenter.onEvent(BXAppLogCenter.BYTEBENCH_STRATEGY_INIT, jSONObject);
            } catch (JSONException unused) {
            }
        } else {
            BXLogUtils.d("AppLogOpt", "Event: bytebench_strategy_init_v2, filter upload by sample");
        }
        return 0;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean isInit() {
        return this.mInit;
    }

    private void openRepo() {
        if (this.mOpenRepo) {
            return;
        }
        synchronized (this) {
            if (this.mOpenRepo) {
                return;
            }
            BXDataProvider.getInstance().openRepo(getRepoName());
            this.mOpenRepo = true;
        }
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public Boolean getDeviceFeature(BTCFeature[] bTCFeatureArr, Bundle bundle) {
        if (!ByteBenchContext.getInstance().preInit()) {
            return false;
        }
        BXDataProvider.getInstance().getDeviceFeature(ByteBenchContext.getInstance().getAid(), bTCFeatureArr, bundle);
        return true;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public int obtainIntStrategy(String str, int i) {
        return obtainInStrategy(str, i, false);
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public int obtainInStrategy(String str, int i, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? i : this.mPort.obtainIntStrategy(str, i, "{}", z);
        }
        return ((Integer) debugValue).intValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public float obtainFloatStrategy(String str, float f) {
        return obtainFloatStrategy(str, f, false);
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public float obtainFloatStrategy(String str, float f, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? f : this.mPort.obtainFloatStrategy(str, f, "{}", z);
        }
        return ((Float) debugValue).floatValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public float obtainFloatStrategy(String str, float f, BXFeatureParam[] bXFeatureParamArr, boolean z) {
        Object debugValue;
        if (ByteBenchContext.getInstance().isOpenDebugTools() && (debugValue = BXDebugToolsCenter.getDebugValue(str)) != null) {
            return ((Float) debugValue).floatValue();
        }
        if (!ByteBenchContext.getInstance().preInit()) {
            return f;
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(BXFeatureParam.class, new BXFeatureParamAdapter());
        return this.mPort.obtainFloatStrategy(str, f, gsonBuilder.create().toJson(bXFeatureParamArr), z);
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public long obtainLongStrategy(String str, long j) {
        return obtainLongStrategy(str, j, false);
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public long obtainLongStrategy(String str, long j, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? j : this.mPort.obtainLongStrategy(str, j, "{}", z);
        }
        return ((Long) debugValue).longValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean obtainBoolStrategy(String str, boolean z) {
        return obtainBoolStrategy(str, z, false);
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean obtainBoolStrategy(String str, boolean z, boolean z2) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? z : this.mPort.obtainBoolStrategy(str, z, "{}", z2);
        }
        return ((Boolean) debugValue).booleanValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public String obtainStrStrategy(String str, String str2) {
        return obtainStrStrategy(str, str2, false);
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public String obtainStrStrategy(String str, String str2, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? str2 : this.mPort.obtainStrStrategy(str, str2, "{}", z);
        }
        return (String) debugValue;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public long obtainLongStrategy(String str, long j, BXFeatureParam[] bXFeatureParamArr, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? j : this.mPort.obtainLongStrategy(str, j, new Gson().toJson(bXFeatureParamArr), z);
        }
        return ((Long) debugValue).longValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public String obtainStrStrategy(String str, String str2, BXFeatureParam[] bXFeatureParamArr, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? str2 : this.mPort.obtainStrStrategy(str, str2, new Gson().toJson(bXFeatureParamArr), z);
        }
        return (String) debugValue;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean obtainBoolStrategy(String str, boolean z, BXFeatureParam[] bXFeatureParamArr, boolean z2) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? z : this.mPort.obtainBoolStrategy(str, z, new Gson().toJson(bXFeatureParamArr), z2);
        }
        return ((Boolean) debugValue).booleanValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public int obtainIntStrategy(String str, int i, BXFeatureParam[] bXFeatureParamArr, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? i : this.mPort.obtainIntStrategy(str, i, new Gson().toJson(bXFeatureParamArr), z);
        }
        return ((Integer) debugValue).intValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public int obtainStaticIntStrategy(String str, int i) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? i : this.mPort.obtainStaticIntStrategy(str, i);
        }
        return ((Integer) debugValue).intValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public float obtainStaticFloatStrategy(String str, float f) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? f : this.mPort.obtainStaticFloatStrategy(str, f);
        }
        return ((Float) debugValue).floatValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public long obtainStaticLongStrategy(String str, long j) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? j : this.mPort.obtainStaticLongStrategy(str, j);
        }
        return ((Long) debugValue).longValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean obtainStaticBoolStrategy(String str, boolean z) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? z : this.mPort.obtainStaticBoolStrategy(str, z);
        }
        return ((Boolean) debugValue).booleanValue();
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public String obtainStaticStrStrategy(String str, String str2) {
        Object debugValue;
        if (!ByteBenchContext.getInstance().isOpenDebugTools() || (debugValue = BXDebugToolsCenter.getDebugValue(str)) == null) {
            return !ByteBenchContext.getInstance().preInit() ? str2 : this.mPort.obtainStaticStrStrategy(str, str2);
        }
        return (String) debugValue;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean registerIntStrategy(BXStrategyPublish<Integer> bXStrategyPublish) {
        if (ByteBenchContext.getInstance().preInit()) {
            return this.mPort.registerIntStrategy(bXStrategyPublish);
        }
        return false;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean registerFloatStrategy(BXStrategyPublish<Float> bXStrategyPublish) {
        if (ByteBenchContext.getInstance().preInit()) {
            return this.mPort.registerFloatStrategy(bXStrategyPublish);
        }
        return false;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean registerLongStrategy(BXStrategyPublish<Long> bXStrategyPublish) {
        if (ByteBenchContext.getInstance().preInit()) {
            return this.mPort.registerLongStrategy(bXStrategyPublish);
        }
        return false;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean registerBoolStrategy(BXStrategyPublish<Boolean> bXStrategyPublish) {
        if (ByteBenchContext.getInstance().preInit()) {
            return this.mPort.registerBoolStrategy(bXStrategyPublish);
        }
        return false;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean registerStrStrategy(BXStrategyPublish<String> bXStrategyPublish) {
        if (ByteBenchContext.getInstance().preInit()) {
            return this.mPort.registerStrStrategy(bXStrategyPublish);
        }
        return false;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public void unregisterStrategy(String str) {
        if (ByteBenchContext.getInstance().preInit()) {
            this.mPort.unregisterStrategy(str);
        }
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public StrategySettings getSettings() {
        return this.mSettings;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public int getRepoName() {
        int i = this.mOriginAppId;
        if (i > 0) {
            return i;
        }
        ByteBenchContext byteBenchContext = ByteBenchContext.getInstance();
        if (byteBenchContext != null) {
            return byteBenchContext.getAid();
        }
        return 0;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public boolean containsKey(String str) {
        if (ByteBenchContext.getInstance().preInit()) {
            return this.mPort.contains(str);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00d3 A[Catch: all -> 0x00dc, TRY_ENTER, TryCatch #2 {, blocks: (B:10:0x001f, B:24:0x0033, B:26:0x007c, B:31:0x00a7, B:13:0x00af, B:20:0x00b7, B:15:0x00d3, B:16:0x00da), top: B:9:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.benchmark.port.IByteBenchStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T extends IBTCStrategy> T obtain(Class<T> cls) {
        T t;
        Exception e;
        IBTCStrategy iBTCStrategy;
        if (!ByteBenchContext.getInstance().preInit()) {
            return null;
        }
        String name = cls.getName();
        T t2 = (T) this.mStrategyInstanceCache.get(name);
        if (t2 != null) {
            return t2;
        }
        synchronized (cls.getName()) {
            t = (T) this.mStrategyInstanceCache.get(name);
            JSONObject jSONObject = new JSONObject();
            long j = 0;
            String str = "";
            int i = 0;
            if (t == null) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    String str2 = cls.getName() + "$$Imp";
                    BXLogUtils.d(TAG, "obtain class name: " + str2);
                    Constructor<?> constructor = Class.forName(str2, true, cls.getClassLoader()).getConstructor(new Class[0]);
                    constructor.setAccessible(true);
                    iBTCStrategy = (IBTCStrategy) constructor.newInstance(new Object[0]);
                    try {
                        iBTCStrategy.setByteBenchStrategy(this);
                        this.mStrategyInstanceCache.put(str2, iBTCStrategy);
                        j = System.currentTimeMillis() - currentTimeMillis;
                        BXLogUtils.d(TAG, "create IBXStrategy instance cost: " + j);
                    } catch (Exception e2) {
                        e = e2;
                        i = -1;
                        str = e.getMessage();
                        e.printStackTrace();
                        t = (T) iBTCStrategy;
                        if (!ByteBenchAppLogSamplingHelper.isAppLogInSample(BXAppLogCenter.BYTEBENCH_STRATEGY_CLASS_OBTAIN)) {
                        }
                        return t;
                    }
                } catch (Exception e3) {
                    e = e3;
                    iBTCStrategy = t;
                }
                t = (T) iBTCStrategy;
            }
            if (!ByteBenchAppLogSamplingHelper.isAppLogInSample(BXAppLogCenter.BYTEBENCH_STRATEGY_CLASS_OBTAIN)) {
                try {
                    jSONObject.put("cost_time", j);
                    jSONObject.put(o.CONFIG_RET, i);
                    jSONObject.put("message", str);
                    jSONObject.put("strategy_origin_id", this.mOriginAppId);
                    BXAppLogCenter.onEvent(BXAppLogCenter.BYTEBENCH_STRATEGY_CLASS_OBTAIN, jSONObject);
                } catch (Exception unused) {
                }
            } else {
                BXLogUtils.d("AppLogOpt", "Event: bytebench_strategy_class_obtain_v2, filter upload by sample");
            }
        }
        return t;
    }

    @Override // com.benchmark.port.IByteBenchStrategy
    public void release() {
        this.mInit = false;
        this.mPort.release(this.mOriginAppId);
    }
}
