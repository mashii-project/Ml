package com.moba.unityplugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/* loaded from: classes2.dex */
public class PermissionManager {
    private static final String PERMISSION_GAMEOBJECT_NAME = "PermissionManagerPlugin";
    private static final String PERMISSION_REQUEST_FAILED = "RequestFailed";
    private static final String PERMISSION_REQUEST_SHOW_RATIONALE = "ShowRationale";
    private static final String PERMISSION_REQUEST_SUCCESS = "RequestSuccess";
    private static final int REQUEST_CODE_WRITE_SETTINGS = 99001;
    private static final String TAG = "PermissionManager";
    private static final int kPERMISSION_REQUEST_CODE = 10001;
    private static boolean mIsSDKINTBelow23Required = false;
    private static boolean mShouldShowRationale = false;

    public static void SetSDKINTBelow23Required(boolean z) {
        mIsSDKINTBelow23Required = z;
    }

    public static void SetShowRationale(boolean z) {
        mShouldShowRationale = z;
    }

    public static void RequestUserPermissions(Activity activity, String str) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "RequestUserPermissions, permission: " + str);
        }
        if (str == null) {
            str = "";
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "RequestUserPermissions, SDK_INT: " + Build.VERSION.SDK_INT + ", isRequired: " + mIsSDKINTBelow23Required);
            }
            if (!mIsSDKINTBelow23Required) {
                onSuccess(str + "|0");
                return;
            }
        }
        if (str.isEmpty()) {
            onFailed(str + "|-1");
            return;
        }
        requestPermissions(activity, str.split(";"));
    }

    public static void RequestPermissionsAfterShowRationale(Activity activity, String str) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "RequestPermissionAfterShowRationale, permission: " + str);
        }
        if (str == null) {
            str = "";
        }
        if (str.isEmpty()) {
            onFailed(str + "|-1");
            return;
        }
        ActivityCompat.requestPermissions(activity, str.split(";"), 10001);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001d, code lost:
    
        if (androidx.core.content.PermissionChecker.checkSelfPermission(r5, r6) == 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0003, B:5:0x0009, B:7:0x0010, B:10:0x001f, B:12:0x0025, B:15:0x0019), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean IsPermissionGranted(Activity activity, String str) {
        boolean z = true;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                int GetTargetSdkVersion = GetTargetSdkVersion(activity);
                if (GetTargetSdkVersion >= 23) {
                    if (ContextCompat.checkSelfPermission(activity, str) == 0) {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(TAG, "IsPermissionGranted, permission: " + str + ", isGranted: " + z + ", SDK_INT: " + Build.VERSION.SDK_INT + ", targetSdkVersion: " + GetTargetSdkVersion);
                        }
                    }
                    z = false;
                    if (Utile.isDebug()) {
                    }
                }
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "IsPermissionGranted, Throwable: " + th.toString());
            }
        }
        return z;
    }

    public static boolean ShouldShowRequestPermissionRationale(Activity activity, String str) {
        try {
            return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "ShouldShowRequestPermissionRationale, Throwable: " + th.toString());
            }
            return false;
        }
    }

    public static int GetTargetSdkVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e) {
            if (!Utile.isDebug()) {
                return 0;
            }
            Utile.LogError(TAG, "GetTargetSdkVersion, Throwable: " + e.toString());
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (ShouldShowRequestPermissionRationale(r8, r5) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (com.moba.unityplugin.Utile.isDebug() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        com.moba.unityplugin.Utile.LogDebug(com.moba.unityplugin.PermissionManager.TAG, "requestPermissions, permission: " + r5 + ", isGranted: " + r4 + ", should show request permission rationale");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (com.moba.unityplugin.PermissionManager.mShouldShowRationale == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        onShowRequestPermissionRationale(r5 + "|-1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0080, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        RequestPermissionsAfterShowRationale(r8, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0063, code lost:
    
        if (com.moba.unityplugin.Utile.isDebug() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0065, code lost:
    
        com.moba.unityplugin.Utile.LogDebug(com.moba.unityplugin.PermissionManager.TAG, "requestPermissions, permission: " + r5 + ", isGranted: " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007d, code lost:
    
        RequestPermissionsAfterShowRationale(r8, r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void requestPermissions(Activity activity, String[] strArr) {
        boolean z;
        int i = 0;
        while (true) {
            z = true;
            try {
                if (i >= strArr.length) {
                    break;
                }
                String str = strArr[i];
                boolean IsPermissionGranted = IsPermissionGranted(activity, str);
                if (IsPermissionGranted) {
                    i++;
                } else {
                    try {
                        break;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "requestPermissions, Throwable: " + th.toString());
                        }
                        if (z) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (z) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 > 0) {
                sb.append(";");
            }
            sb.append(strArr[i2]);
            sb.append("|");
            sb.append(0);
        }
        String sb2 = sb.toString();
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "requestPermissions, all granted, permissionResults: " + sb2);
        }
        onSuccess(sb2);
    }

    private static void onSuccess(String str) {
        if (str == null) {
            str = "";
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "onSuccess, permissionResults:" + str);
        }
        UnityBridge.sendMessage(PERMISSION_GAMEOBJECT_NAME, PERMISSION_REQUEST_SUCCESS, str);
    }

    private static void onFailed(String str) {
        if (str == null) {
            str = "";
        }
        if (Utile.isDebug()) {
            Utile.LogWarn(TAG, "onFailed, permissionResults:" + str);
        }
        UnityBridge.sendMessage(PERMISSION_GAMEOBJECT_NAME, PERMISSION_REQUEST_FAILED, str);
    }

    private static void onShowRequestPermissionRationale(String str) {
        if (str == null) {
            str = "";
        }
        if (Utile.isDebug()) {
            Utile.LogWarn(TAG, "onShowRequestPermissionRationale, permissionResults:" + str);
        }
        UnityBridge.sendMessage(PERMISSION_GAMEOBJECT_NAME, PERMISSION_REQUEST_SHOW_RATIONALE, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        r7 = r8[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        if (com.moba.unityplugin.Utile.isDebug() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        com.moba.unityplugin.Utile.LogWarn(com.moba.unityplugin.PermissionManager.TAG, "onRequestPermissionsResult, permission: " + r7 + ", result: " + r1 + ", was not be granted");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        onFailed(r7 + "|" + r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 10001) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (strArr != null && iArr != null) {
            boolean z = false;
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (i2 > 0) {
                    sb.append(";");
                }
                sb.append(strArr[i2]);
                sb.append("|");
                sb.append(iArr[i2]);
            }
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "onRequestPermissionsResult, requestCode:" + i + ", permissionResults: " + sb.toString());
            }
            int i3 = 0;
            while (true) {
                try {
                    if (i3 >= iArr.length) {
                        z = true;
                        break;
                    }
                    int i4 = iArr[i3];
                    if (i4 != 0) {
                        try {
                            break;
                        } catch (Throwable th) {
                            th = th;
                            if (Utile.isDebug()) {
                                Utile.LogError(TAG, "onRequestPermissionsResult, Throwable: " + th.toString());
                            }
                            if (z) {
                            }
                        }
                    } else {
                        i3++;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            }
            if (z) {
                return;
            }
            String sb2 = sb.toString();
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "onRequestPermissionsResult, all granted, permissionResults: " + sb2);
            }
            onSuccess(sb2);
            return;
        }
        if (Utile.isDebug()) {
            Utile.LogError(TAG, "onRequestPermissionsResult, requestCode:" + i + ", permissions or grantResults is null");
        }
        onFailed("");
    }

    public static void RequestWriteSettingPermission(final Activity activity) {
        if (!Settings.System.canWrite(activity)) {
            final Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            intent.setData(Uri.parse("package:" + UnityBridge.getCurrentActivity().getPackageName()));
            activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.PermissionManager.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        activity.startActivityForResult(intent, PermissionManager.REQUEST_CODE_WRITE_SETTINGS);
                    } catch (Exception e) {
                        if (Utile.isDebug()) {
                            Utile.LogDebug(PermissionManager.TAG, "RequestWriteSettingPermission, Exception: " + e.toString());
                        }
                    }
                }
            });
            return;
        }
        checkWriteSettingPermissionResult(activity);
    }

    public static void onActivityResult(int i, int i2, Intent intent) {
        if (i != REQUEST_CODE_WRITE_SETTINGS) {
            return;
        }
        checkWriteSettingPermissionResult(UnityBridge.getCurrentActivity());
    }

    private static void checkWriteSettingPermissionResult(Activity activity) {
        if (Settings.System.canWrite(activity)) {
            UnityBridge.sendMessage(PERMISSION_GAMEOBJECT_NAME, PERMISSION_REQUEST_SUCCESS, "android.permission.WRITE_SETTINGS|0");
        } else {
            UnityBridge.sendMessage(PERMISSION_GAMEOBJECT_NAME, PERMISSION_REQUEST_FAILED, "android.permission.WRITE_SETTINGS|-1");
        }
    }
}
