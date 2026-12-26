package com.muf.sdk;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.AdjustConfig;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.aihelp.config.ConversationConfig;
import net.aihelp.config.FaqConfig;
import net.aihelp.config.OperationConfig;
import net.aihelp.config.UserConfig;
import net.aihelp.config.enums.ConversationIntent;
import net.aihelp.config.enums.ShowConversationMoment;
import net.aihelp.init.AIHelpSupport;
import net.aihelp.ui.listener.OnAIHelpInitializedCallback;
import net.aihelp.ui.listener.OnSpecificFormSubmittedCallback;
import net.aihelp.ui.listener.OnSpecificUrlClickedCallback;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ElvaServiceHelper {
    private static final String TAG = "ElvaServiceHelper";
    private static String mGameObjectName = null;
    private static boolean sandbox = false;

    public static void registerDeviceToken(String str, boolean z) {
    }

    public static void setAppId(String str) {
    }

    public static void setEvaluateStar(int i) {
    }

    public static void setHostActivity(Activity activity) {
    }

    public static void setName(String str) {
    }

    public static void showConversation(String str, int i) {
    }

    public static void showConversation(String str, int i, HashMap hashMap) {
    }

    public static void showFAQSection(String str) {
    }

    public static void showFAQSection(String str, HashMap hashMap) {
    }

    public static void useDevice() {
    }

    public static String getSDKVersion() {
        String str;
        try {
            str = AIHelpSupport.getSDKVersion();
        } catch (Throwable th) {
            Log.e(TAG, "getSDKVersion, Throwable: " + th.toString());
            str = "";
        }
        return str == null ? "" : str;
    }

    public static void init(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "init, parameters is null or Empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            sandbox = jSONObject.optBoolean(AdjustConfig.ENVIRONMENT_SANDBOX);
            String optString = jSONObject.optString("app_secret");
            String optString2 = jSONObject.optString("domain2");
            String optString3 = jSONObject.optString("appid_android");
            String optString4 = jSONObject.optString("language");
            String optString5 = jSONObject.optString("gameObjectName");
            if (TextUtils.isEmpty(optString)) {
                if (sandbox) {
                    Log.e(TAG, "init, app_secret is null or Empty");
                }
            } else if (TextUtils.isEmpty(optString2)) {
                if (sandbox) {
                    Log.e(TAG, "init, domain2 is null or Empty");
                }
            } else {
                if (TextUtils.isEmpty(optString3)) {
                    if (sandbox) {
                        Log.e(TAG, "init, appid_android is null or Empty");
                        return;
                    }
                    return;
                }
                internalInit(activity, optString5, optString, optString2, optString3, optString4);
            }
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "init, Throwable: " + th.toString());
            }
        }
    }

    public static void updateUserInfo(String str, String str2, String str3, HashMap hashMap) {
        try {
            JSONObject jSONObject = new JSONObject(hashMap);
            Iterator it = hashMap.entrySet().iterator();
            String str4 = "";
            while (true) {
                try {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str5 = (String) entry.getKey();
                    String str6 = (String) entry.getValue();
                    if (str5.equals("custom-tag-game")) {
                        str4 = str6;
                        break;
                    }
                } catch (Throwable th) {
                    if (sandbox) {
                        Log.e(TAG, "updateUserInfo, custom-tag-game, Throwable: " + th.toString());
                    }
                }
            }
            updateUserInfo(str, str2, str3, str4, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void updateUserInfo(String str, String str2, String str3, String str4, String str5) {
        try {
            UserConfig.Builder builder = new UserConfig.Builder();
            if (!TextUtils.isEmpty(str)) {
                builder.setUserId(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                builder.setUserName(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                builder.setServerId(str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                builder.setUserTags(str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                builder.setCustomData(str5);
            }
            AIHelpSupport.updateUserInfo(builder.build());
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "updateUserInfo, Throwable: " + th.toString());
            }
        }
    }

    public static void showElvaChatServiceFrom2dx(String str, String str2, String str3, String str4, int i, String str5) {
        updateUserInfo(str3, str2, new StringBuilder(String.valueOf(i)).toString(), null);
        try {
            AIHelpSupport.showConversation();
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "showElvaChatServiceFrom2dx, Throwable: " + th.toString());
            }
        }
    }

    public static void showElvaChatServiceFrom2dx(String str, String str2, String str3, String str4, int i, String str5, HashMap hashMap) {
        updateUserInfo(str3, str2, new StringBuilder(String.valueOf(i)).toString(), hashMap);
        try {
            AIHelpSupport.showConversation();
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "showElvaChatServiceFrom2dx, Throwable: " + th.toString());
            }
        }
    }

    public static void showElvaChatServiceOPFrom2dx(String str, String str2, String str3, String str4, int i, String str5, HashMap<String, Object> hashMap) {
        showElvaChatServiceOPFrom2dx(str, str2, str3, str4, i, str5, hashMap, Integer.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054 A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:8:0x003f, B:10:0x0054, B:11:0x0057), top: B:7:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void showElvaChatServiceOPFrom2dx(String str, String str2, String str3, String str4, int i, String str5, HashMap<String, Object> hashMap, int i2) {
        String str6;
        updateUserInfo(str3, str2, new StringBuilder(String.valueOf(i)).toString(), hashMap);
        try {
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "showElvaChatServiceOPFrom2dx, anotherWelcomeText, Throwable: " + th.toString());
            }
        }
        try {
            if (hashMap.containsKey("anotherWelcomeText")) {
                str6 = hashMap.get("anotherWelcomeText").toString();
                OperationConfig.Builder builder = new OperationConfig.Builder();
                ConversationConfig.Builder builder2 = new ConversationConfig.Builder();
                builder2.setConversationIntent(ConversationIntent.BOT_SUPPORT);
                if (!TextUtils.isEmpty(str6)) {
                    builder2.setStoryNode(str6);
                }
                builder.setSelectIndex(i2).setConversationConfig(builder2.build());
                AIHelpSupport.showOperation(builder.build());
                return;
            }
            OperationConfig.Builder builder3 = new OperationConfig.Builder();
            ConversationConfig.Builder builder22 = new ConversationConfig.Builder();
            builder22.setConversationIntent(ConversationIntent.BOT_SUPPORT);
            if (!TextUtils.isEmpty(str6)) {
            }
            builder3.setSelectIndex(i2).setConversationConfig(builder22.build());
            AIHelpSupport.showOperation(builder3.build());
            return;
        } catch (Throwable th2) {
            if (sandbox) {
                Log.e(TAG, "showElvaChatServiceOPFrom2dx, Throwable: " + th2.toString());
                return;
            }
            return;
        }
        str6 = "";
    }

    public static void setElvaCallback(String str) {
        mGameObjectName = str;
    }

    public static void setAllowUpload() {
        try {
            AIHelpSupport.setOnSpecificFormSubmittedCallback(new OnSpecificFormSubmittedCallback() { // from class: com.muf.sdk.ElvaServiceHelper.1
                @Override // net.aihelp.ui.listener.OnSpecificFormSubmittedCallback
                public void onFormSubmitted() {
                    if (TextUtils.isEmpty(ElvaServiceHelper.mGameObjectName)) {
                        return;
                    }
                    ElvaServiceHelper.SendUnityMessage(ElvaServiceHelper.mGameObjectName, "ElvaCallback", "");
                }
            });
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "setAllowUpload, Throwable: " + th.toString());
            }
        }
    }

    public static void showFAQ(String str) {
        try {
            AIHelpSupport.showSingleFAQ(str);
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "showFAQ, Throwable: " + th.toString());
            }
        }
    }

    public static void showFAQ(String str, HashMap hashMap) {
        updateUserInfo(null, null, null, hashMap);
        showFAQ(str);
    }

    public static void showFAQList() {
        try {
            FaqConfig.Builder builder = new FaqConfig.Builder();
            builder.setShowConversationMoment(ShowConversationMoment.AFTER_MARKING_UNHELPFUL);
            AIHelpSupport.showAllFAQSections(builder.build());
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "showFAQList, Throwable: " + th.toString());
            }
        }
    }

    public static void showFAQList(HashMap hashMap) {
        updateUserInfo(null, null, null, hashMap);
        showFAQList();
    }

    public static void setUserId(String str) {
        updateUserInfo(str, null, null, null);
    }

    public static void setUserName(String str) {
        updateUserInfo(null, str, null, null);
    }

    public static void setServerId(int i) {
        updateUserInfo(null, null, new StringBuilder(String.valueOf(i)).toString(), null);
    }

    public static void setSDKLanguage(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            AIHelpSupport.updateSDKLanguage(str);
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "setSDKLanguage, Throwable: " + th.toString());
            }
        }
    }

    public static void internalInit(Activity activity, String str, String str2, String str3, String str4) {
        internalInit(activity, str4, str, str2, str3, "");
    }

    private static void internalInit(final Activity activity, final String str, String str2, String str3, String str4, String str5) {
        try {
            if (TextUtils.isEmpty(str5)) {
                AIHelpSupport.init(activity, str2, str3, str4);
            } else {
                AIHelpSupport.init(activity, str2, str3, str4, str5);
            }
            AIHelpSupport.setOnAIHelpInitializedCallback(new OnAIHelpInitializedCallback() { // from class: com.muf.sdk.ElvaServiceHelper.2
                @Override // net.aihelp.ui.listener.OnAIHelpInitializedCallback
                public void onAIHelpInitialized() {
                    ElvaServiceHelper.SendUnityMessage(str, "OnInitSuccess", "");
                }
            });
            AIHelpSupport.setOnSpecificUrlClickedCallback(new OnSpecificUrlClickedCallback() { // from class: com.muf.sdk.ElvaServiceHelper.3
                @Override // net.aihelp.ui.listener.OnSpecificUrlClickedCallback
                public void onSpecificUrlClicked(String str6) {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str6)));
                }
            });
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "internalInit, Throwable: " + th.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void SendUnityMessage(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (str3 == null) {
            str3 = "";
        }
        try {
            Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
            Method declaredMethod = cls.getDeclaredMethod("UnitySendMessage", String.class, String.class, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(cls, str, str2, str3);
        } catch (Throwable th) {
            if (sandbox) {
                Log.e(TAG, "SendUnityMessage, Throwable: " + th.toString());
            }
        }
    }
}
