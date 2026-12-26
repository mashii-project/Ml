package com.oplus.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class AuthResult implements Parcelable {
    public static final Parcelable.Creator<AuthResult> CREATOR = new Parcelable.Creator<AuthResult>() { // from class: com.oplus.ocs.base.common.AuthResult.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AuthResult createFromParcel(Parcel parcel) {
            return new AuthResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AuthResult[] newArray(int i) {
            return new AuthResult[i];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private String f3469a;

    /* renamed from: b, reason: collision with root package name */
    private int f3470b;

    /* renamed from: c, reason: collision with root package name */
    private int f3471c;
    private int d;
    private byte[] e;

    public AuthResult(String str, int i, int i2, int i3, byte[] bArr) {
        this.f3469a = str;
        this.f3470b = i;
        this.f3471c = i2;
        this.d = i3;
        this.e = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getErrrorCode() {
        return this.d;
    }

    public String getPackageName() {
        return this.f3469a;
    }

    public byte[] getPermitBits() {
        return this.e;
    }

    public int getPid() {
        return this.f3471c;
    }

    public int getUid() {
        return this.f3470b;
    }

    public void setErrrorCode(int i) {
        this.d = i;
    }

    public void setPackageName(String str) {
        this.f3469a = str;
    }

    public void setPermitBits(byte[] bArr) {
        this.e = bArr;
    }

    public void setPid(int i) {
        this.f3471c = i;
    }

    public void setUid(int i) {
        this.f3470b = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3469a);
        parcel.writeInt(this.f3470b);
        parcel.writeInt(this.f3471c);
        parcel.writeInt(this.d);
        parcel.writeByteArray(this.e);
    }

    public AuthResult(Parcel parcel) {
        this.f3469a = parcel.readString();
        this.f3470b = parcel.readInt();
        this.f3471c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.createByteArray();
    }
}
