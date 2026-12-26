package com.ss.android.common.applog;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.common.a;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.LogTrace;
import com.ss.android.deviceregister.base.g;
import com.ss.android.deviceregister.o;

/* loaded from: classes3.dex */
public class TeaConfig {
    private final boolean activeOnce;
    private final boolean anonymous;
    private a appContext;
    private final com.bytedance.bdinstall.intf.a appTraitCallback;
    private boolean autoActiveUser;
    private final boolean childMode;
    private Context context;
    private Bundle customerHeader;
    private AppLog.ILogEncryptConfig encryptConfig;
    private final g gaidMonitor;
    private GlobalConfig globalConfig;
    private boolean ignoreMigration;
    private boolean isTouristMode;
    private long mGaidTimeOut;
    private LogTrace.LogRequestTraceCallback mLogRequestTraceCallback;
    private boolean needAntiCheating;
    private final o preInstallChannelCallback;
    private String releaseBuild;
    private int retryCount;
    private TeaStorageConfig storageConfig;
    private final com.ss.android.common.applog.task.a taskCallback;
    private UrlConfig urlConfig;

    public LogTrace.LogRequestTraceCallback getLogRequestTraceCallback() {
        return this.mLogRequestTraceCallback;
    }

    public a getAppContext() {
        return this.appContext;
    }

    public TeaStorageConfig getStorageConfig() {
        return this.storageConfig;
    }

    public String getReleaseBuild() {
        return this.releaseBuild;
    }

    public Bundle getCustomerHeader() {
        return this.customerHeader;
    }

    public AppLog.ILogEncryptConfig getEncryptConfig() {
        return this.encryptConfig;
    }

    public boolean isNeedAntiCheating() {
        return this.needAntiCheating;
    }

    public Context getContext() {
        return this.context;
    }

    public boolean isAutoActiveUser() {
        return this.autoActiveUser;
    }

    public UrlConfig getUrlConfig() {
        return this.urlConfig;
    }

    public com.ss.android.common.applog.task.a getTaskCallback() {
        return this.taskCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TeaConfig(a aVar, TeaStorageConfig teaStorageConfig, String str, Bundle bundle, AppLog.ILogEncryptConfig iLogEncryptConfig, boolean z, Context context, boolean z2, UrlConfig urlConfig, GlobalConfig globalConfig, LogTrace.LogRequestTraceCallback logRequestTraceCallback, com.ss.android.common.applog.task.a aVar2, boolean z3, o oVar, boolean z4, boolean z5, TeaConfigBuilder teaConfigBuilder) {
        this.retryCount = -1;
        this.appContext = aVar;
        this.storageConfig = teaStorageConfig;
        this.releaseBuild = str;
        this.customerHeader = bundle;
        this.encryptConfig = iLogEncryptConfig;
        this.needAntiCheating = z;
        this.context = context;
        this.autoActiveUser = z2;
        this.urlConfig = urlConfig;
        this.globalConfig = globalConfig;
        this.mLogRequestTraceCallback = logRequestTraceCallback;
        this.taskCallback = aVar2;
        this.anonymous = z3;
        this.preInstallChannelCallback = oVar;
        this.childMode = z4;
        this.activeOnce = z5;
        this.isTouristMode = teaConfigBuilder.isTouristMode;
        this.appTraitCallback = teaConfigBuilder.appTraitCallback;
        this.mGaidTimeOut = teaConfigBuilder.mGaidTimeOut;
        this.gaidMonitor = teaConfigBuilder.gaidMonitor;
        this.ignoreMigration = teaConfigBuilder.ignoreMigration;
        this.retryCount = teaConfigBuilder.retryCount;
    }

    public GlobalConfig getGlobalConfig() {
        return this.globalConfig;
    }

    public boolean isAnonymous() {
        return this.anonymous;
    }

    public o getPreInstallChannelCallback() {
        return this.preInstallChannelCallback;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public boolean isChildMode() {
        return this.childMode;
    }

    public boolean activeOnce() {
        return this.activeOnce;
    }

    public boolean isTouristMode() {
        return this.isTouristMode;
    }

    public long getGaidTimeOut() {
        return this.mGaidTimeOut;
    }

    public com.bytedance.bdinstall.intf.a getAppTraitCallback() {
        return this.appTraitCallback;
    }

    public boolean isIgnoreMigration() {
        return this.ignoreMigration;
    }

    public g getGaidMonitor() {
        return this.gaidMonitor;
    }
}
