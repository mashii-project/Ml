package com.benchmark.runtime;

import android.util.Log;
import com.benchmark.center.BXAppLogCenter;
import com.benchmark.port.ByteBench;
import com.benchmark.port.IBTCStrategy;
import com.benchmark.port.IByteBenchStrategy;
import com.benchmark.runtime.nativePort.BXStrategyManagePort;
import com.benchmark.strategy.ByteBenchStrategy;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BTCStrategyManagement {
    private static BTCStrategyManagement INSTANCE = null;
    private static final String TAG = "BXStrategyManagement";
    private BXStrategyManagePort mPort = new BXStrategyManagePort();
    private ConcurrentHashMap<Integer, IByteBenchStrategy> mByteBenchStrategyMap = new ConcurrentHashMap<>();

    private BTCStrategyManagement() {
    }

    public static BTCStrategyManagement getInstance() {
        if (INSTANCE == null) {
            synchronized (BTCStrategyManagement.class) {
                if (INSTANCE == null) {
                    INSTANCE = new BTCStrategyManagement();
                }
            }
        }
        return INSTANCE;
    }

    private IByteBenchStrategy createByteBenchStrategy(int i) {
        if (!ByteBenchContext.getInstance().preInit()) {
            return null;
        }
        ByteBenchStrategy byteBenchStrategy = new ByteBenchStrategy(i);
        this.mPort.createByteBenchStrategy(i);
        this.mByteBenchStrategyMap.put(Integer.valueOf(i), byteBenchStrategy);
        Log.e(TAG, "create Strategy, appid:" + i);
        return byteBenchStrategy;
    }

    public synchronized IByteBenchStrategy getByteBenchStrategy(int i) {
        IByteBenchStrategy iByteBenchStrategy;
        if (!ByteBench.isInit()) {
            return null;
        }
        if (i <= 0) {
            Log.e(TAG, "invaild Strategy, appid:" + i);
            i = ByteBenchContext.getInstance().getAid();
        }
        if (this.mByteBenchStrategyMap.containsKey(Integer.valueOf(i))) {
            Log.d(TAG, "get Strategy, appid:" + i);
            return this.mByteBenchStrategyMap.get(Integer.valueOf(i));
        }
        synchronized (BTCStrategyManagement.class) {
            if (!this.mByteBenchStrategyMap.containsKey(Integer.valueOf(i))) {
                iByteBenchStrategy = createByteBenchStrategy(i);
            } else {
                Log.d(TAG, "get Strategy, appid:" + i);
                iByteBenchStrategy = this.mByteBenchStrategyMap.get(Integer.valueOf(i));
            }
        }
        return iByteBenchStrategy;
    }

    public IByteBenchStrategy getByteBenchStrategy() {
        if (!ByteBench.isInit()) {
            return null;
        }
        int aid = ByteBenchContext.getInstance().getAid();
        Log.d(TAG, "get Strategy: " + aid);
        IByteBenchStrategy byteBenchStrategy = getByteBenchStrategy(aid);
        if (byteBenchStrategy == null) {
            Log.e(TAG, "strategy is nul");
        }
        return byteBenchStrategy;
    }

    public <T extends IBTCStrategy> T obtain(Class<T> cls, int i) {
        IByteBenchStrategy byteBenchStrategy;
        if (ByteBench.isInit() && (byteBenchStrategy = getByteBenchStrategy(i)) != null) {
            return (T) byteBenchStrategy.obtain(cls);
        }
        return null;
    }

    public <T extends IBTCStrategy> T obtain(Class<T> cls) {
        IByteBenchStrategy byteBenchStrategy;
        if (ByteBench.isInit() && (byteBenchStrategy = getByteBenchStrategy(ByteBenchContext.getInstance().getAid())) != null) {
            return (T) byteBenchStrategy.obtain(cls);
        }
        return null;
    }

    public void releaseByteBenchStrategy(int i) {
        if (ByteBench.isInit()) {
            if (i <= 0) {
                i = ByteBenchContext.getInstance().getAid();
            }
            if (this.mByteBenchStrategyMap.containsKey(Integer.valueOf(i))) {
                Log.d(TAG, "release Strategy: " + i);
                this.mByteBenchStrategyMap.remove(Integer.valueOf(i)).release();
            }
        }
    }

    public void reportQuota(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        BXAppLogCenter.onEvent(str, jSONObject);
    }
}
