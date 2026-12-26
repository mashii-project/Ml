package com.google.android.play.core.assetpacks;

/* loaded from: classes2.dex */
public class AssetPackException extends com.google.android.play.core.tasks.j {

    /* renamed from: a, reason: collision with root package name */
    private final int f2934a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AssetPackException(int i) {
        super(String.format("Asset Pack Download Error(%d): %s", Integer.valueOf(i), com.google.android.play.core.assetpacks.model.a.a(i)));
        if (i == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
        this.f2934a = i;
    }

    @Override // com.google.android.play.core.tasks.j
    public int getErrorCode() {
        return this.f2934a;
    }
}
