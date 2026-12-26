package com.moba.unityplugin;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.ClipDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Xml;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.librarian.c;
import com.facebook.internal.NativeProtocol;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.moba.unityplugin.Z7Extractor;
import com.moonton.sdk.DeviceInformation;
import com.moonton.sdk.SDKReportClient;
import com.muf.sdk.service.crash.LogService;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.aihelp.ui.helper.LogoutMqttHelper;
import org.apache.commons.logging.LogFactory;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class MobaGameMainActivityWithExtractor extends MobaGameMainActivity implements Animation.AnimationListener {
    public static boolean mDisableBackButton = true;
    private Animation mAnimationFadeIn = null;
    private Animation mAnimationFadeOut = null;
    private View mViewSlpash = null;
    private Handler mHandler = null;
    private ClipDrawable mProgressBar = null;
    private int mCurrentProgress = 0;
    private TextView mProgressBarLabel = null;
    private int mTargetPercent = 0;
    private boolean mIsPercentChecked = false;
    private boolean mNeedExtratDataAndShowLoadingAnimation = false;
    private boolean mIsExtracting = false;
    private long mBeginExtractTime = 0;
    private long mEndExtractTime = 0;
    private int mBeginExtractPSS = 0;
    private int mEndExtractPSS = 0;
    private int mExtractingResourcesCount = 0;
    private boolean mIsExtractingResources = false;
    private boolean mIsExtractingLibResources = false;
    private boolean mIsCleaningUnity4 = false;
    private String mExtratorPath = "";
    protected int mCurrentUnZipCnt = 0;
    protected int mAllNeedUnzipCnt = 0;
    protected int mCalcExtractTotalCount = 0;
    private Runnable mRunnable = new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.5
        @Override // java.lang.Runnable
        public void run() {
            if (true == MobaGameMainActivityWithExtractor.this.m_bIsNoSpaceErrorShown) {
                return;
            }
            MobaGameMainActivityWithExtractor.this.mCurrentProgress += 25;
            MobaGameMainActivityWithExtractor.this.mProgressBar.setLevel(MobaGameMainActivityWithExtractor.this.mCurrentProgress);
            float f = (MobaGameMainActivityWithExtractor.this.mCurrentProgress * 1.0f) / 10000.0f;
            int i = (int) ((f < 1.0f ? f : 1.0f) * 100.0f);
            if (i <= MobaGameMainActivityWithExtractor.this.mTargetPercent) {
                MobaGameMainActivityWithExtractor.this.mCurrentProgress += 100;
                if (MobaGameMainActivityWithExtractor.this.mTargetPercent == 100) {
                    MobaGameMainActivityWithExtractor.this.mCurrentProgress += 100;
                }
            }
            MobaGameMainActivityWithExtractor.this.mProgressBarLabel.setText(i + "%");
            if (MobaGameMainActivityWithExtractor.this.mTargetPercent >= 100) {
                MobaGameMainActivityWithExtractor.this.mCurrentProgress += 500;
            }
            if (MobaGameMainActivityWithExtractor.this.mCurrentProgress < 10000 || MobaGameMainActivityWithExtractor.this.mIsPercentChecked || MobaGameMainActivityWithExtractor.this.mTargetPercent < 100 || true != MobaGameMainActivityWithExtractor.this.mNeedWaitPercentFinished) {
                if (MobaGameMainActivityWithExtractor.this.mHandler != null) {
                    MobaGameMainActivityWithExtractor.this.mHandler.postDelayed(MobaGameMainActivityWithExtractor.this.mRunnable, 100L);
                }
            } else {
                MobaGameMainActivityWithExtractor.this.mIsPercentChecked = true;
                MobaGameMainActivityWithExtractor.this.mNeedWaitPercentFinished = false;
                MobaGameMainActivityWithExtractor.this.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (MobaGameMainActivityWithExtractor.this.mHandler != null) {
                                MobaGameMainActivityWithExtractor.this.mHandler.removeCallbacks(MobaGameMainActivityWithExtractor.this.mRunnable);
                                MobaGameMainActivityWithExtractor.this.mHandler = null;
                            }
                        } catch (Throwable unused) {
                        }
                        MobaGameMainActivityWithExtractor.this.CheckNextLoadStep("mRunnable-run");
                    }
                });
            }
        }
    };
    protected int mWidthPixels = 0;
    protected int mHeightPixels = 0;
    protected float mDensity = 0.0f;
    protected int mScreenWidth = 0;

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    protected void RenameFile(String str) {
        try {
            String str2 = str + ".new";
            File file = new File(str2);
            if (file.exists()) {
                File file2 = new File(str);
                try {
                    if (file2.exists()) {
                        File file3 = new File(str + ".tem");
                        if (file2.renameTo(file3)) {
                            file3.delete();
                        } else {
                            file2.delete();
                        }
                        String str3 = "RenameFile, delete old: " + str;
                        Log.d(MobaGameMainActivity.TAG, str3);
                        SDKReportClient.SendError("MobaGameMainActivity, " + str3);
                    } else if (Utile.isDebug()) {
                        Utile.LogDebug(MobaGameMainActivity.TAG, "RenameFile, don't have old: " + str);
                    }
                } catch (Throwable th) {
                    String str4 = "RenameFile, delete old: " + str + ", Throwable: " + th.toString();
                    Log.e(MobaGameMainActivity.TAG, str4);
                    SDKReportClient.SendError("MobaGameMainActivity, " + str4);
                }
                try {
                    String str5 = "RenameFile, rename ret: " + file.renameTo(file2) + ", new: " + str2 + ", old: " + str;
                    Log.d(MobaGameMainActivity.TAG, str5);
                    SDKReportClient.SendError("MobaGameMainActivity, " + str5);
                    return;
                } catch (Throwable th2) {
                    String str6 = "RenameFile, rename new: " + str2 + ", old: " + str + ", Throwable: " + th2.toString();
                    Log.e(MobaGameMainActivity.TAG, str6);
                    SDKReportClient.SendError("MobaGameMainActivity, " + str6);
                    return;
                }
            }
            if (Utile.isDebug()) {
                Utile.LogDebug(MobaGameMainActivity.TAG, "RenameFile, don't have new: " + str2);
            }
        } catch (Throwable th3) {
            Log.e(MobaGameMainActivity.TAG, "RenameFile, Throwable: " + th3.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (new java.io.File(com.moba.unityplugin.ActivityInstanceManager.GetCurrentActivity().getFilesDir().getAbsolutePath() + "/dragon").exists() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (new java.io.File(com.moba.unityplugin.DeviceEnvironment.GetPersistentDataPath() + "/dragon").exists() != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void TryToDeleteUnity4() {
        boolean z;
        if (this.mIsCleaningUnity4) {
            return;
        }
        z = false;
        try {
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                new Thread(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable unused2) {
                        }
                        try {
                            Thread.sleep(500L);
                        } catch (Throwable unused3) {
                        }
                        try {
                            long currentTimeMillis = System.currentTimeMillis();
                            String str = DeviceEnvironment.GetPersistentDataPath() + "/dragon";
                            try {
                                DirectoryUtil.DeleteDirectory(new File(str));
                            } catch (Throwable th) {
                                Log.d(MobaGameMainActivity.TAG, "TryToDeleteUnity4, DeleteDirectory: " + str + " Throwable: " + th.toString());
                            }
                            Log.d(MobaGameMainActivity.TAG, "TryToDeleteUnity4, elapsed time: " + (System.currentTimeMillis() - currentTimeMillis) + " milliseconds, folder: " + str);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        try {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            String str2 = ActivityInstanceManager.GetCurrentActivity().getFilesDir().getAbsolutePath() + "/dragon";
                            try {
                                DirectoryUtil.DeleteDirectory(new File(str2));
                            } catch (Throwable th3) {
                                Log.d(MobaGameMainActivity.TAG, "TryToDeleteUnity4, DeleteDirectory: " + str2 + " Throwable2: " + th3.toString());
                            }
                            Log.d(MobaGameMainActivity.TAG, "TryToDeleteUnity4, elapsed time: " + (System.currentTimeMillis() - currentTimeMillis2) + " milliseconds, folder2: " + str2);
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                        MobaGameMainActivityWithExtractor.this.mIsCleaningUnity4 = false;
                    }
                }).start();
                this.mIsCleaningUnity4 = true;
                return;
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(MobaGameMainActivity.TAG, "TryToDeleteUnity4, Throwable: " + th.toString());
                    return;
                }
                return;
            }
        }
        return;
        try {
        } catch (Throwable unused2) {
        }
    }

    protected void __DeleteExtractorFile__(String str) {
        boolean delete;
        int i;
        for (int i2 = 0; i2 < 10; i2++) {
            try {
                File file = new File(this.mExtratorPath);
                if (file.exists()) {
                    File file2 = new File(this.mExtratorPath + "_temp");
                    if (file.renameTo(file2)) {
                        delete = file2.delete();
                        i = 1;
                    } else {
                        delete = file.delete();
                        i = 0;
                    }
                    if (delete) {
                        break;
                    }
                    String str2 = "__DeleteExtractorFile__, by: " + str + ", failed from rename: " + i;
                    Log.e(MobaGameMainActivity.TAG, str2);
                    SDKReportClient.SendError("MobaGameMainActivity, " + str2);
                } else {
                    continue;
                }
            } catch (Throwable th) {
                String str3 = "__DeleteExtractorFile__, by: " + str + ", Throwable: " + th.toString();
                Log.e(MobaGameMainActivity.TAG, str3);
                SDKReportClient.SendError("MobaGameMainActivity, " + str3);
            }
        }
        DeleteExtractFolders();
        DynamicSOLoader.SetCurrentActivity(this);
        DynamicSOLoader.DeleteApplib("liblogic");
        Utile.SetSharedPreferences(this, "__New_Logic_Dir__", "", true);
    }

    private void DeleteExtractFolders() {
        String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
        Utile.tryDeleteFile("DeleteExtractFolders", GetPersistentAssetsDataPath + "comlibs/armeabi-v7a/liblogic.bytes");
        Utile.tryDeleteFile("DeleteExtractFolders", GetPersistentAssetsDataPath + "comlibs/arm64-v8a/liblogic.bytes");
        Utile.tryDeleteFile("DeleteExtractFolders", GetPersistentAssetsDataPath + "comlibs/x86/liblogic.bytes");
        Utile.tryDeleteDirectory("DeleteExtractFolders", GetPersistentAssetsDataPath + "UnityData/");
        Utile.tryDeleteDirectory("DeleteExtractFolders", GetPersistentAssetsDataPath + "UnityData_NEW/");
        Utile.tryDeleteDirectory("DeleteExtractFolders", GetPersistentAssetsDataPath + "UnityData_NEW_Backup/");
        Utile.tryDeleteDirectory("DeleteExtractFolders", GetPersistentAssetsDataPath + "version/");
    }

    private boolean IsFileExist(String str) {
        try {
            return new File(str).exists();
        } catch (Throwable th) {
            Log.e(MobaGameMainActivity.TAG, th.toString());
            return false;
        }
    }

    protected void CheckIsFileDeleteed() {
        String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
        String str = GetPersistentAssetsDataPath + "comlibs/arm64-v8a/liblogic.bytes";
        String str2 = GetPersistentAssetsDataPath + "comlibs/x86/liblogic.bytes";
        if (!IsFileExist(GetPersistentAssetsDataPath + "comlibs/armeabi-v7a/liblogic.bytes") && !IsFileExist(str) && !IsFileExist(str2)) {
            __DeleteExtractorFile__("liblogic");
            return;
        }
        String str3 = GetPersistentAssetsDataPath + "UnityData/Managed/Metadata/global-metadata.dat";
        String str4 = GetPersistentAssetsDataPath + "UnityData_NEW/Managed/Metadata/global-metadata.dat";
        if (IsFileExist(str3) || IsFileExist(str4)) {
            return;
        }
        __DeleteExtractorFile__("global-metadata");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0157 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:3:0x0002, B:5:0x0029, B:7:0x002f, B:10:0x0035, B:16:0x00a2, B:18:0x00a8, B:20:0x00b3, B:22:0x0129, B:27:0x013f, B:30:0x0157, B:32:0x015d, B:38:0x0144, B:40:0x014f, B:43:0x00d1, B:45:0x00d7, B:47:0x00e2, B:49:0x00fe, B:51:0x0104, B:53:0x010f, B:56:0x008e, B:58:0x0094, B:13:0x0088), top: B:2:0x0002, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0144 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:3:0x0002, B:5:0x0029, B:7:0x002f, B:10:0x0035, B:16:0x00a2, B:18:0x00a8, B:20:0x00b3, B:22:0x0129, B:27:0x013f, B:30:0x0157, B:32:0x015d, B:38:0x0144, B:40:0x014f, B:43:0x00d1, B:45:0x00d7, B:47:0x00e2, B:49:0x00fe, B:51:0x0104, B:53:0x010f, B:56:0x008e, B:58:0x0094, B:13:0x0088), top: B:2:0x0002, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void CheckNeedDeleteExtractorFlag() {
        int i;
        int Check2017Or2019Override;
        try {
            String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
            File file = new File(this.mExtratorPath);
            if (!new File(GetPersistentAssetsDataPath + "version/android/realversion.xml").exists() && file.exists()) {
                __DeleteExtractorFile__("realversion");
                return;
            }
            String str = GetPersistentAssetsDataPath + "comlibs/armeabi-v7a/liblogic.bytes";
            String str2 = GetPersistentAssetsDataPath + "comlibs/arm64-v8a/liblogic.bytes";
            String str3 = GetPersistentAssetsDataPath + "comlibs/x86/liblogic.bytes";
            RenameFile(str);
            RenameFile(str2);
            RenameFile(str3);
            RenameFile(GetPersistentAssetsDataPath + "UnityData/Managed/Metadata/global-metadata.dat");
            String str4 = "";
            boolean z = false;
            try {
                i = DeviceEnvironment.NativeGetCPUArchitecture();
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogDebug(MobaGameMainActivity.TAG, th.toString());
                }
                i = 0;
            }
            if (i == 2 && file.exists()) {
                if (!new File(str).exists()) {
                    str4 = "32 Bit Replaced 64 Bit";
                    Log.w(MobaGameMainActivity.TAG, "Can't find: " + str);
                    SDKReportClient.SendError("MobaGameMainActivity, 32 Bit Replaced 64 Bit");
                    z = true;
                }
                Log.d(MobaGameMainActivity.TAG, "CheckNeedDeleteExtractorFlag, Check2017Or2019Override...");
                Check2017Or2019Override = Check2017Or2019Override();
                if (Check2017Or2019Override > 0) {
                }
                z = true;
                if (true == z) {
                }
            } else if (i == 3 && file.exists()) {
                if (!new File(str2).exists()) {
                    str4 = "64 Bit Replaced 32 Bit";
                    Log.w(MobaGameMainActivity.TAG, "Can't find: " + str2);
                    SDKReportClient.SendError("MobaGameMainActivity, 64 Bit Replaced 32 Bit");
                    z = true;
                }
                Log.d(MobaGameMainActivity.TAG, "CheckNeedDeleteExtractorFlag, Check2017Or2019Override...");
                Check2017Or2019Override = Check2017Or2019Override();
                if (Check2017Or2019Override > 0) {
                }
                z = true;
                if (true == z) {
                }
            } else {
                if (i == 1 && file.exists() && !new File(str3).exists()) {
                    str4 = "x86 32 Bit Replaced";
                    Log.w(MobaGameMainActivity.TAG, "Can't find: " + str3);
                    SDKReportClient.SendError("MobaGameMainActivity, x86 32 Bit Replaced");
                    z = true;
                }
                Log.d(MobaGameMainActivity.TAG, "CheckNeedDeleteExtractorFlag, Check2017Or2019Override...");
                Check2017Or2019Override = Check2017Or2019Override();
                if (Check2017Or2019Override > 0) {
                    if (Check2017Or2019Override == 1) {
                        str4 = "2017Override2019";
                    } else if (Check2017Or2019Override == 2) {
                        str4 = "2019Override2017";
                    }
                    Utile.SetSharedPreferences(this, "__CheckEngineOverride__", str4, true);
                } else {
                    Log.d(MobaGameMainActivity.TAG, "CheckNeedDeleteExtractorFlag, CheckEngineUpgrade...");
                    if (CheckEngineUpgrade()) {
                        str4 = "EngineUpgrade";
                        Utile.SetSharedPreferences(this, "__CheckEngineOverride__", "EngineUpgrade", true);
                    }
                    if (true == z || !file.exists()) {
                    }
                    __DeleteExtractorFile__(str4);
                    return;
                }
                z = true;
                if (true == z) {
                }
            }
        } catch (Throwable th2) {
            SDKReportClient.SendError("MobaGameMainActivity, " + ("CheckNeedDeleteExtractorFlag, Throwable:" + th2.toString()));
        }
    }

    private int Check2017Or2019Override() {
        int i = 0;
        try {
            String str = DeviceEnvironment.GetPersistentAssetsDataPath() + "flag2019OrNewer";
            File file = new File(str);
            if (Is2019OrNewer()) {
                Log.d(MobaGameMainActivity.TAG, "Check2017Or2019Override, is2019OrNewer");
                if (!file.exists()) {
                    i = 2;
                    Log.w(MobaGameMainActivity.TAG, "Check2017Or2019Override, 2019 Override 2017, can not find: " + str);
                    SDKReportClient.SendError("MobaGameMainActivity, 2019 Override 2017");
                }
            } else {
                Log.d(MobaGameMainActivity.TAG, "Check2017Or2019Override, is2017OrNewer");
                if (file.exists()) {
                    i = 1;
                    Log.w(MobaGameMainActivity.TAG, "Check2017Or2019Override, 2017 Override 2019, find: " + str);
                    SDKReportClient.SendError("MobaGameMainActivity, 2017 Override 2019");
                    try {
                        File file2 = new File(str + "_temp");
                        if (file.renameTo(file2)) {
                            file2.delete();
                        } else {
                            file.delete();
                        }
                    } catch (Throwable th) {
                        Log.e(MobaGameMainActivity.TAG, "Check2017Or2019Override, delete Throwable: " + th.toString());
                        SDKReportClient.SendError("MobaGameMainActivity, Check2017Or2019Override, is2017OrNewer, delete, Throwable: " + th.toString());
                    }
                }
            }
        } catch (Throwable th2) {
            Log.e(MobaGameMainActivity.TAG, "Check2017Or2019Override, Throwable: " + th2.toString());
            SDKReportClient.SendError("MobaGameMainActivity, Check2017Or2019Override, Throwable: " + th2.toString());
        }
        return i;
    }

    private boolean CheckEngineUpgrade() {
        String GetEngineVersion = GetEngineVersion();
        String GetSharedPreferences = Utile.GetSharedPreferences(this, "__LastLaunchEngineVersion__", "");
        if (GetSharedPreferences == null || GetSharedPreferences.isEmpty()) {
            Utile.SetSharedPreferences(this, "__LastLaunchEngineVersion__", GetEngineVersion, true);
            Log.d(MobaGameMainActivity.TAG, "CheckEngineUpgrade, currentEngineVersion: " + GetEngineVersion);
            return true;
        }
        if (GetEngineVersion.contentEquals(GetSharedPreferences)) {
            return false;
        }
        Utile.SetSharedPreferences(this, "__LastLaunchEngineVersion__", GetEngineVersion, true);
        Log.d(MobaGameMainActivity.TAG, "CheckEngineUpgrade, currentEngineVersion: " + GetEngineVersion + ", lastLaunchEngineVersion: " + GetSharedPreferences);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String GetEngineVersion() {
        String str;
        String str2;
        InputStream inputStream;
        Throwable th;
        StringBuilder sb;
        Throwable th2;
        try {
            inputStream = getResources().getAssets().open("version/android/realversion.xml");
            try {
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setInput(inputStream, "UTF-8");
                str = "";
                str2 = str;
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                    if (eventType == 2) {
                        try {
                            if (newPullParser.getName().equals("root")) {
                                str = newPullParser.getAttributeValue(null, "engineVer");
                                str2 = newPullParser.getAttributeValue(null, "engineInnerVer");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                Log.e(MobaGameMainActivity.TAG, "GetEngineVersion, Throwable: " + th.toString());
                                SDKReportClient.SendError("MobaGameMainActivity, GetEngineVersion, Throwable: " + th.toString());
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        sb = new StringBuilder();
                                        sb.append("GetEngineVersion, close Throwable: ");
                                        sb.append(th2.toString());
                                        Log.e(MobaGameMainActivity.TAG, sb.toString());
                                        if (str == null) {
                                        }
                                        if (str2 != null) {
                                        }
                                        return str + "-" + (str2 != null ? str2 : "");
                                    }
                                }
                                if (str == null) {
                                }
                                if (str2 != null) {
                                }
                                return str + "-" + (str2 != null ? str2 : "");
                            } catch (Throwable th5) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th6) {
                                        Log.e(MobaGameMainActivity.TAG, "GetEngineVersion, close Throwable: " + th6.toString());
                                    }
                                }
                                throw th5;
                            }
                        }
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th7) {
                        th2 = th7;
                        sb = new StringBuilder();
                        sb.append("GetEngineVersion, close Throwable: ");
                        sb.append(th2.toString());
                        Log.e(MobaGameMainActivity.TAG, sb.toString());
                        if (str == null) {
                        }
                        if (str2 != null) {
                        }
                        return str + "-" + (str2 != null ? str2 : "");
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                str = "";
                str2 = str;
            }
        } catch (Throwable th9) {
            str = "";
            str2 = str;
            inputStream = null;
            th = th9;
        }
        if (str == null) {
            str = "";
        }
        return str + "-" + (str2 != null ? str2 : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Is2019OrNewer() {
        boolean z;
        InputStream inputStream;
        try {
            inputStream = getResources().getAssets().open("unity_commands.txt");
            z = true;
        } catch (Throwable unused) {
            z = false;
            inputStream = null;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable th) {
                try {
                    Log.e(MobaGameMainActivity.TAG, "Is2019OrNewer, unity_commands.txt close Throwable: " + th.toString());
                } catch (Throwable th2) {
                    Log.e(MobaGameMainActivity.TAG, "Is2019OrNewer, Throwable: " + th2.toString());
                }
            }
        }
        return z;
    }

    private void CreateAssetsFolders() {
        try {
            String GetPersistentDataPath = DeviceEnvironment.GetPersistentDataPath();
            File file = new File(GetPersistentDataPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(GetPersistentDataPath, "/dragon2017");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(GetPersistentDataPath, "/dragon2017/assets");
            if (file3.exists()) {
                return;
            }
            file3.mkdirs();
        } catch (Throwable th) {
            String str = "CreateAssetsFolders, Throwable: " + th.toString();
            Log.e(MobaGameMainActivity.TAG, str);
            SDKReportClient.SendError("MobaGameMainActivity, " + str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    @Override // com.moba.unityplugin.MobaGameMainActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean CheckNeedReExtractResources() {
        if (Utile.isDebug()) {
            Utile.LogDebug(MobaGameMainActivity.TAG, "CheckNeedReExtractResources...");
        }
        if (true == this.mIsExtracting) {
            Log.w(MobaGameMainActivity.TAG, "CheckNeedReExtractResources, mIsExtracting is true");
            return false;
        }
        if (true == this.mNeedWaitExtrat || true == this.mNeedExtratDataAndShowLoadingAnimation || true == this.mIsExtracting) {
            Log.w(MobaGameMainActivity.TAG, "CheckNeedReExtractResources, reenter");
            return true;
        }
        this.mNeedWaitExtrat = false;
        this.mNeedExtratDataAndShowLoadingAnimation = false;
        this.mIsExtracting = false;
        this.mExtractingResourcesCount = 0;
        this.mIsExtractingResources = false;
        this.mIsExtractingLibResources = false;
        this.mTargetPercent = 0;
        this.mIsPercentChecked = false;
        ActivityInstanceManager.SetupEnvironment(this);
        FileUtile.SetAssetManager(getAssets());
        CheckNeedDeleteExtractorFlag();
        this.mExtratorPath = DeviceEnvironment.GetPersistentAssetsDataPath() + "_extractor_";
        try {
        } finally {
            if (FileUtile.IsFileExist(Utile.Z7RESOURCE_NAME)) {
            }
        }
        if (new File(this.mExtratorPath).exists()) {
            Log.d(MobaGameMainActivity.TAG, "CheckNeedReExtractResources, exists: " + this.mExtratorPath);
            return false;
        }
        Log.w(MobaGameMainActivity.TAG, "CheckNeedReExtractResources, not exists: " + this.mExtratorPath);
        __DeleteExtractorFile__("_extractor_");
        if (FileUtile.IsFileExist(Utile.Z7RESOURCE_NAME)) {
            if (Utile.isDebug()) {
                Utile.LogDebug(MobaGameMainActivity.TAG, "don't have " + Utile.Z7RESOURCE_NAME);
            }
            return false;
        }
        ExtractAll("ReExtract Begin");
        return true;
    }

    private boolean canStartUnity() {
        boolean z = true;
        if (!FileUtile.IsFileExist(Utile.Z7RESOURCE_NAME)) {
            SDKReportClient.SendError("canStartUnity, NOT EXIST: " + Utile.Z7RESOURCE_NAME);
            return true;
        }
        if (!new File(this.mExtratorPath).exists()) {
            Log.w(MobaGameMainActivity.TAG, "canStartUnity, Need unzip because no: " + this.mExtratorPath);
            SDKReportClient.SendError("canStartUnity, Need unzip because no: " + this.mExtratorPath);
            __DeleteExtractorFile__("_extractor_");
            return false;
        }
        try {
            int NativeGetCPUArchitecture = DeviceEnvironment.NativeGetCPUArchitecture();
            String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
            File file = null;
            if (NativeGetCPUArchitecture == 2) {
                file = new File(GetPersistentAssetsDataPath + "comlibs/armeabi-v7a/liblogic.bytes");
            } else if (NativeGetCPUArchitecture == 3) {
                file = new File(GetPersistentAssetsDataPath + "comlibs/arm64-v8a/liblogic.bytes");
            } else if (NativeGetCPUArchitecture == 1) {
                file = new File(GetPersistentAssetsDataPath + "comlibs/x86/liblogic.bytes");
            }
            if (file == null) {
                return true;
            }
            if (file.exists()) {
                long lastModified = file.lastModified();
                long appFirstInstallTime = Utile.getAppFirstInstallTime(this);
                long appLastUpdateTime = Utile.getAppLastUpdateTime(this);
                String str = "logicLastModified: " + lastModified + ", length: " + file.length() + ", appLastUpdateTime: " + appLastUpdateTime + ", appFirstInstallTime: " + appFirstInstallTime;
                if (lastModified != 0 && appLastUpdateTime != 0) {
                    if (lastModified > 0 && appLastUpdateTime > 0 && lastModified < appLastUpdateTime) {
                        String str2 = "canStartUnity, version error, " + str;
                        Log.e(MobaGameMainActivity.TAG, str2);
                        SDKReportClient.SendError(str2);
                        return true;
                    }
                    Log.d(MobaGameMainActivity.TAG, "canStartUnity, " + str);
                    return true;
                }
                String str3 = "canStartUnity, time error, " + str;
                Log.w(MobaGameMainActivity.TAG, str3);
                SDKReportClient.SendError(str3);
                return true;
            }
            try {
                String str4 = "canStartUnity, can't find liblogic: " + NativeGetCPUArchitecture;
                Log.e(MobaGameMainActivity.TAG, str4);
                SDKReportClient.SendError(str4);
                __DeleteExtractorFile__("liblogic");
                return false;
            } catch (Throwable th) {
                th = th;
                z = false;
                Log.e(MobaGameMainActivity.TAG, "canStartUnity, Throwable: " + th.toString());
                SDKReportClient.SendError("canStartUnity, Throwable: " + th.toString());
                return z;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        AndroidUtile.initGPM(getApplication(), MobaGameUnityActivity.class.getCanonicalName(), false);
        super.onCreate(bundle);
        DeviceInformation.Init(getApplicationContext(), this);
        DeviceInformation.FatchWifiStateInfo(this);
        DeviceEnvironment.ClearPersistentDataPathCache();
        try {
            SDKReportClient.Init(this);
            SDKReportClient.SendLogLite("Enter Application");
        } catch (Throwable th) {
            Log.e(MobaGameMainActivity.TAG, "onCreate, SDKReportClient.Init, Throwable: " + th.toString());
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(MobaGameMainActivity.TAG, "MobaGameMainActivityWithExtractor created");
        }
        Utile.SetSharedPreferences(this, "__If_Extracted_Resources__", "", true);
        this.mNeedWaitSplashFinished = true;
        this.mNeedExtratDataAndShowLoadingAnimation = false;
        this.mIsExtracting = false;
        this.mExtractingResourcesCount = 0;
        this.mIsExtractingResources = false;
        this.mIsExtractingLibResources = false;
        try {
            System.loadLibrary("il2cpp");
            try {
                int NativeGetIL2CPPVersion = DeviceEnvironment.NativeGetIL2CPPVersion();
                Log.d(MobaGameMainActivity.TAG, "onCreate, This is Repack IL2CPP version: " + NativeGetIL2CPPVersion);
                SDKReportClient.SendError("onCreate, This is Repack IL2CPP version: " + NativeGetIL2CPPVersion);
            } catch (Throwable unused) {
                Log.d(MobaGameMainActivity.TAG, "onCreate, This is Unity IL2CPP version");
                SDKReportClient.SendError("onCreate, This is Unity IL2CPP version");
            }
        } catch (Throwable unused2) {
            Log.d(MobaGameMainActivity.TAG, "onCreate, This is Mono version");
            SDKReportClient.SendError("onCreate, This is Mono version");
        }
        try {
            this.mNeedWaitExtrat = false;
            this.mNeedWaitPercentFinished = false;
            ActivityInstanceManager.SetupEnvironment(this);
            FileUtile.SetAssetManager(getAssets());
            CheckResources();
            this.mExtratorPath = DeviceEnvironment.GetPersistentAssetsDataPath() + "_extractor_";
            CreateAssetsFolders();
            CheckNeedDeleteExtractorFlag();
            CheckIsFileDeleteed();
            TryToDeleteUnity4();
            if (canStartUnity()) {
                this.mNeedWaitSplashFinished = false;
                RenameUnityData();
                LoadDexFromAPK();
                return;
            }
            ExtractAll("Extract Begin");
        } catch (UnsatisfiedLinkError unused3) {
            LoadDexFromAPK();
        } catch (Throwable th2) {
            ShowErrorDialog("onCreate, Throwable: " + th2.toString());
        }
    }

    private void CheckResources() {
        if (FileUtile.IsFileExist("Resources.dat")) {
            Utile.Z7RESOURCE_NAME = "Resources.dat";
            Utile.kZ7RESOURCE_COUNT = 1;
            return;
        }
        if (FileUtile.IsFileExist("Resources2-1.dat")) {
            Utile.Z7RESOURCE_NAME = "Resources2-1.dat";
            Utile.kZ7RESOURCE_COUNT = 2;
        } else if (FileUtile.IsFileExist("Resources4-1.dat")) {
            Utile.Z7RESOURCE_NAME = "Resources4-1.dat";
            Utile.kZ7RESOURCE_COUNT = 4;
        } else if (FileUtile.IsFileExist("Resources8-1.dat")) {
            Utile.Z7RESOURCE_NAME = "Resources8-1.dat";
            Utile.kZ7RESOURCE_COUNT = 8;
        }
    }

    private void ExtractAll(String str) {
        String str2;
        int i;
        String str3;
        String str4 = (str == null || str.isEmpty()) ? "ExtractAll" : str;
        try {
            if (this.mHandler != null) {
                Log.w(MobaGameMainActivity.TAG, "ExtractAll, mHandler is not null");
                this.mHandler.removeCallbacks(this.mRunnable);
                this.mHandler = null;
            }
        } catch (Throwable th) {
            Log.e(MobaGameMainActivity.TAG, str4 + ", removeCallbacks, Throwable: " + th.toString());
        }
        this.mNeedWaitSplashFinished = true;
        ShowSplashScreen();
        LoadDexFromAPK();
        this.mNeedWaitExtrat = true;
        this.mNeedExtratDataAndShowLoadingAnimation = true;
        this.mIsExtracting = true;
        int i2 = 0;
        this.mExtractingResourcesCount = 0;
        this.mIsExtractingResources = true;
        this.mIsExtractingLibResources = true;
        this.mCurrentProgress = 0;
        this.mTargetPercent = 0;
        this.mIsPercentChecked = false;
        this.mNeedWaitPercentFinished = true;
        this.mCurrentUnZipCnt = 0;
        this.mAllNeedUnzipCnt = 0;
        Utile.SetSharedPreferences(this, "__First_Enter_After_Extract__", "");
        Utile.SetSharedPreferences(this, "__If_Extracted_Resources__", "1", true);
        this.mBeginExtractTime = System.currentTimeMillis();
        if (Utile.GetAndroidVersionCode() <= 28) {
            this.mBeginExtractPSS = Utile.GetTotalPSS(this);
        }
        String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
        try {
            i2 = (int) Math.ceil(FileUtile.GetFileSize(Utile.Z7RESOURCE_NAME) * 9.536743E-7f);
            Log.d(MobaGameMainActivity.TAG, str4 + ", fileName: " + Utile.Z7RESOURCE_NAME + ", fileSize: " + i2 + " MB");
        } catch (Throwable th2) {
            Log.e(MobaGameMainActivity.TAG, str4 + ", GetFileSize Throwable: " + th2.toString());
        }
        int i3 = i2;
        Z7Extractor.startExtractAsset(getAssets(), Utile.Z7RESOURCE_NAME, GetPersistentAssetsDataPath, new ExtractProgressHandler(Looper.myLooper(), this));
        String str5 = GetPersistentAssetsDataPath;
        SDKReportManager.getInstance().reportExtract(this, str4, i3, Utile.Z7RESOURCE_NAME, this.mBeginExtractPSS, this.mEndExtractPSS, Utile.kZ7RESOURCE_COUNT);
        try {
            String str6 = Utile.kZ7RESOURCE_COUNT + "-1";
            if (Utile.Z7RESOURCE_NAME.contains(str6)) {
                int i4 = i3;
                int i5 = 2;
                while (i5 <= Utile.kZ7RESOURCE_COUNT) {
                    String replace = Utile.Z7RESOURCE_NAME.replace(str6, Utile.kZ7RESOURCE_COUNT + "-" + i5);
                    if (FileUtile.IsFileExist(replace)) {
                        try {
                            i4 = (int) Math.ceil(FileUtile.GetFileSize(replace) * 9.536743E-7f);
                            Log.d(MobaGameMainActivity.TAG, str4 + ", fileName: " + replace + ", fileSize: " + i4 + " MB");
                        } catch (Throwable th3) {
                            Log.e(MobaGameMainActivity.TAG, str4 + ", GetFileSize Throwable 2: " + th3.toString());
                        }
                        int i6 = i4;
                        String str7 = str5;
                        Z7Extractor.startExtractAsset(getAssets(), replace, str7, new ExtractProgressHandler(Looper.myLooper(), this));
                        str2 = str7;
                        i = i5;
                        str3 = str6;
                        SDKReportManager.getInstance().reportExtract(this, str4, i6, replace, this.mBeginExtractPSS, this.mEndExtractPSS, Utile.kZ7RESOURCE_COUNT);
                        i4 = i6;
                    } else {
                        i = i5;
                        str2 = str5;
                        str3 = str6;
                    }
                    i5 = i + 1;
                    str6 = str3;
                    str5 = str2;
                }
            }
        } catch (Throwable th4) {
            Log.e(MobaGameMainActivity.TAG, str4 + ", Throwable: " + th4.toString());
        }
        new Thread(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.2
            @Override // java.lang.Runnable
            public void run() {
                MobaGameMainActivityWithExtractor.this.ExtractLibResources();
            }
        }).start();
    }

    protected void RenameUnityData() {
        try {
            String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
            String str = GetPersistentAssetsDataPath + "UnityData/";
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File file2 = new File(GetPersistentAssetsDataPath + "UnityData/Managed/Metadata/global-metadata.dat");
                if (file2.exists()) {
                    LogService.I(MobaGameMainActivity.TAG, "global-metadata length:" + file2.length());
                    long currentTimeMillis = System.currentTimeMillis();
                    String str2 = GetPersistentAssetsDataPath + "UnityData_NEW/";
                    File file3 = new File(str2);
                    int i = 0;
                    for (int i2 = 0; i2 < 10; i2++) {
                        try {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            DirectoryUtil.DeleteDirectory(file3);
                            Log.d(MobaGameMainActivity.TAG, "RenameUnityData, delete elapsed time: " + (System.currentTimeMillis() - currentTimeMillis2) + " milliseconds, FROM: " + str2);
                            break;
                        } catch (Throwable th) {
                            String str3 = "RenameUnityData, DeleteDirectory, Throwable:" + th.toString();
                            Log.e(MobaGameMainActivity.TAG, str3);
                            SDKReportClient.SendError("MobaGameMainActivity, " + str3);
                        }
                    }
                    while (i < 10) {
                        try {
                            long currentTimeMillis3 = System.currentTimeMillis();
                            DirectoryUtil.CopyDirectory(file, file3);
                            Log.d(MobaGameMainActivity.TAG, "RenameUnityData, copy elapsed time: " + (System.currentTimeMillis() - currentTimeMillis3) + " milliseconds, FROM: " + str + ", TO: " + str2);
                            break;
                        } catch (Throwable th2) {
                            String th3 = th2.toString();
                            StringBuilder sb = new StringBuilder();
                            sb.append("RenameUnityData, CopyDirectory i:");
                            i++;
                            sb.append(i);
                            sb.append(", Throwable:");
                            sb.append(th3);
                            String sb2 = sb.toString();
                            if (!TextUtils.isEmpty(th3) && th3.contains("No space left on device")) {
                                sb2 = (sb2 + " free:") + AndroidUtile.GetFreeDiskSpace();
                            }
                            Log.e(MobaGameMainActivity.TAG, sb2);
                            SDKReportClient.SendError("MobaGameMainActivity, " + sb2);
                        }
                    }
                    Log.d(MobaGameMainActivity.TAG, "RenameUnityData, elapsed time: " + (System.currentTimeMillis() - currentTimeMillis) + " milliseconds");
                }
            }
        } catch (Throwable th4) {
            String str4 = "RenameUnityData, Throwable:" + th4.toString();
            Log.e(MobaGameMainActivity.TAG, str4);
            SDKReportClient.SendError("MobaGameMainActivity, " + str4);
        }
    }

    public void SetExtractStart() {
        LogService.I(MobaGameMainActivity.TAG, "SetExtractStart");
        if (Utile.isDebug()) {
            Log.d(MobaGameMainActivity.TAG, "SetExtractStart, elapsed time: " + (System.currentTimeMillis() - this.mBeginExtractTime) + " MS");
        }
    }

    public void SetExtractTotalCount(int i) {
        this.mCalcExtractTotalCount++;
        this.mAllNeedUnzipCnt += i;
        if (Utile.isDebug()) {
            Log.d(MobaGameMainActivity.TAG, "SetExtractTotalCount: " + this.mAllNeedUnzipCnt + ", elapsed time: " + (System.currentTimeMillis() - this.mBeginExtractTime) + " MS, count: " + this.mCalcExtractTotalCount + c.a.SEPARATOR + Utile.kZ7RESOURCE_COUNT);
        }
    }

    public void SetExtractProgress(long j, String str) {
        this.mCurrentUnZipCnt++;
        if (this.mCalcExtractTotalCount < Utile.kZ7RESOURCE_COUNT) {
            return;
        }
        int i = (int) ((this.mCurrentUnZipCnt * 100.0f) / this.mAllNeedUnzipCnt);
        this.mTargetPercent = i;
        if (i >= 100) {
            Log.d(MobaGameMainActivity.TAG, "ExtractProgress is 100");
            this.mTargetPercent = 99;
        } else {
            if (i < 25 || this.mHandler != null) {
                return;
            }
            ShowLoadAnimation("SetExtractProgress");
        }
    }

    public void SetExtractFailed(int i, String str) {
        if (str == null) {
            str = "";
        }
        Log.e(MobaGameMainActivity.TAG, "SetExtractFailed, errorCode: " + i + ", errorMessage: " + str);
        String str2 = "Extract Error. (ErrorCode: " + i + ", ErrorMessage: " + str + ")";
        if (Utile.GetAndroidVersionCode() <= 28) {
            this.mEndExtractPSS = Utile.GetTotalPSS(this);
        }
        SDKReportManager.getInstance().reportExtract(this, str2, System.currentTimeMillis() - this.mBeginExtractTime, Utile.Z7RESOURCE_NAME, this.mBeginExtractPSS, this.mEndExtractPSS, Utile.kZ7RESOURCE_COUNT);
        ShowNoSpaceError(str2);
    }

    public void SetExtractSucceeded() {
        this.mExtractingResourcesCount++;
        Log.d(MobaGameMainActivity.TAG, "SetExtractSucceeded, elapsed time: " + (System.currentTimeMillis() - this.mBeginExtractTime) + " MS, count: " + this.mExtractingResourcesCount + c.a.SEPARATOR + Utile.kZ7RESOURCE_COUNT);
        if (this.mExtractingResourcesCount < Utile.kZ7RESOURCE_COUNT) {
            return;
        }
        this.mIsExtractingResources = false;
        CheckAllExtractFinished();
        LogService.I(MobaGameMainActivity.TAG, "SetExtractSucceeded");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a A[Catch: all -> 0x00e8, TRY_ENTER, TryCatch #3 {all -> 0x00e8, blocks: (B:6:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0048, B:14:0x004e, B:25:0x0077, B:53:0x009a, B:60:0x00b6, B:61:0x002e, B:62:0x00ce), top: B:5:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ExtractLibResources() {
        boolean z;
        int i;
        boolean z2;
        int i2;
        ApplicationInfo applicationInfo;
        String str;
        final String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
        final int GetTotalPSS = Utile.GetAndroidVersionCode() <= 28 ? Utile.GetTotalPSS(this) : 0;
        File file = null;
        long j = 0;
        try {
            applicationInfo = getApplicationContext().getApplicationInfo();
        } catch (Throwable th) {
            th = th;
        }
        if (applicationInfo != null) {
            if (Build.VERSION.SDK_INT > 8) {
                str = applicationInfo.nativeLibraryDir;
            } else {
                str = "/data/data/" + applicationInfo.packageName + "/lib/";
            }
            if (str != null && !str.isEmpty()) {
                File file2 = new File(str, "libResources.so");
                try {
                } catch (Throwable th2) {
                    th = th2;
                    file = file2;
                    z = false;
                    i = 0;
                    String str2 = "ExtractLibResources, unzip 1, Throwable:" + th.toString();
                    Log.e(MobaGameMainActivity.TAG, str2);
                    SDKReportClient.SendError("MobaGameMainActivity, " + str2);
                    z2 = z;
                    i2 = i;
                    final long j2 = j;
                    if (!z2) {
                    }
                    this.mIsExtractingLibResources = false;
                    CheckAllExtractFinished();
                }
                if (!file2.exists()) {
                    String extractFromJarFile = extractFromJarFile();
                    if (TextUtils.isEmpty(extractFromJarFile)) {
                        extractFromJarFile = extractFromZipFile();
                    }
                    if (!TextUtils.isEmpty(extractFromJarFile)) {
                        file = new File(extractFromJarFile);
                        if (!file.exists()) {
                            z2 = true;
                            try {
                                i2 = (int) Math.ceil(((float) file.length()) * 9.536743E-7f);
                            } catch (Throwable unused) {
                                i2 = 0;
                            }
                            try {
                                j = System.currentTimeMillis();
                            } catch (Throwable th3) {
                                th = th3;
                                i = i2;
                                z = true;
                                String str22 = "ExtractLibResources, unzip 1, Throwable:" + th.toString();
                                Log.e(MobaGameMainActivity.TAG, str22);
                                SDKReportClient.SendError("MobaGameMainActivity, " + str22);
                                z2 = z;
                                i2 = i;
                                final long j22 = j;
                                if (!z2) {
                                }
                                this.mIsExtractingLibResources = false;
                                CheckAllExtractFinished();
                            }
                            final long j222 = j;
                            if (!z2 && file != null) {
                                final long j3 = i2;
                                try {
                                    final String absolutePath = file.getAbsolutePath();
                                    new Thread(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                Process.setThreadPriority(10);
                                            } catch (Throwable unused2) {
                                            }
                                            Log.d(MobaGameMainActivity.TAG, "Extract libResources.so Begin, fileName: libResources.so, fileSize: " + j3 + " MB, unzipBeginPss: " + GetTotalPSS + " MB");
                                            SDKReportManager.getInstance().reportExtract(MobaGameMainActivityWithExtractor.this, "Extract libResources.so Begin", j3, "libResources.so", GetTotalPSS, 0, Utile.kZ7RESOURCE_COUNT);
                                            Z7Extractor.extractFile(absolutePath, GetPersistentAssetsDataPath, new Z7Extractor.IExtractCallback() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.3.1
                                                @Override // com.moba.unityplugin.Z7Extractor.IExtractCallback
                                                public void onProgress(String str3, long j4) {
                                                }

                                                @Override // com.moba.unityplugin.Z7Extractor.IExtractCallback
                                                public void onStart() {
                                                    if (Utile.isDebug()) {
                                                        Log.d(MobaGameMainActivity.TAG, "ExtractLibResources, unzip libResources.so, onStart");
                                                    }
                                                }

                                                @Override // com.moba.unityplugin.Z7Extractor.IExtractCallback
                                                public void onGetFileNum(int i3) {
                                                    if (Utile.isDebug()) {
                                                        Log.d(MobaGameMainActivity.TAG, "ExtractLibResources, unzip libResources.so, onGetFileNum, totalFileCount: " + i3);
                                                    }
                                                }

                                                @Override // com.moba.unityplugin.Z7Extractor.IExtractCallback
                                                public void onError(int i3, String str3) {
                                                    Log.e(MobaGameMainActivity.TAG, "ExtractLibResources, unzip libResources.so, onError, errorCode: " + i3 + ", errorMessage: " + str3);
                                                    String str4 = "Extract libResources.so Error. (ErrorCode: " + i3 + ", ErrorMessage: " + str3 + ")";
                                                    SDKReportManager.getInstance().reportExtract(MobaGameMainActivityWithExtractor.this, str4, System.currentTimeMillis() - j222, "libResources.so", GetTotalPSS, Utile.GetAndroidVersionCode() <= 28 ? Utile.GetTotalPSS(MobaGameMainActivityWithExtractor.this) : 0, Utile.kZ7RESOURCE_COUNT);
                                                    MobaGameMainActivityWithExtractor.this.ShowNoSpaceError(str4);
                                                }

                                                @Override // com.moba.unityplugin.Z7Extractor.IExtractCallback
                                                public void onSucceed() {
                                                    long currentTimeMillis = System.currentTimeMillis() - j222;
                                                    int GetTotalPSS2 = Utile.GetAndroidVersionCode() <= 28 ? Utile.GetTotalPSS(MobaGameMainActivityWithExtractor.this) : 0;
                                                    Log.d(MobaGameMainActivity.TAG, "ExtractLibResources, unzip libResources.so, onSucceed, elapsed time: " + currentTimeMillis + " MS, from: " + absolutePath + ", unzipBeginPss: " + GetTotalPSS + " MB, unzipEndPss: " + GetTotalPSS2 + " MB, threadCount: " + Utile.kZ7RESOURCE_COUNT);
                                                    SDKReportManager.getInstance().reportExtract(MobaGameMainActivityWithExtractor.this, "Extract libResources.so End", currentTimeMillis, "", GetTotalPSS, GetTotalPSS2, Utile.kZ7RESOURCE_COUNT);
                                                    MobaGameMainActivityWithExtractor.this.mIsExtractingLibResources = false;
                                                    DynamicSOLoader.DeleteApplib("libResources");
                                                    MobaGameMainActivityWithExtractor.this.CheckAllExtractFinished();
                                                }
                                            });
                                        }
                                    }).start();
                                    return;
                                } catch (Throwable th4) {
                                    String str3 = "ExtractLibResources, unzip 2, Throwable: " + th4.toString();
                                    Log.e(MobaGameMainActivity.TAG, str3);
                                    SDKReportClient.SendError("MobaGameMainActivity, " + str3);
                                    this.mIsExtractingLibResources = false;
                                    CheckAllExtractFinished();
                                    return;
                                }
                            }
                            this.mIsExtractingLibResources = false;
                            CheckAllExtractFinished();
                        }
                        Log.w(MobaGameMainActivity.TAG, "ExtractLibResources, unzip 1, libResources.so is not exists in path: " + file.getAbsolutePath());
                    }
                }
                file = file2;
                if (!file.exists()) {
                }
            } else {
                Log.e(MobaGameMainActivity.TAG, "ExtractLibResources, unzip 1, nativeLibraryDir is null or empty");
                SDKReportClient.SendError("MobaGameMainActivity, ExtractLibResources, unzip 1, nativeLibraryDir is null or empty");
            }
        } else {
            Log.e(MobaGameMainActivity.TAG, "ExtractLibResources, unzip 1, applicationInfo is null");
            SDKReportClient.SendError("MobaGameMainActivity, ExtractLibResources, unzip 1, applicationInfo is null");
        }
        z2 = false;
        i2 = 0;
        final long j2222 = j;
        if (!z2) {
        }
        this.mIsExtractingLibResources = false;
        CheckAllExtractFinished();
    }

    private String extractFromJarFile() {
        InputStream inputStream;
        ClassLoader classLoader = MobaGameMainActivityWithExtractor.class.getClassLoader();
        try {
            Method method = classLoader.getClass().getMethod("findLibrary", String.class);
            method.setAccessible(true);
            try {
                inputStream = new URL("jar:file://" + ((String) method.invoke(classLoader, "Resources"))).openConnection().getInputStream();
            } catch (Exception e) {
                String str = "extractFromJarFile, OpenInputStream, Exception: " + e.toString();
                Log.e(MobaGameMainActivity.TAG, str);
                SDKReportClient.SendError("MobaGameMainActivity, " + str);
                inputStream = null;
            }
            String writeStream2Dat = writeStream2Dat(inputStream, "extractFromJarFile");
            if (TextUtils.isEmpty(writeStream2Dat)) {
                return null;
            }
            return writeStream2Dat;
        } catch (Exception e2) {
            String str2 = "extractFromJarFile, a, Exception: " + e2.toString();
            LogService.E(MobaGameMainActivity.TAG, str2);
            Log.e(MobaGameMainActivity.TAG, str2);
            SDKReportClient.SendError("MobaGameMainActivity, " + str2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String extractFromZipFile() {
        String str;
        ZipFile zipFile;
        ZipEntry zipEntry;
        ClassLoader classLoader = MobaGameMainActivityWithExtractor.class.getClassLoader();
        try {
            Method method = classLoader.getClass().getMethod("findLibrary", String.class);
            method.setAccessible(true);
            String str2 = (String) method.invoke(classLoader, "Resources");
            str = str2.substring(0, str2.lastIndexOf("!"));
        } catch (Exception e) {
            String str3 = "extractFromZipFile, find apk, Exception: " + e.toString();
            Log.e(MobaGameMainActivity.TAG, str3);
            SDKReportClient.SendError("MobaGameMainActivity, " + str3);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            zipFile = new ZipFile(str);
        } catch (Exception e2) {
            e = e2;
            zipFile = null;
        }
        try {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            if (entries == null) {
                return null;
            }
            while (entries.hasMoreElements()) {
                zipEntry = entries.nextElement();
                if (zipEntry.getName().endsWith("libResources.so")) {
                    break;
                }
            }
        } catch (Exception e3) {
            e = e3;
            String str4 = "extractFromZipFile, find Resources Exception: " + e.toString();
            LogService.E(MobaGameMainActivity.TAG, str4);
            Log.e(MobaGameMainActivity.TAG, str4);
            SDKReportClient.SendError("MobaGameMainActivity, " + str4);
            zipEntry = null;
            if (zipEntry != null) {
            }
        }
        zipEntry = null;
        if (zipEntry != null) {
            return null;
        }
        try {
            String writeStream2Dat = writeStream2Dat(zipFile.getInputStream(zipEntry), "extractFromZipFile");
            if (TextUtils.isEmpty(writeStream2Dat)) {
                return null;
            }
            return writeStream2Dat;
        } catch (Exception e4) {
            String str5 = "extractFromZipFile, find Resources Exception: " + e4.toString();
            Log.e(MobaGameMainActivity.TAG, str5);
            SDKReportClient.SendError("MobaGameMainActivity, " + str5);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String writeStream2Dat(InputStream inputStream, String str) {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        String str2 = null;
        if (inputStream == null) {
            return null;
        }
        String GetApplibPath = DynamicSOLoader.GetApplibPath("libResources");
        File file = new File(GetApplibPath);
        if (file.exists()) {
            file.delete();
        }
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, read);
                    }
                    bufferedOutputStream.flush();
                    str2 = GetApplibPath;
                } catch (Exception e) {
                    e = e;
                    String format = String.format("writeStream2Dat, from:%s, Exception:%s", str, e.toString());
                    LogService.E(MobaGameMainActivity.TAG, format);
                    Log.e(MobaGameMainActivity.TAG, format);
                    SDKReportClient.SendError("MobaGameMainActivity, " + format);
                    if (bufferedOutputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    return str2;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedInputStream = null;
            bufferedOutputStream = null;
        }
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Exception e4) {
                Log.e(MobaGameMainActivity.TAG, String.format("writeStream2Dat, from:%s, close bos, Exception:%s", str, e4.toString()));
            }
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (Exception e5) {
                Log.e(MobaGameMainActivity.TAG, String.format("writeStream2Dat, from:%s, close bis, Exception:%s", str, e5.toString()));
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e6) {
                Log.e(MobaGameMainActivity.TAG, String.format("writeStream2Dat, from:%s, close is, Exception:%s", str, e6.toString()));
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CheckAllExtractFinished() {
        if (this.mIsExtractingResources || this.mIsExtractingLibResources) {
            return;
        }
        final String GetPersistentAssetsDataPath = DeviceEnvironment.GetPersistentAssetsDataPath();
        try {
            runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        MobaGameMainActivityWithExtractor.this.RenameUnityData();
                        try {
                            File file = new File(MobaGameMainActivityWithExtractor.this.mExtratorPath);
                            if (file.exists()) {
                                file.delete();
                            }
                            file.createNewFile();
                            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                            fileOutputStream.write(1);
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            MobaGameMainActivityWithExtractor.this.ShowNoSpaceError("OnExtractorFinished, write extrator Throwable: " + th.toString());
                        }
                        try {
                            File file2 = new File(GetPersistentAssetsDataPath + "/onceflag.dat");
                            if (file2.exists()) {
                                file2.delete();
                            }
                            file2.createNewFile();
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2, true);
                            fileOutputStream2.write(1);
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                        } catch (Throwable th2) {
                            MobaGameMainActivityWithExtractor.this.ShowNoSpaceError("OnExtractorFinished, write onceflag Throwable: " + th2.toString());
                        }
                        if (!Utils.CopyAsset(MobaGameMainActivityWithExtractor.this.getAssets(), "version/android/realversion.xml", GetPersistentAssetsDataPath + "version/android", "realversion.xml")) {
                            MobaGameMainActivityWithExtractor.this.ShowNoSpaceError("OnExtractorFinished, copy realversion failed");
                        }
                        if (MobaGameMainActivityWithExtractor.this.Is2019OrNewer()) {
                            try {
                                File file3 = new File(GetPersistentAssetsDataPath + "flag2019OrNewer");
                                if (file3.exists()) {
                                    file3.delete();
                                }
                                file3.createNewFile();
                                FileOutputStream fileOutputStream3 = new FileOutputStream(file3, true);
                                fileOutputStream3.write(1);
                                fileOutputStream3.flush();
                                fileOutputStream3.close();
                                Log.d(MobaGameMainActivity.TAG, "OnExtractorFinished, Create flag2019OrNewer");
                            } catch (Throwable th3) {
                                MobaGameMainActivityWithExtractor.this.ShowNoSpaceError("OnExtractorFinished, write flag2019OrNewer Throwable: " + th3.toString());
                            }
                        }
                        String GetEngineVersion = MobaGameMainActivityWithExtractor.this.GetEngineVersion();
                        Utile.SetSharedPreferences(MobaGameMainActivityWithExtractor.this, "__LastLaunchEngineVersion__", GetEngineVersion, true);
                        MobaGameMainActivityWithExtractor.this.mEndExtractTime = System.currentTimeMillis();
                        MobaGameMainActivityWithExtractor mobaGameMainActivityWithExtractor = MobaGameMainActivityWithExtractor.this;
                        Utile.SetUnzipTimestamp(mobaGameMainActivityWithExtractor, mobaGameMainActivityWithExtractor.mEndExtractTime / 1000);
                        if (Utile.GetAndroidVersionCode() <= 28) {
                            MobaGameMainActivityWithExtractor mobaGameMainActivityWithExtractor2 = MobaGameMainActivityWithExtractor.this;
                            mobaGameMainActivityWithExtractor2.mEndExtractPSS = Utile.GetTotalPSS(mobaGameMainActivityWithExtractor2);
                        }
                        long j = MobaGameMainActivityWithExtractor.this.mEndExtractTime - MobaGameMainActivityWithExtractor.this.mBeginExtractTime;
                        Log.d(MobaGameMainActivity.TAG, "Extract End. Total time: " + j + " MS, extractBeginPss: " + MobaGameMainActivityWithExtractor.this.mBeginExtractPSS + " MB, extractEndPss: " + MobaGameMainActivityWithExtractor.this.mEndExtractPSS + " MB, threadCount: " + Utile.kZ7RESOURCE_COUNT + ", currentEngineVersion: " + GetEngineVersion);
                        SDKReportManager sDKReportManager = SDKReportManager.getInstance();
                        MobaGameMainActivityWithExtractor mobaGameMainActivityWithExtractor3 = MobaGameMainActivityWithExtractor.this;
                        sDKReportManager.reportExtract(mobaGameMainActivityWithExtractor3, "Extract End", j, "", mobaGameMainActivityWithExtractor3.mBeginExtractPSS, MobaGameMainActivityWithExtractor.this.mEndExtractPSS, Utile.kZ7RESOURCE_COUNT);
                        Thread thread = new Thread(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                long currentTimeMillis = System.currentTimeMillis();
                                while (true) {
                                    if (!SDKReportClient.IsRunging()) {
                                        break;
                                    }
                                    try {
                                        Thread.sleep(50L);
                                    } catch (Throwable unused) {
                                    }
                                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                                    if (currentTimeMillis2 >= 5000) {
                                        Log.w(MobaGameMainActivity.TAG, "Extract End. Has been waiting for " + (currentTimeMillis2 / 1000) + " seconds, there may be a network error!");
                                        break;
                                    }
                                }
                                if (Utile.isDebug()) {
                                    Utile.LogDebug(MobaGameMainActivity.TAG, "set mTargetPercent to 100");
                                }
                                MobaGameMainActivityWithExtractor.this.mIsPercentChecked = false;
                                MobaGameMainActivityWithExtractor.this.mIsExtracting = false;
                                MobaGameMainActivityWithExtractor.this.mExtractingResourcesCount = 0;
                                MobaGameMainActivityWithExtractor.this.mIsExtractingResources = false;
                                MobaGameMainActivityWithExtractor.this.mIsExtractingLibResources = false;
                                MobaGameMainActivityWithExtractor.this.mNeedWaitExtrat = false;
                                MobaGameMainActivityWithExtractor.this.mNeedExtratDataAndShowLoadingAnimation = false;
                                MobaGameMainActivityWithExtractor.this.mTargetPercent = 100;
                            }
                        });
                        thread.setName("MobaGameMainActivityCheckReport");
                        thread.start();
                    } catch (Throwable th4) {
                        MobaGameMainActivityWithExtractor.this.ShowNoSpaceError("OnExtractorFinished, 2 Throwable: " + th4.toString());
                    }
                    try {
                        MobaGameMainActivityWithExtractor mobaGameMainActivityWithExtractor4 = MobaGameMainActivityWithExtractor.this;
                        if (Utile.isAppInForeground(mobaGameMainActivityWithExtractor4, mobaGameMainActivityWithExtractor4.getPackageName())) {
                            return;
                        }
                        String packageName = MobaGameMainActivityWithExtractor.this.getPackageName();
                        MobaGameMainActivityWithExtractor mobaGameMainActivityWithExtractor5 = MobaGameMainActivityWithExtractor.this;
                        Log.d(MobaGameMainActivity.TAG, "OnExtractorFinished, create background push notification");
                        PushNotification.getInstance().init(MobaGameMainActivityWithExtractor.this);
                        HashMap hashMap = new HashMap();
                        hashMap.put("name", "99");
                        try {
                            hashMap.put("title", mobaGameMainActivityWithExtractor5.getResources().getString(mobaGameMainActivityWithExtractor5.getResources().getIdentifier(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, "string", packageName)));
                        } catch (Throwable unused) {
                            hashMap.put("title", "Mobile Legends: Bang Bang");
                        }
                        try {
                            hashMap.put(TtmlNode.TAG_BODY, mobaGameMainActivityWithExtractor5.getResources().getString(mobaGameMainActivityWithExtractor5.getResources().getIdentifier("resource_unpack_finished_push", "string", packageName)));
                        } catch (Throwable unused2) {
                            hashMap.put(TtmlNode.TAG_BODY, "Resources extract completed. Log in the game now!>>>");
                        }
                        hashMap.put("delay", "1");
                        hashMap.put("repeat", "false");
                        hashMap.put(LogFactory.PRIORITY_KEY, LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL);
                        hashMap.put("sound", "");
                        hashMap.put("badge", "1");
                        PushNotifacationManager.AddPush(hashMap);
                    } catch (Throwable th5) {
                        String str = "OnExtractorFinished, create background push notification Throwable: " + th5.toString();
                        Log.e(MobaGameMainActivity.TAG, str);
                        SDKReportClient.SendError("MobaGameMainActivity, " + str);
                    }
                }
            });
        } catch (Throwable th) {
            ShowNoSpaceError("OnExtractorFinished, 1 Throwable: " + th.toString());
        }
    }

    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.mIsExtracting) {
            return;
        }
        RenameUnityData();
    }

    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.mIsExtracting) {
            return;
        }
        RenameUnityData();
    }

    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moba.unityplugin.MobaGameMainActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        LogService.I(MobaGameMainActivity.TAG, "onNewIntent");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation == this.mAnimationFadeIn) {
            this.mViewSlpash.startAnimation(this.mAnimationFadeOut);
            return;
        }
        if (animation == this.mAnimationFadeOut) {
            this.mNeedWaitSplashFinished = false;
            if (true == this.mNeedExtratDataAndShowLoadingAnimation) {
                if (Utile.isDebug()) {
                    Log.d(MobaGameMainActivity.TAG, "onAnimationEnd, Wait extracting...");
                }
                this.mViewSlpash.setVisibility(4);
                ShowLoadAnimation("onAnimationEnd");
                this.mNeedExtratDataAndShowLoadingAnimation = false;
                return;
            }
            CheckNextLoadStep("onAnimationEnd");
            this.mViewSlpash.setVisibility(4);
        }
    }

    void PostDelayAnimation(final int i, int i2) {
        new Handler().postDelayed(new Runnable() { // from class: com.moba.unityplugin.MobaGameMainActivityWithExtractor.6
            @Override // java.lang.Runnable
            public void run() {
                Animator loadAnimator = AnimatorInflater.loadAnimator(MobaGameMainActivityWithExtractor.this, R.anim.position_animation);
                loadAnimator.setTarget((ImageView) MobaGameMainActivityWithExtractor.this.findViewById(i));
                loadAnimator.start();
            }
        }, i2);
    }

    public static void setMargins(View view, int i, int i2, int i3, int i4) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i, i2, i3, i4);
            view.requestLayout();
        }
    }

    protected void InitScreenWidth() {
        WindowManager windowManager = (WindowManager) getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.mWidthPixels = displayMetrics.widthPixels;
        this.mHeightPixels = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        this.mDensity = f;
        this.mScreenWidth = (int) (this.mWidthPixels / f);
    }

    void ShowSplashScreen() {
        if (Utile.isDebug()) {
            Log.d(MobaGameMainActivity.TAG, "ShowSplashScreen");
        }
        this.mCurrentProgress = 0;
        setContentView(R.layout.splash_screen);
        View findViewById = findViewById(R.id.my_relative_layout_id);
        this.mViewSlpash = findViewById;
        if (findViewById == null) {
            Log.d(MobaGameMainActivity.TAG, "mViewSlpash is nill");
            return;
        }
        findViewById.setAlpha(1.0f);
        this.mAnimationFadeIn = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
        this.mAnimationFadeOut = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_out);
        this.mViewSlpash.startAnimation(this.mAnimationFadeIn);
        this.mAnimationFadeIn.setAnimationListener(this);
        this.mAnimationFadeOut.setAnimationListener(this);
    }

    void ShowLoadAnimation(String str) {
        if (this.mHandler != null) {
            Log.d(MobaGameMainActivity.TAG, "ShowLoadAnimation, info: " + str + ", 1");
            return;
        }
        if (str == null) {
            str = "";
        }
        if (Utile.isDebug()) {
            Log.d(MobaGameMainActivity.TAG, "ShowLoadAnimation, info: " + str);
        }
        InitScreenWidth();
        setContentView(R.layout.extrat_screen);
        findViewById(R.id.extrator_parent).startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in));
        ClipDrawable clipDrawable = (ClipDrawable) ((ImageView) findViewById(R.id.progress_bar)).getDrawable();
        this.mProgressBar = clipDrawable;
        clipDrawable.setLevel(0);
        this.mCurrentProgress = 0;
        this.mIsPercentChecked = false;
        this.mTargetPercent = 0;
        this.mProgressBar.setLevel(0);
        this.mProgressBarLabel = (TextView) findViewById(R.id.progress_number_label);
        Handler handler = new Handler();
        this.mHandler = handler;
        handler.postDelayed(this.mRunnable, 100L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (true == mDisableBackButton && keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class ExtractProgressHandler extends Handler {
        private MobaGameMainActivityWithExtractor mMainActivity;

        public ExtractProgressHandler(Looper looper, MobaGameMainActivityWithExtractor mobaGameMainActivityWithExtractor) {
            super(looper);
            this.mMainActivity = null;
            this.mMainActivity = mobaGameMainActivityWithExtractor;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.arg1 == 0) {
                this.mMainActivity.SetExtractStart();
                return;
            }
            if (message.arg1 == 1) {
                this.mMainActivity.SetExtractTotalCount(message.arg2);
                return;
            }
            if (message.arg1 == 2) {
                this.mMainActivity.SetExtractProgress(message.arg2, (String) message.obj);
            } else if (message.arg1 == 3) {
                this.mMainActivity.SetExtractFailed(message.arg2, (String) message.obj);
            } else if (message.arg1 == 4) {
                this.mMainActivity.SetExtractSucceeded();
            }
        }
    }
}
