package com.oplus.ocs.base.internal.safeparcel;

import android.os.Parcel;
import androidx.core.internal.view.SupportMenu;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: com.oplus.ocs.base.internal.safeparcel.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0130a extends RuntimeException {
        public C0130a(String str) {
            super(str);
        }
    }

    public static int a(Parcel parcel, int i) {
        c(parcel, i);
        return parcel.readInt();
    }

    public static int b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    private static void c(Parcel parcel, int i) {
        int b2 = b(parcel, i);
        if (b2 == 4) {
            return;
        }
        throw new C0130a("Expected size 4 got " + b2 + " (0x" + Integer.toHexString(b2) + ")");
    }
}
