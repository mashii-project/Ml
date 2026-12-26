package com.bytedance.hades.downloader.impl.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.bytedance.hades.downloader.impl.DownloadComponentManager;
import com.bytedance.hades.downloader.impl.DownloaderImpl;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class DownloadService extends Service {
    private static final String TAG = "DownloadService";
    protected IDownloadServiceHandler downloadServiceHandler;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        DownloadComponentManager.setAppContext(this);
        if (!DownloaderImpl.isInitialized()) {
            Log.w(TAG, "onCreate: Downloader not Initialized, return!");
            stopSelf();
        } else {
            IDownloadServiceHandler downloadServiceHandler = DownloadComponentManager.getDownloadServiceHandler();
            this.downloadServiceHandler = downloadServiceHandler;
            downloadServiceHandler.setDownloadService(new WeakReference<>(this));
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IDownloadServiceHandler iDownloadServiceHandler = this.downloadServiceHandler;
        if (iDownloadServiceHandler != null) {
            return iDownloadServiceHandler.onBind(intent);
        }
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (!DownloaderImpl.isInitialized()) {
            Log.w(TAG, "onStartCommand: Downloader not Initialized, return!");
            stopSelf();
            return 2;
        }
        this.downloadServiceHandler.onStartCommandOnMainThread();
        IDownloadServiceHandler iDownloadServiceHandler = this.downloadServiceHandler;
        if (iDownloadServiceHandler != null) {
            iDownloadServiceHandler.onStartCommand(intent, i, i2);
        }
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        IDownloadServiceHandler iDownloadServiceHandler = this.downloadServiceHandler;
        if (iDownloadServiceHandler != null) {
            iDownloadServiceHandler.onDestroy();
            this.downloadServiceHandler = null;
        }
        super.onDestroy();
    }
}
