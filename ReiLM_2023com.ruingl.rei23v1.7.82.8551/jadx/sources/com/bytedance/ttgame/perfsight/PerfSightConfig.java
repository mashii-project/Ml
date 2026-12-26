package com.bytedance.ttgame.perfsight;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.crash.Business;
import com.bytedance.ttgame.perfsight.adapter.IAgent;
import com.bytedance.ttgame.perfsight.adapter.IAgentPlugin;
import com.bytedance.ttgame.perfsight.adapter.ICache;
import com.bytedance.ttgame.perfsight.adapter.IConfigGet;
import com.bytedance.ttgame.perfsight.adapter.ILogger;
import com.bytedance.ttgame.perfsight.adapter.IMonitor;
import com.bytedance.ttgame.perfsight.core.Constant;
import com.bytedance.ttgame.perfsight.core.ContextProvider;
import com.bytedance.ttgame.perfsight.core.Logger;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: PerfSightConfig.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001:\u0001<Bã\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\u0018\u00010\u0010\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\n\u0012$\u0010\u001e\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f0\u0014j\b\u0012\u0004\u0012\u00020\u001f`\u0016\u0018\u00010\u0010\u0012\u0006\u0010 \u001a\u00020\n¢\u0006\u0002\u0010!R/\u0010\u001e\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f0\u0014j\b\u0012\u0004\u0012\u00020\u001f`\u0016\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R'\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010 \u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u001d\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010.R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R%\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u0016¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00102\u001a\u0004\b:\u00101R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&¨\u0006="}, d2 = {"Lcom/bytedance/ttgame/perfsight/PerfSightConfig;", "", RemoteConfigConstants.RequestFieldKey.APP_ID, "", "appName", "channel", "deviceId", "logger", "Lcom/bytedance/ttgame/perfsight/adapter/ILogger;", "mainProcess", "", "cache", "Lcom/bytedance/ttgame/perfsight/adapter/ICache;", "configGet", "Lcom/bytedance/ttgame/perfsight/adapter/IConfigGet;", "agents", "", "Ljava/lang/Class;", "Lcom/bytedance/ttgame/perfsight/adapter/IAgent;", "monitor", "Ljava/util/ArrayList;", "Lcom/bytedance/ttgame/perfsight/adapter/IMonitor;", "Lkotlin/collections/ArrayList;", "headers", "Lorg/json/JSONObject;", "serverRegion", "", "graphicLevel", "updateVersion", "isEmulator", "agentPlugins", "Lcom/bytedance/ttgame/perfsight/adapter/IAgentPlugin;", "delayUpload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ttgame/perfsight/adapter/ILogger;ZLcom/bytedance/ttgame/perfsight/adapter/ICache;Lcom/bytedance/ttgame/perfsight/adapter/IConfigGet;Ljava/util/Map;Ljava/util/ArrayList;Lorg/json/JSONObject;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLjava/util/Map;Z)V", "getAgentPlugins", "()Ljava/util/Map;", "getAgents", "getAppId", "()Ljava/lang/String;", "getAppName", "getCache", "()Lcom/bytedance/ttgame/perfsight/adapter/ICache;", "getChannel", "getConfigGet", "()Lcom/bytedance/ttgame/perfsight/adapter/IConfigGet;", "getDelayUpload", "()Z", "getDeviceId", "getGraphicLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeaders", "()Lorg/json/JSONObject;", "getLogger", "()Lcom/bytedance/ttgame/perfsight/adapter/ILogger;", "getMainProcess", "getMonitor", "()Ljava/util/ArrayList;", "getServerRegion", "getUpdateVersion", "Builder", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PerfSightConfig {
    private final Map<String, ArrayList<IAgentPlugin>> agentPlugins;
    private final Map<String, Class<? extends IAgent>> agents;
    private final String appId;
    private final String appName;
    private final ICache cache;
    private final String channel;
    private final IConfigGet configGet;
    private final boolean delayUpload;
    private final String deviceId;
    private final Integer graphicLevel;
    private final JSONObject headers;
    private final boolean isEmulator;
    private final ILogger logger;
    private final boolean mainProcess;
    private final ArrayList<IMonitor> monitor;
    private final Integer serverRegion;
    private final String updateVersion;

    /* compiled from: PerfSightConfig.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00052\u0010\u0010%\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\nJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020(J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\b\u0010)\u001a\u00020*H\u0002J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0016J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0016J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"J\u0016\u0010-\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0019J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0005R,\u0010\u0003\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\"\u0018\u0001`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010$\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/bytedance/ttgame/perfsight/PerfSightConfig$Builder;", "", "()V", "agentPlugins", "", "", "Ljava/util/ArrayList;", "Lcom/bytedance/ttgame/perfsight/adapter/IAgentPlugin;", "Lkotlin/collections/ArrayList;", "agents", "Ljava/lang/Class;", "Lcom/bytedance/ttgame/perfsight/adapter/IAgent;", RemoteConfigConstants.RequestFieldKey.APP_ID, "appName", "cache", "Lcom/bytedance/ttgame/perfsight/adapter/ICache;", "channel", "configGet", "Lcom/bytedance/ttgame/perfsight/adapter/IConfigGet;", "context", "Landroid/content/Context;", "delayUpload", "", "deviceId", "graphicLevel", "", "Ljava/lang/Integer;", "headers", "Lorg/json/JSONObject;", "isEmulator", "logger", "Lcom/bytedance/ttgame/perfsight/adapter/ILogger;", "mainProcess", "monitor", "Lcom/bytedance/ttgame/perfsight/adapter/IMonitor;", "serverRegion", "updateVersion", "agent", "name", "build", "Lcom/bytedance/ttgame/perfsight/PerfSightConfig;", "checkValid", "", "impl", "delay", Business.PLUGIN, "version", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Builder {
        private Map<String, ArrayList<IAgentPlugin>> agentPlugins;
        private Map<String, Class<? extends IAgent>> agents;
        private ICache cache;
        private IConfigGet configGet;
        private Context context;
        private boolean delayUpload;
        private JSONObject headers;
        private boolean isEmulator;
        private ILogger logger;
        private ArrayList<IMonitor> monitor;
        private String appId = "";
        private String appName = "";
        private String channel = "";
        private String deviceId = "";
        private boolean mainProcess = true;
        private Integer serverRegion = 0;
        private Integer graphicLevel = 0;
        private String updateVersion = "";

        private final void checkValid() {
            if (!StringsKt.isBlank(this.appId)) {
                if (StringsKt.isBlank(this.deviceId)) {
                    throw new IllegalArgumentException("Must has a deviceId");
                }
                return;
            }
            throw new IllegalArgumentException("Must has a appId");
        }

        public final Builder agent(String name, Class<? extends IAgent> agent) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (agent != null && !TextUtils.isEmpty(name)) {
                if (this.agents == null) {
                    this.agents = new HashMap();
                }
                Map<String, Class<? extends IAgent>> map = this.agents;
                if (map != null) {
                    map.put(name, agent);
                }
            }
            return this;
        }

        public final Builder appId(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.appId = appId;
            return this;
        }

        public final Builder appName(String appName) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            this.appName = appName;
            return this;
        }

        public final PerfSightConfig build() {
            Context applicationContext;
            checkValid();
            Context context = this.context;
            if (context != null && (applicationContext = context.getApplicationContext()) != null) {
                ContextProvider.INSTANCE.set(applicationContext);
            }
            return new PerfSightConfig(this.appId, this.appName, this.channel, this.deviceId, this.logger, this.mainProcess, this.cache, this.configGet, this.agents, this.monitor, this.headers, this.serverRegion, this.graphicLevel, this.updateVersion, this.isEmulator, this.agentPlugins, this.delayUpload, null);
        }

        public final Builder cache(ICache cache) {
            this.cache = cache;
            return this;
        }

        public final Builder channel(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.channel = channel;
            return this;
        }

        public final Builder configGet(IConfigGet impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            this.configGet = impl;
            return this;
        }

        public final Builder context(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            return this;
        }

        public final Builder delayUpload(boolean delay) {
            this.delayUpload = delay;
            return this;
        }

        public final Builder deviceId(String deviceId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            this.deviceId = deviceId;
            return this;
        }

        public final Builder graphicLevel(int graphicLevel) {
            this.graphicLevel = Integer.valueOf(graphicLevel);
            return this;
        }

        public final Builder headers(JSONObject headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
            return this;
        }

        public final Builder isEmulator(boolean isEmulator) {
            this.isEmulator = isEmulator;
            return this;
        }

        public final Builder logger(ILogger logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.logger = logger;
            return this;
        }

        public final Builder mainProcess(boolean mainProcess) {
            this.mainProcess = mainProcess;
            return this;
        }

        public final Builder monitor(IMonitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            if (this.monitor == null) {
                this.monitor = new ArrayList<>();
            }
            ArrayList<IMonitor> arrayList = this.monitor;
            if (arrayList != null) {
                arrayList.add(monitor);
            }
            return this;
        }

        public final Builder plugin(String agent, IAgentPlugin plugin) {
            Intrinsics.checkNotNullParameter(agent, "agent");
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            try {
                if (this.agentPlugins == null) {
                    this.agentPlugins = new HashMap();
                }
                Map<String, ArrayList<IAgentPlugin>> map = this.agentPlugins;
                ArrayList<IAgentPlugin> arrayList = map != null ? map.get(agent) : null;
                if (arrayList == null) {
                    ArrayList<IAgentPlugin> arrayList2 = new ArrayList<>();
                    arrayList2.add(plugin);
                    Map<String, ArrayList<IAgentPlugin>> map2 = this.agentPlugins;
                    Intrinsics.checkNotNull(map2);
                    map2.put(agent, arrayList2);
                } else {
                    arrayList.add(plugin);
                    Map<String, ArrayList<IAgentPlugin>> map3 = this.agentPlugins;
                    Intrinsics.checkNotNull(map3);
                    map3.put(agent, arrayList);
                }
            } catch (Throwable th) {
                Logger.INSTANCE.e(Constant.TAG, "set plugin failed, " + th);
            }
            return this;
        }

        public final Builder serverRegion(int serverRegion) {
            this.serverRegion = Integer.valueOf(serverRegion);
            return this;
        }

        public final Builder updateVersion(String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            this.updateVersion = version;
            return this;
        }
    }

    private PerfSightConfig(String str, String str2, String str3, String str4, ILogger iLogger, boolean z, ICache iCache, IConfigGet iConfigGet, Map<String, Class<? extends IAgent>> map, ArrayList<IMonitor> arrayList, JSONObject jSONObject, Integer num, Integer num2, String str5, boolean z2, Map<String, ArrayList<IAgentPlugin>> map2, boolean z3) {
        this.appId = str;
        this.appName = str2;
        this.channel = str3;
        this.deviceId = str4;
        this.logger = iLogger;
        this.mainProcess = z;
        this.cache = iCache;
        this.configGet = iConfigGet;
        this.agents = map;
        this.monitor = arrayList;
        this.headers = jSONObject;
        this.serverRegion = num;
        this.graphicLevel = num2;
        this.updateVersion = str5;
        this.isEmulator = z2;
        this.agentPlugins = map2;
        this.delayUpload = z3;
    }

    public /* synthetic */ PerfSightConfig(String str, String str2, String str3, String str4, ILogger iLogger, boolean z, ICache iCache, IConfigGet iConfigGet, Map map, ArrayList arrayList, JSONObject jSONObject, Integer num, Integer num2, String str5, boolean z2, Map map2, boolean z3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, iLogger, z, iCache, iConfigGet, map, arrayList, jSONObject, num, num2, str5, z2, map2, z3);
    }

    public final Map<String, ArrayList<IAgentPlugin>> getAgentPlugins() {
        return this.agentPlugins;
    }

    public final Map<String, Class<? extends IAgent>> getAgents() {
        return this.agents;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final ICache getCache() {
        return this.cache;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final IConfigGet getConfigGet() {
        return this.configGet;
    }

    public final boolean getDelayUpload() {
        return this.delayUpload;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final Integer getGraphicLevel() {
        return this.graphicLevel;
    }

    public final JSONObject getHeaders() {
        return this.headers;
    }

    public final ILogger getLogger() {
        return this.logger;
    }

    public final boolean getMainProcess() {
        return this.mainProcess;
    }

    public final ArrayList<IMonitor> getMonitor() {
        return this.monitor;
    }

    public final Integer getServerRegion() {
        return this.serverRegion;
    }

    public final String getUpdateVersion() {
        return this.updateVersion;
    }

    /* renamed from: isEmulator, reason: from getter */
    public final boolean getIsEmulator() {
        return this.isEmulator;
    }
}
