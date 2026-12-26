package com.benchmark.runtime;

import android.content.Context;
import com.benchmark.BXMonitorCenter;
import com.benchmark.BXRepoCenter;
import com.benchmark.ByteBenchConfiguration;
import com.benchmark.netUtils.NetworkManager;
import com.benchmark.network.BXNetWorkController;
import com.benchmark.port.ByteBench;
import com.benchmark.port.nativePort.ApplogUtilsInvoker;
import com.benchmark.port.nativePort.LogcatInvoker;
import com.benchmark.runtime.nativePort.ByteBenchContextPort;
import com.benchmark.strategy.BXDataProvider;
import com.benchmark.tools.BXByteBenchLibsLoader;
import com.benchmark.tools.BXLogUtils;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class ByteBenchContext {
    private static volatile ByteBenchContext INSTANCE = null;
    private static final String TAG = "ByteBench";
    private int mAid;
    private String mAppName;
    private String mAppVersion;
    private String mBaseUrl;
    private boolean mBoe;
    private String mDeviceModel;
    private String mDid;
    private Map<String, String> mLibraInfo;
    private boolean mRefactor;
    private int mStatus;
    private String mUid;
    private long mUpdateVersionCode;
    private String mWorkspace;
    private Context mContext = null;
    private int mBid = 0;
    private boolean mIsOpenDebugTools = true;
    private AtomicBoolean mIsInit = new AtomicBoolean(false);
    private ByteBenchContextPort mPort = new ByteBenchContextPort();
    private boolean mIsOpenRuleEngine = false;
    private AtomicBoolean mIsInitConfig = new AtomicBoolean(false);
    private boolean mPerformanceDetect = true;
    private boolean mIsOpenRuntimeDecision = true;
    private byte mLogLevel = 7;
    private boolean mOpenRealTimeDecision = true;

    public boolean isPerformanceDetect() {
        return true;
    }

    static {
        BXByteBenchLibsLoader.loadLibs();
        if (!BXByteBenchLibsLoader.isLibsLoaded()) {
            BXByteBenchLibsLoader.loadLibs();
        }
        INSTANCE = new ByteBenchContext();
    }

    public void setLogLevel(byte b2) {
        this.mLogLevel = b2;
    }

    public byte getLogLevel() {
        return this.mLogLevel;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDeviceModel() {
        return this.mDeviceModel;
    }

    public int getStatus() {
        return this.mStatus;
    }

    public int getAid() {
        return this.mAid;
    }

    public int getBid() {
        return this.mBid;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public long getUpdateVersionCode() {
        return this.mUpdateVersionCode;
    }

    public String getDid() {
        return this.mDid;
    }

    public String getUid() {
        return this.mUid;
    }

    public boolean isOpenRuleEngine() {
        return this.mIsOpenRuleEngine;
    }

    public void setIsOpenRuleEngine(boolean z) {
        this.mIsOpenRuleEngine = z;
        this.mIsInitConfig.set(true);
    }

    public boolean isInitConfig() {
        return this.mIsInitConfig.get();
    }

    public String getWorkspace() {
        return this.mWorkspace;
    }

    public void setAid(int i) {
        this.mAid = i;
    }

    public boolean isIsOpenRuntimeDecision() {
        return this.mIsOpenRuntimeDecision;
    }

    public String getBaseUrl() {
        return this.mBaseUrl;
    }

    public Map<String, String> getLibraInfo() {
        return this.mLibraInfo;
    }

    public boolean isOpenDebugTools() {
        return this.mIsOpenDebugTools;
    }

    public boolean preInit() {
        if (!ByteBench.isInit()) {
            return false;
        }
        if (this.mIsInit.get()) {
            return true;
        }
        synchronized (this) {
            if (!this.mIsInit.get()) {
                ByteBenchConfiguration configuration = ByteBench.getConfiguration();
                if (configuration == null) {
                    return false;
                }
                initByConfiguration(configuration);
                this.mIsInit.set(true);
            }
            return true;
        }
    }

    private void initByConfiguration(ByteBenchConfiguration byteBenchConfiguration) {
        this.mContext = byteBenchConfiguration.getContext();
        this.mDeviceModel = byteBenchConfiguration.getDeviceModel();
        this.mStatus = byteBenchConfiguration.getStatus();
        this.mAid = byteBenchConfiguration.getAid();
        this.mAppName = byteBenchConfiguration.getAppName();
        this.mAppVersion = byteBenchConfiguration.getAppVersion();
        this.mUpdateVersionCode = byteBenchConfiguration.getUpdateVersionCode();
        this.mDid = byteBenchConfiguration.getDid();
        this.mUid = byteBenchConfiguration.getUid();
        this.mLogLevel = byteBenchConfiguration.getLogLevel();
        this.mIsOpenRuntimeDecision = byteBenchConfiguration.isOpenRuntimeDecision();
        this.mWorkspace = byteBenchConfiguration.getWorkspace();
        this.mBaseUrl = byteBenchConfiguration.getBaseUrl();
        this.mLibraInfo = byteBenchConfiguration.getLibraInfo();
        this.mIsOpenDebugTools = byteBenchConfiguration.isOpenDebugTools();
        this.mPort.nativeInit(this);
        initAllModules();
        BXLogUtils.i(TAG, "ByteBench init");
    }

    private void initAllModules() {
        BXRepoCenter.init(this.mContext);
        NetworkManager.getINSTANCE().init(this.mBaseUrl);
        BXLogUtils.setUp(TAG, this.mLogLevel);
        LogcatInvoker.setLogLevel(this.mLogLevel);
        BXNetWorkController.init();
        ApplogUtilsInvoker.Init();
        BXMonitorCenter.init(this.mContext);
        BXDataProvider.getInstance().init(this.mWorkspace, this.mContext);
        BXDataProvider.getInstance().isOpenRuntimeDecision(this.mIsOpenRuntimeDecision);
    }

    private ByteBenchContext() {
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public static ByteBenchContext getInstance() {
        return INSTANCE;
    }
}
