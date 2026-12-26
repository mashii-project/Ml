package com.google.android.play.core.assetpacks;

/* loaded from: classes2.dex */
final class cy {

    /* renamed from: a, reason: collision with root package name */
    private final int f3125a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3126b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3127c;
    private final long d;
    private final int e;

    cy() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public cy(int i, String str, long j, long j2, int i2) {
        this();
        this.f3125a = i;
        this.f3126b = str;
        this.f3127c = j;
        this.d = j2;
        this.e = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f3125a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.f3126b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return this.f3127c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long d() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof cy) {
            cy cyVar = (cy) obj;
            if (this.f3125a == cyVar.a() && ((str = this.f3126b) != null ? str.equals(cyVar.b()) : cyVar.b() == null) && this.f3127c == cyVar.c() && this.d == cyVar.d() && this.e == cyVar.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (this.f3125a ^ 1000003) * 1000003;
        String str = this.f3126b;
        int hashCode = str == null ? 0 : str.hashCode();
        long j = this.f3127c;
        long j2 = this.d;
        return ((((((i ^ hashCode) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.e;
    }

    public String toString() {
        int i = this.f3125a;
        String str = this.f3126b;
        long j = this.f3127c;
        long j2 = this.d;
        int i2 = this.e;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 157);
        sb.append("SliceCheckpoint{fileExtractionStatus=");
        sb.append(i);
        sb.append(", filePath=");
        sb.append(str);
        sb.append(", fileOffset=");
        sb.append(j);
        sb.append(", remainingBytes=");
        sb.append(j2);
        sb.append(", previousChunk=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }
}
