package com.moba.unityplugin;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public final class ExceptionHandler {
    private static final String TAG = "ExceptionHandler";
    private static ExceptionHandler mInstance;
    private Thread.UncaughtExceptionHandler mDefaultUncaughtExceptionHandler;
    private boolean mDebug = false;
    private HandleCallback mHandleCallback = null;
    private boolean mIsReportEnabled = false;
    private boolean mIsInstalled = false;
    private int mPid = 0;
    private Thread mThread = null;
    private Context mContext = null;

    /* loaded from: classes2.dex */
    public interface HandleCallback {
        void onNotify();
    }

    public static ExceptionHandler getInstance() {
        if (mInstance == null) {
            synchronized (ExceptionHandler.class) {
                if (mInstance == null) {
                    mInstance = new ExceptionHandler();
                }
            }
        }
        return mInstance;
    }

    private ExceptionHandler() {
        this.mDefaultUncaughtExceptionHandler = null;
        this.mDefaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.moba.unityplugin.ExceptionHandler.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                try {
                    Log.e(ExceptionHandler.TAG, "Error, pid: " + ExceptionHandler.this.mPid + ", thread: " + ExceptionHandler.this.mThread.toString() + ", tid: " + ExceptionHandler.this.mThread.getId() + ", context: " + ExceptionHandler.this.mContext + ", catch thread: " + thread.toString());
                } catch (Throwable unused) {
                }
                if (!FabricManager.useGPM()) {
                    ExceptionHandler.this.handleUncaughtException(thread, th);
                } else if (ExceptionHandler.this.mDebug) {
                    Log.e(ExceptionHandler.TAG, "UncaughtException: " + Utile.getStackTrace(th));
                }
            }
        });
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        try {
            Log.d(TAG, "ExceptionHandler, pid: " + Process.myPid() + ", thread: " + Thread.currentThread().toString() + ", tid: " + Thread.currentThread().getId() + ", default uncaught exception handler: " + this.mDefaultUncaughtExceptionHandler + ", current uncaught exception handler: " + defaultUncaughtExceptionHandler);
        } catch (Throwable unused) {
        }
        new Timer().schedule(new TimerTask() { // from class: com.moba.unityplugin.ExceptionHandler.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                    if (defaultUncaughtExceptionHandler2 == null || defaultUncaughtExceptionHandler2.toString().contains("com.moba.unityplugin.ExceptionHandler")) {
                        return;
                    }
                    try {
                        Log.w(ExceptionHandler.TAG, "ExceptionHandler, pid: " + Process.myPid() + ", thread: " + Thread.currentThread().toString() + ", tid: " + Thread.currentThread().getId() + ", current uncaught exception handler changed to: " + defaultUncaughtExceptionHandler2);
                    } catch (Throwable unused2) {
                    }
                    Thread.setDefaultUncaughtExceptionHandler(defaultUncaughtExceptionHandler);
                } catch (Throwable unused3) {
                }
            }
        }, 0L, 500L);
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
            try {
                Log.w(TAG, "install, pid: " + this.mPid + ", thread: " + this.mThread.toString() + ", tid: " + this.mThread.getId() + ", context: " + this.mContext + ", is installed");
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        this.mPid = Process.myPid();
        this.mThread = Thread.currentThread();
        this.mContext = context;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moba.unityplugin.ExceptionHandler.3
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        Looper.loop();
                    } catch (Throwable th) {
                        try {
                            if (th instanceof UninstallException) {
                                if (ExceptionHandler.this.mDebug) {
                                    Log.w(ExceptionHandler.TAG, "Warning, pid: " + ExceptionHandler.this.mPid + ", thread: " + ExceptionHandler.this.mThread.toString() + ", tid: " + ExceptionHandler.this.mThread.getId() + ", context: " + ExceptionHandler.this.mContext + ", get UninstallException");
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th2) {
                            try {
                                Log.e(ExceptionHandler.TAG, "Error, pid: " + ExceptionHandler.this.mPid + ", thread: " + ExceptionHandler.this.mThread.toString() + ", tid: " + ExceptionHandler.this.mThread.getId() + ", context: " + ExceptionHandler.this.mContext + ", throwable instanceof UninstallException Throwable: " + th2.toString());
                            } catch (Throwable unused2) {
                            }
                        }
                        try {
                            Log.e(ExceptionHandler.TAG, "Error, pid: " + ExceptionHandler.this.mPid + ", thread: " + ExceptionHandler.this.mThread.toString() + ", tid: " + ExceptionHandler.this.mThread.getId() + ", context: " + ExceptionHandler.this.mContext + ", catch main looper thread: " + Looper.getMainLooper().getThread().toString() + ", tid: " + Looper.getMainLooper().getThread().getId());
                        } catch (Throwable unused3) {
                        }
                        if (ExceptionHandler.this.mDebug) {
                            if (!FabricManager.useGPM()) {
                                ExceptionHandler.this.handleUncaughtException(Looper.getMainLooper().getThread(), th);
                            } else {
                                Log.e(ExceptionHandler.TAG, "UncaughtException: " + Utile.getStackTrace(th));
                            }
                        }
                    }
                }
            }
        });
        this.mIsInstalled = true;
        try {
            Log.d(TAG, "install, pid: " + this.mPid + ", thread: " + this.mThread.toString() + ", tid: " + this.mThread.getId() + ", context: " + this.mContext + ", default uncaught exception handler: " + this.mDefaultUncaughtExceptionHandler + ", current uncaught exception handler: " + Thread.getDefaultUncaughtExceptionHandler());
        } catch (Throwable unused2) {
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
        this.mIsInstalled = false;
        try {
            Log.d(TAG, "uninstall, pid: " + this.mPid + ", thread: " + this.mThread.toString() + ", tid: " + this.mThread.getId() + ", context: " + this.mContext);
        } catch (Throwable unused) {
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.moba.unityplugin.ExceptionHandler.4
            @Override // java.lang.Runnable
            public void run() {
                throw new UninstallException("UninstallException");
            }
        });
    }

    public String getUncaughtException(boolean z) {
        this.mIsReportEnabled = true;
        String readFromCacheFile = Utile.readFromCacheFile(this.mContext, "ML-UncaughtException.temp", z);
        if (readFromCacheFile == null) {
            readFromCacheFile = "";
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "getUncaughtException, is report enabled: " + this.mIsReportEnabled + ", is installed: " + this.mIsInstalled + "\n" + readFromCacheFile);
        }
        return readFromCacheFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUncaughtException(final Thread thread, final Throwable th) {
        if (this.mIsInstalled || this.mIsReportEnabled) {
            try {
                new Thread(new Runnable() { // from class: com.moba.unityplugin.ExceptionHandler.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th2) {
                            if (ExceptionHandler.this.mDebug) {
                                Log.w(ExceptionHandler.TAG, "handleUncaughtException, setThreadPriority Throwable: " + th2.toString());
                            }
                        }
                        try {
                            ExceptionHandler.this.saveException(thread, th);
                            try {
                                Thread.sleep(10000L);
                                StringBuilder sb = new StringBuilder();
                                sb.append("handleUncaughtException, Thread is still running after Thread.sleep: ");
                                double d = 10000L;
                                Double.isNaN(d);
                                double d2 = d / 1000.0d;
                                sb.append(d2);
                                sb.append(" seconds");
                                Log.d(ExceptionHandler.TAG, sb.toString());
                                String readFromCacheFile = Utile.readFromCacheFile(ExceptionHandler.this.mContext, "ML-UncaughtException.temp", false);
                                if (readFromCacheFile != null && !readFromCacheFile.isEmpty()) {
                                    String str = "handleUncaughtException, Thread is still running after Thread.sleep: " + d2 + " seconds\n" + readFromCacheFile;
                                    String replace = "ML-UncaughtException.temp".replace(".temp", "_Last.temp");
                                    if (ExceptionHandler.this.mDebug) {
                                        replace = replace.replace(".temp", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + ".temp");
                                    }
                                    Utile.saveToCacheFile(ExceptionHandler.this.mContext, str, replace);
                                    Utile.DeleteFile(new File(Utile.GetCacheDir(ExceptionHandler.this.mContext, "ML-Logcats"), "ML-UncaughtException.temp"));
                                }
                            } catch (Throwable th3) {
                                if (ExceptionHandler.this.mDebug) {
                                    Log.e(ExceptionHandler.TAG, "handleUncaughtException, Thread.sleep Throwable: " + th3.toString());
                                }
                            }
                        } catch (Throwable th4) {
                            if (ExceptionHandler.this.mDebug) {
                                Log.e(ExceptionHandler.TAG, "handleUncaughtException, saveException Throwable: " + th4.toString());
                            }
                        }
                        if (ExceptionHandler.this.mIsInstalled) {
                            if (ExceptionHandler.this.mHandleCallback != null) {
                                ExceptionHandler.this.mHandleCallback.onNotify();
                                return;
                            }
                            return;
                        }
                        ExceptionHandler.this.defaultHandleUncaughtException(thread, th);
                    }
                }, "ExceptionHandler-saveException").start();
                return;
            } catch (Throwable th2) {
                if (this.mDebug) {
                    Log.e(TAG, "handleUncaughtException, saveThread Throwable: " + th2.toString());
                    return;
                }
                return;
            }
        }
        defaultHandleUncaughtException(thread, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void defaultHandleUncaughtException(Thread thread, Throwable th) {
        try {
            Log.d(TAG, "defaultHandleUncaughtException, is report enabled: " + this.mIsReportEnabled + ", is installed: " + this.mIsInstalled + ", pid: " + Process.myPid() + ", thread: " + thread.toString() + ", tid: " + thread.getId() + ", stackTrace: " + Utile.getStackTrace(th));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveException(Thread thread, Throwable th) {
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
                Context context = this.mContext;
                sb.append(Utile.isAppInForeground(context, context.getPackageName()) ? "1" : "0");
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
            if (this.mDefaultUncaughtExceptionHandler != null) {
                sb.append("\n");
                sb.append("thread default uncaught exception handler: ");
                sb.append(this.mDefaultUncaughtExceptionHandler.toString());
            }
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                sb.append("\n");
                sb.append("thread current uncaught exception handler: ");
                sb.append(defaultUncaughtExceptionHandler.toString());
            }
            sb.append("\n");
            sb.append("exception at thread: ");
            sb.append(thread.toString());
            sb.append(", tid: ");
            sb.append(thread.getId());
            String stackTrace = Utile.getStackTrace(th);
            long currentTimeMillis5 = System.currentTimeMillis() - currentTimeMillis4;
            sb.append("\n");
            sb.append("stack trace info elapsedTime: ");
            sb.append(currentTimeMillis5);
            sb.append(" ms");
            long currentTimeMillis6 = System.currentTimeMillis() - currentTimeMillis;
            sb.append("\n");
            sb.append("total elapsedTime: ");
            sb.append(currentTimeMillis6);
            sb.append(" ms");
            sb.append("\n");
            sb.append("stackTrace: ");
            sb.append(stackTrace);
            String sb2 = sb.toString();
            if (this.mDebug) {
                Log.w(TAG, "saveException: \n" + sb2);
            }
            Utile.saveToCacheFile(this.mContext, sb2, "ML-UncaughtException.temp");
        } catch (Throwable unused8) {
        }
    }
}
