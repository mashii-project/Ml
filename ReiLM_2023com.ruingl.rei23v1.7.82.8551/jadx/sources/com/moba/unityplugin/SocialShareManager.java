package com.moba.unityplugin;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SocialShareManager {
    private static final String TAG = "SocialShareManager";
    private static Context mContext = null;
    private static boolean mDebug = false;
    private static String mGameObjectName;
    private static SocialShare mSocialShare;

    public static void SetDebug(boolean z) {
        mDebug = z;
        SocialShare.SetDebug(z);
    }

    public static void SetCallback(String str) {
        mGameObjectName = str;
    }

    public static void Init(Context context) {
        mContext = context;
    }

    public static void Setup() {
        Context context = mContext;
        if (context == null) {
            if (mDebug) {
                Log.e(TAG, "Setup, context is null");
            }
        } else if (mSocialShare == null) {
            mSocialShare = SocialShare.getInstance(context);
        }
    }

    public static void ShareText(String str, String str2, String str3) {
        SocialShare socialShare = mSocialShare;
        if (socialShare == null) {
            if (mDebug) {
                Log.e(TAG, "shareText, mSocialShare is null");
                return;
            }
            return;
        }
        socialShare.shareText(str, str2, str3);
    }

    public static void ShareSingleImage(String str, String str2, String str3, String str4) {
        SocialShare socialShare = mSocialShare;
        if (socialShare == null) {
            if (mDebug) {
                Log.e(TAG, "ShareSingleImage, mSocialShare is null");
                return;
            }
            return;
        }
        socialShare.shareSingleImage(str, str2, str3, str4);
    }

    public static void ShareMultipleImage(String str, String str2, String str3, Map<String, Object> map) {
        String[] split;
        if (mSocialShare == null) {
            if (mDebug) {
                Log.e(TAG, "shareMultipleImage, mSocialShare is null");
                return;
            }
            return;
        }
        ArrayList arrayList = null;
        if (map != null) {
            try {
                String str4 = (String) map.get("ImagePaths");
                if (str4 != null && !str4.isEmpty() && (split = str4.split(";")) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str5 : split) {
                        try {
                            if (str5 != null && !str5.isEmpty()) {
                                arrayList2.add(str5);
                            }
                        } catch (Throwable th) {
                            th = th;
                            arrayList = arrayList2;
                            if (mDebug) {
                                Log.e(TAG, "shareMultipleImage, error: " + th.toString());
                            }
                            mSocialShare.shareMultipleImage(str, str2, str3, arrayList);
                        }
                    }
                    arrayList = arrayList2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        mSocialShare.shareMultipleImage(str, str2, str3, arrayList);
    }

    public static void ShareVideo(String str, String str2, String str3, String str4) {
        SocialShare socialShare = mSocialShare;
        if (socialShare == null) {
            if (mDebug) {
                Log.e(TAG, "ShareVideo, mSocialShare is null");
                return;
            }
            return;
        }
        socialShare.shareVideo(str, str2, str3, str4);
    }

    public static void onActivityResult(int i, int i2, Intent intent) {
        if (mDebug) {
            Log.d(TAG, "onActivityResult, requestCode: " + i + ", resultCode: " + i2 + ", data: " + intent);
        }
        SocialShare socialShare = mSocialShare;
        if (socialShare != null) {
            socialShare.onActivityResult(i, i2, intent);
        }
        String str = mGameObjectName;
        if (str == null || str.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("requestCode", Integer.valueOf(i));
        hashMap.put("resultCode", Integer.valueOf(i2));
        String str2 = "";
        if (intent != null) {
            hashMap.put("data", intent.toString());
        } else {
            hashMap.put("data", "");
        }
        try {
            str2 = new JSONObject(hashMap).toString();
        } catch (Throwable th) {
            if (mDebug) {
                Log.e(TAG, "onActivityResult, error: " + th.toString());
            }
        }
        if (mDebug) {
            Log.w(TAG, "onActivityResult, msg: " + str2);
        }
        UnityBridge.sendMessage(mGameObjectName, "OnShareResult", str2);
    }
}
