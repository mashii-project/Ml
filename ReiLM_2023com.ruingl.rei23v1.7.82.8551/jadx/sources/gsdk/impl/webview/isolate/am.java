package gsdk.impl.webview.isolate;

import kotlin.Metadata;

/* compiled from: SandboxUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/ttgame/module/webview/util/MimeType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MIME_TYPE_IMAGE", "MIME_TYPE_VIDEO", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public enum am {
    MIME_TYPE_IMAGE("image/*"),
    MIME_TYPE_VIDEO("video/*");

    private final String d;

    am(String str) {
        this.d = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getD() {
        return this.d;
    }
}
