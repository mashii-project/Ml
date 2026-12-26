package com.bytedance.hades.downloader.api.data;

import android.text.TextUtils;
import com.bytedance.hades.downloader.impl.DownloaderImpl;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DownloadInfo {
    private String fileName;
    private String notificationName;
    private String savePath;
    private int status;
    private String url;
    private int id = 0;
    private int transientSpeed = 0;
    private long curBytes = 0;
    private long totalBytes = 0;
    private int showNotification = -1;

    /* loaded from: classes.dex */
    private interface PropertyIndex {
        public static final int CUR_HOST = 7;
        public static final int ERROR_CODE = 5;
        public static final int ERROR_MSG = 6;
        public static final int FILE_NAME = 3;
        public static final int MD5 = 2;
        public static final int NOTIFICATION_NAME = 9;
        public static final int SAVE_PATH = 4;
        public static final int SHOW_NOTIFICATION = 8;
        public static final int URL = 1;
    }

    public static DownloadInfo fromJson(String str) {
        try {
            return fromJson(new JSONObject(str));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static DownloadInfo fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        DownloadInfo downloadInfo = new DownloadInfo();
        downloadInfo.id = jSONObject.optInt("id");
        downloadInfo.status = jSONObject.optInt("status");
        downloadInfo.transientSpeed = jSONObject.optInt("transient_speed");
        downloadInfo.curBytes = jSONObject.optLong("cur_bytes");
        downloadInfo.totalBytes = jSONObject.optLong("total_bytes");
        return downloadInfo;
    }

    private String getProperty(int i, int i2) {
        return DownloaderImpl.getInstance().getProperty(i, i2, 0);
    }

    public String toString() {
        return "id= " + getId() + "\nurl= " + getUrl() + "\nstatus= " + getStatus() + "\ncurBytes= " + getCurBytes() + "\ntotalBytes= " + getTotalBytes();
    }

    public boolean isShowNotification() {
        if (this.showNotification == -1) {
            try {
                this.showNotification = Integer.parseInt(getProperty(this.id, 8));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this.showNotification == 1;
    }

    public int getId() {
        return this.id;
    }

    public String getUrl() {
        if (TextUtils.isEmpty(this.url)) {
            this.url = getProperty(this.id, 1);
        }
        return this.url;
    }

    public String getMd5() {
        return getProperty(this.id, 2);
    }

    public String getFileName() {
        if (TextUtils.isEmpty(this.fileName)) {
            this.fileName = getProperty(this.id, 3);
        }
        return this.fileName;
    }

    public String getSavePath() {
        if (TextUtils.isEmpty(this.savePath)) {
            this.savePath = getProperty(this.id, 4);
        }
        return this.savePath;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTransientSpeed() {
        return this.transientSpeed;
    }

    public int getErrCode() {
        try {
            return Integer.parseInt(getProperty(this.id, 5));
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public String getErrMsg() {
        return getProperty(this.id, 6);
    }

    public long getCurBytes() {
        return this.curBytes;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public String getNotificationName() {
        if (TextUtils.isEmpty(this.notificationName)) {
            this.notificationName = getProperty(this.id, 9);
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
