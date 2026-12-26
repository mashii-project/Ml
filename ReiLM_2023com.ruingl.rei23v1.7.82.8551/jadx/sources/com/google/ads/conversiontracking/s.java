package com.google.ads.conversiontracking;

import net.aihelp.core.net.mqtt.codec.DISCONNECT;
import net.aihelp.core.net.mqtt.codec.PINGREQ;
import net.aihelp.core.net.mqtt.codec.PINGRESP;
import net.aihelp.core.net.mqtt.codec.UNSUBACK;
import okio.Utf8;

/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f2886a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f2887b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f2888c = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, UNSUBACK.TYPE, PINGREQ.TYPE, PINGRESP.TYPE, DISCONNECT.TYPE, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
    private static final byte[] d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, UNSUBACK.TYPE, PINGREQ.TYPE, PINGRESP.TYPE, DISCONNECT.TYPE, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, Utf8.REPLACEMENT_BYTE, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    private static char[] a(byte[] bArr, int i, int i2, char[] cArr, int i3, char[] cArr2) {
        int i4 = (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0) | (i2 > 2 ? (bArr[i + 2] << 24) >>> 24 : 0);
        if (i2 == 1) {
            cArr[i3] = cArr2[i4 >>> 18];
            cArr[i3 + 1] = cArr2[(i4 >>> 12) & 63];
            cArr[i3 + 2] = '=';
            cArr[i3 + 3] = '=';
            return cArr;
        }
        if (i2 == 2) {
            cArr[i3] = cArr2[i4 >>> 18];
            cArr[i3 + 1] = cArr2[(i4 >>> 12) & 63];
            cArr[i3 + 2] = cArr2[(i4 >>> 6) & 63];
            cArr[i3 + 3] = '=';
            return cArr;
        }
        if (i2 != 3) {
            return cArr;
        }
        cArr[i3] = cArr2[i4 >>> 18];
        cArr[i3 + 1] = cArr2[(i4 >>> 12) & 63];
        cArr[i3 + 2] = cArr2[(i4 >>> 6) & 63];
        cArr[i3 + 3] = cArr2[i4 & 63];
        return cArr;
    }

    @Deprecated
    public static String a(byte[] bArr, boolean z) {
        return a(bArr, 0, bArr.length, f2887b, z);
    }

    public static String a(byte[] bArr, int i, int i2, char[] cArr, boolean z) {
        char[] a2 = a(bArr, i, i2, cArr, Integer.MAX_VALUE);
        int length = a2.length;
        while (!z && length > 0 && a2[length - 1] == '=') {
            length--;
        }
        return new String(a2, 0, length);
    }

    static char[] a(byte[] bArr, int i, int i2, char[] cArr, int i3) {
        int i4 = ((i2 + 2) / 3) * 4;
        char[] cArr2 = new char[i4 + (i4 / i3)];
        int i5 = i2 - 2;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < i5) {
            int i9 = ((bArr[i6 + i] << 24) >>> 8) | ((bArr[(i6 + 1) + i] << 24) >>> 16) | ((bArr[(i6 + 2) + i] << 24) >>> 24);
            cArr2[i7] = cArr[i9 >>> 18];
            int i10 = i7 + 1;
            cArr2[i10] = cArr[(i9 >>> 12) & 63];
            cArr2[i7 + 2] = cArr[(i9 >>> 6) & 63];
            cArr2[i7 + 3] = cArr[i9 & 63];
            i8 += 4;
            if (i8 == i3) {
                cArr2[i7 + 4] = '\n';
                i7 = i10;
                i8 = 0;
            }
            i6 += 3;
            i7 += 4;
        }
        if (i6 < i2) {
            a(bArr, i6 + i, i2 - i6, cArr2, i7, cArr);
            if (i8 + 4 == i3) {
                cArr2[i7 + 4] = '\n';
            }
        }
        return cArr2;
    }
}
