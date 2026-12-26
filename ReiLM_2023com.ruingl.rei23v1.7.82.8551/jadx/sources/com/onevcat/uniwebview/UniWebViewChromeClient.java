package com.onevcat.uniwebview;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.EditText;
import com.moba.unityplugin.AndroidUtile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes2.dex */
public class UniWebViewChromeClient extends VideoEnabledWebChromeClient {
    private Activity activity;
    private AlertDialog alertDialog;
    private ValueCallback<Uri[]> callback;
    private File cameraFile;
    private String cameraPhotoPath;
    private UniWebViewDialog dialog;
    private WebChromeClient.FileChooserParams params;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AlertDialog getAlertDialog() {
        return this.alertDialog;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UniWebViewChromeClient(Activity activity, View view, ViewGroup viewGroup, View view2, UniWebView uniWebView, UniWebViewDialog uniWebViewDialog) {
        super(view, viewGroup, view2, uniWebView);
        this.activity = activity;
        this.dialog = uniWebViewDialog;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback<Uri[]> valueCallback2 = this.callback;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        this.callback = valueCallback;
        this.params = fileChooserParams;
        UniWebViewFileChooserActivity.mainActivity = this.activity;
        Intent intent = new Intent(this.activity, (Class<?>) UniWebViewFileChooserActivity.class);
        Bundle bundle = new Bundle();
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder("chromeClient", new ObjectWrapperForBinder(this));
            intent.putExtras(bundle);
        }
        try {
            this.activity.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewChromeClient.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        if (UniWebViewChromeClient.this.dialog.getPermissionTrustDomains().contains(new URL(permissionRequest.getOrigin().toString()).getHost())) {
                            PermissionRequest permissionRequest2 = permissionRequest;
                            permissionRequest2.grant(permissionRequest2.getResources());
                        } else {
                            permissionRequest.deny();
                        }
                    } catch (MalformedURLException unused) {
                        permissionRequest.deny();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WebChromeClient.FileChooserParams getFileChooserParams() {
        return this.params;
    }

    private void showAlert() {
        if (this.dialog.getImmersiveMode()) {
            this.alertDialog.getWindow().setFlags(8, 8);
            this.alertDialog.show();
            this.alertDialog.getWindow().getDecorView().setSystemUiVisibility(this.dialog.getWindow().getDecorView().getSystemUiVisibility());
            this.alertDialog.getWindow().clearFlags(8);
            return;
        }
        this.alertDialog.show();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        this.alertDialog = new AlertDialog.Builder(this.dialog.getContext()).setTitle(str).setMessage(str2).setCancelable(false).setIcon(R.drawable.ic_dialog_alert).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewChromeClient.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                jsResult.confirm();
                UniWebViewChromeClient.this.alertDialog = null;
            }
        }).create();
        showAlert();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        this.alertDialog = new AlertDialog.Builder(this.dialog.getContext()).setTitle(str).setMessage(str2).setIcon(R.drawable.ic_dialog_info).setCancelable(false).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewChromeClient.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                jsResult.confirm();
                UniWebViewChromeClient.this.alertDialog = null;
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewChromeClient.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                jsResult.cancel();
                UniWebViewChromeClient.this.alertDialog = null;
            }
        }).create();
        showAlert();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, final JsPromptResult jsPromptResult) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.dialog.getContext());
        builder.setTitle(str).setMessage(str2).setIcon(R.drawable.ic_dialog_info).setCancelable(false);
        final EditText editText = new EditText(this.dialog.getContext());
        editText.setSingleLine();
        builder.setView(editText);
        builder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewChromeClient.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Editable text = editText.getText();
                String obj = text != null ? text.toString() : "";
                dialogInterface.dismiss();
                jsPromptResult.confirm(obj);
                UniWebViewChromeClient.this.alertDialog = null;
            }
        });
        builder.setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewChromeClient.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                jsPromptResult.cancel();
                UniWebViewChromeClient.this.alertDialog = null;
            }
        });
        this.alertDialog = builder.create();
        showAlert();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog != null && uniWebViewDialog.getWebView() != null) {
            return this.dialog.getWebView().getDefaultVideoPoster();
        }
        return super.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.invoke(str, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void receivedFileValue(Intent intent, boolean z) {
        Uri[] uriArr;
        ClipData clipData;
        if (intent != null) {
            String dataString = intent.getDataString();
            ArrayList arrayList = new ArrayList();
            if (dataString != null) {
                arrayList.add(Uri.parse(dataString));
            } else {
                ClipData clipData2 = Build.VERSION.SDK_INT >= 16 ? intent.getClipData() : null;
                if (clipData2 != null) {
                    for (int i = 0; i < clipData2.getItemCount(); i++) {
                        arrayList.add(clipData2.getItemAt(i).getUri());
                    }
                }
            }
            if (arrayList.isEmpty()) {
                if (z && this.cameraPhotoPath != null) {
                    if (Build.VERSION.SDK_INT >= 16 && (clipData = intent.getClipData()) != null) {
                        uriToFilename(clipData.getItemAt(0).getUri());
                    }
                    uriArr = new Uri[]{Uri.parse(this.cameraPhotoPath)};
                }
                uriArr = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Uri uri = (Uri) arrayList.get(i2);
                    String uriToFilename = uriToFilename(uri);
                    if (uriToFilename != null) {
                        arrayList2.add(Uri.fromFile(new File(uriToFilename)));
                    } else {
                        try {
                            InputStream openInputStream = this.activity.getContentResolver().openInputStream(uri);
                            File createTempFile = createTempFile(uri);
                            copyInputStreamToFile(openInputStream, createTempFile);
                            arrayList2.add(Uri.fromFile(createTempFile));
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                            Logger.getInstance().critical("Can not get correct path on disk storage.");
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            Logger.getInstance().critical("Can not get correct path on disk storage.");
                        }
                    }
                }
                uriArr = (Uri[]) arrayList2.toArray(new Uri[0]);
            }
        } else {
            if (z && this.cameraPhotoPath != null) {
                uriArr = new Uri[]{AndroidUtile.GetFileUri(this.activity, getCameraFile())};
            }
            uriArr = null;
        }
        ValueCallback<Uri[]> valueCallback = this.callback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
        this.callback = null;
        this.params = null;
    }

    private void copyInputStreamToFile(InputStream inputStream, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    inputStream.close();
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String uriToFilename(Uri uri) {
        return ProviderPathConverter.getPath(this.activity, uri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File createImageFile() throws IOException {
        return File.createTempFile("IMAGE_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + "_", ".png", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    File createTempFile(Uri uri) throws IOException {
        Cursor query = Build.VERSION.SDK_INT >= 16 ? this.activity.getContentResolver().query(uri, null, null, null, null, null) : null;
        String string = (query == null || !query.moveToFirst()) ? "" : query.getString(query.getColumnIndex("_display_name"));
        if (query != null) {
            query.close();
        }
        return File.createTempFile(string, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCameraFile(File file) {
        this.cameraFile = file;
    }

    File getCameraFile() {
        return this.cameraFile;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCameraPhotoPath(String str) {
        this.cameraPhotoPath = str;
    }

    String getCameraPhotoPath() {
        return this.cameraPhotoPath;
    }
}
