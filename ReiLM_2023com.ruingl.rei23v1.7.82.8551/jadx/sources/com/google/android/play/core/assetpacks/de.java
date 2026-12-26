package com.google.android.play.core.assetpacks;

import com.bytedance.librarian.c;
import java.util.Arrays;

/* loaded from: classes2.dex */
final class de {

    /* renamed from: a, reason: collision with root package name */
    private final String f3142a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3143b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3144c;
    private final boolean d;
    private final boolean e;
    private final byte[] f;

    de() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public de(String str, long j, int i, boolean z, boolean z2, byte[] bArr) {
        this();
        this.f3142a = str;
        this.f3143b = j;
        this.f3144c = i;
        this.d = z;
        this.e = z2;
        this.f = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static de a(String str, long j, int i, boolean z, byte[] bArr, boolean z2) {
        return new de(str, j, i, z, z2, bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        if (d() == null) {
            return false;
        }
        return d().endsWith(c.a.SEPARATOR);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean c() {
        return f() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.f3142a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long e() {
        return this.f3143b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof de) {
            de deVar = (de) obj;
            String str = this.f3142a;
            if (str != null ? str.equals(deVar.d()) : deVar.d() == null) {
                if (this.f3143b == deVar.e() && this.f3144c == deVar.f() && this.d == deVar.g() && this.e == deVar.h()) {
                    if (Arrays.equals(this.f, deVar instanceof de ? deVar.f : deVar.i())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f3144c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h() {
        return this.e;
    }

    public int hashCode() {
        String str = this.f3142a;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.f3143b;
        return ((((((((((hashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.f3144c) * 1000003) ^ (true != this.d ? 1237 : 1231)) * 1000003) ^ (true == this.e ? 1231 : 1237)) * 1000003) ^ Arrays.hashCode(this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] i() {
        return this.f;
    }

    public String toString() {
        String str = this.f3142a;
        long j = this.f3143b;
        int i = this.f3144c;
        boolean z = this.d;
        boolean z2 = this.e;
        String arrays = Arrays.toString(this.f);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 126 + String.valueOf(arrays).length());
        sb.append("ZipEntry{name=");
        sb.append(str);
        sb.append(", size=");
        sb.append(j);
        sb.append(", compressionMethod=");
        sb.append(i);
        sb.append(", isPartial=");
        sb.append(z);
        sb.append(", isEndOfArchive=");
        sb.append(z2);
        sb.append(", headerBytes=");
        sb.append(arrays);
        sb.append("}");
        return sb.toString();
    }
}
