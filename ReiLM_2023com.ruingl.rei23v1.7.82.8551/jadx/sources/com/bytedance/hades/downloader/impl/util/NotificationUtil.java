package com.bytedance.hades.downloader.impl.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.os.Build;
import java.text.DecimalFormat;

/* loaded from: classes.dex */
public class NotificationUtil {
    private static final String DEFAULT_CHANNEL_ID = "id_download_default";
    private static final String DEFAULT_CHANNEL_NAME = "channel_download";
    private static final long GB = 1073741824;
    private static final long KB = 1024;
    private static final long MB = 1048576;
    private static final String STRONG_CHANNEL_ID = "id_download_strong";
    private static final long TB = 1099511627776L;
    private static NotificationChannel mNotificationChannel;
    private static NotificationChannel mStrongNotificationChannel;

    public static Notification.Builder getNotificationBuilder(Context context, int i) {
        String strongNotificationChannelId;
        if (Build.VERSION.SDK_INT < 26) {
            Notification.Builder builder = new Notification.Builder(context);
            if (i != -3 && i != -1) {
                return builder;
            }
            builder.setDefaults(-1);
            return builder;
        }
        if (i == -3 || i == -1) {
            strongNotificationChannelId = getStrongNotificationChannelId(context);
        } else {
            strongNotificationChannelId = getNotificationChannelId(context);
        }
        try {
            return new Notification.Builder(context, strongNotificationChannelId);
        } catch (NoSuchMethodError unused) {
            return new Notification.Builder(context);
        }
    }

    private static String getNotificationChannelId(Context context) {
        try {
            if (mNotificationChannel == null) {
                NotificationChannel notificationChannel = new NotificationChannel(DEFAULT_CHANNEL_ID, DEFAULT_CHANNEL_NAME, 3);
                mNotificationChannel = notificationChannel;
                notificationChannel.setSound(null, null);
                mNotificationChannel.setShowBadge(false);
                ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(mNotificationChannel);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return DEFAULT_CHANNEL_ID;
    }

    private static String getStrongNotificationChannelId(Context context) {
        try {
            if (mStrongNotificationChannel == null) {
                mStrongNotificationChannel = new NotificationChannel(STRONG_CHANNEL_ID, DEFAULT_CHANNEL_NAME, 4);
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                mStrongNotificationChannel.enableVibration(true);
                notificationManager.createNotificationChannel(mStrongNotificationChannel);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return STRONG_CHANNEL_ID;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r0 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        r0.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if (r0 != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isMaterialNotification(Context context) {
        if (Build.VERSION.SDK_INT > 20 && context != null) {
            TypedArray typedArray = null;
            try {
                int color = context.getResources().getColor(ResourceUtil.getNotificationTitleColor());
                typedArray = context.obtainStyledAttributes(ResourceUtil.getNotificationTitleStyle(), new int[]{ResourceUtil.getAndroidTextColor(), ResourceUtil.getAndroidTextSize()});
                if (color == typedArray.getColor(0, 0)) {
                    if (typedArray != null) {
                        try {
                            typedArray.recycle();
                        } catch (Throwable unused) {
                        }
                    }
                    return true;
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    public static String bytesToHuman(long j) {
        return bytesToHuman(j, true);
    }

    public static String bytesToHuman(long j, boolean z) {
        long[] jArr = {TB, GB, 1048576, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            return "0 " + strArr[4];
        }
        for (int i = 0; i < 5; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return format(j, j2, strArr[i], z);
            }
        }
        return null;
    }

    private static String format(long j, long j2, String str, boolean z) {
        double d = j;
        if (j2 > 1) {
            double d2 = j2;
            Double.isNaN(d);
            Double.isNaN(d2);
            d /= d2;
        }
        if (z || "GB".equals(str) || "TB".equals(str)) {
            return new DecimalFormat("#.##").format(d) + " " + str;
        }
        return new DecimalFormat("#").format(d) + " " + str;
    }

    public static int getAppIcon(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager != null ? packageManager.getApplicationInfo(context.getPackageName(), 0) : null;
            if (applicationInfo != null) {
                return applicationInfo.icon;
            }
        } catch (Throwable unused) {
        }
        return 0;
    }
}
