package com.moba.unityplugin;

import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.librarian.c;
import com.moba.unityplugin.SDKReportClientBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class DynamicSOLoader {
    private static String TAG = "MobaGameSOLoader";
    private static Activity mCurrentActivity;
    private static CPUArchitecture mStaticCPUArchitecture = CPUArchitecture.ARCH_UNKNOWN;
    public static int m_iCopySoToApplibErrorCode = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum CPUArchitecture {
        ARCH_UNKNOWN,
        ARCH_X86,
        ARCH_ARMV7,
        ARCH_ARMV64
    }

    public static void SetCurrentActivity(Activity activity) {
        mCurrentActivity = activity;
    }

    public static boolean SetCPUArchitecture(int i) {
        if (i == 1) {
            Log.d(TAG, "SetCPUArchitecture: x86");
            mStaticCPUArchitecture = CPUArchitecture.ARCH_X86;
            return true;
        }
        if (i == 2) {
            Log.d(TAG, "SetCPUArchitecture: armv7");
            mStaticCPUArchitecture = CPUArchitecture.ARCH_ARMV7;
            return true;
        }
        if (i == 3) {
            Log.d(TAG, "SetCPUArchitecture: armv64");
            mStaticCPUArchitecture = CPUArchitecture.ARCH_ARMV64;
            return true;
        }
        Log.e(TAG, "SetCPUArchitecture: " + i);
        return false;
    }

    public static int GetCPUArchitecture() {
        String str;
        if (mStaticCPUArchitecture == CPUArchitecture.ARCH_X86) {
            return 1;
        }
        if (mStaticCPUArchitecture == CPUArchitecture.ARCH_ARMV7) {
            return 2;
        }
        if (mStaticCPUArchitecture == CPUArchitecture.ARCH_ARMV64) {
            return 3;
        }
        try {
            ApplicationInfo applicationInfo = mCurrentActivity.getApplicationContext().getApplicationInfo();
            if (applicationInfo == null) {
                return 0;
            }
            if (Build.VERSION.SDK_INT > 8) {
                str = applicationInfo.nativeLibraryDir;
            } else {
                str = "/data/data/" + applicationInfo.packageName + "/lib/";
            }
            String lowerCase = str.toLowerCase();
            if (lowerCase.contains("x86")) {
                return 1;
            }
            if (lowerCase.contains("arm64")) {
                return 3;
            }
            if (lowerCase.contains("arm")) {
                return 2;
            }
            Log.w(TAG, "GetCPUArchitecture, failed from nativeLibraryDir: " + str);
            return 0;
        } catch (Throwable th) {
            String str2 = "GetCPUArchitecture, Throwable: " + th.toString();
            Log.e(TAG, str2);
            SDKReportClientBridge.SendError(TAG + ", " + str2);
            return 0;
        }
    }

    private static boolean IsFileExists(String str) {
        try {
            if (!new File(str).exists()) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "IsFileExists: FAILED, " + str);
                }
                return false;
            }
            if (!Utile.isDebug()) {
                return true;
            }
            Utile.LogDebug(TAG, "IsFileExists: OK, " + str);
            return true;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "IsFileExists, Throwable: " + th.toString());
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007f A[LOOP:0: B:2:0x0003->B:11:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0081 A[EDGE_INSN: B:12:0x0081->B:13:0x0081 BREAK  A[LOOP:0: B:2:0x0003->B:11:0x007f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean DeleteFile(String str) {
        Throwable th;
        File file;
        boolean z = false;
        int i = 10;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            boolean z2 = true;
            try {
                file = new File(str);
            } catch (Throwable th2) {
                z2 = z;
                th = th2;
            }
            if (file.exists()) {
                if (file.delete()) {
                    try {
                        Log.d(TAG, "DeleteFile: " + str);
                    } catch (Throwable th3) {
                        th = th3;
                        String str2 = "DeleteFile, remainingCount: " + i2 + ", filePath: " + str + ", Throwable: " + th.toString();
                        Log.e(TAG, str2);
                        SDKReportClientBridge.SendError(TAG + ", " + str2);
                        z = z2;
                        if (z) {
                        }
                    }
                }
                if (z) {
                    break;
                }
                i = i2;
            }
            z = true;
            if (z) {
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0191 A[LOOP:0: B:2:0x0011->B:33:0x0191, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0195 A[EDGE_INSN: B:34:0x0195->B:35:0x0195 BREAK  A[LOOP:0: B:2:0x0011->B:33:0x0191], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean CopyFile(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        long j;
        DeleteFile(file2.getAbsolutePath());
        int i = 0;
        int i2 = 10;
        boolean z = false;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                break;
            }
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(file2);
                            j = 0;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = null;
                            fileInputStream2 = fileInputStream;
                            String str = "CopyFile, remainingCount: " + i3 + ", FROM: " + file.getAbsolutePath() + ", TO: " + file2.getAbsolutePath() + ", Throwable: " + th.toString();
                            Log.e(TAG, str);
                            SDKReportClientBridge.SendError(TAG + ", " + str);
                            fileInputStream = fileInputStream2;
                            if (fileOutputStream != null) {
                            }
                            if (fileInputStream != null) {
                            }
                            if (!z) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                    String str2 = "CopyFile, remainingCount: " + i3 + ", FROM: " + file.getAbsolutePath() + ", TO: " + file2.getAbsolutePath() + ", Throwable: " + th.toString();
                    Log.e(TAG, str2);
                    SDKReportClientBridge.SendError(TAG + ", " + str2);
                    fileInputStream = fileInputStream2;
                    if (fileOutputStream != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    if (!z) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, i, read);
                    j += read;
                }
                fileOutputStream.flush();
                z = true;
                try {
                    long size = fileInputStream.getChannel().size();
                    if (j != size) {
                        String str3 = "CopyFile, remainingCount: " + i3 + ", toSize: " + j + "(" + file2.getAbsolutePath() + "), not match fromSize: " + size + "(" + file.getAbsolutePath() + ")";
                        Log.e(TAG, str3);
                        SDKReportClientBridge.SendError(TAG + ", " + str3);
                        z = false;
                    } else {
                        Log.d(TAG, "CopyFile, remainingCount: " + i3 + ", toSize: " + j + ", fromSize: " + size);
                    }
                } catch (Throwable th5) {
                    Log.e(TAG, "CopyFile, available Throwable: " + th5.toString());
                }
            } catch (Throwable th6) {
                th = th6;
                fileInputStream2 = fileInputStream;
                String str22 = "CopyFile, remainingCount: " + i3 + ", FROM: " + file.getAbsolutePath() + ", TO: " + file2.getAbsolutePath() + ", Throwable: " + th.toString();
                Log.e(TAG, str22);
                SDKReportClientBridge.SendError(TAG + ", " + str22);
                fileInputStream = fileInputStream2;
                if (fileOutputStream != null) {
                }
                if (fileInputStream != null) {
                }
                if (!z) {
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th7) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "CopyFile, close Throwable: " + th7.toString());
                    }
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (Throwable th8) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "CopyFile, close Throwable: " + th8.toString());
                    }
                }
            }
            if (!z) {
                break;
            }
            i2 = i3;
            i = 0;
        }
        return z;
    }

    public static boolean CopySdcardFile(String str, String str2) {
        int i;
        long currentTimeMillis;
        m_iCopySoToApplibErrorCode = 3;
        boolean CopySdcardFileWithMD5 = CopySdcardFileWithMD5(str, str2);
        if (!CopySdcardFileWithMD5) {
            try {
                currentTimeMillis = System.currentTimeMillis();
                File file = new File(str);
                File file2 = new File(str2);
                CopySdcardFileWithMD5 = CopyFile(file, file2);
                if (CopySdcardFileWithMD5) {
                    i = 1;
                } else {
                    DeleteFile(str2);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 10) {
                            break;
                        }
                        try {
                            DirectoryUtil.CopyFile(file, file2);
                        } catch (Throwable th) {
                            try {
                                String str3 = "CopySdcardFile, i: " + (i2 + 1) + ", DirectoryUtil.CopyFile, FROM: " + str + ", TO: " + str2 + ", Throwable: " + th.toString();
                                Log.e(TAG, str3);
                                SDKReportClientBridge.SendError(TAG + ", " + str3);
                            } catch (Throwable th2) {
                                th = th2;
                                i = 2;
                                String str4 = "CopySdcardFile, copyType: " + i + ", FROM: " + str + ", TO: " + str2 + ", Throwable: " + th.toString();
                                Log.e(TAG, str4);
                                SDKReportClientBridge.SendError(TAG + ", " + str4);
                                return CopySdcardFileWithMD5;
                            }
                        }
                        if (file2.exists()) {
                            CopySdcardFileWithMD5 = true;
                            break;
                        }
                        i2++;
                    }
                    i = 2;
                }
            } catch (Throwable th3) {
                th = th3;
                i = 1;
            }
            try {
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                Log.d(TAG, "CopySdcardFile, copyType: " + i + ", elapsed time: " + currentTimeMillis2 + " milliseconds, FROM: " + str + ", TO: " + str2);
            } catch (Throwable th4) {
                th = th4;
                String str42 = "CopySdcardFile, copyType: " + i + ", FROM: " + str + ", TO: " + str2 + ", Throwable: " + th.toString();
                Log.e(TAG, str42);
                SDKReportClientBridge.SendError(TAG + ", " + str42);
                return CopySdcardFileWithMD5;
            }
        }
        return CopySdcardFileWithMD5;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:4|(9:5|6|(3:7|8|(8:10|11|12|(1:14)(1:29)|(7:19|20|21|22|23|25|18)|16|17|18)(1:40))|41|(2:42|43)|44|45|47|48)|(22:92|93|51|52|53|54|55|(1:57)(1:84)|58|59|60|61|62|63|64|65|66|67|68|(1:70)(1:72)|71|(1:37)(1:36))|50|51|52|53|54|55|(0)(0)|58|59|60|61|62|63|64|65|66|67|68|(0)(0)|71|(0)(0)|2) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0157, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0159, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x015a, code lost:
    
        r2 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015e, code lost:
    
        r2 = r23;
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0163, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0164, code lost:
    
        r2 = r23;
        r1 = r24;
        r16 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x016c, code lost:
    
        r2 = r23;
        r1 = r24;
        r16 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017b, code lost:
    
        r10 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0173, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0174, code lost:
    
        r16 = r9;
        r22 = r2;
        r2 = r1;
        r1 = r22;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d6 A[LOOP:0: B:2:0x0013->B:36:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01e1 A[EDGE_INSN: B:37:0x01e1->B:38:0x01e1 BREAK  A[LOOP:0: B:2:0x0013->B:36:0x01d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0106 A[Catch: all -> 0x0157, TryCatch #9 {all -> 0x0157, blocks: (B:68:0x00f8, B:70:0x0106, B:71:0x0111, B:72:0x010c), top: B:67:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010c A[Catch: all -> 0x0157, TryCatch #9 {all -> 0x0157, blocks: (B:68:0x00f8, B:70:0x0106, B:71:0x0111, B:72:0x010c), top: B:67:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean CopySdcardFileWithMD5(String str, String str2) {
        int i;
        String str3;
        String str4;
        long currentTimeMillis;
        MessageDigest messageDigest;
        String str5;
        String lowerCase;
        String str6;
        String str7 = str;
        String str8 = str2;
        m_iCopySoToApplibErrorCode = 3;
        int i2 = 0;
        boolean z = false;
        while (i2 < 10) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(Utile.MD5(str2));
                sb.append("_lastCopyFileMD5");
                currentTimeMillis = System.currentTimeMillis();
                String str9 = "";
                DeleteFile(str2);
                FileInputStream fileInputStream = new FileInputStream(str7);
                FileOutputStream fileOutputStream = new FileOutputStream(str8);
                byte[] bArr = new byte[1048576];
                messageDigest = null;
                while (true) {
                    int read = fileInputStream.read(bArr);
                    boolean z2 = z;
                    if (read == -1) {
                        break;
                    }
                    try {
                        fileOutputStream.write(bArr, 0, read);
                        MessageDigest messageDigest2 = messageDigest == null ? MessageDigest.getInstance("MD5") : messageDigest;
                        if (messageDigest2 != null) {
                            try {
                                System.currentTimeMillis();
                                str6 = str9;
                                try {
                                    messageDigest2.update(bArr, 0, read);
                                    System.currentTimeMillis();
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable unused2) {
                            }
                            messageDigest = messageDigest2;
                            z = z2;
                            str9 = str6;
                        }
                        str6 = str9;
                        messageDigest = messageDigest2;
                        z = z2;
                        str9 = str6;
                    } catch (Throwable th) {
                        th = th;
                        i = i2;
                        z = z2;
                        String str10 = str8;
                        str3 = str7;
                        str4 = str10;
                        String str11 = "CopySdcardFileWithMD5, i: " + (i + 1) + ", FROM: " + str3 + ", TO: " + str4 + ", Throwable: " + th.toString();
                        Log.e(TAG, str11);
                        SDKReportClientBridge.SendError(TAG + ", " + str11);
                        if (z) {
                        }
                    }
                }
                str5 = str9;
                try {
                    fileOutputStream.flush();
                } catch (Throwable unused3) {
                }
                try {
                    fileOutputStream.close();
                } catch (Throwable unused4) {
                }
                try {
                    fileInputStream.close();
                } catch (Throwable unused5) {
                }
            } catch (Throwable th2) {
                th = th2;
                i = i2;
            }
            if (messageDigest != null) {
                try {
                    lowerCase = Utile.toHexString(messageDigest.digest()).toLowerCase();
                } catch (Throwable unused6) {
                }
                long length = new File(str7).length();
                long length2 = new File(str8).length();
                z = length != length2;
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CopySdcardFileWithMD5, i: ");
                int i3 = i2 + 1;
                sb2.append(i3);
                i = i2;
                sb2.append(", elapsed time: ");
                sb2.append(currentTimeMillis2);
                sb2.append(" milliseconds, result: ");
                sb2.append(z);
                sb2.append(", md5: ");
                sb2.append(lowerCase);
                sb2.append(", toSize: ");
                sb2.append(length2);
                sb2.append("(");
                str4 = str2;
                sb2.append(str4);
                sb2.append("), fromSize: ");
                sb2.append(length);
                sb2.append("(");
                str3 = str;
                sb2.append(str3);
                sb2.append(")");
                String sb3 = sb2.toString();
                if (!z) {
                    Log.d(TAG, sb3);
                } else {
                    Log.e(TAG, sb3);
                }
                SDKReportClientBridge.LogExtraInfo logExtraInfo = new SDKReportClientBridge.LogExtraInfo();
                logExtraInfo.mUnzipTotalTimeMS = currentTimeMillis2;
                logExtraInfo.mUnzipErrorFile = str3;
                SDKReportClientBridge.SendLog(TAG + ", CopySdcardFileWithMD5, i: " + i3 + ", result: " + z + ", md5: " + lowerCase + ", toSize: " + length2 + "(" + str4 + "), fromSize: " + length, logExtraInfo);
                if (z) {
                    break;
                }
                i2 = i + 1;
                String str12 = str3;
                str8 = str4;
                str7 = str12;
            }
            lowerCase = str5;
            long length3 = new File(str7).length();
            long length22 = new File(str8).length();
            if (length3 != length22) {
            }
            long currentTimeMillis22 = System.currentTimeMillis() - currentTimeMillis;
            StringBuilder sb22 = new StringBuilder();
            sb22.append("CopySdcardFileWithMD5, i: ");
            int i32 = i2 + 1;
            sb22.append(i32);
            i = i2;
            sb22.append(", elapsed time: ");
            sb22.append(currentTimeMillis22);
            sb22.append(" milliseconds, result: ");
            sb22.append(z);
            sb22.append(", md5: ");
            sb22.append(lowerCase);
            sb22.append(", toSize: ");
            sb22.append(length22);
            sb22.append("(");
            str4 = str2;
            sb22.append(str4);
            sb22.append("), fromSize: ");
            sb22.append(length3);
            sb22.append("(");
            str3 = str;
            sb22.append(str3);
            sb22.append(")");
            String sb32 = sb22.toString();
            if (!z) {
            }
            SDKReportClientBridge.LogExtraInfo logExtraInfo2 = new SDKReportClientBridge.LogExtraInfo();
            logExtraInfo2.mUnzipTotalTimeMS = currentTimeMillis22;
            logExtraInfo2.mUnzipErrorFile = str3;
            SDKReportClientBridge.SendLog(TAG + ", CopySdcardFileWithMD5, i: " + i32 + ", result: " + z + ", md5: " + lowerCase + ", toSize: " + length22 + "(" + str4 + "), fromSize: " + length3, logExtraInfo2);
            if (z) {
            }
        }
        return z;
    }

    public static String GetPrefixFolderNameByPlatform() {
        int GetCPUArchitecture = GetCPUArchitecture();
        return GetCPUArchitecture == 1 ? "/x86/" : (GetCPUArchitecture != 2 && GetCPUArchitecture == 3) ? "/arm64-v8a/" : "/armeabi-v7a/";
    }

    private static String GetAPKSOPath(String str) {
        String str2;
        try {
            str2 = "comlibs" + GetPrefixFolderNameByPlatform() + str + ".bytes";
        } catch (Throwable th) {
            String str3 = "GetAPKSOPath, Throwable: " + th.toString();
            Log.e(TAG, str3);
            SDKReportClientBridge.SendError(TAG + ", " + str3);
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    public static String GetDynamicDownloadFolderPath(String str) {
        String str2;
        try {
            str2 = DeviceEnvironment.GetPersistentAssetsDataPath() + "comlibs" + GetPrefixFolderNameByPlatform() + str + ".bytes";
        } catch (Throwable th) {
            String str3 = "GetDynamicDownloadFolderPath, Throwable: " + th.toString();
            Log.e(TAG, str3);
            SDKReportClientBridge.SendError(TAG + ", " + str3);
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    private static boolean HasSOInDynamicDownloadFolder(String str) {
        try {
            String GetDynamicDownloadFolderPath = GetDynamicDownloadFolderPath(str);
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "HasSOInDynamicDownloadFolder: " + GetDynamicDownloadFolderPath);
            }
            boolean IsFileExists = IsFileExists(GetDynamicDownloadFolderPath);
            if (!IsFileExists) {
                String str2 = "HasSOInDynamicDownloadFolder, Can't find so: " + GetDynamicDownloadFolderPath;
                Log.w(TAG, str2);
                SDKReportClientBridge.SendError(TAG + ", " + str2);
            }
            return IsFileExists;
        } catch (Throwable th) {
            String str3 = "HasSOInDynamicDownloadFolder, Throwable: " + th.toString();
            Log.e(TAG, str3);
            SDKReportClientBridge.SendError(TAG + ", " + str3);
            return false;
        }
    }

    private static boolean CopyDynamicDownloadFolderSO2Applib(String str) {
        try {
            m_iCopySoToApplibErrorCode = 2;
            String GetDynamicDownloadFolderPath = GetDynamicDownloadFolderPath(str);
            String GetApplibPath = GetApplibPath(str);
            Log.d(TAG, "CopyDynamicDownloadFolderSO2Applib, FROM: " + GetDynamicDownloadFolderPath + ", TO: " + GetApplibPath);
            return CopySdcardFile(GetDynamicDownloadFolderPath, GetApplibPath);
        } catch (Throwable th) {
            String str2 = "CopyDynamicDownloadFolderSO2Applib, Throwable: " + th.toString();
            Log.e(TAG, str2);
            SDKReportClientBridge.SendError(TAG + ", " + str2);
            return false;
        }
    }

    private static boolean HasSOInAPK(String str) {
        String GetAPKSOPath = GetAPKSOPath(str);
        boolean IsFileExist = FileUtile.IsFileExist(GetAPKSOPath);
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "HasSOInAPK: " + IsFileExist + ", " + GetAPKSOPath);
        }
        return IsFileExist;
    }

    private static boolean CopyAPKSO2ApplibWithPath(String str, String str2) {
        try {
            byte[] ReadFile = FileUtile.ReadFile(GetAPKSOPath(str));
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            fileOutputStream.write(ReadFile);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Throwable th) {
            String str3 = "CopyAPKSO2ApplibWithPath, Throwable: " + th.toString();
            Log.e(TAG, str3);
            SDKReportClientBridge.SendError(TAG + ", " + str3);
            return false;
        }
    }

    private static boolean CopyAPKSO2Applib(String str) {
        try {
            return CopyAPKSO2ApplibWithPath(str, GetApplibPath(str));
        } catch (Throwable th) {
            String str2 = "CopyAPKSO2Applib, Throwable: " + th.toString();
            Log.e(TAG, str2);
            SDKReportClientBridge.SendError(TAG + ", " + str2);
            return false;
        }
    }

    private static boolean LoadSOInApplib(String str) {
        try {
            String GetApplibPath = GetApplibPath(str);
            if (!IsFileExists(GetApplibPath)) {
                String str2 = "LoadSOInApplib, Can't find so at path: " + GetApplibPath;
                Log.e(TAG, str2);
                SDKReportClientBridge.SendError(TAG + ", " + str2);
                return false;
            }
            Log.d(TAG, "LoadSOInApplib: " + GetApplibPath);
            System.load(GetApplibPath);
            return true;
        } catch (Throwable th) {
            String str3 = "LoadSOInApplib, Throwable: " + th.toString();
            Log.e(TAG, str3);
            SDKReportClientBridge.SendError(TAG + ", " + str3);
            return false;
        }
    }

    public static void DeleteApplib(String str) {
        File file;
        try {
            String GetApplibPath = GetApplibPath(str);
            ReadBuildid4GPM(str, GetApplibPath);
            for (int i = 0; i < 10; i++) {
                try {
                    file = new File(GetApplibPath);
                } catch (Throwable th) {
                    String str2 = "cleanupIL2CPP, DeleteApplib, i: " + (i + 1) + ", Throwable: " + th.toString();
                    Log.e(TAG, str2);
                    SDKReportClientBridge.SendError(str2);
                }
                if (!file.exists()) {
                    break;
                }
                if (file.delete()) {
                    String str3 = "cleanupIL2CPP, DeleteApplib, i: " + (i + 1) + ", filePath: " + GetApplibPath;
                    Log.d(TAG, str3);
                    SDKReportClientBridge.SendError(str3);
                    break;
                }
                continue;
            }
            SetBuildid4GPM();
        } catch (Throwable th2) {
            String str4 = "cleanupIL2CPP, DeleteApplib, Throwable: " + th2.toString();
            Log.e(TAG, str4);
            SDKReportClientBridge.SendError(str4);
        }
    }

    public static void ReadBuildid4GPM(String str, String str2) {
        if (Build.VERSION.SDK_INT < 17 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Class.forName("com.muf.sdk.gsdk.crash.GPM").getDeclaredMethod("ReadBuildid", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "ReadBuildid4GPM, Exception: " + e.toString());
            }
        }
    }

    public static void SetBuildid4GPM() {
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        try {
            Class.forName("com.muf.sdk.gsdk.crash.GPM").getDeclaredMethod("SetBuildid", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "SetBuildid4GPM, Exception: " + e.toString());
            }
        }
    }

    public static String GetApplibDirectory() {
        try {
            String absolutePath = mCurrentActivity.getDir("libs", 0).getAbsolutePath();
            File file = new File(absolutePath);
            if (file.exists() || file.mkdir()) {
                return absolutePath;
            }
            String absolutePath2 = mCurrentActivity.getDir(c.a.LIB_PREFIX, 0).getAbsolutePath();
            File file2 = new File(absolutePath2);
            return file2.exists() ? absolutePath2 : file2.mkdir() ? absolutePath2 : "";
        } catch (Throwable th) {
            String str = "GetApplibDirectory, Throwable: " + th.toString();
            Log.e(TAG, str);
            SDKReportClientBridge.SendError(TAG + ", " + str);
            return "";
        }
    }

    public static String GetApplibPath(String str) {
        String str2 = GetApplibDirectory() + c.a.SEPARATOR + str + c.a.SO_SUFFIX;
        Log.d(TAG, "GetApplibPath: " + str2);
        return str2;
    }

    public static boolean CopySOToApplib(String str, Activity activity) {
        mCurrentActivity = activity;
        m_iCopySoToApplibErrorCode = 0;
        try {
        } catch (Throwable th) {
            String str2 = "CopySOToApplib, Throwable:" + th.toString();
            Log.e(TAG, str2);
            SDKReportClientBridge.SendError(TAG + ", " + str2);
        }
        if (HasSOInDynamicDownloadFolder(str)) {
            m_iCopySoToApplibErrorCode = 1;
            if (Utile.isDebug()) {
                Log.d(TAG, "CopySOToApplib, HasSOInDynamicDownloadFolder: " + str);
            }
            return CopyDynamicDownloadFolderSO2Applib(str);
        }
        if (HasSOInAPK(str)) {
            m_iCopySoToApplibErrorCode = 10;
            if (Utile.isDebug()) {
                Log.d(TAG, "CopySOToApplib, HasSOInAPK: " + str);
            }
            return CopyAPKSO2Applib(str);
        }
        m_iCopySoToApplibErrorCode = 100;
        Log.e(TAG, "CopySOToApplib, Can't find so: " + str);
        return false;
    }

    public static void LoadSO(String str, Activity activity) {
        mCurrentActivity = activity;
        boolean z = false;
        try {
            if (HasSOInDynamicDownloadFolder(str)) {
                if (Utile.isDebug()) {
                    Log.d(TAG, "LoadSO, HasSOInDynamicDownloadFolder: " + str);
                }
                z = CopyDynamicDownloadFolderSO2Applib(str);
            } else if (HasSOInAPK(str)) {
                if (Utile.isDebug()) {
                    Log.d(TAG, "LoadSO, HasSOInAPK: " + str);
                }
                z = CopyAPKSO2Applib(str);
            }
            if (z) {
                if (LoadSOInApplib(str)) {
                    DeleteApplib(str);
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            String str2 = "LoadSO, Throwable:" + th.toString();
            Log.e(TAG, str2);
            SDKReportClientBridge.SendError(TAG + ", " + str2);
        }
        Log.e(TAG, "LoadSO, Can't find so: " + str);
    }
}
