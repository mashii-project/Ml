package com.oplus.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.ocs.base.common.constant.CommonStatusCodes;
import com.oplus.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.ocs.base.utils.e;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private int f3477a;

    /* renamed from: b, reason: collision with root package name */
    private int f3478b;

    /* renamed from: c, reason: collision with root package name */
    private String f3479c;
    private PendingIntent d;

    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f3477a = i;
        this.f3478b = i2;
        this.f3479c = str;
        this.d = pendingIntent;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.f3477a == status.f3477a && this.f3478b == status.f3478b && e.a(this.f3479c, status.f3479c) && e.a(this.d, status.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3477a), Integer.valueOf(this.f3478b), this.f3479c, this.d});
    }

    public String toString() {
        e.a a2 = e.a(this);
        String str = this.f3479c;
        if (str == null) {
            str = CommonStatusCodes.getStatusCodeString(this.f3478b);
        }
        return a2.a("statusCode", str).a("resolution", this.d).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int b2 = com.oplus.ocs.base.internal.safeparcel.b.b(parcel, 20293);
        com.oplus.ocs.base.internal.safeparcel.b.a(parcel, 1, this.f3478b);
        com.oplus.ocs.base.internal.safeparcel.b.a(parcel, 1000, this.f3477a);
        String str = this.f3479c;
        if (str != null) {
            int b3 = com.oplus.ocs.base.internal.safeparcel.b.b(parcel, 2);
            parcel.writeString(str);
            com.oplus.ocs.base.internal.safeparcel.b.a(parcel, b3);
        }
        PendingIntent pendingIntent = this.d;
        if (pendingIntent != null) {
            int b4 = com.oplus.ocs.base.internal.safeparcel.b.b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i);
            com.oplus.ocs.base.internal.safeparcel.b.a(parcel, b4);
        }
        com.oplus.ocs.base.internal.safeparcel.b.a(parcel, b2);
    }
}
