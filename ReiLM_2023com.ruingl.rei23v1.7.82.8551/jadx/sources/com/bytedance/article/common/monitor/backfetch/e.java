package com.bytedance.article.common.monitor.backfetch;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.apm.util.i;
import com.bytedance.apm.util.x;
import com.bytedance.crash.Constants;
import com.bytedance.librarian.c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: SDCardDirFetch.java */
/* loaded from: classes.dex */
public class e {
    public static final String SD_CARD_DIR_BACK_TYPE = "sd_card_dir_back";

    /* renamed from: a, reason: collision with root package name */
    private static long f1645a;

    public static boolean writeSDCardInfo(Context context) {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        if (!x.isGrantSDCardWritePermission(context)) {
            return false;
        }
        String str = i.getExternalRootDir(com.bytedance.apm.c.getContext()).getAbsolutePath() + File.separator + "backfetch" + File.separator + "sdcardinfo" + File.separator + "tmp";
        BufferedWriter bufferedWriter2 = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            fileWriter = new FileWriter(str + File.separator + "sdcardinfo.txt");
            try {
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                a(i.getExternalRootDir(context), 0, bufferedWriter);
                try {
                    bufferedWriter.close();
                    fileWriter.close();
                    return true;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return true;
                }
            } catch (IOException e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                e.printStackTrace();
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        return false;
                    }
                }
                if (fileWriter != null) {
                    fileWriter.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        throw th;
                    }
                }
                if (fileWriter != null) {
                    fileWriter.close();
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            fileWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileWriter = null;
        }
    }

    public static boolean writeAppDataInfo(Context context) {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        if (!x.isGrantSDCardWritePermission(context)) {
            return false;
        }
        String str = i.getExternalRootDir(context).getAbsolutePath() + File.separator + "backfetch" + File.separator + "sdcardinfo" + File.separator + "tmp";
        BufferedWriter bufferedWriter2 = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            fileWriter = new FileWriter(str + File.separator + "appDataInfo.txt");
            try {
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                a(context.getCacheDir().getParentFile(), 0, bufferedWriter);
                try {
                    bufferedWriter.close();
                    fileWriter.close();
                    return true;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return true;
                }
            } catch (IOException e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                e.printStackTrace();
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        return false;
                    }
                }
                if (fileWriter != null) {
                    fileWriter.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        throw th;
                    }
                }
                if (fileWriter != null) {
                    fileWriter.close();
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            fileWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileWriter = null;
        }
    }

    private static boolean a(Context context) {
        boolean writeSDCardInfo = writeSDCardInfo(context);
        if (!writeSDCardInfo) {
            return writeSDCardInfo;
        }
        boolean writeAppDataInfo = writeAppDataInfo(context);
        if (!writeAppDataInfo) {
            return writeAppDataInfo;
        }
        File file = new File(i.getExternalRootDir(context).getAbsolutePath() + File.separator + "backfetch" + File.separator + "sdcardinfo" + File.separator + "tmp");
        try {
            i.zip(file.getAbsolutePath(), file.getParentFile().getAbsolutePath() + File.separator + a());
            i.removeDir(file.getAbsolutePath());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static String a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm");
        String versionName = b.getVersionName(com.bytedance.apm.c.getHeader());
        return TextUtils.isEmpty(versionName) ? String.format("%s_sdcardinfo.zip", simpleDateFormat.format(new Date(System.currentTimeMillis()))) : String.format("%s_sdcardinfo_%s.zip", simpleDateFormat.format(new Date(System.currentTimeMillis())), versionName);
    }

    @Deprecated
    public static void walkdir(File file, BufferedWriter bufferedWriter) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory() && listFiles[i].getPath().indexOf("/.") == -1) {
                    walkdir(listFiles[i], bufferedWriter);
                } else if (!listFiles[i].getName().startsWith(c.a.DOT) && listFiles[i].canRead()) {
                    bufferedWriter.write(String.format("file Name: %s, file size: %s\n", listFiles[i].getAbsolutePath(), i.getFormatSize(listFiles[i].length())));
                }
            }
        }
    }

    public static void uplaodSDCardDirFile(Context context) {
        if (b.checkFetchInterval(f1645a, System.currentTimeMillis()) && a(context)) {
            f1645a = System.currentTimeMillis();
            com.bytedance.article.common.monitor.file.b.registerFileCallBack(SD_CARD_DIR_BACK_TYPE, new com.bytedance.article.common.monitor.file.c() { // from class: com.bytedance.article.common.monitor.backfetch.e.1
                @Override // com.bytedance.article.common.monitor.file.c
                public void notifyUploadBegin(String str) {
                }

                @Override // com.bytedance.article.common.monitor.file.c
                public void notifyUploadEnd(String str, boolean z) {
                }

                @Override // com.bytedance.article.common.monitor.file.c
                public List<String> getUploadFileList() {
                    ArrayList arrayList = new ArrayList();
                    File file = new File(i.getExternalRootDir(com.bytedance.apm.c.getContext()).getAbsolutePath() + File.separator + "backfetch" + File.separator + "sdcardinfo");
                    if (file.exists() && file.listFiles() != null) {
                        for (File file2 : file.listFiles()) {
                            arrayList.add(file2.getAbsolutePath());
                        }
                    }
                    return arrayList;
                }
            });
        }
    }

    @Deprecated
    protected static void a(File file, String str, int i, BufferedWriter bufferedWriter) {
        String str2;
        if (!file.isDirectory()) {
            if (file.getName().startsWith(c.a.DOT) || !file.canRead()) {
                return;
            }
            bufferedWriter.write(file.getName());
            bufferedWriter.write(String.format("(size: %s)", i.getFormatSize(file.length())));
            bufferedWriter.newLine();
            return;
        }
        File[] listFiles = file.listFiles();
        for (int i2 = 0; i2 < listFiles.length; i2++) {
            String str3 = "";
            if (i > 0) {
                str2 = listFiles.length - i2 > 1 ? str + "  |" : str + "   ";
                str3 = str + "  |__";
            } else {
                str2 = "";
            }
            if (!listFiles[i2].getName().startsWith(c.a.DOT) && listFiles[i2].canRead()) {
                bufferedWriter.write(str3 + listFiles[i2].getName());
                if (!listFiles[i2].isDirectory()) {
                    bufferedWriter.write(String.format("(size: %s)", i.getFormatSize(listFiles[i2].length())));
                }
                bufferedWriter.newLine();
            }
            if (listFiles[i2].isDirectory() && listFiles[i2].getPath().indexOf("/.") == -1) {
                a(listFiles[i2], str2, i + 1, bufferedWriter);
            }
        }
    }

    protected static void a(File file, int i, BufferedWriter bufferedWriter) {
        if (!file.isDirectory()) {
            if (file.getName().startsWith(c.a.DOT) || !file.canRead()) {
                return;
            }
            for (int i2 = 0; i2 < i; i2++) {
                bufferedWriter.write(Constants.Split.TAB);
            }
            bufferedWriter.write(String.format("<file name=\"%s\" size=\"%s\"></file>", file.getName(), i.getFormatSize(file.length())));
            bufferedWriter.newLine();
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            bufferedWriter.write(Constants.Split.TAB);
        }
        bufferedWriter.write(String.format("<dir name=\"%s\">", file.getName()));
        bufferedWriter.newLine();
        for (int i4 = 0; i4 < listFiles.length; i4++) {
            if (!listFiles[i4].getName().startsWith(c.a.DOT) && listFiles[i4].canRead()) {
                if (!listFiles[i4].isDirectory()) {
                    for (int i5 = 0; i5 < i + 1; i5++) {
                        bufferedWriter.write(Constants.Split.TAB);
                    }
                    bufferedWriter.write(String.format("<file name=\"%s\" size=\"%s\"></file>", listFiles[i4].getName(), i.getFormatSize(listFiles[i4].length())));
                    bufferedWriter.newLine();
                } else if (listFiles[i4].getPath().indexOf("/.") == -1) {
                    a(listFiles[i4], i + 1, bufferedWriter);
                }
            }
        }
        for (int i6 = 0; i6 < i; i6++) {
            bufferedWriter.write(Constants.Split.TAB);
        }
        bufferedWriter.write("</dir>");
        bufferedWriter.newLine();
    }
}
