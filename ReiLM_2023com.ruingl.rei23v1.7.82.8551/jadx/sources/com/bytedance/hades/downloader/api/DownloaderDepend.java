package com.bytedance.hades.downloader.api;

import android.content.Context;
import com.bytedance.hades.downloader.impl.util.EventUtil;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class DownloaderDepend {
    public abstract String getAppChannel();

    public abstract String getAppId();

    public abstract Context getContext();

    public abstract String getDeviceId();

    public String getDownloadSetting() {
        return "";
    }

    public abstract int getServerRegion();

    public void reportEvent(String str, JSONObject jSONObject) {
        EventUtil.reportEvent(str, jSONObject);
    }
}
