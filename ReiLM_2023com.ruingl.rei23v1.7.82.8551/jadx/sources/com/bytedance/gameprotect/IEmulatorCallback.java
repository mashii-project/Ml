package com.bytedance.gameprotect;

/* loaded from: classes.dex */
public interface IEmulatorCallback {
    void OnFailure(String str);

    void OnSuccess(boolean z, String str);
}
