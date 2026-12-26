package net.aihelp.ui.webkit;

import android.R;
import android.content.ClipData;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import java.io.File;
import net.aihelp.config.AIHelpContext;
import net.aihelp.core.util.bus.EventBus;
import net.aihelp.core.util.permission.AIHelpPermissions;
import net.aihelp.data.event.UpdateTitleEvent;
import net.aihelp.ui.cs.IntentUrlFragment;
import net.aihelp.ui.helper.AttachmentHelper;

/* loaded from: classes3.dex */
public class AIHelpWebChromeClient extends WebChromeClient {
    public static final int REQUEST_CODE = 1;
    private final Fragment fragment;
    private ViewGroup fullScreenContainer;
    private View mCustomView = null;
    private ValueCallback<Uri[]> mUploadCallbackAboveL;
    private ValueCallback<Uri> mUploadMessage;
    private final AIHelpWebProgress webProgress;
    private Window window;

    public AIHelpWebChromeClient(Fragment fragment, AIHelpWebProgress aIHelpWebProgress) {
        this.fragment = fragment;
        this.webProgress = aIHelpWebProgress;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        Window window = fragment.getActivity().getWindow();
        this.window = window;
        this.fullScreenContainer = (ViewGroup) window.getDecorView().findViewById(R.id.content);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
        if (view == null || this.fullScreenContainer == null) {
            return;
        }
        this.mCustomView = view;
        view.setBackgroundColor(Color.parseColor("#000000"));
        this.fullScreenContainer.addView(this.mCustomView);
        this.window.setFlags(1024, 1024);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        ViewGroup viewGroup;
        super.onHideCustomView();
        View view = this.mCustomView;
        if (view == null || (viewGroup = this.fullScreenContainer) == null) {
            return;
        }
        viewGroup.removeView(view);
        this.mCustomView = null;
        WindowManager.LayoutParams attributes = this.window.getAttributes();
        attributes.flags &= -1025;
        this.window.setAttributes(attributes);
        this.window.clearFlags(512);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        if (TextUtils.isEmpty(str) || "AIHelp".equals(str) || "about:blank".equals(str) || !(this.fragment instanceof IntentUrlFragment)) {
            return;
        }
        EventBus.getDefault().post(new UpdateTitleEvent(str));
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        this.webProgress.setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        this.mUploadCallbackAboveL = valueCallback;
        tryGetFileFromData();
        return true;
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        this.mUploadMessage = valueCallback;
        tryGetFileFromData();
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        this.mUploadMessage = valueCallback;
        tryGetFileFromData();
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        this.mUploadMessage = valueCallback;
        tryGetFileFromData();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x001d A[Catch: Exception -> 0x006e, TryCatch #0 {Exception -> 0x006e, blocks: (B:4:0x0003, B:6:0x0007, B:15:0x0013, B:16:0x0019, B:18:0x001d, B:20:0x002b, B:21:0x003b, B:24:0x0043, B:27:0x0049, B:29:0x0057, B:30:0x0062, B:31:0x006b, B:34:0x0068), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[Catch: Exception -> 0x006e, TryCatch #0 {Exception -> 0x006e, blocks: (B:4:0x0003, B:6:0x0007, B:15:0x0013, B:16:0x0019, B:18:0x001d, B:20:0x002b, B:21:0x003b, B:24:0x0043, B:27:0x0049, B:29:0x0057, B:30:0x0062, B:31:0x006b, B:34:0x0068), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri uri;
        if (i != 1) {
            return;
        }
        try {
            if (this.mUploadMessage == null && this.mUploadCallbackAboveL == null) {
                return;
            }
            if (intent != null && i2 == -1) {
                uri = intent.getData();
                if (this.mUploadCallbackAboveL == null) {
                    String copyAndGetFilePath = AttachmentHelper.copyAndGetFilePath(AIHelpContext.getInstance().getContext(), uri);
                    this.mUploadCallbackAboveL.onReceiveValue(copyAndGetFilePath != null ? new Uri[]{Uri.fromFile(new File(copyAndGetFilePath))} : null);
                    this.mUploadCallbackAboveL = null;
                    return;
                }
                ValueCallback<Uri> valueCallback = this.mUploadMessage;
                if (valueCallback != null) {
                    if (uri != null) {
                        String copyAndGetFilePath2 = AttachmentHelper.copyAndGetFilePath(AIHelpContext.getInstance().getContext(), uri);
                        this.mUploadMessage.onReceiveValue(copyAndGetFilePath2 != null ? Uri.fromFile(new File(copyAndGetFilePath2)) : null);
                    } else {
                        valueCallback.onReceiveValue(null);
                    }
                    this.mUploadMessage = null;
                    return;
                }
                return;
            }
            uri = null;
            if (this.mUploadCallbackAboveL == null) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cancelChooseFileDialog() {
        ValueCallback<Uri[]> valueCallback = this.mUploadCallbackAboveL;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.mUploadCallbackAboveL = null;
        }
        ValueCallback<Uri> valueCallback2 = this.mUploadMessage;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
            this.mUploadMessage = null;
        }
    }

    private void onActivityResultAboveL(int i, int i2, Intent intent) {
        Uri[] uriArr;
        if (i != 1 || this.mUploadCallbackAboveL == null) {
            return;
        }
        if (i2 != -1 || intent == null) {
            uriArr = null;
        } else {
            String dataString = intent.getDataString();
            ClipData clipData = Build.VERSION.SDK_INT >= 16 ? intent.getClipData() : null;
            if (clipData != null) {
                uriArr = new Uri[clipData.getItemCount()];
                for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                    uriArr[i3] = clipData.getItemAt(i3).getUri();
                }
            } else {
                uriArr = null;
            }
            if (dataString != null) {
                uriArr = new Uri[]{Uri.parse(dataString)};
            }
        }
        if (uriArr != null) {
            this.mUploadCallbackAboveL.onReceiveValue(uriArr);
            this.mUploadCallbackAboveL = null;
        } else {
            this.mUploadCallbackAboveL.onReceiveValue(null);
            this.mUploadCallbackAboveL = null;
        }
    }

    private void tryGetFileFromData() {
        AIHelpPermissions.getInstance().setHost(this.fragment).setRequestCode(1001).setRequestPermission(Build.VERSION.SDK_INT >= 16 ? "android.permission.READ_EXTERNAL_STORAGE" : "").request();
    }
}
