package com.bytedance.ttgame.perfsight.adapter;

import android.content.Context;
import android.util.ArrayMap;
import com.bytedance.apm.constant.a;
import kotlin.Metadata;

/* compiled from: IAgentPlugin.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001e\u0010\n\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0007H&¨\u0006\u0010"}, d2 = {"Lcom/bytedance/ttgame/perfsight/adapter/IAgentPlugin;", "", "getDesc", "", "isOpen", "", "onInit", "", "context", "Landroid/content/Context;", "onSampleData", "data", "Landroid/util/ArrayMap;", "", a.ON_START, "onStop", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface IAgentPlugin {
    String getDesc();

    boolean isOpen();

    void onInit(Context context);

    void onSampleData(ArrayMap<String, Double> data);

    void onStart();

    void onStop();
}
