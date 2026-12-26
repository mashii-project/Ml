package com.bytedance.ttgame.module.screenrecord.recoder;

import android.app.Activity;
import android.content.Intent;

/* compiled from: IScreenRecordHandler.kt */
/* loaded from: classes2.dex */
public interface IScreenRecordHandler {
    void onActivityResult(Activity activity, int i, int i2, Intent intent);

    void onCreate(Activity activity, Intent intent);

    void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr);
}
