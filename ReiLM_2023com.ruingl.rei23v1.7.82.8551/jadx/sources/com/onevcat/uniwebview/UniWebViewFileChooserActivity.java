package com.onevcat.uniwebview;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.webkit.WebChromeClient;
import com.moba.unityplugin.AndroidUtile;
import java.io.File;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class UniWebViewFileChooserActivity extends Activity {
    static final String CHROME_CLIENT_BINDER_KEY = "chromeClient";
    private static final int FILECHOOSER_RESULTCODE = 19238467;
    private static final int WRITE_EXTERNAL_STORAGE_REQUEST_CODE = 19238468;
    static Activity mainActivity;
    private UniWebViewChromeClient chromeClient;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 18) {
            this.chromeClient = (UniWebViewChromeClient) ((ObjectWrapperForBinder) getIntent().getExtras().getBinder(CHROME_CLIENT_BINDER_KEY)).getData();
        }
        if (!CheckPermissions()) {
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"}, WRITE_EXTERNAL_STORAGE_REQUEST_CODE);
        } else {
            startFileChooserActivity();
        }
    }

    boolean CheckPermissions() {
        if (Build.VERSION.SDK_INT >= 23) {
            return checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0 && checkSelfPermission("android.permission.CAMERA") == 0;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == WRITE_EXTERNAL_STORAGE_REQUEST_CODE) {
            if (iArr[0] == 0) {
                startFileChooserActivity();
                return;
            }
            UniWebViewChromeClient uniWebViewChromeClient = this.chromeClient;
            if (uniWebViewChromeClient != null) {
                uniWebViewChromeClient.receivedFileValue(null, false);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(final int i, final int i2, final Intent intent) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewFileChooserActivity.1
            @Override // java.lang.Runnable
            public void run() {
                new Thread(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewFileChooserActivity.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (i == UniWebViewFileChooserActivity.FILECHOOSER_RESULTCODE) {
                            if (i2 == -1) {
                                if (UniWebViewFileChooserActivity.this.chromeClient != null) {
                                    UniWebViewFileChooserActivity.this.chromeClient.receivedFileValue(intent, true);
                                }
                            } else if (UniWebViewFileChooserActivity.this.chromeClient != null) {
                                UniWebViewFileChooserActivity.this.chromeClient.receivedFileValue(null, false);
                            }
                        }
                    }
                }).start();
            }
        }, 200L);
        super.onActivityResult(i, i2, intent);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00de A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:2:0x0000, B:32:0x004d, B:34:0x0075, B:35:0x007c, B:36:0x008a, B:38:0x0090, B:43:0x002f, B:5:0x00a0, B:8:0x00be, B:10:0x00c4, B:12:0x00c7, B:14:0x00cf, B:15:0x00d8, B:17:0x00de, B:19:0x00e5, B:20:0x00ec, B:24:0x00ea), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e5 A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:2:0x0000, B:32:0x004d, B:34:0x0075, B:35:0x007c, B:36:0x008a, B:38:0x0090, B:43:0x002f, B:5:0x00a0, B:8:0x00be, B:10:0x00c4, B:12:0x00c7, B:14:0x00cf, B:15:0x00d8, B:17:0x00de, B:19:0x00e5, B:20:0x00ec, B:24:0x00ea), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ea A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:2:0x0000, B:32:0x004d, B:34:0x0075, B:35:0x007c, B:36:0x008a, B:38:0x0090, B:43:0x002f, B:5:0x00a0, B:8:0x00be, B:10:0x00c4, B:12:0x00c7, B:14:0x00cf, B:15:0x00d8, B:17:0x00de, B:19:0x00e5, B:20:0x00ec, B:24:0x00ea), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:2:0x0000, B:32:0x004d, B:34:0x0075, B:35:0x007c, B:36:0x008a, B:38:0x0090, B:43:0x002f, B:5:0x00a0, B:8:0x00be, B:10:0x00c4, B:12:0x00c7, B:14:0x00cf, B:15:0x00d8, B:17:0x00de, B:19:0x00e5, B:20:0x00ec, B:24:0x00ea), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void startFileChooserActivity() {
        String str;
        File file;
        Intent intent;
        WebChromeClient.FileChooserParams fileChooserParams;
        String[] acceptTypes;
        try {
            Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent2.resolveActivity(getPackageManager()) != null) {
                try {
                    file = this.chromeClient.createImageFile();
                    try {
                        str = file.getAbsolutePath();
                        try {
                            intent2.putExtra("PhotoPath", str);
                        } catch (Throwable th) {
                            th = th;
                            Logger.getInstance().critical("Error while creating image file. Throwable: " + th.toString());
                            if (file == null) {
                            }
                            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent.addCategory("android.intent.category.OPENABLE");
                            fileChooserParams = this.chromeClient.getFileChooserParams();
                            intent.setType("*/*");
                            if (Build.VERSION.SDK_INT >= 21) {
                                intent.putExtra("android.intent.extra.MIME_TYPES", fileChooserParams.getAcceptTypes());
                            }
                            if (Build.VERSION.SDK_INT >= 18) {
                            }
                            if (intent2 == null) {
                            }
                            Intent intent3 = new Intent("android.intent.action.CHOOSER");
                            intent3.putExtra("android.intent.extra.TITLE", "Image Chooser");
                            intent3.putExtra("android.intent.extra.INTENT", intent);
                            intent3.putExtra("android.intent.extra.INITIAL_INTENTS", r2);
                            startActivityForResult(intent3, FILECHOOSER_RESULTCODE);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = "";
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = "";
                    file = null;
                }
                if (file == null) {
                    Uri GetFileUri = AndroidUtile.GetFileUri(this, file);
                    this.chromeClient.setCameraPhotoPath("file:" + str);
                    this.chromeClient.setCameraFile(file);
                    intent2.putExtra("output", GetFileUri);
                    if (Build.VERSION.SDK_INT >= 21) {
                        intent2.addFlags(2);
                        intent2.addFlags(1);
                    }
                    Iterator<ResolveInfo> it = getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                    while (it.hasNext()) {
                        grantUriPermission(it.next().activityInfo.packageName, GetFileUri, 3);
                    }
                } else {
                    intent2 = null;
                }
            }
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            fileChooserParams = this.chromeClient.getFileChooserParams();
            intent.setType("*/*");
            if (Build.VERSION.SDK_INT >= 21 && fileChooserParams != null && (acceptTypes = fileChooserParams.getAcceptTypes()) != null && acceptTypes.length >= 1 && !acceptTypes[0].equals("")) {
                intent.putExtra("android.intent.extra.MIME_TYPES", fileChooserParams.getAcceptTypes());
            }
            if (Build.VERSION.SDK_INT >= 18) {
                intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            }
            Parcelable[] parcelableArr = intent2 == null ? new Intent[]{intent2} : new Intent[0];
            Intent intent32 = new Intent("android.intent.action.CHOOSER");
            intent32.putExtra("android.intent.extra.TITLE", "Image Chooser");
            intent32.putExtra("android.intent.extra.INTENT", intent);
            intent32.putExtra("android.intent.extra.INITIAL_INTENTS", parcelableArr);
            startActivityForResult(intent32, FILECHOOSER_RESULTCODE);
        } catch (Throwable unused) {
        }
    }
}
