package gsdk.impl.webview.isolate;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;

/* compiled from: IH5ChooseFilePresenter.java */
/* loaded from: classes3.dex */
public interface ag {
    void a(int i, int i2, Intent intent);

    void a(ValueCallback<Uri[]> valueCallback);

    void a(ValueCallback<Uri[]> valueCallback, String str, String str2);

    void b(int i, int i2, Intent intent);

    void b(ValueCallback<Uri> valueCallback);

    void b(ValueCallback<Uri> valueCallback, String str, String str2);

    void c(int i, int i2, Intent intent);
}
