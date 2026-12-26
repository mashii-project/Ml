package com.moba.unityplugin;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.bytedance.librarian.c;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes2.dex */
public class FileUtile {
    private static final String TAG = "MobaGame-FileUtile";
    private static AssetManager mAssetManager;
    private static Handler mHandler;
    private static ProgressDialog mProgressDialog;

    public static void UnzipResToFolder(Activity activity, final String str, final String str2, final String str3, final String str4) {
        if (mProgressDialog == null) {
            ProgressDialog progressDialog = new ProgressDialog(activity);
            mProgressDialog = progressDialog;
            progressDialog.setProgressStyle(0);
            mProgressDialog.setIndeterminate(false);
            mProgressDialog.setCancelable(true);
            mProgressDialog.show();
        }
        mHandler = new Handler(activity.getMainLooper()) { // from class: com.moba.unityplugin.FileUtile.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (FileUtile.mProgressDialog != null) {
                    FileUtile.mProgressDialog.dismiss();
                    ProgressDialog unused = FileUtile.mProgressDialog = null;
                }
                UnityBridge.sendMessage(str3, str4, "");
            }
        };
        new Thread() { // from class: com.moba.unityplugin.FileUtile.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
                if (FileUtile.mAssetManager != null) {
                    try {
                        InputStream open = FileUtile.mAssetManager.open(str);
                        if (open == null) {
                            Log.e(FileUtile.TAG, "UnzipResToFolder, can not open: " + str);
                            FileUtile.mHandler.sendEmptyMessage(2);
                            return;
                        }
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(open);
                        ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
                        byte[] bArr = new byte[4096];
                        for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                            String name = nextEntry.getName();
                            File file = new File(str2 + File.separator + name);
                            if (name.endsWith(c.a.SEPARATOR)) {
                                file.mkdirs();
                            }
                            File parentFile = file.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            while (true) {
                                int read = zipInputStream.read(bArr);
                                if (read != -1) {
                                    fileOutputStream.write(bArr, 0, read);
                                }
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        }
                        bufferedInputStream.close();
                        zipInputStream.closeEntry();
                        zipInputStream.close();
                        FileUtile.mHandler.sendEmptyMessage(0);
                        return;
                    } catch (Throwable th) {
                        Log.v("AssetsHandler.unZip EX", th.toString());
                        FileUtile.mHandler.sendEmptyMessage(3);
                        return;
                    }
                }
                Log.e(FileUtile.TAG, "UnzipResToFolder, mAssetManager is null");
                FileUtile.mHandler.sendEmptyMessage(1);
            }
        }.start();
    }

    public static void SetAssetManager(AssetManager assetManager) {
        mAssetManager = assetManager;
    }

    public static boolean IsFileExist(String str) {
        return GetFileSize(str) > 0;
    }

    public static int GetFileSize(String str) {
        AssetManager assetManager = mAssetManager;
        int i = 0;
        if (assetManager == null) {
            return 0;
        }
        InputStream inputStream = null;
        try {
            inputStream = assetManager.open(str);
            if (inputStream == null) {
                return 0;
            }
        } catch (Throwable unused) {
        }
        if (inputStream != null) {
            try {
                i = inputStream.available();
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetFileSize, available Throwable: " + th.toString());
                }
            }
            try {
                inputStream.close();
            } catch (Throwable th2) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetFileSize, close Throwable: " + th2.toString());
                }
            }
        }
        return i;
    }

    public static void ListAllFiles(String str) {
        AssetManager assetManager = mAssetManager;
        if (assetManager == null) {
            return;
        }
        try {
            assetManager.list(str);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "ListAllFiles, Throwable: " + th.toString());
            }
        }
    }

    public static byte[] ReadFile(String str) {
        InputStream inputStream;
        AssetManager assetManager = mAssetManager;
        byte[] bArr = null;
        if (assetManager == null) {
            return null;
        }
        try {
            inputStream = assetManager.open(str);
            if (inputStream == null) {
                return null;
            }
        } catch (Throwable unused) {
            inputStream = null;
        }
        if (inputStream != null) {
            int i = 0;
            try {
                i = inputStream.available();
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "ReadFile, available Throwable: " + th.toString());
                }
            }
            if (i > 0) {
                try {
                    bArr = new byte[i];
                    inputStream.read(bArr);
                } catch (Throwable th2) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "ReadFile, read Throwable: " + th2.toString());
                    }
                }
            }
            try {
                inputStream.close();
            } catch (Throwable th3) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "ReadFile, close Throwable: " + th3.toString());
                }
            }
        }
        return bArr;
    }

    public static void DeleteFolder(String str) {
        try {
            DirectoryUtil.DeleteDirectory(new File(str));
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "DeleteFolder, Throwable: " + th.toString());
            }
        }
    }
}
