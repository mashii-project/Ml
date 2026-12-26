package com.bytedance.hades.downloader.impl.notification;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.hades.downloader.api.Downloader;
import com.bytedance.hades.downloader.impl.DownloaderImpl;

/* loaded from: classes.dex */
public class NotificationService extends Service {
    private static final String TAG = "NotificationService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.bytedance.hades.downloader.impl.DownloadComponentManager.setAppContext(this);
        if (DownloaderImpl.isInitialized()) {
            return;
        }
        Log.w(TAG, "onCreate: Downloader not Initialized, return!");
        stopSelf();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (!DownloaderImpl.isInitialized()) {
            Log.w(TAG, "onStartCommand: Downloader not  Initialized, return!");
            stopSelf();
            return 2;
        }
        handleIntent(intent);
        stopSelf();
        return 2;
    }

    private void handleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        int intExtra = intent.getIntExtra(DownloadConstant.EXTRA_NOTIFICATION_CLICK_TASK_ID, 0);
        int intExtra2 = intent.getIntExtra(DownloadConstant.EXTRA_NOTIFICATION_CLICK_STATUS, 0);
        if (DownloadConstant.ACTION_CLICK_BTN.equals(action)) {
            if (intExtra2 == -2) {
                Downloader.getInstance().start(intExtra);
            }
        } else if (DownloadConstant.ACTION_CLICK_CONTENT.equals(action)) {
            try {
                startActivity(getPackageManager().getLaunchIntentForPackage(getPackageName()));
            } catch (Throwable unused) {
            }
            if (intExtra2 == -3 || intExtra2 == -1) {
                DownloadNotificationManager.getInstance().cancelNotification(this, intExtra);
            }
        }
    }
}
