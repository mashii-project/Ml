package com.bytedance.ttgame.perfsight.adapter;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: ConfigProtocol.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/ttgame/perfsight/adapter/ConfigProtocol;", "Lorg/json/JSONObject;", "data", "", "(Ljava/lang/String;)V", FirebaseAnalytics.Param.CONTENT, "checkValid", "", "toString", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ConfigProtocol extends JSONObject {
    private final String content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigProtocol(String data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.content = data;
    }

    public final boolean checkValid() {
        return has("min_version") && has("preference") && has("agent") && has("scene");
    }

    @Override // org.json.JSONObject
    public String toString() {
        return this.content;
    }
}
