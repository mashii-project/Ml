package com.google.android.play.core.assetpacks;

import com.benchmark.BXResult;

/* loaded from: classes2.dex */
final class az extends AssetPackState {

    /* renamed from: a, reason: collision with root package name */
    private final String f2994a;

    /* renamed from: b, reason: collision with root package name */
    private final int f2995b;

    /* renamed from: c, reason: collision with root package name */
    private final int f2996c;
    private final long d;
    private final long e;
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    private final int f2997g;
    private final String h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public az(String str, int i, int i2, long j, long j2, int i3, int i4, String str2) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f2994a = str;
        this.f2995b = i;
        this.f2996c = i2;
        this.d = j;
        this.e = j2;
        this.f = i3;
        this.f2997g = i4;
        if (str2 == null) {
            throw new NullPointerException("Null versionTag");
        }
        this.h = str2;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int a() {
        return this.f2997g;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String b() {
        return this.h;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long bytesDownloaded() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackState) {
            AssetPackState assetPackState = (AssetPackState) obj;
            if (this.f2994a.equals(assetPackState.name()) && this.f2995b == assetPackState.status() && this.f2996c == assetPackState.errorCode() && this.d == assetPackState.bytesDownloaded() && this.e == assetPackState.totalBytesToDownload() && this.f == assetPackState.transferProgressPercentage() && this.f2997g == assetPackState.a() && this.h.equals(assetPackState.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int errorCode() {
        return this.f2996c;
    }

    public final int hashCode() {
        int hashCode = this.f2994a.hashCode();
        int i = this.f2995b;
        int i2 = this.f2996c;
        long j = this.d;
        long j2 = this.e;
        return ((((((((((((((hashCode ^ 1000003) * 1000003) ^ i) * 1000003) ^ i2) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f) * 1000003) ^ this.f2997g) * 1000003) ^ this.h.hashCode();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final String name() {
        return this.f2994a;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int status() {
        return this.f2995b;
    }

    public final String toString() {
        String str = this.f2994a;
        int i = this.f2995b;
        int i2 = this.f2996c;
        long j = this.d;
        long j2 = this.e;
        int i3 = this.f;
        int i4 = this.f2997g;
        String str2 = this.h;
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + BXResult.BXR_MEDIA_CODEC_DEC_ENDLESS_LOOPER + str2.length());
        sb.append("AssetPackState{name=");
        sb.append(str);
        sb.append(", status=");
        sb.append(i);
        sb.append(", errorCode=");
        sb.append(i2);
        sb.append(", bytesDownloaded=");
        sb.append(j);
        sb.append(", totalBytesToDownload=");
        sb.append(j2);
        sb.append(", transferProgressPercentage=");
        sb.append(i3);
        sb.append(", updateAvailability=");
        sb.append(i4);
        sb.append(", versionTag=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final long totalBytesToDownload() {
        return this.e;
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackState
    public final int transferProgressPercentage() {
        return this.f;
    }
}
