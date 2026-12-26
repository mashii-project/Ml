package com.bytedance.ttgame.core;

import android.text.TextUtils;
import com.bytedance.framwork.core.sdkmonitor.h;
import com.facebook.internal.NativeProtocol;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SdkConfig {
    public static final String APPLOG_CHANNEL = "GooglePlay";
    public static final String BSDK_CHANNEL_ID = "bsdkintl";
    public static final String BYTE_CN_CHANNEL_ID = "bsdk";

    @SerializedName("app_id")
    public String appId;

    @SerializedName(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING)
    public String appName;

    @SerializedName("channel")
    public String channel;

    @SerializedName("channel_data")
    public String channel_data;

    @SerializedName("clean_app")
    public boolean cleanApp;

    @SerializedName("download_source")
    public String downloadSource;

    @SerializedName("gaid_get_timeout")
    public long gaidGetTimeout;

    @SerializedName("gsdk_init_timeout")
    public long gsdkInitTimeout;

    @SerializedName("has_splash")
    public boolean hasSplash;

    @SerializedName("is_need_privacy_protection")
    public boolean isNeedPrivacyProtection;

    @SerializedName("is_need_service_mouth")
    public String isNeedServiceMouth;

    @SerializedName("is_need_visitor")
    public boolean isNeedVisitor = true;

    @SerializedName("is_private")
    public boolean isPrivate;

    @SerializedName("launch_activity")
    public String launchActivityName;

    @SerializedName("is_boe")
    public boolean mIsBoe;

    @SerializedName("is_debug")
    public boolean mIsDebug;

    @SerializedName("is_sandbox")
    public boolean mIsSandBox;

    @SerializedName("use_packet_channel")
    public boolean mUsePacketChannel;

    @SerializedName("main_activity")
    public String mainActivityName;

    @SerializedName("open_launch_trace")
    public boolean openLaunchTrace;

    @SerializedName(h.HOST_APP_PACKAGE_NAME)
    public String packageName;

    @SerializedName("pay_channel")
    public String payChannel;
    public JSONObject rawConfig;

    @SerializedName("screen_orientation")
    public String screenOrientation;

    @SerializedName("server_region")
    public int serverRegion;

    @SerializedName("splash_interval")
    public int splashInterval;

    @SerializedName("update_version_code")
    public int updateVersionCode;

    public String getChannelOp() {
        return APPLOG_CHANNEL.equals(this.channel) ? BSDK_CHANNEL_ID : this.channel;
    }

    public String getPayChannelOp() {
        if (TextUtils.isEmpty(this.payChannel)) {
            return getChannelOp();
        }
        return this.payChannel;
    }

    public boolean isBsdkChannel() {
        return BYTE_CN_CHANNEL_ID.equals(getChannelOp()) || BSDK_CHANNEL_ID.equals(getChannelOp());
    }
}
