package com.moba.unityplugin;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import com.bytedance.librarian.c;
import com.facebook.internal.ServerProtocol;
import com.just.agentweb.DefaultWebClient;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class InetAddressChecker {
    private static final String TAG = "InetAddressChecker";
    private String mAddress;
    private Context mContext;
    private int mTimeout;
    private InetAddress mInetAddress = null;
    private Thread mThread = null;
    private String mGameObjectName = "";
    private String mGameObjectMethodName = "";
    private InetAddressCheckerCallback mInetAddressCheckerCallback = null;

    /* loaded from: classes2.dex */
    public interface InetAddressCheckerCallback {
        void onNotify(boolean z);
    }

    public InetAddressChecker(Context context, String str, int i) {
        this.mContext = null;
        this.mAddress = "";
        this.mTimeout = 3000;
        this.mContext = context;
        this.mAddress = str;
        this.mTimeout = i;
        if (i > 4500) {
            this.mTimeout = 4500;
        }
    }

    public void SetUnityGameObjectName(String str) {
        this.mGameObjectName = str;
    }

    public void SetUnityGameObjectMethodName(String str) {
        this.mGameObjectMethodName = str;
    }

    public void SetJavaCallback(InetAddressCheckerCallback inetAddressCheckerCallback) {
        if (inetAddressCheckerCallback != null) {
            this.mInetAddressCheckerCallback = inetAddressCheckerCallback;
        }
    }

    public void check() {
        String str = this.mAddress;
        if (str == null || str.isEmpty() || this.mThread != null) {
            return;
        }
        Thread thread = new Thread() { // from class: com.moba.unityplugin.InetAddressChecker.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable th) {
                    if (Utile.isDebug()) {
                        Utile.LogWarn(InetAddressChecker.TAG, "check, setThreadPriority Throwable: " + th.toString());
                    }
                }
                try {
                    InetAddressChecker inetAddressChecker = InetAddressChecker.this;
                    inetAddressChecker.mInetAddress = InetAddress.getByName(inetAddressChecker.mAddress.replace(DefaultWebClient.HTTP_SCHEME, "").replace("https://", "").replace(c.a.SEPARATOR, ""));
                    String str2 = InetAddressChecker.this.mInetAddress.getHostName() + "(" + InetAddressChecker.this.mInetAddress.getHostAddress() + ")";
                    boolean isReachable = InetAddressChecker.this.mInetAddress.isReachable(InetAddressChecker.this.mTimeout / 2);
                    if (!isReachable) {
                        isReachable = InetAddressChecker.this.isOnline();
                    }
                    if (isReachable) {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(InetAddressChecker.TAG, "check: " + str2 + ", Reachable: " + isReachable);
                        }
                    } else if (Utile.isDebug()) {
                        Utile.LogWarn(InetAddressChecker.TAG, "check: " + str2 + ", Reachable: " + isReachable);
                    }
                    InetAddressChecker.this.OnCheckResult(true, "", isReachable);
                } catch (Throwable th2) {
                    if (Utile.isDebug()) {
                        Utile.LogError(InetAddressChecker.TAG, "check, address: " + InetAddressChecker.this.mAddress + ", Throwable: " + th2.toString());
                    }
                    InetAddressChecker.this.OnCheckResult(false, th2.toString(), false);
                }
                InetAddressChecker.this.mThread = null;
            }
        };
        this.mThread = thread;
        thread.setName(TAG);
        this.mThread.start();
    }

    boolean isOnline() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            try {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.mAddress).openConnection();
                    httpURLConnection.setConnectTimeout(this.mTimeout / 2);
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    if (Utile.isDebug()) {
                        Utile.LogDebug(TAG, "isOnline, address: " + this.mAddress + ", responseCode: " + responseCode);
                    }
                    if (responseCode == 200) {
                        httpURLConnection.disconnect();
                        return true;
                    }
                    httpURLConnection.disconnect();
                    return false;
                } catch (IOException e) {
                    if (!Utile.isDebug()) {
                        return false;
                    }
                    Utile.LogError(TAG, "isOnline, address: " + this.mAddress + ", error: " + e.toString());
                    return false;
                }
            } catch (MalformedURLException e2) {
                if (!Utile.isDebug()) {
                    return false;
                }
                Utile.LogError(TAG, "isOnline, address: " + this.mAddress + ", error: " + e2.toString());
                return false;
            } catch (Throwable th) {
                if (!Utile.isDebug()) {
                    return false;
                }
                Utile.LogError(TAG, "isOnline, address: " + this.mAddress + ", error: " + th.toString());
                return false;
            }
        } catch (Throwable th2) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogError(TAG, "isOnline, address: " + this.mAddress + ", Throwable: " + th2.toString());
            return false;
        }
    }

    void OnCheckResult(boolean z, String str, boolean z2) {
        String str2;
        String str3;
        HashMap hashMap = new HashMap();
        InetAddress inetAddress = this.mInetAddress;
        if (inetAddress != null) {
            try {
                hashMap.put("hostAddress", inetAddress.getHostAddress());
                hashMap.put("hostName", this.mInetAddress.getHostName());
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "OnCheckResult, address: " + this.mAddress + ", ad, Throwable: " + th.toString());
                }
            }
        }
        InetAddressCheckerCallback inetAddressCheckerCallback = this.mInetAddressCheckerCallback;
        if (inetAddressCheckerCallback != null) {
            inetAddressCheckerCallback.onNotify(z2);
            this.mInetAddressCheckerCallback = null;
            return;
        }
        String str4 = ServerProtocol.DIALOG_RETURN_SCOPES_TRUE;
        try {
            hashMap.put("result", z ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
            hashMap.put("errorMsg", str);
            if (!z2) {
                str4 = "false";
            }
            hashMap.put("isReachable", str4);
        } catch (Throwable th2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "OnCheckResult, address: " + this.mAddress + ", result, Throwable: " + th2.toString());
            }
        }
        try {
            str2 = new JSONObject(hashMap).toString();
        } catch (Throwable th3) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "OnCheckResult, address: " + this.mAddress + ", json, Throwable: " + th3.toString());
            }
            str2 = "";
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "OnCheckResult, address: " + this.mAddress + ", msg: " + str2);
        }
        String str5 = this.mGameObjectName;
        if (str5 == null || str5.isEmpty() || (str3 = this.mGameObjectMethodName) == null || str3.isEmpty()) {
            return;
        }
        UnityBridge.sendMessage(this.mGameObjectName, this.mGameObjectMethodName, str2);
    }
}
