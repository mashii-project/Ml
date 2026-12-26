package com.bytedance.hades.downloader.api.data;

import android.text.TextUtils;
import com.bytedance.hades.downloader.impl.DownloaderImpl;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DownloadMultiInfo {
    private String notificationName;
    private int status;
    private int id = 0;
    private long curBytes = 0;
    private long totalBytes = 0;
    private int downloadedFilesCount = 0;
    private int totalFilesCount = 0;
    private int transientSpeed = 0;
    private int showNotification = -1;

    /* loaded from: classes.dex */
    private interface PropertyIndex {
        public static final int DOWNLOADED_FILES_COUNT = 3;
        public static final int ERROR_CODE = 1;
        public static final int ERROR_MSG = 2;
        public static final int NOTIFICATION_NAME = 6;
        public static final int SHOW_NOTIFICATION = 5;
        public static final int TOTAL_FILES_COUNT = 4;
    }

    public static DownloadMultiInfo fromJson(String str) {
        try {
            return fromJson(new JSONObject(str));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static DownloadMultiInfo fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        DownloadMultiInfo downloadMultiInfo = new DownloadMultiInfo();
        downloadMultiInfo.id = jSONObject.optInt("id");
        downloadMultiInfo.status = jSONObject.optInt("status");
        downloadMultiInfo.curBytes = jSONObject.optLong("cur_bytes");
        downloadMultiInfo.totalBytes = jSONObject.optLong("total_bytes");
        downloadMultiInfo.transientSpeed = jSONObject.optInt("transient_speed");
        return downloadMultiInfo;
    }

    public String toString() {
        return "id= " + getId() + "\nstatus= " + getStatus() + "\ncurBytes= " + getCurBytes() + "\ntotalBytes= " + getTotalBytes();
    }

    public String getProperty(int i, int i2) {
        return DownloaderImpl.getInstance().getProperty(i, i2, 1);
    }

    public int getId() {
        return this.id;
    }

    public int getStatus() {
        return this.status;
    }

    public int getErrCode() {
        try {
            return Integer.parseInt(getProperty(this.id, 1));
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public String getErrMsg() {
        return getProperty(this.id, 2);
    }

    public long getCurBytes() {
        return this.curBytes;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public int getDownloadedFilesCount() {
        try {
            this.downloadedFilesCount = Integer.parseInt(getProperty(this.id, 3));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.downloadedFilesCount;
    }

    public int getTotalFilesCount() {
        if (this.totalFilesCount == 0) {
            try {
                this.totalFilesCount = Integer.parseInt(getProperty(this.id, 4));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this.totalFilesCount;
    }

    public int getTransientSpeed() {
        return this.transientSpeed;
    }

    public boolean isShowNotification() {
        if (this.showNotification == -1) {
            try {
                this.showNotification = Integer.parseInt(getProperty(this.id, 5));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this.showNotification == 1;
    }

    public String getNotificationName() {
        if (TextUtils.isEmpty(this.notificationName)) {
            this.notificationName = getProperty(this.id, 6);
        }
        return this.notificationName;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setCurBytes(long j) {
        this.curBytes = j;
    }

    public void setTransientSpeed(int i) {
        this.transientSpeed = i;
    }

    public void setTotalBytes(long j) {
        this.totalBytes = j;
    }
}
