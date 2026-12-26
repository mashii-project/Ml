package net.aihelp.data.model.cs.storyline;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import net.aihelp.common.API;
import net.aihelp.common.UserProfile;
import net.aihelp.core.net.http.AIHelpRequest;
import net.aihelp.core.net.http.callback.ReqCallback;
import net.aihelp.core.net.json.JsonHelper;
import net.aihelp.utils.DeviceInfoUtil;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BotUrl {
    private String urlAddress;
    private String urlTitle;

    public BotUrl(String str, String str2) {
        this.urlTitle = str;
        this.urlAddress = str2;
        getFormattedUrl(str2);
    }

    public String getUrlTitle() {
        return this.urlTitle;
    }

    public void setUrlTitle(String str) {
        this.urlTitle = str;
    }

    public String getUrlAddress() {
        return this.urlAddress;
    }

    public void setUrlAddress(String str) {
        this.urlAddress = str;
    }

    private void getFormattedUrl(final String str) {
        if (TextUtils.isEmpty(str) || !str.contains("type=login")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("modelInfo", String.format("%s %s", Build.MANUFACTURER, Build.MODEL).replace(" ", "-"));
            jSONObject.put("userId", UserProfile.USER_ID);
            jSONObject.put("serverId", UserProfile.SERVER_ID);
            jSONObject.put(UserDataStore.COUNTRY, DeviceInfoUtil.getInstance().getSimCountryIso());
            AIHelpRequest.getInstance().requestPostByJson(API.GET_USER_TOKEN, jSONObject, new ReqCallback<String>() { // from class: net.aihelp.data.model.cs.storyline.BotUrl.1
                @Override // net.aihelp.core.net.http.callback.ReqCallback, net.aihelp.core.net.http.callback.BaseCallback
                public void onReqSuccess(String str2) {
                    try {
                        BotUrl.this.urlAddress = String.format("%s&clientparam=%s", str, JsonHelper.optString(new JSONObject(str2), "userToken"));
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }
}
