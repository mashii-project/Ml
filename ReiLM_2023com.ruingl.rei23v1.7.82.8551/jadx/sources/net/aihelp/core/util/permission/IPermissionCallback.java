package net.aihelp.core.util.permission;

/* loaded from: classes3.dex */
public interface IPermissionCallback {
    void onPermissionDenied();

    void onPermissionIgnored();

    void onPermissionRational();
}
