package com.google.android.play.core.appupdate;

/* loaded from: classes2.dex */
final class t extends AppUpdateOptions {

    /* renamed from: a, reason: collision with root package name */
    private final int f2923a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2924b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ t(int i, boolean z) {
        this.f2923a = i;
        this.f2924b = z;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    public final boolean allowAssetPackDeletion() {
        return this.f2924b;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateOptions
    public final int appUpdateType() {
        return this.f2923a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AppUpdateOptions) {
            AppUpdateOptions appUpdateOptions = (AppUpdateOptions) obj;
            if (this.f2923a == appUpdateOptions.appUpdateType() && this.f2924b == appUpdateOptions.allowAssetPackDeletion()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2923a ^ 1000003) * 1000003) ^ (true != this.f2924b ? 1237 : 1231);
    }

    public final String toString() {
        int i = this.f2923a;
        boolean z = this.f2924b;
        StringBuilder sb = new StringBuilder(73);
        sb.append("AppUpdateOptions{appUpdateType=");
        sb.append(i);
        sb.append(", allowAssetPackDeletion=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }
}
