package com.bytedance.crash;

import android.app.ApplicationExitInfo;

/* loaded from: classes.dex */
public interface IExitReasonCallback {
    void findOneExitReason(ApplicationExitInfo applicationExitInfo);
}
