package com.bytedance.ttgame.perfsight;

import com.bytedance.ttgame.perfsight.adapter.ConfigProtocol;
import com.bytedance.ttgame.perfsight.adapter.IConfigGet;
import com.bytedance.ttgame.perfsight.core.Logger;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.Gson;
import com.qiniu.android.http.Client;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* compiled from: ConfigGetImpl.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ttgame/perfsight/ConfigGetImpl;", "Lcom/bytedance/ttgame/perfsight/adapter/IConfigGet;", "()V", "getBaseUrl", "", ShareConstants.WEB_DIALOG_RESULT_PARAM_REQUEST_ID, "Lcom/bytedance/ttgame/perfsight/adapter/ConfigProtocol;", "perfsight_config_overseas_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ConfigGetImpl implements IConfigGet {
    private final String getBaseUrl() {
        PerfSightConfig config = PerfSight.INSTANCE.instance().getD();
        Integer serverRegion = config != null ? config.getServerRegion() : null;
        return (serverRegion != null && serverRegion.intValue() == 10) ? "https://gsdk-sg.bytegsdk.com/" : (serverRegion != null && serverRegion.intValue() == 20) ? "https://gsdk-va.bytegsdk.com/" : "";
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.IConfigGet
    public ConfigProtocol request() {
        Data data;
        Map<String, Object> settings;
        Object obj;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient build = builder.readTimeout(100L, timeUnit).connectTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
        Request.Builder builder2 = new Request.Builder();
        String baseUrl = getBaseUrl();
        try {
            if (baseUrl.length() > 0) {
                HttpUrl parse = HttpUrl.INSTANCE.parse(baseUrl + "service/settings/v3/");
                Intrinsics.checkNotNull(parse);
                HttpUrl.Builder newBuilder = parse.newBuilder();
                newBuilder.addQueryParameter("aid", PerfSight.INSTANCE.instance().getAppId());
                newBuilder.addQueryParameter("device_id", PerfSight.INSTANCE.instance().getDeviceId());
                ResponseBody body = build.newCall(builder2.url(newBuilder.build()).addHeader("Content-Type", Client.JsonMime).get().build()).execute().body();
                SettingsResponseData settingsResponseData = (SettingsResponseData) new Gson().fromJson(body != null ? body.string() : null, SettingsResponseData.class);
                if (settingsResponseData == null || !settingsResponseData.isSuccess() || (data = settingsResponseData.getData()) == null || (settings = data.getSettings()) == null || (obj = settings.get("perfsight_config")) == null) {
                    return null;
                }
                return new ConfigProtocol(obj.toString());
            }
            Logger.INSTANCE.e("ConfigGetImpl", "base url empty");
            return null;
        } catch (Throwable th) {
            Logger.INSTANCE.e("ConfigGetImpl", "fail to request " + th);
            return null;
        }
    }
}
