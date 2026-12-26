package com.bytedance.apm.internal;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.apm.agent.tracing.AutoPageTraceHelper;
import com.bytedance.apm.block.trace.g;
import com.bytedance.apm.block.trace.h;
import com.bytedance.apm.config.SlardarConfigManagerImpl;
import com.bytedance.apm.config.c;
import com.bytedance.apm.config.d;
import com.bytedance.apm.config.e;
import com.bytedance.apm.constant.n;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.impl.ApmAgentServiceImpl;
import com.bytedance.apm.impl.LaunchTraceImpl;
import com.bytedance.apm.impl.MonitorLogManagerImpl;
import com.bytedance.apm.l;
import com.bytedance.apm.trace.e;
import com.bytedance.apm.trace.fps.RealFpsTracer;
import com.bytedance.apm.util.ag;
import com.bytedance.crash.NpthApi;
import com.bytedance.crash.entity.Header;
import com.bytedance.monitor.collector.m;
import com.bytedance.monitor.collector.o;
import com.bytedance.services.apm.api.IActivityLifeManager;
import com.bytedance.services.apm.api.IApmAgent;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.ILaunchTrace;
import com.bytedance.services.apm.api.IMonitorLogManager;
import com.bytedance.services.apm.api.j;
import com.bytedance.services.slardar.config.IConfigManager;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ApmDelegate implements com.bytedance.services.slardar.config.a {
    private static long m;
    private static boolean n;
    private static boolean o;

    /* renamed from: a, reason: collision with root package name */
    boolean f831a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.apm.config.c f832b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.apm.trace.a f833c;
    private e d;
    private com.bytedance.apm.config.e e;
    private com.bytedance.apm.listener.b f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.services.apm.api.e f834g;
    private SlardarConfigManagerImpl h;
    private volatile boolean i;
    private volatile boolean j;
    private volatile boolean k;
    private boolean l;
    private Set<j> p;
    private boolean q;
    private List<String> r;
    private List<String> s;
    private List<String> t;
    private long u;

    private void a(Application application) {
    }

    private void initEvilMethodTraceInject() {
    }

    @Deprecated
    public void clearBufferLog() {
    }

    @Deprecated
    public void clearBufferLogSync() {
    }

    @Deprecated
    public void clearLegacyLog(long j) {
    }

    @Deprecated
    public void clearLegacyLogSync(long j) {
    }

    public void setReportConfig(d dVar) {
    }

    private ApmDelegate() {
        this.f831a = false;
        this.q = true;
        this.u = 0L;
    }

    public static ApmDelegate getInstance() {
        return a.f861a;
    }

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final ApmDelegate f861a = new ApmDelegate();

        private a() {
        }
    }

    @Deprecated
    public void setTraceConfig(e eVar) {
        if (eVar != null) {
            this.d = eVar;
        }
    }

    @Deprecated
    public void setTraceListener(com.bytedance.apm.trace.a aVar) {
        this.f833c = aVar;
    }

    public void init(Context context) {
        c.a builder = com.bytedance.apm.config.c.builder();
        builder.pageTraceListener(this.f833c);
        e eVar = this.d;
        if (eVar != null) {
            builder.viewIdMonitorPageSwitch(eVar.isPageAnnotationTraceTimeSwitchOn());
            builder.maxValidPageLoadTimeMs(this.d.getMaxWaitViewShowTimeMs());
            builder.reportEvilMethodSwitch(this.d.isDropFrameReportEvilMethodSwitch());
            builder.evilMethodThresholdMs(this.d.getEvilMethodThresholdMs());
        }
        init(context, builder.build());
    }

    public void init(final Context context, final com.bytedance.apm.config.c cVar) {
        if (this.j) {
            return;
        }
        long nanoTime = System.nanoTime();
        this.j = true;
        this.u = System.nanoTime() - nanoTime;
        com.bytedance.apm.c.getStartId();
        com.bytedance.apm.c.setInitTimeStamp(System.currentTimeMillis());
        com.bytedance.apm.c.setInitUpTimestamp(System.currentTimeMillis() - SystemClock.uptimeMillis());
        this.f832b = cVar;
        com.bytedance.apm.trace.a aVar = this.f833c;
        if (aVar != null) {
            cVar.setTraceListener(aVar);
        }
        e eVar = this.d;
        if (eVar != null) {
            this.f832b.setViewIdmonitorPageSwitch(eVar.isPageAnnotationTraceTimeSwitchOn());
            this.f832b.setMaxValidPageLoadTimeMs(this.d.getMaxWaitViewShowTimeMs());
            this.f832b.setReportEvilMethodSwitch(this.d.isDropFrameReportEvilMethodSwitch());
            this.f832b.setEvilMethodThresholdMs(this.d.getEvilMethodThresholdMs());
        }
        com.bytedance.apm.data.a.setCacheBufferMaxSize(cVar.getCacheBufferCount());
        com.bytedance.apm.data.a.setReportFullException(cVar.isReportCacheException());
        com.bytedance.apm6.commonevent.b.setReportFullException(cVar.isReportCacheException());
        com.bytedance.apm.trace.b.setLaunchCollectExtraInfoFlag(cVar.getTraceExtraFlag());
        com.bytedance.apm.trace.b.setLaunchCollectExtraInfoTimeMs(cVar.getTraceExtraCollectTimeMs());
        Application application = com.bytedance.apm.util.b.getApplication(context);
        com.bytedance.apm.c.setContext(application);
        ActivityLifeObserver.init(application);
        h();
        com.bytedance.apm.e progressListener = com.bytedance.apm.c.getProgressListener();
        if (progressListener != null) {
            progressListener.afterRegisterService();
        }
        com.bytedance.apm.c.setCurrentProcessName(cVar.getProcessName());
        this.l = com.bytedance.apm.c.isMainProcess();
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.internal.a.init(context);
                com.bytedance.apm.e progressListener2 = com.bytedance.apm.c.getProgressListener();
                if (progressListener2 != null) {
                    progressListener2.functionSwitcherInited();
                }
                if (ApmDelegate.this.l) {
                    m.a aVar2 = new m.a();
                    aVar2.atraceTag(com.bytedance.apm.internal.a.getAtraceFlags()).enableAtrace(com.bytedance.apm.internal.a.getAtraceFlags() != 0 && com.bytedance.apm.internal.a.getSwitch(2)).enableBinder(cVar.isEnableBinderMonitor() && com.bytedance.apm.internal.a.getSwitch(2)).enableStackSampling(com.bytedance.apm.internal.a.getSwitch(64)).enableLock(false).enableLooperMonitor(true).runMode(com.bytedance.apm.internal.a.getMonitorRunMode());
                    o.getInstance().init(com.bytedance.apm.c.getContext(), aVar2.build());
                    o.getInstance().start();
                }
            }
        });
        if (this.l) {
            com.bytedance.apm.perf.memory.a.init(application, this.f832b.getActivityLeakDetectConfig());
            if (cVar.isViewIdmonitorPageSwitch()) {
                new com.bytedance.apm.trace.d().init();
            }
            AutoPageTraceHelper.setMaxValidTimeMs(cVar.getMaxValidPageLoadTimeMs());
            com.bytedance.apm.agent.tracing.a.setMaxValidTimeMs(cVar.getMaxValidLaunchTimeMs());
            a(application);
            o = cVar.isLimitEvilMethodDepth();
            m = cVar.getEvilMethodThresholdMs();
            n = cVar.isReportEvilMethodSwitch();
            boolean isFullFpsTracer = cVar.isFullFpsTracer();
            g.getMonitor().init();
            if (isFullFpsTracer) {
                final com.bytedance.apm.block.trace.c cVar2 = new com.bytedance.apm.block.trace.c();
                RealFpsTracer.setFrameTracer(cVar2);
                com.bytedance.perf.monitor.d.setBlockListener(new com.bytedance.perf.monitor.e() { // from class: com.bytedance.apm.internal.ApmDelegate.13
                    @Override // com.bytedance.perf.monitor.e
                    public void doBlock(long j, boolean z) {
                        cVar2.doBlock(j, z);
                    }
                });
                g.getMonitor().addObserver(cVar2);
            }
            initEvilMethodTraceInject();
            com.bytedance.apm.launch.evil.b.registerEvilMethodConfig();
            com.bytedance.apm.launch.b.getInstance().setConfig(cVar.getLaunchConfig());
            com.bytedance.apm.c.setInitCostTime(System.nanoTime() - nanoTime);
            com.bytedance.apm.c.setDeviceInfoOnPerfDataEnabled(cVar.isDeviceInfoOnPerfDataEnabled());
            com.bytedance.apm.c.setSupportMultiFrameRate(cVar.supportMultiFrameRate());
        }
        com.bytedance.apm.block.g.getInstance().init();
        if (com.bytedance.apm.c.isDebugMode()) {
            if (this.l) {
                com.bytedance.apm.doctor.c.getInstance().onEvent(com.bytedance.apm.doctor.a.APM_INIT, null);
            } else {
                com.bytedance.apm.doctor.c.getInstance().onEvent(com.bytedance.apm.doctor.a.APM_INIT_OTHER_PROCESS, null);
            }
        }
        com.bytedance.apm6.a.init(context);
        if (com.bytedance.apm.logging.a.getInnerLogger() != null) {
            com.bytedance.apm.logging.a.getInnerLogger().i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, "apm_init");
        }
        com.bytedance.apm.c.setIsInitFinish(true);
    }

    private static void initTraceEvilMethod() {
        com.bytedance.perf.monitor.d.setEvilThresholdMs(m);
        com.bytedance.perf.monitor.d.setIsEvilMethodTraceEnable(n);
        com.bytedance.perf.monitor.d.isMethodTraced = true;
        g.getMonitor().init();
        h.getInstance().onStart();
        new com.bytedance.perf.monitor.d(o).startTrace();
        o.getInstance().setEvilMethodEnable(true);
    }

    public boolean isStarted() {
        return this.k;
    }

    public boolean isInited() {
        return this.j;
    }

    public void start(com.bytedance.apm.config.e eVar) {
        if (com.bytedance.apm.logging.a.getInnerLogger() != null) {
            try {
                com.bytedance.apm.logging.a.getInnerLogger().i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, "start");
            } catch (Exception unused) {
            }
        }
        if (!this.j) {
            throw new IllegalArgumentException("You must call Apm.getInstance().init() on Application.onCreate from version 5.x.x, pls call init() before start(). If you have any questions, pls lark wangkai.android");
        }
        if (eVar == null) {
            throw new IllegalArgumentException("startConfig must not be allowed");
        }
        if (this.k) {
            return;
        }
        com.bytedance.apm.thread.b.getInstance().resumeTimer();
        this.k = true;
        this.e = eVar;
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.14
            @Override // java.lang.Runnable
            public void run() {
                ApmDelegate.this.a();
            }
        });
    }

    public void stop() {
        com.bytedance.apm.thread.b.getInstance().stopTimer();
        this.k = false;
    }

    public e.a newStartConfigBuilder() {
        if (!this.k) {
            com.bytedance.apm.logging.e.e("ERROR", "apm sdk only can get startconfigBuilder after start finished");
            return com.bytedance.apm.config.e.builder();
        }
        return com.bytedance.apm.config.e.builder(this.e);
    }

    public void restart(final com.bytedance.apm.config.e eVar) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.15
            @Override // java.lang.Runnable
            public void run() {
                ApmDelegate.this.b(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            long nanoTime = System.nanoTime();
            com.bytedance.apm6.foundation.context.a.setNtpTimeService(this.e.getNtpTimeService());
            b();
            if (this.l) {
                com.bytedance.apm.c.setStartCostTime(System.nanoTime() - nanoTime);
                i();
            }
        } catch (Throwable th) {
            if (com.bytedance.apm.c.isDebugMode()) {
                th.printStackTrace();
                com.bytedance.apm.doctor.c.getInstance().onEvent(com.bytedance.apm.doctor.a.APM_START_ERROR, ag.getStack(th));
            }
            if (com.bytedance.apm.logging.a.getInnerLogger() != null) {
                com.bytedance.apm.logging.a.getInnerLogger().i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, "APM_START_ERROR:" + ag.getStack(th));
            }
            try {
                com.bytedance.apm.thread.b.getInstance().stopTimer();
            } catch (Throwable unused) {
            }
        }
    }

    private void b() {
        c.getInstance();
        com.bytedance.apm.c.setStartTimeStamp(System.currentTimeMillis());
        com.bytedance.apm.c.setQueryParams(this.e.getQueryParams());
        f();
        com.bytedance.apm.samplers.c.setSampler(new com.bytedance.apm.sampler.a());
        l.getInstance().setExceptionCallback(new l.a() { // from class: com.bytedance.apm.internal.ApmDelegate.16
            @Override // com.bytedance.apm.l.a
            public void ensureNotReachHere(Throwable th, String str) {
                com.bytedance.article.common.monitor.stack.b.ensureNotReachHere(th, str);
            }

            @Override // com.bytedance.apm.l.a
            public void ensureNotReachHere(String str) {
                com.bytedance.article.common.monitor.stack.b.ensureNotReachHere(str);
            }

            @Override // com.bytedance.apm.l.a
            public void ensureNotReachHere(Throwable th, String str, Map<String, String> map) {
                com.bytedance.article.common.monitor.stack.b.ensureNotReachHere(th, str, map);
            }

            @Override // com.bytedance.apm.l.a
            public void directReportError(Throwable th, String str) {
                com.bytedance.article.common.monitor.stack.c.getInstance().directReport(th, str);
            }

            @Override // com.bytedance.apm.l.a
            public void directReportError(StackTraceElement stackTraceElement, String str, String str2) {
                com.bytedance.article.common.monitor.stack.c.getInstance().directReport(stackTraceElement, str, str2);
            }
        });
        com.bytedance.apm.c.setHeaderInfo(this.e.getHeader());
        com.bytedance.apm.c.setDynamicParams(this.e.getDynamicParams());
        com.bytedance.apm.c.setHttpService(this.e.getHttpService());
        com.bytedance.apm.c.setSlardarConfigUrls(this.e.getSlardarConfigUrls());
        com.bytedance.apm.c.setAlogFilesDir(this.e.getAlogFilesDir());
        this.f834g = this.e.getEncryptor();
        this.p = this.e.getWidgets();
        d();
        com.bytedance.apm.observer.a.getInstance().addLogObserver(this.e.getApmLogListener());
        com.bytedance.apm.data.pipeline.a.getInstance().init();
        com.bytedance.apm.data.pipeline.d.getInstance().init();
        com.bytedance.apm.data.pipeline.d.getInstance().setNetMonitorWithDisconnected(this.e.getNetMonitorWithDisconnected());
        com.bytedance.apm.alog.a.init(com.bytedance.apm.c.getContext(), this.f832b.getAlogUploadStrategy());
        c();
        long delayRequestSeconds = this.e.getDelayRequestSeconds();
        Runnable runnable = new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.17
            @Override // java.lang.Runnable
            public void run() {
                ApmDelegate.this.h.initParams(ApmDelegate.this.e.isEnableMultiProcessRequestSetting(), new com.bytedance.apm.core.d() { // from class: com.bytedance.apm.internal.ApmDelegate.17.1
                    @Override // com.bytedance.apm.core.d
                    public Map<String, String> getQueryParams() {
                        return com.bytedance.apm.c.getQueryParamsMap();
                    }
                }, ApmDelegate.this.e.getSlardarConfigUrls());
                if (!ApmDelegate.this.e.isForceUpdateSlardarSetting() || !com.bytedance.apm.c.isMainProcess()) {
                    ApmDelegate.this.h.fetchConfig();
                } else {
                    ApmDelegate.this.h.forceUpdateFromRemote(null, null);
                }
            }
        };
        if (delayRequestSeconds <= 0) {
            com.bytedance.apm.thread.b.getInstance().post(runnable);
        } else {
            com.bytedance.apm.thread.b.getInstance().postDelay(runnable, 1000 * delayRequestSeconds);
        }
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.a.i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, "delayRequestSeconds:" + delayRequestSeconds);
        }
        if (this.l) {
            g();
        }
        a(com.bytedance.apm.c.getContext());
        com.bytedance.services.apm.api.l lVar = new com.bytedance.services.apm.api.l();
        lVar.setReportDomain(this.e.getDefaultLogReportUrls());
        notifyPluginsParams(lVar);
        startAllPlugins();
        com.bytedance.apm.thread.b.getInstance().injectExecutor(this.e.getExecutor());
        a(this.e);
        com.bytedance.apm.listener.b apmStartListener = this.e.getApmStartListener();
        this.f = apmStartListener;
        if (apmStartListener != null) {
            apmStartListener.onStartComplete();
        }
        com.bytedance.apm.agent.tracing.a.reportStats();
        com.bytedance.news.common.service.manager.e.registerService((Class<IHttpService>) IHttpService.class, new IHttpService() { // from class: com.bytedance.apm.internal.ApmDelegate.7
            @Override // com.bytedance.services.apm.api.IHttpService
            public com.bytedance.services.apm.api.d doPost(String str, byte[] bArr, Map<String, String> map) {
                return com.bytedance.apm.c.doPost(str, bArr, map);
            }

            @Override // com.bytedance.services.apm.api.IHttpService
            public com.bytedance.services.apm.api.d doGet(String str, Map<String, String> map) {
                return com.bytedance.apm.c.doGet(str, map);
            }

            @Override // com.bytedance.services.apm.api.IHttpService
            public com.bytedance.services.apm.api.d uploadFiles(String str, List<File> list, Map<String, String> map) {
                return com.bytedance.apm.c.uploadFiles(str, list, map);
            }
        });
        if (com.bytedance.apm.c.isDebugMode()) {
            if (this.l) {
                com.bytedance.apm.doctor.c.getInstance().onEvent(com.bytedance.apm.doctor.a.APM_START, null);
            } else {
                com.bytedance.apm.doctor.c.getInstance().onEvent(com.bytedance.apm.doctor.a.APM_START_OTHER_PROCESS, null);
            }
        }
        if (com.bytedance.apm.logging.a.getInnerLogger() != null) {
            com.bytedance.apm.logging.a.getInnerLogger().i(com.bytedance.frameworks.baselib.log.a.TAG_ALOG, com.bytedance.apm.doctor.a.APM_START);
        }
    }

    private static void c() {
        try {
            String byTraceID = NpthApi.getByTraceID();
            if (TextUtils.isEmpty(byTraceID)) {
                return;
            }
            com.bytedance.apm.c.getHeader().put(Header.BYTRACE_ID, byTraceID);
            com.bytedance.apm.c.getHeader().put("pid", String.valueOf(Process.myPid()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(com.bytedance.apm.config.e eVar) {
        List<String> defaultLogReportUrls = eVar.getDefaultLogReportUrls();
        if (!com.bytedance.apm.util.m.isEmpty(defaultLogReportUrls)) {
            try {
                String host = new URL(defaultLogReportUrls.get(0)).getHost();
                com.bytedance.apm.report.b.setUploadHost(host);
                com.bytedance.apm.report.b.setMappingFileUploadHost(host);
                com.bytedance.apm.alog.net.a.setUploadHost(host);
            } catch (MalformedURLException unused) {
            }
            ArrayList arrayList = new ArrayList(2);
            int size = defaultLogReportUrls.size();
            for (int i = 0; i < size; i++) {
                try {
                    String host2 = new URL(defaultLogReportUrls.get(i)).getHost();
                    if (!TextUtils.isEmpty(host2) && host2.indexOf(46) > 0) {
                        arrayList.add("https://" + host2 + "/monitor/collect/batch/");
                    }
                } catch (Exception unused2) {
                }
            }
            com.bytedance.apm6.consumer.slardar.send.c.getInstance().setDefaultReportUrlList(arrayList);
        }
        com.bytedance.apm6.consumer.slardar.send.c.getInstance().setTraceReportUrlList(n.REPORT_TRACING_URL_LIST);
        com.bytedance.apm6.consumer.slardar.send.c.getInstance().setDefaultExceptionUrlList(n.EXCEPTION_UPLOAD_URL_LIST);
        List<String> exceptionLogReportUrls = eVar.getExceptionLogReportUrls();
        com.bytedance.apm6.consumer.slardar.send.c.getInstance().setDefaultExceptionUrlList(exceptionLogReportUrls);
        if (com.bytedance.apm.util.m.isEmpty(defaultLogReportUrls)) {
            return;
        }
        com.bytedance.article.common.monitor.stack.b.setUploadUrl(exceptionLogReportUrls.get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bytedance.apm.config.e eVar) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        this.e = eVar;
        com.bytedance.apm.c.setQueryParams(eVar.getQueryParams());
        com.bytedance.apm.c.setHeaderInfo(eVar.getHeader());
        com.bytedance.apm.c.setDynamicParams(eVar.getDynamicParams());
        com.bytedance.apm.c.setHttpService(eVar.getHttpService());
        this.f834g = eVar.getEncryptor();
        if (this.l) {
            this.h.forceUpdateFromRemote(new com.bytedance.apm.core.d() { // from class: com.bytedance.apm.internal.ApmDelegate.18
                @Override // com.bytedance.apm.core.d
                public Map<String, String> getQueryParams() {
                    return com.bytedance.apm.c.getQueryParamsMap();
                }
            }, eVar.getSlardarConfigUrls());
        } else if (eVar.isEnableMultiProcessRequestSetting() && (slardarConfigManagerImpl = this.h) != null) {
            slardarConfigManagerImpl.initParams(eVar.isEnableMultiProcessRequestSetting(), new com.bytedance.apm.core.d() { // from class: com.bytedance.apm.internal.ApmDelegate.19
                @Override // com.bytedance.apm.core.d
                public Map<String, String> getQueryParams() {
                    return com.bytedance.apm.c.getQueryParamsMap();
                }
            }, eVar.getSlardarConfigUrls());
        }
        com.bytedance.apm.data.pipeline.d.getInstance().setNetMonitorWithDisconnected(eVar.getNetMonitorWithDisconnected());
        a(this.e);
        com.bytedance.apm.thread.b.getInstance().injectExecutor(eVar.getExecutor());
    }

    private void d() {
        com.bytedance.apm6.memory.c.getInstance().initGCInfo();
        if (this.l) {
            com.bytedance.apm.perf.h hVar = new com.bytedance.apm.perf.h();
            hVar.setStorageCheckListener(this.e.getStorageCheckListener());
            hVar.init();
        }
        com.bytedance.apm.perf.traffic.g.setCallback(this.e.getTrafficCallback());
        com.bytedance.apm6.disk.c.getInstance().setDiskCheckListener(this.e.getStorageCheckListener());
        com.bytedance.apm6.memory.c.getInstance().registerReachTopListener(this.e.getMemoryReachTopListener());
        if (!this.e.isWithBlockDetect() || this.e.isEnableBlockOnlySampled()) {
            return;
        }
        e();
    }

    private void e() {
        if (this.f831a) {
            return;
        }
        this.f831a = true;
        com.bytedance.apm.thread.a.getDefaultMainHandler().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.monitor.collector.j.init();
            }
        });
        com.bytedance.apm.block.c cVar = new com.bytedance.apm.block.c();
        cVar.setBlockThresholdMs(this.e.getBlockThresholdMs());
        cVar.setWithSeriousBlockDetect(this.e.isWithSeriousBlockDetect());
        cVar.init();
        if (ActivityLifeObserver.getInstance().isForeground()) {
            cVar.start();
        }
    }

    private void f() {
        if (com.bytedance.apm.util.m.isEmpty(this.e.getSlardarConfigUrls()) && !com.bytedance.apm.util.m.isEmpty(this.r)) {
            this.e.setSlardarConfigUrlsCompat(this.r);
        }
        if (com.bytedance.apm.util.m.isEmpty(this.e.getDefaultLogReportUrls()) && !com.bytedance.apm.util.m.isEmpty(this.s)) {
            this.e.setDefaultLogReportUrlsCompat(this.s);
        }
        if (!com.bytedance.apm.util.m.isEmpty(this.e.getExceptionLogReportUrls()) || com.bytedance.apm.util.m.isEmpty(this.t)) {
            return;
        }
        this.e.setExceptionLogReportUrlsCompat(this.t);
    }

    private void g() {
        String string = c.getInstance().getString("update_version_code");
        String optString = com.bytedance.apm.c.getHeader().optString("update_version_code");
        if (!TextUtils.equals(string, optString)) {
            com.bytedance.apm.c.setLaunchMode(1);
            c.getInstance().saveAsync("update_version_code", optString);
        } else {
            com.bytedance.apm.c.setLaunchMode(2);
        }
    }

    private void a(Context context) {
        Set<j> set = this.p;
        if (set == null) {
            return;
        }
        Iterator<j> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().init(context);
            } catch (Throwable unused) {
            }
        }
    }

    public void notifyPluginsParams(com.bytedance.services.apm.api.l lVar) {
        Set<j> set = this.p;
        if (set == null) {
            return;
        }
        Iterator<j> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().notifyParams(lVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void startAllPlugins() {
        Set<j> set = this.p;
        if (set == null) {
            return;
        }
        Iterator<j> it = set.iterator();
        while (it.hasNext()) {
            try {
                it.next().start();
            } catch (Throwable unused) {
            }
        }
    }

    public void stopAllPlugins() {
        if (this.p == null) {
            return;
        }
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = ApmDelegate.this.p.iterator();
                while (it.hasNext()) {
                    try {
                        ((j) it.next()).stop();
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    public void destroyAllPlugins() {
        if (this.p == null) {
            return;
        }
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.4
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = ApmDelegate.this.p.iterator();
                while (it.hasNext()) {
                    try {
                        ((j) it.next()).destroy();
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    private void h() {
        SlardarConfigManagerImpl slardarConfigManagerImpl = new SlardarConfigManagerImpl();
        this.h = slardarConfigManagerImpl;
        slardarConfigManagerImpl.registerConfigListener(this);
        com.bytedance.news.common.service.manager.e.registerService((Class<SlardarConfigManagerImpl>) IConfigManager.class, this.h);
        com.bytedance.news.common.service.manager.e.registerService(IMonitorLogManager.class, (com.bytedance.news.common.service.manager.b) new com.bytedance.news.common.service.manager.b<IMonitorLogManager>() { // from class: com.bytedance.apm.internal.ApmDelegate.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.news.common.service.manager.b
            public IMonitorLogManager create() {
                return new MonitorLogManagerImpl();
            }
        });
        com.bytedance.news.common.service.manager.e.registerService(IActivityLifeManager.class, (com.bytedance.news.common.service.manager.b) new com.bytedance.news.common.service.manager.b<IActivityLifeManager>() { // from class: com.bytedance.apm.internal.ApmDelegate.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.news.common.service.manager.b
            public IActivityLifeManager create() {
                return ActivityLifeObserver.getInstance();
            }
        });
        com.bytedance.news.common.service.manager.e.registerService(IApmAgent.class, (com.bytedance.news.common.service.manager.b) new com.bytedance.news.common.service.manager.b<IApmAgent>() { // from class: com.bytedance.apm.internal.ApmDelegate.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.news.common.service.manager.b
            public IApmAgent create() {
                return new ApmAgentServiceImpl();
            }
        });
        com.bytedance.news.common.service.manager.e.registerService(ILaunchTrace.class, (com.bytedance.news.common.service.manager.b) new com.bytedance.news.common.service.manager.b<ILaunchTrace>() { // from class: com.bytedance.apm.internal.ApmDelegate.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.news.common.service.manager.b
            public ILaunchTrace create() {
                return new LaunchTraceImpl();
            }
        });
    }

    public com.bytedance.apm.config.c getApmInitConfig() {
        com.bytedance.apm.config.c cVar = this.f832b;
        return cVar == null ? com.bytedance.apm.config.c.builder().build() : cVar;
    }

    @Override // com.bytedance.services.slardar.config.a
    public void onRefresh(JSONObject jSONObject, boolean z) {
        JSONObject optJSONObject = jSONObject.optJSONObject("general");
        if (optJSONObject != null) {
            this.q = optJSONObject.optBoolean(p.ENABLE_ACTIVE_UPLOAD_ALOG, true);
        } else {
            this.q = true;
        }
    }

    @Override // com.bytedance.services.slardar.config.a
    public void onReady() {
        this.i = true;
        com.bytedance.apm.listener.b bVar = this.f;
        if (bVar != null) {
            bVar.onReady();
        }
        JSONObject config = this.h.getConfig();
        if (this.l) {
            new com.bytedance.apm.perf.j().init();
            if (com.bytedance.apm.util.l.optInt(config, "performance_modules", "traffic", "enable_collect") == 1) {
                com.bytedance.apm.perf.traffic.g.getInstance().init();
            }
        }
        if (this.e.isWithBatteryDetect()) {
            if (com.bytedance.apm.util.l.optInt(config, "performance_modules", "battery", "enable_upload") == 1) {
                com.bytedance.apm.battery.d.init();
            }
        }
        if (this.e.isEnableBlockOnlySampled() && com.bytedance.apm.perf.e.getInstance().getPerfSecondStageSwitch("block_monitor")) {
            e();
        }
    }

    public boolean isConfigReady() {
        return this.i;
    }

    public boolean getLogTypeSwitch(String str) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        if (!this.i || (slardarConfigManagerImpl = this.h) == null) {
            return false;
        }
        return slardarConfigManagerImpl.getLogTypeSwitch(str);
    }

    public boolean getServiceNameSwitch(String str) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        if (!this.i || (slardarConfigManagerImpl = this.h) == null) {
            return false;
        }
        return slardarConfigManagerImpl.getServiceSwitch(str);
    }

    public boolean getMetricsTypeSwitch(String str) {
        SlardarConfigManagerImpl slardarConfigManagerImpl;
        if (!this.i || (slardarConfigManagerImpl = this.h) == null) {
            return false;
        }
        return slardarConfigManagerImpl.getMetricTypeSwitch(str);
    }

    public com.bytedance.services.apm.api.e getEncrypt() {
        return this.f834g;
    }

    public void activeUploadAlog(final String str, final long j, final long j2, final String str2, final com.bytedance.apm.alog.e eVar, final com.bytedance.apm.alog.d dVar) {
        if (this.q) {
            com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.10
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.apm.alog.a.tryUploadAlog(str, j, j2, str2, eVar, dVar);
                }
            });
        } else if (dVar != null) {
            dVar.onCallback(false, com.bytedance.apm.alog.b.getResult(false, 9, null, null));
        }
    }

    public void pause() {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.11
            @Override // java.lang.Runnable
            public void run() {
                o.getInstance().stop();
            }
        });
        com.bytedance.apm.thread.b.getInstance().stopTimer();
    }

    public void resume() {
        com.bytedance.apm.thread.b.getInstance().resumeTimer();
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.internal.ApmDelegate.12
            @Override // java.lang.Runnable
            public void run() {
                o.getInstance().start();
            }
        });
    }

    public void setConfigUrlCompat(List<String> list) {
        if (this.k || com.bytedance.apm.util.m.isEmpty(list)) {
            return;
        }
        this.r = list;
    }

    public void setDefaultLogReportUrlsCompat(List<String> list) {
        if (this.k || com.bytedance.apm.util.m.isEmpty(list)) {
            return;
        }
        this.s = list;
    }

    public void setExceptionLogReportUrlsCompat(List<String> list) {
        if (this.k || com.bytedance.apm.util.m.isEmpty(list)) {
            return;
        }
        this.t = list;
    }

    private void i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("switch_sp", this.u);
            jSONObject.put("init", com.bytedance.apm.c.getInitCostTime());
            jSONObject.put("start", com.bytedance.apm.c.getStartCostTime());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_main_process", this.l);
            com.bytedance.apm.b.monitorEvent("apm_cost", jSONObject2, jSONObject, null);
        } catch (JSONException unused) {
        }
    }
}
