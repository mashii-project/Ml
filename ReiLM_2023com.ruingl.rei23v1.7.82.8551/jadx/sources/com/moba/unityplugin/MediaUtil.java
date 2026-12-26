package com.moba.unityplugin;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.bytedance.librarian.c;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes2.dex */
public class MediaUtil {
    private static String TAG = "MediaUtil";

    public static Bitmap getBitmapFromPath(String str) {
        return BitmapFactory.decodeFile(str, getBitmapOptions(str));
    }

    public static Bitmap getBitmapFromPath(String str, int i, int i2) {
        return BitmapFactory.decodeFile(str, getBitmapOptions(str, i, i2));
    }

    public static Bitmap getBitmapFromUri(Activity activity, Uri uri) {
        return getBitmapFromUri(activity, uri, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap getBitmapFromUri(Activity activity, Uri uri, int i, int i2) {
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        r1 = null;
        Bitmap decodeFileDescriptor = null;
        try {
            parcelFileDescriptor = activity.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptor != null) {
                try {
                    try {
                        if (parcelFileDescriptor.getFileDescriptor() != null) {
                            FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                            BitmapFactory.Options bitmapOptions = getBitmapOptions(activity, uri, i, i2);
                            if (bitmapOptions == null) {
                                bitmapOptions = getBitmapOptions(getFilePathFromUri(activity, uri), i, i2);
                            }
                            decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, bitmapOptions);
                        }
                    } catch (Exception e) {
                        e = e;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "getBitmapFromUri, Exception: " + e.toString());
                        }
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException e2) {
                                if (Utile.isDebug()) {
                                    Utile.LogError(TAG, "getBitmapFromUri, IOException: " + e2.toString());
                                }
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    parcelFileDescriptor2 = parcelFileDescriptor;
                    if (parcelFileDescriptor2 != null) {
                        try {
                            parcelFileDescriptor2.close();
                        } catch (IOException e3) {
                            if (Utile.isDebug()) {
                                Utile.LogError(TAG, "getBitmapFromUri, IOException: " + e3.toString());
                            }
                        }
                    }
                    throw th;
                }
            }
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (IOException e4) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "getBitmapFromUri, IOException: " + e4.toString());
                    }
                }
            }
            return decodeFileDescriptor;
        } catch (Exception e5) {
            e = e5;
            parcelFileDescriptor = null;
        } catch (Throwable th2) {
            th = th2;
            if (parcelFileDescriptor2 != null) {
            }
            throw th;
        }
    }

    public static boolean saveFileToUri(Activity activity, String str, Uri uri) {
        String str2;
        StringBuilder sb;
        File file = new File(str);
        boolean z = false;
        if (!file.isFile()) {
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            try {
                parcelFileDescriptor = activity.getContentResolver().openFileDescriptor(uri, "w");
                if (parcelFileDescriptor != null && parcelFileDescriptor.getFileDescriptor() != null) {
                    z = copyFile(activity, AndroidUtile.GetFileUri(activity, file), uri);
                }
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (IOException e) {
                        e = e;
                        if (Utile.isDebug()) {
                            str2 = TAG;
                            sb = new StringBuilder();
                            sb.append("saveFileToUri, IOException: ");
                            sb.append(e.toString());
                            Utile.LogError(str2, sb.toString());
                        }
                    }
                }
            } catch (Throwable th) {
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (IOException e2) {
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "saveFileToUri, IOException: " + e2.toString());
                        }
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "saveFileToUri, Exception: " + e3.toString());
            }
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (IOException e4) {
                    e = e4;
                    if (Utile.isDebug()) {
                        str2 = TAG;
                        sb = new StringBuilder();
                        sb.append("saveFileToUri, IOException: ");
                        sb.append(e.toString());
                        Utile.LogError(str2, sb.toString());
                    }
                }
            }
        }
        return z;
    }

    public static boolean saveBitmapToUri(Activity activity, Bitmap bitmap, Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            OutputStream openOutputStream = activity.getContentResolver().openOutputStream(uri);
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, openOutputStream)) {
                openOutputStream.flush();
                openOutputStream.close();
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return true;
        } catch (FileNotFoundException e) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogError(TAG, "saveBitmapFromUri, FileNotFoundException: " + e.toString());
            return false;
        } catch (IOException e2) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogError(TAG, "saveBitmapFromUri, IOException: " + e2.toString());
            return false;
        }
    }

    public static boolean saveBitmapToFile(Bitmap bitmap, File file) {
        boolean z = false;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                fileOutputStream.flush();
                fileOutputStream.close();
                z = true;
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        } catch (FileNotFoundException e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "saveBitmapFormFile, FileNotFoundException: " + e.toString());
            }
        } catch (IOException e2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "saveBitmapFormFile, IOException: " + e2.toString());
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean saveFileFromUri(Activity activity, Uri uri, File file, String str) {
        if (uri != null) {
            if (str.contains("image")) {
                return saveBitmapToFile(getBitmapFromUri(activity, uri), file);
            }
            if (str.contains("video") || str.contains(MimeTypes.BASE_TYPE_AUDIO)) {
                return copyFile(activity, uri, AndroidUtile.GetFileUri(activity, file));
            }
        }
        return false;
    }

    public static Uri getUriFromMediaStoreUri(Activity activity, Uri uri) {
        Uri uri2 = null;
        try {
            Cursor query = activity.getContentResolver().query(uri, new String[]{"_id"}, null, null, null);
            query.moveToFirst();
            uri2 = ContentUris.withAppendedId(getEnvironmentUri("image"), query.getLong(query.getColumnIndexOrThrow("_id")));
            query.close();
            return uri2;
        } catch (Exception e) {
            if (!Utile.isDebug()) {
                return uri2;
            }
            Utile.LogError(TAG, "getUriFromMediaStoreUri, error: " + e.toString());
            return uri2;
        }
    }

    public static Uri addImgToAlbumUri(Activity activity, File file) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentResolver contentResolver = activity.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", file.getName());
                if (Build.VERSION.SDK_INT >= 29) {
                    contentValues.put("relative_path", "Pictures/MobileLegends");
                } else {
                    contentValues.put("_data", file.getPath());
                }
                contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis() / 1000));
                contentValues.put("mime_type", "image/JPEG");
                return contentResolver.insert(getEnvironmentUri("image/JPEG"), contentValues);
            }
            return AndroidUtile.GetFileUri(activity, file);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "addFileToAlbumUri, error: " + e.toString());
            }
            return null;
        }
    }

    public static void GetFilesFromAlbum(final Activity activity, final String str, final String str2, final String str3, final String str4, String str5) {
        String[] strArr = null;
        try {
            if (str5.equals("")) {
                str5 = "MobileLegends";
            }
            final String str6 = str5;
            if (str3.contains("image")) {
                strArr = new String[]{"_id", "_display_name", "relative_path"};
            } else if (str3.contains("video")) {
                strArr = new String[]{"_id", "_display_name", "relative_path"};
            }
            final String[] strArr2 = strArr;
            new Thread(new Runnable() { // from class: com.moba.unityplugin.MediaUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Cursor query = activity.getContentResolver().query(MediaUtil.getEnvironmentUri(str3), strArr2, "mime_type=? or mime_type=?", new String[]{str3}, "date_modified desc");
                        if (query != null) {
                            query.moveToFirst();
                            long j = query.getLong(query.getColumnIndexOrThrow(strArr2[0]));
                            String string = query.getString(query.getColumnIndexOrThrow(strArr2[1]));
                            String string2 = query.getString(query.getColumnIndexOrThrow(strArr2[2]));
                            Uri withAppendedId = ContentUris.withAppendedId(MediaUtil.getEnvironmentUri(str3), j);
                            String str7 = str4 + c.a.SEPARATOR + string;
                            if (string2.contains(str6) && withAppendedId != null) {
                                File file = new File(str7);
                                if (!file.exists()) {
                                    MediaUtil.createNewFile(str7);
                                }
                                MediaUtil.saveFileFromUri(activity, withAppendedId, file, str3);
                            }
                            while (query.moveToNext()) {
                                long j2 = query.getLong(query.getColumnIndexOrThrow(strArr2[0]));
                                String string3 = query.getString(query.getColumnIndexOrThrow(strArr2[1]));
                                String string4 = query.getString(query.getColumnIndexOrThrow(strArr2[2]));
                                Uri withAppendedId2 = ContentUris.withAppendedId(MediaUtil.getEnvironmentUri(str3), j2);
                                String str8 = str4 + c.a.SEPARATOR + string3;
                                if (string4.contains(str6) && withAppendedId2 != null) {
                                    File file2 = new File(str8);
                                    if (!file2.exists()) {
                                        MediaUtil.createNewFile(str8);
                                    }
                                    MediaUtil.saveFileFromUri(activity, withAppendedId2, file2, str3);
                                }
                            }
                            query.close();
                            UnityBridge.sendMessage(str, str2, "succeed");
                            return;
                        }
                        UnityBridge.sendMessage(str, str2, "failed");
                    } catch (Exception e) {
                        if (Utile.isDebug()) {
                            Utile.LogError(MediaUtil.TAG, "GetFilesFromAlbum, error1: " + e.toString());
                        }
                        UnityBridge.sendMessage(str, str2, "failed");
                    }
                }
            }).start();
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetFilesFromAlbum, error2: " + e.toString());
                UnityBridge.sendMessage(str, str2, "failed");
            }
        }
    }

    public static boolean GetFileFromAlbum(Activity activity, String str, String str2) {
        String[] strArr;
        try {
            File file = new File(str);
            if (!file.exists()) {
                createNewFile(str);
            }
            String mimeType = getMimeType(str);
            boolean z = true;
            if (mimeType.contains("image")) {
                strArr = new String[]{"_id", "_display_name"};
            } else {
                strArr = mimeType.contains("video") ? new String[]{"_id", "_display_name"} : null;
            }
            try {
                Cursor query = activity.getContentResolver().query(getEnvironmentUri(mimeType), strArr, "mime_type=? or mime_type=?", new String[]{mimeType}, "date_modified desc");
                if (query != null) {
                    query.moveToFirst();
                    long j = query.getLong(query.getColumnIndexOrThrow(strArr[0]));
                    boolean z2 = str2.equals(query.getString(query.getColumnIndexOrThrow(strArr[1])));
                    while (!z2 && query.moveToNext()) {
                        j = query.getLong(query.getColumnIndexOrThrow(strArr[0]));
                        if (str2.equals(query.getString(query.getColumnIndexOrThrow(strArr[1])))) {
                            break;
                        }
                    }
                    z = z2;
                    Uri withAppendedId = z ? ContentUris.withAppendedId(getEnvironmentUri(mimeType), j) : null;
                    r1 = withAppendedId != null ? saveFileFromUri(activity, withAppendedId, file, mimeType) : false;
                    query.close();
                }
            } catch (Exception e) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetFileFromAlbum, error1: " + e.toString());
                }
            }
        } catch (Exception e2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetFileFromAlbum, error2: " + e2.toString());
            }
        }
        return r1;
    }

    public static boolean SaveFileToAlbum(Activity activity, String str, String str2, String str3) {
        boolean z = false;
        try {
            String mimeType = getMimeType(str);
            DeleteFileFromAlbum(activity, mimeType, str2);
            Uri insert = activity.getContentResolver().insert(getEnvironmentUri(mimeType), initCommonContentValues(str, str2, str3));
            if (insert != null && (z = saveFileToUri(activity, str, insert))) {
                activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", insert));
            }
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SaveFileToAlbum, error: " + e.toString());
            }
        }
        return z;
    }

    public static boolean DeleteFileFromAlbum(Activity activity, String str, String str2) {
        String[] strArr;
        boolean z = false;
        try {
            if (str.contains("image")) {
                strArr = new String[]{"_id", "_display_name"};
            } else {
                strArr = str.contains("video") ? new String[]{"_id", "_display_name"} : null;
            }
            try {
                Cursor query = activity.getContentResolver().query(getEnvironmentUri(str), strArr, "mime_type=? or mime_type=?", new String[]{str}, "date_modified desc");
                if (query != null) {
                    query.moveToFirst();
                    long j = query.getLong(query.getColumnIndexOrThrow(strArr[0]));
                    String string = query.getString(query.getColumnIndexOrThrow(strArr[1]));
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "SaveFileToAlbum, displayName:" + string);
                    }
                    boolean z2 = string != null && str2.equals(string);
                    while (true) {
                        if (z2 || !query.moveToNext()) {
                            break;
                        }
                        j = query.getLong(query.getColumnIndexOrThrow(strArr[0]));
                        if (str2.equals(query.getString(query.getColumnIndexOrThrow(strArr[1])))) {
                            z2 = true;
                            break;
                        }
                    }
                    Uri withAppendedId = z2 ? ContentUris.withAppendedId(getEnvironmentUri(str), j) : null;
                    if (withAppendedId != null && activity.getContentResolver().delete(withAppendedId, null, null) == 1) {
                        z = true;
                    }
                    query.close();
                }
            } catch (Exception e) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "DeleteFileFromAlbum, error1: " + e.toString());
                }
            }
        } catch (Exception e2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "DeleteFileFromAlbum, error2: " + e2.toString());
            }
        }
        return z;
    }

    private static ContentValues initCommonContentValues(String str, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        File file = new File(str);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String mimeType = getMimeType(str);
        if (str3.equals("")) {
            str3 = "MobileLegends";
        }
        if (mimeType.contains("image")) {
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + c.a.SEPARATOR + str3);
            contentValues.put("datetaken", Long.valueOf(currentTimeMillis));
            contentValues.put("mime_type", mimeType);
        } else if (mimeType.contains("video")) {
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES + c.a.SEPARATOR + str3);
            contentValues.put("datetaken", Long.valueOf(currentTimeMillis));
            contentValues.put("mime_type", mimeType);
        }
        contentValues.put("title", str2);
        contentValues.put("_display_name", str2);
        contentValues.put("date_modified", Long.valueOf(currentTimeMillis));
        contentValues.put("date_added", Long.valueOf(currentTimeMillis));
        contentValues.put("_size", Long.valueOf(file.length()));
        return contentValues;
    }

    public static String getMimeType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null;
        if (mimeTypeFromExtension == null) {
            try {
                mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str.substring(str.lastIndexOf(c.a.DOT))));
            } catch (Exception e) {
                if (Utile.isDebug()) {
                    Utile.LogDebug(TAG, "getMimeType, Exception: " + e.toString());
                }
            }
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "getMimeType, type: " + mimeTypeFromExtension);
        }
        return mimeTypeFromExtension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File createNewFile(String str) {
        File file = new File(str);
        File file2 = new File(file.getParent());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        try {
            file.createNewFile();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "createNewFile, error: " + th.toString());
            }
        }
        return file;
    }

    public static File createNewFile(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, str2);
        try {
            file2.createNewFile();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "createNewFile, error: " + th.toString());
            }
        }
        return file2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean copyFile(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        boolean z = false;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.flush();
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "copyFile, error: " + th.toString());
                    }
                    fileInputStream = fileInputStream2;
                    if (fileOutputStream != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    return z;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th4) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "copyFile, close error: " + th4.toString());
                }
            }
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th5) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "copyFile, close error: " + th5.toString());
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean copyFile(Activity activity, Uri uri, Uri uri2) {
        OutputStream outputStream;
        InputStream inputStream;
        ContentResolver contentResolver = activity.getContentResolver();
        boolean z = false;
        if (contentResolver != null) {
            OutputStream outputStream2 = null;
            try {
                inputStream = contentResolver.openInputStream(uri);
                try {
                    outputStream2 = contentResolver.openOutputStream(uri2);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        outputStream2.write(bArr, 0, read);
                    }
                    outputStream2.flush();
                    outputStream2.flush();
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    OutputStream outputStream3 = outputStream2;
                    outputStream2 = inputStream;
                    outputStream = outputStream3;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "copyFile, error: " + th.toString());
                    }
                    InputStream inputStream2 = outputStream2;
                    outputStream2 = outputStream;
                    inputStream = inputStream2;
                    if (outputStream2 != null) {
                    }
                    if (inputStream != null) {
                    }
                    return z;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
            }
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (Throwable th3) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "copyFile, close error: " + th3.toString());
                    }
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th4) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "copyFile, close error: " + th4.toString());
                    }
                }
            }
        }
        return z;
    }

    public static Uri getEnvironmentUri(String str) {
        boolean equals = Environment.getExternalStorageState().equals("mounted");
        if (str.contains("image")) {
            return equals ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        }
        if (str.contains("video")) {
            return equals ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Video.Media.INTERNAL_CONTENT_URI;
        }
        return null;
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3;
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i5 > i4) {
            if (i5 > i2) {
                i3 = i5 / i2;
            }
            i3 = 1;
        } else if (i5 < i4) {
            if (i4 > i) {
                i3 = i4 / i;
            }
            i3 = 1;
        } else {
            if (i5 > i2) {
                i3 = i4 / i;
            }
            i3 = 1;
        }
        if (i3 <= 0) {
            return 1;
        }
        return i3;
    }

    public static BitmapFactory.Options getBitmapOptions(String str) {
        return getBitmapOptions(str, 0, 0);
    }

    public static BitmapFactory.Options getBitmapOptions(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        if (i != 0 && i2 != 0) {
            options.inSampleSize = calculateInSampleSize(options, i, i2);
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    public static BitmapFactory.Options getBitmapOptions(Activity activity, Uri uri, int i, int i2) {
        try {
            InputStream openInputStream = activity.getContentResolver().openInputStream(uri);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(openInputStream, null, options);
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "getBitmapOptions_activity_uri_mHeight_mWidth, outW:" + options.outWidth + "   outH:" + options.outHeight + "   w:" + i2 + "  h:" + i);
            }
            if (i != 0 && i2 != 0) {
                options.inSampleSize = calculateInSampleSize(options, i, i2);
            }
            options.inJustDecodeBounds = false;
            try {
                openInputStream.close();
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "getBitmapOptions_activity_uri_mHeight_mWidth, is.close() Exception:" + th.toString());
                }
            }
            return options;
        } catch (Throwable th2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "getBitmapOptions_activity_uri_mHeight_mWidth, Exception:" + th2.toString());
            }
            return null;
        }
    }

    public static String getFilePathFromUri(Context context, Uri uri) {
        String path;
        if ("file".equals(uri.getScheme())) {
            return uri.getPath();
        }
        Uri uri2 = null;
        if (FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && Build.VERSION.SDK_INT < 19) {
            return getDataColumn(context, uri, null, null);
        }
        if (FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && Build.VERSION.SDK_INT >= 19) {
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (isExternalStorageDocument(uri)) {
                    String[] split = DocumentsContract.getDocumentId(uri).split(":");
                    if ("primary".equalsIgnoreCase(split[0])) {
                        return Environment.getExternalStorageDirectory() + c.a.SEPARATOR + split[1];
                    }
                } else {
                    if (isDownloadsDocument(uri)) {
                        return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                    }
                    if (isMediaDocument(uri)) {
                        String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                        String str = split2[0];
                        if ("image".equals(str)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if ("video".equals(str)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if (MimeTypes.BASE_TYPE_AUDIO.equals(str)) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        }
                        return getDataColumn(context, uri2, "_id", new String[]{split2[1]});
                    }
                }
            } else {
                if (FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(uri.getScheme())) {
                    if (isGooglePhotosUri(uri)) {
                        return uri.getLastPathSegment();
                    }
                    if (isHuaWeiUri(uri) && (path = uri.getPath()) != null && path.startsWith("/root")) {
                        return path.replace("/root", "");
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        return uri.getPath();
                    }
                    return getDataColumn(context, uri, null, null);
                }
                if ("file".equals(uri.getScheme())) {
                    return uri.getPath();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if (r9 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r9 != null) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursor;
        ?? r0 = 0;
        if (uri == null) {
            return null;
        }
        try {
            try {
                cursor = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (cursor != null) {
                    try {
                        if (cursor.moveToFirst()) {
                            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_data");
                            String string = columnIndexOrThrow > -1 ? cursor.getString(columnIndexOrThrow) : null;
                            if (cursor != null) {
                                cursor.close();
                            }
                            return string;
                        }
                    } catch (Exception e) {
                        e = e;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "getDataColumn, Exception : " + e.toString());
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                r0 = context;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
            }
            throw th;
        }
    }

    private static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    private static boolean isHuaWeiUri(Uri uri) {
        return "com.huawei.hidisk.fileprovider".equals(uri.getAuthority());
    }

    private static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    private static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    private static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }
}
