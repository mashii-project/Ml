package com.bytedance.article.common.monitor.backfetch;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.apm.util.i;
import com.bytedance.apm.util.x;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: DbFetch.java */
/* loaded from: classes.dex */
public class a {
    public static final String DB_FILE_BACK_TYPE = "db_file_back";

    /* renamed from: a, reason: collision with root package name */
    private static final String f1635a = ".db";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1636b = "databases";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1637c = "dbFiles";
    private static long d;
    private static boolean e;
    private static String f;

    /* renamed from: g, reason: collision with root package name */
    private static String f1638g;

    public static boolean copyDbFiles(Context context) {
        if (!x.isGrantSDCardWritePermission(context)) {
            return false;
        }
        String str = context.getApplicationInfo().dataDir + File.separator + f1636b;
        String str2 = context.getApplicationInfo().dataDir + File.separator + f1637c;
        String str3 = str2 + File.separator + "/tmp";
        File file = new File(str);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                String name = file2.getName();
                if (name.endsWith(f1635a) && !e && !i.copyFile(file2.getAbsolutePath(), str3, name)) {
                    return false;
                }
                if (e && !TextUtils.isEmpty(f) && f.equals(name) && !i.copyFile(file2.getAbsolutePath(), str3, name)) {
                    return false;
                }
            }
        }
        try {
            i.zip(str3, str2 + File.separator + f1638g);
            i.removeDir(str3);
            File file3 = new File(str2 + File.separator + f1638g);
            if (checkSize(file3)) {
                return true;
            }
            file3.delete();
            return generateErrorFile(str2, String.format("%s file to big", f1638g));
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean checkSize(File file) {
        return !file.exists() || file.length() <= 52428800;
    }

    public static boolean generateErrorFile(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            new File(str, String.format("DbFileError: %s", str2)).createNewFile();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private static String a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm");
        String versionName = b.getVersionName(com.bytedance.apm.c.getHeader());
        return TextUtils.isEmpty(versionName) ? String.format("%s_db.zip", simpleDateFormat.format(new Date(System.currentTimeMillis()))) : String.format("%s_db_%s.zip", simpleDateFormat.format(new Date(System.currentTimeMillis())), versionName);
    }

    public static void uploadDBFiles(final Context context, String str) {
        if (b.checkFetchInterval(d, System.currentTimeMillis())) {
            f1638g = a();
            if (!TextUtils.isEmpty(str)) {
                e = true;
                f = str;
            }
            if (copyDbFiles(context)) {
                d = System.currentTimeMillis();
                com.bytedance.article.common.monitor.file.b.registerFileCallBack(DB_FILE_BACK_TYPE, new com.bytedance.article.common.monitor.file.c() { // from class: com.bytedance.article.common.monitor.backfetch.a.1
                    @Override // com.bytedance.article.common.monitor.file.c
                    public void notifyUploadBegin(String str2) {
                    }

                    @Override // com.bytedance.article.common.monitor.file.c
                    public List<String> getUploadFileList() {
                        ArrayList arrayList = new ArrayList();
                        File file = new File(context.getApplicationInfo().dataDir + File.separator + a.f1637c);
                        if (file.exists() && file.listFiles() != null) {
                            for (File file2 : file.listFiles()) {
                                arrayList.add(file2.getAbsolutePath());
                            }
                        }
                        return arrayList;
                    }

                    @Override // com.bytedance.article.common.monitor.file.c
                    public void notifyUploadEnd(String str2, boolean z) {
                        boolean unused = a.e = false;
                        String unused2 = a.f = null;
                    }
                });
            }
        }
    }
}
