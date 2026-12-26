package com.muf.sdk.admob;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class AdmobServerService extends Service {
    private static final String TAG = "AdmobServerService";
    private boolean sandbox = false;

    @Override // android.app.Service, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        log("attachBaseContext");
        splitInstall(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        log("onStartCommand");
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("muf_sandbox", false);
            this.sandbox = booleanExtra;
            setSandbox(booleanExtra);
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        log("onCreate");
        setFBAssetsContext();
        copyFBAssets();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        log("onBind");
        initANRWatchDog();
        return createBinder();
    }

    @Override // android.app.Service
    public void onDestroy() {
        log("onDestroy, service on muf_admob process destroy");
        shutdownANRWatchDog();
        super.onDestroy();
    }

    private void setSandbox(boolean z) {
        try {
            Class.forName("com.muf.sdk.admob.Utile").getMethod("setDebug", Boolean.TYPE).invoke(null, Boolean.valueOf(z));
        } catch (Exception e) {
            log("setSandbox, Exception: " + e.toString());
        }
    }

    private void splitInstall(Context context) {
        try {
            Class<?> cls = Class.forName("com.google.android.play.core.splitcompat.SplitCompat");
            Method method = cls.getMethod("install", Context.class);
            Context applicationContext = context.getApplicationContext();
            method.invoke(null, applicationContext);
            Method method2 = cls.getMethod("installActivity", Context.class);
            method2.invoke(null, applicationContext);
            method.invoke(null, context);
            method2.invoke(null, context);
            log("splitInstall, done");
        } catch (Exception e) {
            log("splitInstall, Exception: " + e.toString());
        }
    }

    private void initANRWatchDog() {
        try {
            Class.forName("com.muf.sdk.admob.ANRWatchDog").getMethod("init", new Class[0]).invoke(null, new Object[0]);
            log("initANRWatchDog, done");
        } catch (Exception e) {
            log("initANRWatchDog, Exception: " + e.toString());
        }
    }

    private IBinder createBinder() {
        IBinder iBinder;
        Exception e;
        Class<?> cls;
        try {
            cls = Class.forName("com.muf.sdk.admob.AdmobBinder");
            iBinder = (IBinder) cls.newInstance();
        } catch (Exception e2) {
            iBinder = null;
            e = e2;
        }
        try {
            cls.getMethod("SetContext", Context.class).invoke(iBinder, this);
            log("createBinder, done");
        } catch (Exception e3) {
            e = e3;
            log("createBinder, Exception: " + e.toString());
            return iBinder;
        }
        return iBinder;
    }

    private void shutdownANRWatchDog() {
        try {
            Class.forName("com.muf.sdk.admob.ANRWatchDog").getMethod("shutdown", new Class[0]).invoke(null, new Object[0]);
            log("shutdownANRWatchDog, done");
        } catch (Exception e) {
            log("shutdownANRWatchDog, Exception: " + e.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void copyFBAssets() {
        FileOutputStream fileOutputStream;
        InputStream open;
        log("copyFBAssets, start");
        String str = getFilesDir().getPath() + File.separator + "cache" + File.separator + "audience_network.dex";
        File file = new File(str);
        if (file.exists()) {
            log("copyFBAssets, File exist, " + str);
            return;
        }
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        InputStream inputStream = null;
        try {
            open = getAssets().open("audience_network.dex");
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = open.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    open.close();
                    try {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            log("copyFBAssets, done");
                            return;
                        } catch (Exception e3) {
                            e = e3;
                            log("copyFBAssets, Exception: " + e.toString());
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileOutputStream == null) {
                                try {
                                    fileOutputStream.close();
                                    return;
                                } catch (Exception unused2) {
                                    return;
                                }
                            }
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                }
            }
        } catch (Exception e4) {
            e = e4;
            inputStream = open;
            log("copyFBAssets, Exception: " + e.toString());
            if (inputStream != null) {
            }
            if (fileOutputStream == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = open;
            if (inputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    private void setFBAssetsContext() {
        try {
            log("setFBAssetsContext");
            Class<?> cls = Class.forName("com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory");
            cls.getMethod("SetAssetsContext", Context.class, Boolean.TYPE).invoke(cls, this, Boolean.valueOf(this.sandbox));
            log("setFBAssetsContext, done ");
        } catch (Exception e) {
            log("setFBAssetsContext, Exception:" + e.toString());
        }
    }

    private void log(String str) {
        if (this.sandbox) {
            Log.d(TAG, ", AdmobServerService, " + str);
        }
    }
}
