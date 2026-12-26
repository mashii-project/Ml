package com.bytedance.ttgame.perfsight;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SettingsResponseData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0006\u0010\u0017\u001a\u00020\u0013J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/bytedance/ttgame/perfsight/SettingsResponseData;", "", "message", "", "data", "Lcom/bytedance/ttgame/perfsight/Data;", "(Ljava/lang/String;Lcom/bytedance/ttgame/perfsight/Data;)V", "getData", "()Lcom/bytedance/ttgame/perfsight/Data;", "setData", "(Lcom/bytedance/ttgame/perfsight/Data;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isSuccess", "toString", "perfsight_config_overseas_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SettingsResponseData {
    private Data data;

    @SerializedName("message")
    private String message;

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsResponseData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SettingsResponseData(String message, Data data) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.data = data;
    }

    public static /* synthetic */ SettingsResponseData copy$default(SettingsResponseData settingsResponseData, String str, Data data, int i, Object obj) {
        if ((i & 1) != 0) {
            str = settingsResponseData.message;
        }
        if ((i & 2) != 0) {
            data = settingsResponseData.data;
        }
        return settingsResponseData.copy(str, data);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component2, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    public final SettingsResponseData copy(String message, Data data) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new SettingsResponseData(message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsResponseData)) {
            return false;
        }
        SettingsResponseData settingsResponseData = (SettingsResponseData) other;
        return Intrinsics.areEqual(this.message, settingsResponseData.message) && Intrinsics.areEqual(this.data, settingsResponseData.data);
    }

    public final Data getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode = this.message.hashCode() * 31;
        Data data = this.data;
        return hashCode + (data == null ? 0 : data.hashCode());
    }

    public final boolean isSuccess() {
        return StringsKt.equals("success", this.message, true);
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public String toString() {
        return "SettingsResponseData(message=" + this.message + ", data=" + this.data + ')';
    }

    public /* synthetic */ SettingsResponseData(String str, Data data, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : data);
    }
}
