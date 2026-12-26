package com.ss.android.common.applog;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.common.a;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.LogTrace;
import com.ss.android.deviceregister.base.g;
import com.ss.android.deviceregister.o;

/* loaded from: classes3.dex */
public class TeaConfigBuilder {
    private boolean anonymous;
    private a appContext;
    com.bytedance.bdinstall.intf.a appTraitCallback;
    private boolean autoActiveUser;
    private boolean childMode;
    private Context context;
    private Bundle customerHeader;
    private AppLog.ILogEncryptConfig encryptConfig;
    g gaidMonitor;
    private GlobalConfig globalConfig;
    boolean ignoreMigration;
    boolean isTouristMode;
    private boolean mActiveOnce;
    long mGaidTimeOut;
    private LogTrace.LogRequestTraceCallback mLogTraceCallback;
    private o mPreInstallChannelCallback;
    private String releaseBuild;
    private TeaStorageConfig storageConfig;
    private com.ss.android.common.applog.task.a taskCallback;
    private UrlConfig urlConfig;
    private boolean needAntiCheating = false;
    int retryCount = -1;

    private TeaConfigBuilder() {
    }

    public static TeaConfigBuilder create(Context context, boolean z, UrlConfig urlConfig, a aVar) {
        TeaConfigBuilder teaConfigBuilder = new TeaConfigBuilder();
        teaConfigBuilder.context = context;
        teaConfigBuilder.urlConfig = urlConfig;
        teaConfigBuilder.autoActiveUser = z;
        teaConfigBuilder.appContext = aVar;
        return teaConfigBuilder;
    }

    public TeaConfigBuilder setLogRequestTraceCallback(LogTrace.LogRequestTraceCallback logRequestTraceCallback) {
        this.mLogTraceCallback = logRequestTraceCallback;
        return this;
    }

    public TeaConfigBuilder setStorageConfig(TeaStorageConfig teaStorageConfig) {
        this.storageConfig = teaStorageConfig;
        return this;
    }

    public TeaConfigBuilder setRetryCount(int i) {
        this.retryCount = i;
        return this;
    }

    public TeaConfigBuilder setReleaseBuild(String str) {
        this.releaseBuild = str;
        return this;
    }

    public TeaConfigBuilder setCustomerHeader(Bundle bundle) {
        this.customerHeader = bundle;
        return this;
    }

    public TeaConfigBuilder setAppTraitCallback(com.bytedance.bdinstall.intf.a aVar) {
        this.appTraitCallback = aVar;
        return this;
    }

    public TeaConfigBuilder setGaidMonitor(g gVar) {
        this.gaidMonitor = gVar;
        return this;
    }

    public TeaConfigBuilder setEncryptConfig(AppLog.ILogEncryptConfig iLogEncryptConfig) {
        this.encryptConfig = iLogEncryptConfig;
        return this;
    }

    public TeaConfigBuilder setNeedAntiCheating(boolean z) {
        this.needAntiCheating = z;
        return this;
    }

    public TeaConfigBuilder setTaskCallback(com.ss.android.common.applog.task.a aVar) {
        this.taskCallback = aVar;
        return this;
    }

    public TeaConfigBuilder setGlobalConfig(GlobalConfig globalConfig) {
        this.globalConfig = globalConfig;
        return this;
    }

    public TeaConfigBuilder setChildMode(boolean z) {
        this.childMode = z;
        return this;
    }

    public TeaConfigBuilder setTouristMode(boolean z) {
        this.isTouristMode = z;
        return this;
    }

    public TeaConfigBuilder setGaidTimeOut(long j) {
        this.mGaidTimeOut = j;
        return this;
    }

    public TeaConfigBuilder setPreInstallChannelCallback(o oVar) {
        this.mPreInstallChannelCallback = oVar;
        return this;
    }

    public TeaConfigBuilder setActiveOnce(boolean z) {
        this.mActiveOnce = z;
        return this;
    }

    public TeaConfig build() {
        TeaUtils.ensureNonNull(this.context, "context");
        TeaUtils.ensureNonNull(this.urlConfig, "urlConfig");
        TeaUtils.ensureNonNull(this.appContext, "appContext");
        return new TeaConfig(this.appContext, this.storageConfig, this.releaseBuild, this.customerHeader, this.encryptConfig, this.needAntiCheating, this.context, this.autoActiveUser, this.urlConfig, this.globalConfig, this.mLogTraceCallback, this.taskCallback, this.anonymous, this.mPreInstallChannelCallback, this.childMode, this.mActiveOnce, this);
    }

    public TeaConfigBuilder setAnonymous(boolean z) {
        this.anonymous = z;
        return this;
    }

    public TeaConfigBuilder setIgnoreMigration(boolean z) {
        this.ignoreMigration = z;
        return this;
    }
}
