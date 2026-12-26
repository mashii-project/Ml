package com.moba.unityplugin;

/* loaded from: classes2.dex */
public class FbEventData {
    private String mId = "";
    private String mTitle = "";
    private String mDescription = "";
    private String mIngestionAddress = "";
    private String mWatchUrl = "";
    private String mThumbUrl = "";

    public void reset() {
        this.mId = "";
        this.mTitle = "";
        this.mDescription = "";
        this.mIngestionAddress = "";
        this.mWatchUrl = "";
        this.mThumbUrl = "";
    }

    public void setId(String str) {
        this.mId = str;
    }

    public String getId() {
        return this.mId;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public void setIngestionAddress(String str) {
        this.mIngestionAddress = str;
    }

    public String getIngestionAddress() {
        return this.mIngestionAddress;
    }

    public void setWatchUrl(String str) {
        this.mWatchUrl = str;
    }

    public String getWatchUrl() {
        return this.mWatchUrl;
    }

    public void setThumbUrl(String str) {
        this.mThumbUrl = str;
    }

    public String getThumbUrl() {
        return this.mThumbUrl;
    }
}
