package com.moba.unityplugin;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes2.dex */
public final class ANRHandler {
    private static final String ACTION_ANR = "android.intent.action.ANR";
    private static final String TAG = "ANRHandler";
    private static ANRHandler mInstance;
    private boolean mDebug = false;
    private HandleCallback mHandleCallback = null;
    private boolean mIsInstalled = false;
    private int mPid = 0;
    private Thread mThread = null;
    private Context mContext = null;
    private MyANRReceiver mMyANRReceiver = null;

    /* loaded from: classes2.dex */
    public interface HandleCallback {
        void onNotify();
    }

    public static ANRHandler getInstance() {
        if (mInstance == null) {
            synchronized (ANRHandler.class) {
                if (mInstance == null) {
                    mInstance = new ANRHandler();
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class MyANRReceiver extends BroadcastReceiver {
        private static final String TAG = "MyANRReceiver";
        private ReceiveCallback mReceiveCallback = null;

        /* loaded from: classes2.dex */
        public interface ReceiveCallback {
            void onNotify(Context context, Intent intent);
        }

        public void setCallback(ReceiveCallback receiveCallback) {
            this.mReceiveCallback = receiveCallback;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if (intent.getAction().equals(ANRHandler.ACTION_ANR)) {
                    try {
                        if (Utile.isDebug()) {
                            Utile.LogWarn(TAG, "onReceive, intent: " + intent.toString());
                        }
                    } catch (Throwable unused) {
                    }
                    ReceiveCallback receiveCallback = this.mReceiveCallback;
                    if (receiveCallback != null) {
                        receiveCallback.onNotify(context, intent);
                    }
                }
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogWarn(TAG, "onReceive, Throwable: " + th.toString());
                }
            }
        }
    }

    private ANRHandler() {
    }

    public void setDebug(boolean z) {
        if (z) {
            Log.d(TAG, "setDebug: true, pid: " + Process.myPid() + ", thread: " + Thread.currentThread().toString() + ", tid: " + Thread.currentThread().getId());
        }
        this.mDebug = z;
    }

    public void setCallback(HandleCallback handleCallback) {
        this.mHandleCallback = handleCallback;
    }

    public void install(Context context) {
        if (this.mIsInstalled) {
            if (this.mDebug) {
                Log.w(TAG, "install, pid: " + this.mPid + ", thread: " + this.mThread.toString() + ", tid: " + this.mThread.getId() + ", context: " + this.mContext + ", is installed");
                return;
            }
            return;
        }
        this.mPid = Process.myPid();
        this.mThread = Thread.currentThread();
        this.mContext = context;
        MyANRReceiver myANRReceiver = new MyANRReceiver();
        this.mMyANRReceiver = myANRReceiver;
        myANRReceiver.setCallback(new MyANRReceiver.ReceiveCallback() { // from class: com.moba.unityplugin.ANRHandler.1
            @Override // com.moba.unityplugin.ANRHandler.MyANRReceiver.ReceiveCallback
            public void onNotify(Context context2, Intent intent) {
                try {
                    Log.e(ANRHandler.TAG, "Error, pid: " + ANRHandler.this.mPid + ", thread: " + ANRHandler.this.mThread.toString() + ", tid: " + ANRHandler.this.mThread.getId() + ", context: " + ANRHandler.this.mContext + ", catch ANR: " + intent.toString());
                } catch (Throwable unused) {
                }
                if (FabricManager.useGPM()) {
                    return;
                }
                ANRHandler.this.handleANR(context2, intent);
            }
        });
        this.mContext.registerReceiver(this.mMyANRReceiver, new IntentFilter(ACTION_ANR));
        this.mIsInstalled = true;
        if (this.mDebug) {
            Log.d(TAG, "install, pid: " + this.mPid + ", thread: " + this.mThread.toString() + ", tid: " + this.mThread.getId() + ", context: " + this.mContext);
        }
    }

    public void uninstall() {
        if (!this.mIsInstalled) {
            if (this.mDebug) {
                Log.w(TAG, "uninstall, pid: " + Process.myPid() + ", thread: " + Thread.currentThread().toString() + ", tid: " + Thread.currentThread().getId() + ", not installed");
                return;
            }
            return;
        }
        MyANRReceiver myANRReceiver = this.mMyANRReceiver;
        if (myANRReceiver != null) {
            this.mContext.unregisterReceiver(myANRReceiver);
            this.mMyANRReceiver = null;
        }
        this.mIsInstalled = false;
        if (this.mDebug) {
            Log.d(TAG, "uninstall, pid: " + this.mPid + ", thread: " + this.mThread.toString() + ", tid: " + this.mThread.getId() + ", context: " + this.mContext);
        }
    }

    public String getANRInfo(boolean z) {
        String readFromCacheFile = Utile.readFromCacheFile(this.mContext, "ML-ANR.temp", z);
        if (readFromCacheFile == null) {
            readFromCacheFile = "";
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "getANRInfo, is installed: " + this.mIsInstalled + "\n" + readFromCacheFile);
        }
        return readFromCacheFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleANR(final Context context, final Intent intent) {
        if (this.mIsInstalled) {
            try {
                new Thread(new Runnable() { // from class: com.moba.unityplugin.ANRHandler.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            if (ANRHandler.this.mDebug) {
                                Log.w(ANRHandler.TAG, "handleANR, setThreadPriority Throwable: " + th.toString());
                            }
                        }
                        try {
                            ANRHandler.this.saveANR(context, intent);
                            try {
                                Thread.sleep(10000L);
                                if (ANRHandler.this.mDebug) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("handleANR, Thread is still running after Thread.sleep: ");
                                    double d = 10000L;
                                    Double.isNaN(d);
                                    sb.append(d / 1000.0d);
                                    sb.append(" seconds");
                                    Log.d(ANRHandler.TAG, sb.toString());
                                }
                                String readFromCacheFile = Utile.readFromCacheFile(ANRHandler.this.mContext, "ML-ANR.temp", false);
                                if (readFromCacheFile != null && !readFromCacheFile.isEmpty()) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("handleANR, Thread is still running after Thread.sleep: ");
                                    double d2 = 10000L;
                                    Double.isNaN(d2);
                                    sb2.append(d2 / 1000.0d);
                                    sb2.append(" seconds\n");
                                    sb2.append(readFromCacheFile);
                                    String sb3 = sb2.toString();
                                    String replace = "ML-ANR.temp".replace(".temp", "_Last.temp");
                                    if (ANRHandler.this.mDebug) {
                                        replace = replace.replace(".temp", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + ".temp");
                                    }
                                    Utile.saveToCacheFile(ANRHandler.this.mContext, sb3, replace);
                                    Utile.DeleteFile(new File(Utile.GetCacheDir(ANRHandler.this.mContext, "ML-Logcats"), "ML-ANR.temp"));
                                }
                            } catch (Throwable th2) {
                                if (ANRHandler.this.mDebug) {
                                    Log.e(ANRHandler.TAG, "handleANR, Thread.sleep Throwable: " + th2.toString());
                                }
                            }
                        } catch (Throwable th3) {
                            if (ANRHandler.this.mDebug) {
                                Log.e(ANRHandler.TAG, "handleANR, saveANR Throwable: " + th3.toString());
                            }
                        }
                        if (!ANRHandler.this.mIsInstalled || ANRHandler.this.mHandleCallback == null) {
                            return;
                        }
                        ANRHandler.this.mHandleCallback.onNotify();
                    }
                }, "ANRHandler-saveANR").start();
            } catch (Throwable th) {
                if (this.mDebug) {
                    Log.e(TAG, "handleANR, saveThread Throwable: " + th.toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveANR(Context context, Intent intent) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            long currentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            try {
                sb.append("Device model: ");
                sb.append(Build.BRAND);
                sb.append(", ");
                sb.append(Build.MANUFACTURER);
                sb.append(", ");
                sb.append(Build.MODEL);
                sb.append(", ");
                sb.append(Build.ID);
            } catch (Throwable unused) {
            }
            try {
                sb.append("\n");
                sb.append("Device fingerprint: ");
                sb.append(Build.FINGERPRINT);
            } catch (Throwable unused2) {
            }
            try {
                sb.append("\n");
                sb.append("ABI: ");
                sb.append(Utile.getABI());
            } catch (Throwable unused3) {
            }
            sb.append("\n");
            sb.append("Android OS: ");
            sb.append(Build.VERSION.RELEASE);
            sb.append(", API: ");
            sb.append(Build.VERSION.SDK_INT);
            String applicationName = Utile.getApplicationName(this.mContext);
            if (applicationName != null && !applicationName.isEmpty()) {
                sb.append("\n");
                sb.append("Application: ");
                sb.append(applicationName);
            }
            try {
                String packageName = this.mContext.getPackageName();
                sb.append("\n");
                sb.append("Package name: ");
                sb.append(packageName);
                PackageInfo packageInfo = this.mContext.getPackageManager().getPackageInfo(packageName, 0);
                String str = packageInfo.versionName + "(" + packageInfo.versionCode + ")";
                sb.append("\n");
                sb.append("Apk version: ");
                sb.append(str);
            } catch (Throwable unused4) {
            }
            String signature = Utile.getSignature(this.mContext, "SHA-1");
            if (signature != null && !signature.isEmpty()) {
                sb.append("\n");
                sb.append("Signature: ");
                sb.append(signature);
            }
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:S z");
                Date date = new Date();
                sb.append("\n");
                sb.append("Date: ");
                sb.append(simpleDateFormat.format(date));
            } catch (Throwable unused5) {
            }
            try {
                sb.append("\n");
                sb.append("App in foreground: ");
                Context context2 = this.mContext;
                sb.append(Utile.isAppInForeground(context2, context2.getPackageName()) ? "1" : "0");
            } catch (Throwable unused6) {
            }
            int isGooglePlayServicesAvailable = Utile.isGooglePlayServicesAvailable(this.mContext);
            sb.append("\n");
            sb.append("Google Play Services availability: ");
            sb.append(isGooglePlayServicesAvailable);
            sb.append("(");
            sb.append(Utile.getGoogleApiAvailability(isGooglePlayServicesAvailable));
            sb.append(")");
            long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis2;
            sb.append("\n");
            sb.append("basic info elapsedTime: ");
            sb.append(currentTimeMillis3);
            sb.append(" ms");
            try {
                ActivityManager activityManager = (ActivityManager) this.mContext.getSystemService("activity");
                Utile.DumpDeviceMemoryInfo(activityManager, sb);
                Utile.DumpRuntimeMemoryInfo(activityManager, sb);
            } catch (Throwable unused7) {
            }
            long currentTimeMillis4 = System.currentTimeMillis();
            sb.append("\n");
            sb.append("caught by pid: ");
            sb.append(this.mPid);
            if (this.mThread != null) {
                sb.append(", thread: ");
                sb.append(this.mThread.toString());
                sb.append(", tid: ");
                sb.append(this.mThread.getId());
            }
            if (this.mContext != null) {
                sb.append(", context: ");
                sb.append(this.mContext.toString());
            }
            sb.append("\n");
            sb.append("anr at context: ");
            sb.append(context.toString());
            sb.append(", intent: ");
            sb.append(intent.toString());
            String aNRTrace = Utile.getANRTrace();
            long currentTimeMillis5 = System.currentTimeMillis() - currentTimeMillis4;
            sb.append("\n");
            sb.append("anr trace info elapsedTime: ");
            sb.append(currentTimeMillis5);
            sb.append(" ms");
            long currentTimeMillis6 = System.currentTimeMillis() - currentTimeMillis;
            sb.append("\n");
            sb.append("total elapsedTime: ");
            sb.append(currentTimeMillis6);
            sb.append(" ms");
            sb.append("\n");
            sb.append("anrTrace: ");
            sb.append(aNRTrace);
            String sb2 = sb.toString();
            if (this.mDebug) {
                Log.w(TAG, "saveANR: \n" + sb2);
            }
            Utile.saveToCacheFile(this.mContext, sb2, "ML-ANR.temp");
        } catch (Throwable unused8) {
        }
    }
}
