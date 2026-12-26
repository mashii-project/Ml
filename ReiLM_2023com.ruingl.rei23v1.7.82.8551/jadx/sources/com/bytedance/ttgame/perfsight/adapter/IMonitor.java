package com.bytedance.ttgame.perfsight.adapter;

import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IMonitor.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&¨\u0006\b"}, d2 = {"Lcom/bytedance/ttgame/perfsight/adapter/IMonitor;", "", "getParamsBeforeUpload", "Lorg/json/JSONObject;", "upload", "", "header", "data", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface IMonitor {
    JSONObject getParamsBeforeUpload();

    boolean upload(JSONObject header, JSONObject data);
}
