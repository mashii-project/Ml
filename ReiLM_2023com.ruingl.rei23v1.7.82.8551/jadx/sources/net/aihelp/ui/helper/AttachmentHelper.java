package net.aihelp.ui.helper;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;
import net.aihelp.config.AIHelpContext;

/* loaded from: classes3.dex */
public class AttachmentHelper {
    public static final int PICK_IMAGE = 1;
    public static final int PICK_VIDEO = 2;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0062 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AttachmentPickerFile createPickFileFromUri(Uri uri) {
        String string;
        String type;
        String string2;
        AttachmentPickerFile attachmentPickerFile;
        Context context = AIHelpContext.getInstance().getContext();
        ContentResolver contentResolver = context.getContentResolver();
        Cursor query = contentResolver.query(uri, null, null, null, null);
        Long l = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    string = query.getString(query.getColumnIndex("_display_name"));
                    type = contentResolver.getType(uri);
                    if (TextUtils.isEmpty(string)) {
                        string = UUID.randomUUID().toString();
                    }
                    int columnIndex = query.getColumnIndex("_size");
                    if (!query.isNull(columnIndex) && (string2 = query.getString(columnIndex)) != null) {
                        try {
                            l = Long.valueOf(string2);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    attachmentPickerFile = new AttachmentPickerFile(uri, string, l);
                    attachmentPickerFile.filePath = copyAndGetFilePath(context, uri);
                    attachmentPickerFile.isFileCompressionAndCopyingDone = attachmentPickerFile.filePath == null;
                    if (type == null && type.startsWith("video/")) {
                        attachmentPickerFile.attachmentType = 2;
                    } else {
                        attachmentPickerFile.attachmentType = 1;
                    }
                    return attachmentPickerFile;
                }
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
        string = null;
        type = null;
        attachmentPickerFile = new AttachmentPickerFile(uri, string, l);
        attachmentPickerFile.filePath = copyAndGetFilePath(context, uri);
        attachmentPickerFile.isFileCompressionAndCopyingDone = attachmentPickerFile.filePath == null;
        if (type == null) {
        }
        attachmentPickerFile.attachmentType = 1;
        return attachmentPickerFile;
    }

    public static String copyAndGetFilePath(Context context, Uri uri) {
        try {
            String uuid = UUID.randomUUID().toString();
            Cursor query = context.getContentResolver().query(uri, null, null, null, null);
            if (query != null && query.moveToFirst()) {
                uuid = query.getString(query.getColumnIndex("_display_name"));
            }
            File file = new File(context.getCacheDir(), uuid);
            if (file.exists()) {
                return file.getPath();
            }
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = openInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            if (query != null) {
                query.close();
            }
            openInputStream.close();
            fileOutputStream.close();
            return file.getPath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
