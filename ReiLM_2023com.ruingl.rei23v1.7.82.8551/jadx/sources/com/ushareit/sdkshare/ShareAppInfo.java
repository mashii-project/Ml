package com.ushareit.sdkshare;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class ShareAppInfo implements Parcelable {
    public static final Parcelable.Creator<ShareAppInfo> CREATOR = new a();
    private final long mAppVersionCode;
    private final String mAppVersionName;
    private final String mPackage;
    private final long mSDKVersionCode;
    private final String mSDKVersionName;

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator<ShareAppInfo> {
        @Override // android.os.Parcelable.Creator
        public ShareAppInfo createFromParcel(Parcel parcel) {
            return new ShareAppInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ShareAppInfo[] newArray(int i) {
            return new ShareAppInfo[i];
        }
    }

    public ShareAppInfo(Parcel parcel) {
        this.mPackage = parcel.readString();
        this.mSDKVersionName = parcel.readString();
        this.mSDKVersionCode = parcel.readLong();
        this.mAppVersionName = parcel.readString();
        this.mAppVersionCode = parcel.readLong();
    }

    public ShareAppInfo(String str, String str2, long j, String str3, long j2) {
        this.mPackage = str;
        this.mSDKVersionName = str2;
        this.mSDKVersionCode = j;
        this.mAppVersionName = str3;
        this.mAppVersionCode = j2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getAppVersionCode() {
        return this.mAppVersionCode;
    }

    public String getAppVersionName() {
        return this.mAppVersionName;
    }

    public String getPackage() {
        return this.mPackage;
    }

    public long getSDKVersionCode() {
        return this.mSDKVersionCode;
    }

    public String getSDKVersionName() {
        return this.mSDKVersionName;
    }

    public String toString() {
        return "ShareAppInfo{mPackage='" + this.mPackage + "', mSDKVersionName='" + this.mSDKVersionName + "', mSDKVersionCode=" + this.mSDKVersionCode + ", mAppVersionName='" + this.mAppVersionName + "', mAppVersionCode=" + this.mAppVersionCode + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mPackage);
        parcel.writeString(this.mSDKVersionName);
        parcel.writeLong(this.mSDKVersionCode);
        parcel.writeString(this.mAppVersionName);
        parcel.writeLong(this.mAppVersionCode);
    }
}
