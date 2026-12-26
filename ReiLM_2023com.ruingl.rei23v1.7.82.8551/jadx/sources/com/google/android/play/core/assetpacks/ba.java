package com.google.android.play.core.assetpacks;

import java.util.Map;

/* loaded from: classes2.dex */
final class ba extends AssetPackStates {

    /* renamed from: a, reason: collision with root package name */
    private final long f3001a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, AssetPackState> f3002b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(long j, Map<String, AssetPackState> map) {
        this.f3001a = j;
        this.f3002b = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackStates) {
            AssetPackStates assetPackStates = (AssetPackStates) obj;
            if (this.f3001a == assetPackStates.totalBytes() && this.f3002b.equals(assetPackStates.packStates())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f3001a;
        return this.f3002b.hashCode() ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackStates
    public final Map<String, AssetPackState> packStates() {
        return this.f3002b;
    }

    public final String toString() {
        long j = this.f3001a;
        String valueOf = String.valueOf(this.f3002b);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 61);
        sb.append("AssetPackStates{totalBytes=");
        sb.append(j);
        sb.append(", packStates=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.play.core.assetpacks.AssetPackStates
    public final long totalBytes() {
        return this.f3001a;
    }
}
