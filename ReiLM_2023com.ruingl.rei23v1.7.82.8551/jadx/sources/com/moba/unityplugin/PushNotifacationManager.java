package com.moba.unityplugin;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class PushNotifacationManager {
    static final String TAG = "PushNotifacationManager";

    /* loaded from: classes2.dex */
    public interface ImageResult {
        void OnImageResult(Bitmap bitmap);
    }

    public static void InitPushManager(Activity activity) {
        PushNotification.getInstance().init(activity);
    }

    public static void InitRemote(String str, String str2) {
        MyPushNotificationInterface.InitRemote(str, str2);
    }

    public static void AddPush(HashMap<String, String> hashMap) {
        PushNotification.getInstance().createPushNotifacation(hashMap);
    }

    public static void RemovePush(String str) {
        PushNotification.getInstance().removePushNotifacation(str);
    }

    public static void RemoveAllPush() {
        PushNotification.getInstance().removeAllNotifacation();
    }

    public static void RemoveVeryclosedNotifacation(int i) {
        PushNotification.getInstance().removeTimecloseNotifacation(i);
    }

    public static String GetLaunchNotification() {
        String launchNotification = PushNotification.getInstance().getLaunchNotification();
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetLaunchNotification: " + launchNotification);
        }
        return launchNotification;
    }

    public static String GetLaunchExtras() {
        String launchExtras = PushNotification.getInstance().getLaunchExtras();
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetLaunchExtras: " + launchExtras);
        }
        return launchExtras;
    }

    public static String GetInstanceIdToken() {
        String token = MyInstanceIdInterface.getToken();
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetInstanceIdToken: " + token);
        }
        return token;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void GetImage(String str, String str2, ImageResult imageResult) {
        Bitmap decodeStream;
        if (str != null) {
            try {
                try {
                } catch (Exception e) {
                    if (Utile.isDebug()) {
                        Utile.LogDebug(TAG, "ERROR GetImage:local_pic_url=" + str + "|url=" + str2);
                        e.printStackTrace();
                    }
                }
                if (!str.isEmpty()) {
                    decodeStream = BitmapFactory.decodeStream(new FileInputStream(new File(str)));
                    if (decodeStream != null) {
                        if (imageResult != null) {
                            imageResult.OnImageResult(decodeStream);
                            return;
                        }
                        return;
                    }
                }
            } finally {
                getImageFromURL(str2, imageResult);
            }
        }
        decodeStream = null;
        if (decodeStream != null) {
        }
    }

    private static void getImageFromURL(final String str, final ImageResult imageResult) {
        new Thread(new Runnable() { // from class: com.moba.unityplugin.PushNotifacationManager.1
            Bitmap shareBitmap;

            /* JADX WARN: Not initialized variable reg: 3, insn: 0x0098: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:30:0x0098 */
            /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                HttpURLConnection httpURLConnection;
                IOException e;
                ImageResult imageResult2;
                HttpURLConnection httpURLConnection2;
                ImageResult imageResult3;
                HttpURLConnection httpURLConnection3 = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                        try {
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.setConnectTimeout(5000);
                            httpURLConnection.setReadTimeout(5000);
                            if (httpURLConnection.getResponseCode() == 200) {
                                this.shareBitmap = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                            } else if (Utile.isDebug()) {
                                Utile.LogDebug(PushNotifacationManager.TAG, "ERROR GetImageFromUrl:url=" + str + "|responseCode=" + httpURLConnection.getResponseCode());
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            imageResult3 = imageResult;
                            if (imageResult3 == null) {
                                return;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            if (Utile.isDebug()) {
                                Utile.LogDebug(PushNotifacationManager.TAG, "ERROR GetImageFromUrl:url=" + str);
                                e.printStackTrace();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            imageResult3 = imageResult;
                            if (imageResult3 == null) {
                                return;
                            }
                            imageResult3.OnImageResult(this.shareBitmap);
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection3 = httpURLConnection2;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                        imageResult2 = imageResult;
                        if (imageResult2 != null) {
                            imageResult2.OnImageResult(this.shareBitmap);
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    httpURLConnection = null;
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection3 != null) {
                    }
                    imageResult2 = imageResult;
                    if (imageResult2 != null) {
                    }
                    throw th;
                }
                imageResult3.OnImageResult(this.shareBitmap);
            }
        }).start();
    }
}
