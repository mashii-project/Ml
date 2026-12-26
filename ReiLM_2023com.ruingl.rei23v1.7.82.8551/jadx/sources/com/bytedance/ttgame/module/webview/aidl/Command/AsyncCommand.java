package com.bytedance.ttgame.module.webview.aidl.Command;

import android.content.Context;
import gsdk.impl.webview.isolate.q;
import java.util.Map;

/* loaded from: classes2.dex */
public interface AsyncCommand extends q {
    void execute(Context context, Map map, IWebAidlResultCallback iWebAidlResultCallback);

    @Override // gsdk.impl.webview.isolate.q
    String name();
}
