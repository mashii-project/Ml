package com.onevcat.uniwebview;

import android.app.Activity;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class UniWebViewManager {
    private static UniWebViewManager instance;
    private ArrayList<UniWebViewDialog> _showingWebViewDialogs;
    private HashMap<String, UniWebViewDialog> _webViewDialogDic;

    private UniWebViewManager() {
    }

    public static UniWebViewManager getInstance() {
        if (instance == null) {
            instance = new UniWebViewManager();
        }
        return instance;
    }

    public UniWebViewDialog getUniWebViewDialog(String str) {
        HashMap<String, UniWebViewDialog> hashMap = this._webViewDialogDic;
        if (hashMap == null) {
            return null;
        }
        try {
            return hashMap.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUniWebViewDialogName(UniWebViewDialog uniWebViewDialog) {
        HashMap<String, UniWebViewDialog> hashMap = this._webViewDialogDic;
        if (hashMap == null) {
            return "";
        }
        try {
            for (Map.Entry<String, UniWebViewDialog> entry : hashMap.entrySet()) {
                if (entry.getValue().equals(uniWebViewDialog)) {
                    return entry.getKey();
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeUniWebView(String str) {
        HashMap<String, UniWebViewDialog> hashMap = this._webViewDialogDic;
        if (hashMap == null) {
            return;
        }
        try {
            hashMap.remove(str);
            if (this._webViewDialogDic.size() <= 0) {
                this._webViewDialogDic = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUniWebView(String str, UniWebViewDialog uniWebViewDialog) {
        layzyCreateWebViewDialogDic();
        this._webViewDialogDic.put(str, uniWebViewDialog);
    }

    Collection<UniWebViewDialog> allDialogs() {
        HashMap<String, UniWebViewDialog> hashMap = this._webViewDialogDic;
        if (hashMap == null) {
            return null;
        }
        return hashMap.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addShowingDialog(UniWebViewDialog uniWebViewDialog) {
        layzyCreateShowingWebViewDialogs();
        try {
            if (this._showingWebViewDialogs.contains(uniWebViewDialog)) {
                return;
            }
            this._showingWebViewDialogs.add(uniWebViewDialog);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeShowingDialog(UniWebViewDialog uniWebViewDialog) {
        ArrayList<UniWebViewDialog> arrayList = this._showingWebViewDialogs;
        if (arrayList == null) {
            return;
        }
        try {
            arrayList.remove(uniWebViewDialog);
            if (this._showingWebViewDialogs.size() <= 0) {
                this._showingWebViewDialogs = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void layzyCreateWebViewDialogDic() {
        if (this._webViewDialogDic == null) {
            this._webViewDialogDic = new HashMap<>();
        }
    }

    private void layzyCreateShowingWebViewDialogs() {
        if (this._showingWebViewDialogs == null) {
            this._showingWebViewDialogs = new ArrayList<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean handleTouchEvent(UniWebViewDialog uniWebViewDialog, Activity activity, MotionEvent motionEvent) {
        boolean z;
        Collection<UniWebViewDialog> allDialogs = allDialogs();
        if (allDialogs != null) {
            z = false;
            for (UniWebViewDialog uniWebViewDialog2 : allDialogs) {
                if (uniWebViewDialog2 != null && uniWebViewDialog2 != uniWebViewDialog) {
                    try {
                        UniWebView webView = uniWebViewDialog2.getWebView();
                        if (webView != null) {
                            webView.requestFocus();
                        }
                        uniWebViewDialog2.touchFromAnotherDialog = true;
                        if (!uniWebViewDialog2.dispatchTouchEvent(motionEvent) && !z) {
                            z = false;
                            uniWebViewDialog2.touchFromAnotherDialog = false;
                        }
                        z = true;
                        uniWebViewDialog2.touchFromAnotherDialog = false;
                    } catch (Throwable th) {
                        Logger.getInstance().critical("UniWebViewManager, handleTouchEvent, Throwable: " + th.toString());
                    }
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            try {
                activity.dispatchTouchEvent(motionEvent);
            } catch (Throwable th2) {
                Logger.getInstance().critical("UniWebViewManager, handleTouchEvent, Throwable: " + th2.toString());
            }
        }
        return false;
    }
}
