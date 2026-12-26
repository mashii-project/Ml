package io.agora.rtc.video;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.common.utility.e;
import io.agora.rtc.internal.Logging;

/* loaded from: classes3.dex */
public class VideoCaptureFactory {
    private static final String TAG = "CAM-FACTORY";

    static /* synthetic */ boolean access$000() {
        return isLReleaseOrLater();
    }

    /* loaded from: classes3.dex */
    static class AndroidCameraInfo {
        private static int sNumberOfSystemCameras = -1;

        AndroidCameraInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getNumberOfCameras(Context context) {
            if (sNumberOfSystemCameras == -1) {
                if (Build.VERSION.SDK_INT < 23 && context.getPackageManager().checkPermission("android.permission.CAMERA", context.getPackageName()) != 0) {
                    sNumberOfSystemCameras = 0;
                    Log.e(VideoCaptureFactory.TAG, "Missing android.permission.CAMERA permission, no system camera available");
                } else {
                    sNumberOfSystemCameras = 0;
                    if (VideoCaptureFactory.access$000()) {
                        sNumberOfSystemCameras = VideoCaptureCamera2.getNumberOfCameras(context);
                    }
                    if (sNumberOfSystemCameras == 0) {
                        sNumberOfSystemCameras = VideoCaptureCamera.getNumberOfCameras();
                    }
                }
            }
            return sNumberOfSystemCameras;
        }
    }

    private static boolean isLReleaseOrLater() {
        if ("m2c".equals(Build.DEVICE) || "M578CA".equals(Build.MODEL)) {
            return false;
        }
        return !(e.ROM_SAMSUNG.equalsIgnoreCase(Build.MANUFACTURER) && Build.MODEL != null && (Build.MODEL.contains("SM-G930") || Build.MODEL.contains("SM-G935") || Build.MODEL.contains("SM-G950") || Build.MODEL.contains("SM-G955") || "SC-02H".equals(Build.MODEL) || "SCV33".equals(Build.MODEL) || "SC-02J".equals(Build.MODEL) || "SCV36".equals(Build.MODEL) || "SM-G892A".equals(Build.MODEL) || "SM-G892U".equals(Build.MODEL) || "SC-03J".equals(Build.MODEL) || "SCV35".equals(Build.MODEL))) && Build.VERSION.SDK_INT >= 21;
    }

    public static VideoCapture createVideoCapture(int i, Context context, long j) {
        if (isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i)) {
            return new VideoCaptureCamera2(context, i, j);
        }
        return new VideoCaptureCamera(context, i, j);
    }

    public static int getNumberOfCameras(Context context) {
        return AndroidCameraInfo.getNumberOfCameras(context);
    }

    public static String getDeviceName(int i, Context context) {
        if (isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i)) {
            return VideoCaptureCamera2.getName(i, context);
        }
        return VideoCaptureCamera.getName(i);
    }

    public static int getDeviceOrientation(int i, Context context) {
        if (isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(context, i)) {
            return VideoCaptureCamera2.getSensorOrientation(i, context);
        }
        return VideoCaptureCamera.getSensorOrientation(i);
    }

    public static String getCapabilities(int i, Context context) {
        String fetchCapability = VideoCapture.fetchCapability(i, context);
        if (fetchCapability == null) {
            Logging.e(TAG, "Capability hasn't been created");
        }
        return fetchCapability;
    }
}
