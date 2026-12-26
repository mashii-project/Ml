package com.moonton.Accountkit;

import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.unity3d.player.UnityPlayer;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes2.dex */
public class KitUnityJavaScriptNative {
    private KitWebDialog m_kKitWebDialog;

    public KitUnityJavaScriptNative(KitWebDialog kitWebDialog) {
        this.m_kKitWebDialog = null;
        this.m_kKitWebDialog = kitWebDialog;
    }

    @JavascriptInterface
    public void OnClose() {
        KitWebDialog kitWebDialog = this.m_kKitWebDialog;
        if (kitWebDialog != null) {
            UnityPlayer.UnitySendMessage(kitWebDialog.GetGameObjectName(), "OnReceivedMessage", "UnityNative://OnClose");
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moonton.Accountkit.KitUnityJavaScriptNative.1
                @Override // java.lang.Runnable
                public void run() {
                    KitUnityJavaScriptNative.this.m_kKitWebDialog.ReleaseResources();
                    KitUnityJavaScriptNative.this.m_kKitWebDialog.dismiss();
                    KitUnityJavaScriptNative.this.m_kKitWebDialog = null;
                }
            });
        }
    }

    @JavascriptInterface
    public void OpenWeb(String str) {
        if (this.m_kKitWebDialog != null) {
            this.m_kKitWebDialog.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @JavascriptInterface
    public String GetNativeLanguage() {
        KitWebDialog kitWebDialog = this.m_kKitWebDialog;
        return kitWebDialog != null ? kitWebDialog.GetNativeLanguage() : "";
    }

    public void SendErrorMessageToUnity(String str) {
        UnityPlayer.UnitySendMessage(this.m_kKitWebDialog.GetGameObjectName(), "OnReceivedError", str);
    }

    @JavascriptInterface
    public void OnPageResult(String str, String str2) {
        if (this.m_kKitWebDialog != null) {
            try {
                JSONObject jSONObject = (JSONObject) new JSONTokener(str2).nextValue();
                String string = jSONObject.has("pagename") ? jSONObject.getString("pagename") : "";
                String string2 = jSONObject.has("resultcode") ? jSONObject.getString("resultcode") : "";
                String string3 = jSONObject.has("userid") ? jSONObject.getString("userid") : "";
                String string4 = jSONObject.has("usersession") ? jSONObject.getString("usersession") : "";
                String string5 = jSONObject.has("username") ? jSONObject.getString("username") : "";
                if (jSONObject.has("otherparameters")) {
                    string5 = jSONObject.getString("otherparameters");
                }
                UnityPlayer.UnitySendMessage(this.m_kKitWebDialog.GetGameObjectName(), "OnReceivedMessage", "UnityNative://OnPageResult?pagename=" + string + "&resultcode=" + string2 + "&userid=" + string3 + "&usersession=" + string4 + "&username=" + string5);
                OnClose();
            } catch (Throwable th) {
                Log.e(EntryPoint.TAG, th.toString());
                SendErrorMessageToUnity(th.toString());
            }
        }
    }
}
