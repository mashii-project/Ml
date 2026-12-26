package com.moba.unityplugin;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.MediaStore;
import android.util.Log;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ScreenshotListener {
    private static final String[] MEDIA_PROJECTIONS = {"_id", "_data", "datetaken", "date_added"};
    private static final String[] MEDIA_PROJECTIONS_API_16 = {"_id", "_data", "datetaken", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "date_added"};
    private static final String[] MEDIA_PROJECTIONS_API_Q = {"_id", "relative_path", "_display_name", "datetaken", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "date_added"};
    private static final String SAVE_SCREENSHOT_FILE_NAME = "sdk_screenshot.jpg";
    private static final String TAG = "ScreenshotListener";
    private static ScreenshotListener mInstance;
    private static List<String> mKeywords;
    private final List<String> mHasCallbackPaths = new ArrayList();
    private boolean mDebug = false;
    private String mCopyFilePath = null;
    private Context mContext = null;
    private MediaContentChangedCallback mMediaContentChangedCallback = null;
    private ScreenshotCallback mScreenshotCallback = null;
    private Uri mContentUri = null;
    private String mFilePath = "";
    private boolean mIsListened = false;
    private long mStartListenTime = 0;
    private final Handler mUIHandler = new Handler(Looper.getMainLooper());
    private MediaContentObserver mInternalObserver = null;
    private MediaContentObserver mExternalObserver = null;
    private MediaContentObserver.ChangedCallback onMediaContentChangedCallback = null;
    private Thread mNotifyThread = null;
    private ConcurrentHashMap<String, Uri> mLastNotifiedURIInfos = new ConcurrentHashMap<>();

    /* loaded from: classes2.dex */
    public interface MediaContentChangedCallback {
        void onNotify(String str);
    }

    /* loaded from: classes2.dex */
    public interface ScreenshotCallback {
        void onNotify(String str);
    }

    /* loaded from: classes2.dex */
    private static final class MediaContentObserver extends ContentObserver {
        private ChangedCallback mChangedCallback;
        private Uri mContentUri;

        /* loaded from: classes2.dex */
        public interface ChangedCallback {
            void onNotify(Uri uri);
        }

        public MediaContentObserver(Uri uri, Handler handler, ChangedCallback changedCallback) {
            super(handler);
            this.mContentUri = null;
            this.mChangedCallback = null;
            this.mContentUri = uri;
            this.mChangedCallback = changedCallback;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            ChangedCallback changedCallback = this.mChangedCallback;
            if (changedCallback != null) {
                changedCallback.onNotify(this.mContentUri);
            }
        }
    }

    public static ScreenshotListener getInstance() {
        if (mInstance == null) {
            synchronized (ScreenshotListener.class) {
                if (mInstance == null) {
                    mInstance = new ScreenshotListener();
                }
            }
        }
        return mInstance;
    }

    private ScreenshotListener() {
        if (mKeywords == null) {
            ArrayList arrayList = new ArrayList();
            mKeywords = arrayList;
            arrayList.addAll(Arrays.asList("screenshot", "screen shot", "screen-shot", "screen_shot", "screencapture", "screen capture", "screen-capture", "screen_capture", "screencap", "screen cap", "screen-cap", "screen_cap", "截屏"));
        }
    }

    public void setCopyFilePath(String str) {
        this.mCopyFilePath = str;
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public void addKeyword(String str) {
        List<String> list;
        if (str == null || str.isEmpty() || (list = mKeywords) == null) {
            return;
        }
        list.add(str);
    }

    public void removeKeyword(String str) {
        List<String> list;
        if (str == null || str.isEmpty() || (list = mKeywords) == null) {
            return;
        }
        list.remove(str);
    }

    public void startListen(Context context, MediaContentChangedCallback mediaContentChangedCallback, ScreenshotCallback screenshotCallback) {
        if (context == null) {
            if (this.mDebug) {
                Utile.LogWarn(TAG, "startListen, context is null");
                return;
            }
            return;
        }
        if (this.mIsListened) {
            return;
        }
        this.mContext = context;
        this.mMediaContentChangedCallback = mediaContentChangedCallback;
        this.mScreenshotCallback = screenshotCallback;
        this.mStartListenTime = 0L;
        if (this.onMediaContentChangedCallback == null) {
            this.onMediaContentChangedCallback = new MediaContentObserver.ChangedCallback() { // from class: com.moba.unityplugin.ScreenshotListener.1
                @Override // com.moba.unityplugin.ScreenshotListener.MediaContentObserver.ChangedCallback
                public void onNotify(Uri uri) {
                    if (uri == null) {
                        return;
                    }
                    try {
                        String uri2 = uri.toString();
                        if (uri2 == null || uri2.isEmpty()) {
                            return;
                        }
                        if (ScreenshotListener.this.mLastNotifiedURIInfos.containsKey(uri2)) {
                            if (ScreenshotListener.this.mDebug) {
                                Utile.LogWarn(ScreenshotListener.TAG, "startListen, onNotify, exist uri: " + uri2);
                                return;
                            }
                            return;
                        }
                        ScreenshotListener.this.mLastNotifiedURIInfos.put(uri2, uri);
                        if (ScreenshotListener.this.mDebug) {
                            Utile.LogDebug(ScreenshotListener.TAG, "startListen, onNotify, uri: " + uri2);
                        }
                        ScreenshotListener.this.checkNotifyThread();
                    } catch (Throwable th) {
                        if (ScreenshotListener.this.mDebug) {
                            Utile.LogError(ScreenshotListener.TAG, "startListen, onNotify, Throwable: " + th.toString());
                        }
                    }
                }
            };
        }
        boolean z = Build.VERSION.SDK_INT >= 29;
        try {
            this.mInternalObserver = new MediaContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, this.mUIHandler, this.onMediaContentChangedCallback);
            this.mContext.getContentResolver().registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, this.mInternalObserver);
            this.mIsListened = true;
        } catch (Throwable th) {
            if (this.mDebug) {
                Utile.LogError(TAG, "startListen, Throwable: " + th.toString());
            }
        }
        try {
            this.mExternalObserver = new MediaContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.mUIHandler, this.onMediaContentChangedCallback);
            this.mContext.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, this.mExternalObserver);
            this.mIsListened = true;
        } catch (Throwable th2) {
            if (this.mDebug) {
                Utile.LogError(TAG, "startListen, Throwable: " + th2.toString());
            }
        }
        if (this.mIsListened) {
            this.mStartListenTime = System.currentTimeMillis();
        }
        this.mContentUri = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNotifyThread() {
        if (this.mNotifyThread == null) {
            try {
                Thread thread = new Thread(new Runnable() { // from class: com.moba.unityplugin.ScreenshotListener.2
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
                    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x010c A[SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        Uri uri;
                        String uri2;
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            if (ScreenshotListener.this.mDebug) {
                                Log.w(ScreenshotListener.TAG, "checkNotifyThread, run, setThreadPriority Throwable: " + th.toString());
                            }
                        }
                        while (true) {
                            try {
                                Iterator it = ScreenshotListener.this.mLastNotifiedURIInfos.entrySet().iterator();
                                uri = null;
                                while (it.hasNext()) {
                                    try {
                                        uri = (Uri) ((Map.Entry) it.next()).getValue();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (ScreenshotListener.this.mDebug) {
                                            Utile.LogError(ScreenshotListener.TAG, "checkNotifyThread, run, entrySet Throwable: " + th.toString());
                                        }
                                        if (uri == null) {
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                uri = null;
                            }
                            if (uri == null) {
                                try {
                                    ScreenshotListener.this.onMediaContentChanged(uri);
                                } catch (Throwable th4) {
                                    if (ScreenshotListener.this.mDebug) {
                                        Utile.LogError(ScreenshotListener.TAG, "checkNotifyThread, run, onMediaContentChanged Throwable: " + th4.toString());
                                    }
                                }
                                try {
                                    uri2 = uri.toString();
                                } catch (Throwable th5) {
                                    if (ScreenshotListener.this.mDebug) {
                                    }
                                }
                                if (uri2 == null || uri2.isEmpty()) {
                                    return;
                                }
                                ScreenshotListener.this.mLastNotifiedURIInfos.remove(uri2);
                                if (ScreenshotListener.this.mLastNotifiedURIInfos.isEmpty()) {
                                    ScreenshotListener.this.mNotifyThread = null;
                                    return;
                                }
                                try {
                                    Thread.sleep(100L);
                                } catch (Throwable th6) {
                                    if (ScreenshotListener.this.mDebug) {
                                        Utile.LogError(ScreenshotListener.TAG, "checkNotifyThread, run, sleep Throwable: " + th6.toString());
                                    }
                                }
                                if (ScreenshotListener.this.mDebug) {
                                    return;
                                }
                                Utile.LogError(ScreenshotListener.TAG, "checkNotifyThread, run, remove Throwable: " + th5.toString());
                                return;
                            }
                            return;
                        }
                    }
                }, "ScreenshotListener-checkNotifyThread");
                this.mNotifyThread = thread;
                thread.start();
            } catch (Throwable th) {
                if (this.mDebug) {
                    Utile.LogError(TAG, "checkNotifyThread, run, new thread Throwable: " + th.toString());
                }
            }
        }
    }

    public void stopListen() {
        Context context = null;
        this.mContext = null;
        this.mMediaContentChangedCallback = null;
        this.mScreenshotCallback = null;
        this.mStartListenTime = 0L;
        this.onMediaContentChangedCallback = null;
        this.mContentUri = null;
        if (this.mIsListened) {
            this.mIsListened = false;
            if (this.mInternalObserver != null) {
                try {
                    context.getContentResolver().unregisterContentObserver(this.mInternalObserver);
                } catch (Throwable th) {
                    if (this.mDebug) {
                        Utile.LogError(TAG, "stopListen, Throwable: " + th.toString());
                    }
                }
                this.mInternalObserver = null;
            }
            if (this.mExternalObserver != null) {
                try {
                    this.mContext.getContentResolver().unregisterContentObserver(this.mExternalObserver);
                } catch (Throwable th2) {
                    if (this.mDebug) {
                        Utile.LogError(TAG, "stopListen, Throwable: " + th2.toString());
                    }
                }
                this.mExternalObserver = null;
            }
        }
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public void redo() {
        onMediaContentChanged(this.mContentUri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMediaContentChanged(Uri uri) {
        String[] strArr;
        this.mContentUri = uri;
        if (this.mIsListened && uri != null) {
            if (this.mDebug) {
                Utile.LogDebug(TAG, "onMediaContentChanged, contentUri: " + uri.toString());
            }
            Cursor cursor = null;
            try {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                String format = String.format("%s >= ? and %s <= ?", "date_added", "date_added");
                String[] strArr2 = {(currentTimeMillis - 10) + "", currentTimeMillis + ""};
                if (Build.VERSION.SDK_INT < 16) {
                    strArr = MEDIA_PROJECTIONS;
                } else if (Build.VERSION.SDK_INT >= 29) {
                    strArr = MEDIA_PROJECTIONS_API_Q;
                } else {
                    strArr = MEDIA_PROJECTIONS_API_16;
                }
                String[] strArr3 = strArr;
                try {
                    cursor = this.mContext.getContentResolver().query(uri, strArr3, format, strArr2, "date_added DESC limit 1");
                } catch (Throwable th) {
                    if (this.mDebug) {
                        Utile.LogWarn(TAG, "onMediaContentChanged, MEDIA_PROJECTIONS, DESC limit 1, Throwable: " + th.toString());
                    }
                }
                if (cursor == null) {
                    try {
                        cursor = this.mContext.getContentResolver().query(uri, strArr3, format, strArr2, "date_added DESC");
                    } catch (Throwable th2) {
                        if (this.mDebug) {
                            Utile.LogWarn(TAG, "onMediaContentChanged, MEDIA_PROJECTIONS, DESC, Throwable: " + th2.toString());
                        }
                    }
                }
                if (cursor == null) {
                    try {
                        cursor = this.mContext.getContentResolver().query(uri, null, format, strArr2, "date_added DESC limit 1");
                    } catch (Throwable th3) {
                        if (this.mDebug) {
                            Utile.LogWarn(TAG, "onMediaContentChanged, null, DESC limit 1, Throwable: " + th3.toString());
                        }
                    }
                }
                if (cursor == null) {
                    try {
                        cursor = this.mContext.getContentResolver().query(uri, null, format, strArr2, "date_added DESC");
                    } catch (Throwable th4) {
                        if (this.mDebug) {
                            Utile.LogWarn(TAG, "onMediaContentChanged, null, DESC, Throwable: " + th4.toString());
                        }
                    }
                }
                if (cursor == null) {
                    try {
                        cursor = this.mContext.getContentResolver().query(uri, null, format, strArr2, "date_added");
                    } catch (Throwable th5) {
                        if (this.mDebug) {
                            Utile.LogWarn(TAG, "onMediaContentChanged, null, , Throwable: " + th5.toString());
                        }
                    }
                }
                if (cursor == null) {
                    if (this.mDebug) {
                        Utile.LogWarn(TAG, "onMediaContentChanged, cursor is null");
                    }
                    onMediaContentChanged("cursor is null");
                    return;
                }
                if (!cursor.moveToFirst()) {
                    if (this.mDebug) {
                        Utile.LogWarn(TAG, "onMediaContentChanged, cursor can not moveToFirst");
                    }
                    onMediaContentChanged("cursor can not moveToFirst");
                    return;
                }
                onMediaContentChanged("");
                int columnIndex = cursor.getColumnIndex(Build.VERSION.SDK_INT >= 29 ? "relative_path" : "_data");
                int columnIndex2 = cursor.getColumnIndex("datetaken");
                String string = cursor.getString(columnIndex);
                long j = cursor.getLong(columnIndex2);
                if (j <= 0) {
                    if (this.mDebug) {
                        Utile.LogDebug(TAG, "onMediaContentChanged, dateTaken < 0");
                    }
                    j = TimeUnit.SECONDS.toMillis(cursor.getLong(cursor.getColumnIndex("date_added")));
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String str = this.mCopyFilePath;
                    if (str != null && !str.isEmpty()) {
                        string = cursor.getString(cursor.getColumnIndex("_display_name"));
                        if (checkCallback(string)) {
                            return;
                        }
                    }
                    if (this.mDebug) {
                        Utile.LogError(TAG, "onMediaContentChanged, mCopyFilePath is null or empty");
                        return;
                    }
                    return;
                }
                if (checkCallback(string)) {
                    return;
                }
                handleMediaRowData(string, j);
            } catch (Throwable th6) {
                if (this.mDebug) {
                    Utile.LogError(TAG, "onMediaContentChanged, Throwable: " + th6.toString());
                }
                onMediaContentChanged(th6.toString());
            }
        }
    }

    private void handleMediaRowData(String str, long j) {
        try {
            if (checkScreenShot(str, j)) {
                if (this.mDebug) {
                    Utile.LogDebug(TAG, "handleMediaRowData, data: " + str + ", dateTaken: " + j);
                }
                if (this.mScreenshotCallback != null) {
                    onScreenshot("please_use_unity_screenshot");
                }
            } else if (this.mDebug) {
                Utile.LogWarn(TAG, "handleMediaRowData, data: " + str + ", dateTaken: " + j + " may not be a sreenshot");
            }
        } catch (Throwable th) {
            if (this.mDebug) {
                Utile.LogError(TAG, "handleMediaRowData, Throwable: " + th.toString());
            }
        }
        this.mContentUri = null;
    }

    private boolean checkScreenShot(String str, long j) {
        if (j >= this.mStartListenTime && System.currentTimeMillis() - j <= 10000 && str != null && !str.isEmpty()) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < mKeywords.size(); i++) {
                if (lowerCase.contains(mKeywords.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkCallback(String str) {
        if (this.mHasCallbackPaths.contains(str)) {
            return true;
        }
        if (this.mHasCallbackPaths.size() >= 20) {
            for (int i = 0; i < 5; i++) {
                this.mHasCallbackPaths.remove(0);
            }
        }
        this.mHasCallbackPaths.add(str);
        return false;
    }

    private void onMediaContentChanged(String str) {
        MediaContentChangedCallback mediaContentChangedCallback = this.mMediaContentChangedCallback;
        if (mediaContentChangedCallback != null) {
            mediaContentChangedCallback.onNotify(str);
        }
    }

    private void onScreenshot(String str) {
        this.mFilePath = str;
        ScreenshotCallback screenshotCallback = this.mScreenshotCallback;
        if (screenshotCallback != null) {
            screenshotCallback.onNotify(str);
        }
    }
}
