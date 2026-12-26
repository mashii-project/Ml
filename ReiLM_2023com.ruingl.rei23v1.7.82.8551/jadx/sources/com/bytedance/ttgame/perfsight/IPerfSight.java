package com.bytedance.ttgame.perfsight;

import com.bytedance.tracing.internal.e;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IPerfSight.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H&J\u001a\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\nH&¨\u0006\u0014"}, d2 = {"Lcom/bytedance/ttgame/perfsight/IPerfSight;", "", "flush", "", "getAppId", "", "getConfig", "Lcom/bytedance/ttgame/perfsight/PerfSightConfig;", "getDeviceId", "getPlugins", "Lorg/json/JSONObject;", "init", "config", "quit", "start", "scene", e.KEY_TAGS, "stop", "updateHeader", "header", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface IPerfSight {
    void flush();

    String getAppId();

    PerfSightConfig getConfig();

    String getDeviceId();

    JSONObject getPlugins();

    void init(PerfSightConfig config);

    void quit();

    void start(String scene);

    void start(String scene, String tags);

    void start(String scene, JSONObject tags);

    void stop(String scene);

    void updateHeader(JSONObject header);
}
