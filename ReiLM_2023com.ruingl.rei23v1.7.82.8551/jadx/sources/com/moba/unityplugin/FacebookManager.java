package com.moba.unityplugin;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.share.Sharer;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.widget.ShareDialog;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class FacebookManager {
    public static final String ERROR_CONNECT_FAILED = "ERROR_CONNECT_FAILED";
    public static final String ERROR_NO_ACCOUNT = "ERROR_NO_ACCOUNT";
    public static final String EVENT_DATA_KEY_DESCRIPTION = "description";
    public static final String EVENT_DATA_KEY_ID = "id";
    public static final String EVENT_DATA_KEY_INGESTIONADDRESS = "ingestionAddress";
    public static final String EVENT_DATA_KEY_THUMBURI = "thumbUri";
    public static final String EVENT_DATA_KEY_TITLE = "title";
    public static final String EVENT_DATA_KEY_WATCHURI = "watchUri";
    private static final int INIT_ERROR_BUILD_VERSION_CODE_LOW = 21;
    private static final int INIT_ERROR_EASY_RTMP_LIBRARY_SO = 1;
    private static String SHARE_TYPE_LINK = "1";
    private static String SHARE_TYPE_LOCAL_IMAGE = "3";
    private static String SHARE_TYPE_LOCAL_VIDEO = "4";
    private static String SHARE_TYPE_VIDEO = "2";
    public static final int STATE_INVALID = 0;
    public static final int STATE_LIVE = 2;
    public static final int STATE_UPCOMING = 1;
    private static final String TAG = "FaceBookManager";
    private static CallbackManager callbackManager;
    private static int mCurrentLiveState;
    private static String mGameObjectName;
    private static Activity m_activity;
    private static ShareFacebook staticFacebook;

    public static void SetCdnFormat(String str) {
    }

    public static void InitFacebook(Activity activity, String str, String str2) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "InitFacebook, appID: " + str + ", permission: " + str2);
            }
            m_activity = activity;
            if (staticFacebook == null) {
                ShareFacebook shareFacebook = new ShareFacebook(activity);
                staticFacebook = shareFacebook;
                shareFacebook.configDeveloperInfo(str, str2);
            } else if (Utile.isDebug()) {
                Utile.LogError(TAG, "InitFacebook, error: Twice");
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "InitFacebook, error: " + th.toString());
            }
        }
    }

    public static int InitStream(Activity activity) {
        if (Build.VERSION.SDK_INT < 21) {
            return 21;
        }
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                return Integer.parseInt(cls.getDeclaredMethod("InitStream", Activity.class).invoke(cls, activity).toString());
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "InitStream, Throwable: " + th.toString());
            }
        }
        return 1;
    }

    public static void InitEasyRTMP(String str) {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("InitEasyRTMP", String.class).invoke(cls, str);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "InitEasyRTMP, Throwable: " + th.toString());
            }
        }
    }

    public static void CreateLive(String str, String str2) {
        ShareFacebook shareFacebook = staticFacebook;
        if (shareFacebook == null) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "CreateLive, shareFacebook is null");
            }
            onCreateLiveCallback(false, "not init facebook");
            return;
        }
        shareFacebook.startCreateLiveEvent(str, str2);
    }

    public static void onCreateLiveCallback(boolean z, String str) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "onCreateLiveCallback, success: " + z + ", errorMsg: " + str);
        }
        String str2 = mGameObjectName;
        if (str2 == null || str2.isEmpty()) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "onCreateLiveCallback, mGameObjectName is null ");
                return;
            }
            return;
        }
        if (!z && (str == null || str.isEmpty())) {
            str = new String("FaceBookManager, onCreateLiveCallback, error: undefined error");
        }
        if (str == null || str.isEmpty()) {
            str = "";
        }
        UnityBridge.sendMessage(mGameObjectName, "OnCreateLive", str);
    }

    public static void onStartLiveCallback(boolean z, String str) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "onStartLiveCallback, success: " + z + ", errorMsg: " + str);
        }
        if (z) {
            mCurrentLiveState = 2;
        }
        String str2 = mGameObjectName;
        if (str2 == null || str2.isEmpty()) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "onStartLiveCallback, mGameObjectName is null ");
                return;
            }
            return;
        }
        if (!z && (str == null || str.isEmpty())) {
            str = new String("FaceBookManager, onStartLiveCallback, error: undefined error");
        }
        if (str == null || str.isEmpty()) {
            str = "";
        }
        UnityBridge.sendMessage(mGameObjectName, "OnStartLive", str);
    }

    public static void StartLive() {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "StartLive");
        }
        if (staticFacebook == null) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "StartLive, shareFacebook is null");
                return;
            }
            return;
        }
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("StartLive", new Class[0]).invoke(cls, new Object[0]);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "StartLive, Throwable: " + th.toString());
            }
        }
    }

    public static void PauseLive() {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("PauseLive", new Class[0]).invoke(cls, new Object[0]);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "PauseLive, Throwable: " + th.toString());
            }
        }
    }

    public static boolean IsStreaming() {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                return Boolean.parseBoolean(cls.getDeclaredMethod("IsStreaming", new Class[0]).invoke(cls, new Object[0]).toString());
            }
            return false;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogWarn(TAG, "IsStreaming, Throwable: " + th.toString());
            return false;
        }
    }

    public static int GetLiveState() {
        return mCurrentLiveState;
    }

    public static void ResumeLive() {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("ResumeLive", new Class[0]).invoke(cls, new Object[0]);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "ResumeLive, Throwable: " + th.toString());
            }
        }
    }

    public static void StopLive() {
        mCurrentLiveState = 0;
        onStopLiveCallback(true, "");
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("StopLive", new Class[0]).invoke(cls, new Object[0]);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "StopLive, Throwable: " + th.toString());
            }
        }
    }

    public static void onStopLiveCallback(boolean z, String str) {
        String str2 = mGameObjectName;
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        if (!z && (str == null || str.isEmpty())) {
            str = new String("FaceBookManager, onStopLiveCallback, error: undefined error");
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "onStopLiveCallback, success: " + z + ", errorMsg: " + str);
        }
        UnityBridge.sendMessage(mGameObjectName, "OnStopLive", str);
    }

    public static void SetMicrophoneMute(boolean z) {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("SetMicrophoneMute", Boolean.class).invoke(cls, Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "SetMicrophoneMute, Throwable: " + th.toString());
            }
        }
    }

    public static FbEventData GetLiveEventData() {
        ShareFacebook shareFacebook = staticFacebook;
        if (shareFacebook != null) {
            return shareFacebook.GetLiveEventData();
        }
        return null;
    }

    public static String GetEventDataValue(String str) {
        String watchUrl;
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetEventDataValue, key: " + str);
        }
        if (str == null || str.isEmpty()) {
            return "";
        }
        ShareFacebook shareFacebook = staticFacebook;
        if (shareFacebook != null) {
            FbEventData GetLiveEventData = shareFacebook.GetLiveEventData();
            if (GetLiveEventData != null) {
                if (str.contentEquals("id")) {
                    watchUrl = GetLiveEventData.getId();
                } else if (str.contentEquals("title")) {
                    watchUrl = GetLiveEventData.getTitle();
                } else if (str.contentEquals("description")) {
                    watchUrl = GetLiveEventData.getDescription();
                } else if (str.contentEquals(EVENT_DATA_KEY_THUMBURI)) {
                    watchUrl = GetLiveEventData.getThumbUrl();
                } else if (str.contentEquals(EVENT_DATA_KEY_INGESTIONADDRESS)) {
                    watchUrl = GetLiveEventData.getIngestionAddress();
                } else if (str.contentEquals(EVENT_DATA_KEY_WATCHURI)) {
                    watchUrl = GetLiveEventData.getWatchUrl();
                } else {
                    if (!Utile.isDebug()) {
                        return "";
                    }
                    Utile.LogError(TAG, "GetEventDataValue, key: " + str + ", not defined");
                    return "";
                }
                return watchUrl;
            }
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "GetEventDataValue, key: " + str + ", current live event is null");
            return "";
        }
        if (!Utile.isDebug()) {
            return "";
        }
        Utile.LogError(TAG, "GetEventDataValue, key: " + str + ", shareFacebook is null");
        return "";
    }

    public static void setFPS(int i) {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("setFPS", Integer.class).invoke(cls, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "setFPS, Throwable: " + th.toString());
            }
        }
    }

    public static void setBitrate(int i) {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("setBitrate", Integer.class).invoke(cls, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "setBitrate, Throwable: " + th.toString());
            }
        }
    }

    public static void setIFrameInterval(int i) {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("setIFrameInterval", Integer.class).invoke(cls, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "setIFrameInterval, Throwable: " + th.toString());
            }
        }
    }

    public static void setScreenScale(float f) {
        try {
            Class<?> cls = Class.forName("com.moba.unityplugin.FacebookStreamManager");
            if (cls != null) {
                cls.getDeclaredMethod("setScreenScale", Float.class).invoke(cls, Float.valueOf(f));
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "setScreenScale, Throwable: " + th.toString());
            }
        }
    }

    public static void SetFacebookCallback(String str) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "SetFacebookCallback, gameObjectName: " + str);
            }
            mGameObjectName = str;
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "SetFacebookCallback, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.setGameObjectName(str);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SetFacebookCallback, error: " + th.toString());
            }
        }
    }

    public static String GetFaceBookValue(String str) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "GetFaceBookValue, key: " + str);
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetFaceBookValue, error: staticFacebook is null");
                }
                return "";
            }
            return shareFacebook.getValue(str);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetFaceBookValue, error: " + th.toString());
            }
            return "";
        }
    }

    public static void onActivityResult(int i, int i2, Intent intent) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "onActivityResult, requestCode: " + i + ", resultCode: " + i2);
            }
            CallbackManager callbackManager2 = callbackManager;
            if (callbackManager2 != null) {
                callbackManager2.onActivityResult(i, i2, intent);
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook != null) {
                shareFacebook.onActivityResult(i, i2, intent);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "onActivityResult, error: " + th.toString());
            }
        }
    }

    public static void FacebookLogin() {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "FacebookLogin");
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "FacebookLogin, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.login();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "FacebookLogin, error: " + th.toString());
            }
            ShareFacebook shareFacebook2 = staticFacebook;
            if (shareFacebook2 != null) {
                shareFacebook2.sendLoginFailed(th.toString());
            }
        }
    }

    public static void FacebookLogout() {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "FacebookLogout");
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "FacebookLogout, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.logout();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "FacebookLogout, error: " + th.toString());
            }
        }
    }

    public static void SetFacebookPicture(String str) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "SetFacebookPicture");
            }
            if (staticFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "FacebookLogout, error: staticFacebook is null");
                }
            } else {
                if (str == null || str.isEmpty()) {
                    return;
                }
                staticFacebook.setPicture(str);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SetFacebookPicture, error: " + th.toString());
            }
        }
    }

    public static void FacebookLike(String str, String str2, String str3) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "FacebookLike, title: " + str + ", content: " + str2 + ", url: " + str3);
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "FacebookLike, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.Like(str, str2, str3);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "FacebookLike, error: " + th.toString());
            }
        }
    }

    public static void SendGraphRequest(String str, String str2, HashMap<String, String> hashMap) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "SendGraphRequest, httpMethod: " + str + ", action: " + str2 + ", metaData: " + hashMap.toString());
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "SendGraphRequest, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.doGraphRequest(str, str2, hashMap);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SendGraphRequest, error: " + th.toString());
            }
        }
    }

    public static void SendGameRequest(HashMap<String, String> hashMap) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "SendGameRequest, metaData: " + hashMap.toString());
            }
            if (staticFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "SendGameRequest, error: staticFacebook is null");
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                staticFacebook.sendGameRequest(jSONObject);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SendGameRequest, error: " + th.toString());
            }
        }
    }

    public static void InviteFriends(String str, String str2) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "InviteFriends, appLinkUrl: " + str + ", previewImageUrl: " + str2);
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "InviteFriends, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.Invite(str, str2);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "InviteFriends, error: " + th.toString());
            }
        }
    }

    public static void InviteFriendsWithPromotionDetails(String str, String str2, String str3, String str4) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "InviteFriendsWithPromotionDetails, appLinkUrl: " + str + ", previewImageUrl: " + str2 + ", promotionText: " + str3 + ", promotionCode: " + str4);
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "InviteFriendsWithPromotionDetails, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.Invite(str, str2, str3, str4);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "InviteFriendsWithPromotionDetails, error: " + th.toString());
            }
        }
    }

    public static void AskHelp(String str, String str2) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "AskHelp, appLinkUrl: " + str + ", previewImageUrl: " + str2);
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "AskHelp, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.AskHelp(str, str2);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "AskHelp, error: " + th.toString());
            }
        }
    }

    public static void Share(HashMap<String, String> hashMap) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "Share, shareParams: " + hashMap.toString());
            }
            if (staticFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "Share, error: staticFacebook is null");
                    return;
                }
                return;
            }
            String str = null;
            Uri uri = null;
            for (String str2 : hashMap.keySet()) {
                String valueOf = String.valueOf(hashMap.get(str2));
                if (str2.contains("url")) {
                    uri = Uri.fromFile(new File(valueOf));
                }
                if (str2.contains("shareType")) {
                    str = valueOf;
                }
            }
            if (str.contains(SHARE_TYPE_VIDEO)) {
                ShareMediaContent build = new ShareMediaContent.Builder().addMedium(new ShareVideo.Builder().setLocalUrl(uri).build()).build();
                ShareDialog shareDialog = new ShareDialog(m_activity);
                if (callbackManager == null) {
                    callbackManager = CallbackManager.Factory.create();
                }
                shareDialog.registerCallback(callbackManager, new FacebookCallback<Sharer.Result>() { // from class: com.moba.unityplugin.FacebookManager.1
                    @Override // com.facebook.FacebookCallback
                    public void onCancel() {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(FacebookManager.TAG, "debugbri, facebookshare onCancel: ");
                        }
                    }

                    @Override // com.facebook.FacebookCallback
                    public void onError(FacebookException facebookException) {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(FacebookManager.TAG, "debugbri, facebookshare onError: " + facebookException.toString());
                        }
                    }

                    @Override // com.facebook.FacebookCallback
                    public void onSuccess(Sharer.Result result) {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(FacebookManager.TAG, "debugbri, facebookshare onSuccess: " + result.toString());
                        }
                    }
                });
                shareDialog.show(build);
                return;
            }
            staticFacebook.share(hashMap);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "Share, error: " + th.toString());
            }
        }
    }

    public static void LogEvent(HashMap<String, String> hashMap) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "LogEvent, eventParams: " + hashMap.toString());
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "LogEvent, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.logEvent(hashMap);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "LogEvent, error: " + th.toString());
            }
        }
    }

    public static void SendToMessage(HashMap<String, String> hashMap) {
        try {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "SendToMessage, messageParams: " + hashMap.toString());
            }
            ShareFacebook shareFacebook = staticFacebook;
            if (shareFacebook == null) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "SendToMessage, error: staticFacebook is null");
                    return;
                }
                return;
            }
            shareFacebook.SendToMessage(hashMap);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SendToMessage, error: " + th.toString());
            }
        }
    }
}
