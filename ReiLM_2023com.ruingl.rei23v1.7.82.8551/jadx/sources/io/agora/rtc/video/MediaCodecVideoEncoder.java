package io.agora.rtc.video;

import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.EglBase10;
import io.agora.rtc.gl.EglBase14;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public class MediaCodecVideoEncoder {
    private static final int BASE_FRAME_RATE_FOR_EXYNOS = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_HISI = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_K3 = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_TOPAZ = 30;
    private static final int BASE_FRAME_RATE_FOR_MTK = 30;
    private static final int DEQUEUE_TIMEOUT = 0;
    private static final String H264_MIME_TYPE = "video/avc";
    private static final int KBPS_TO_BPS_FACTOR = 900;
    private static final int KBPS_TO_BPS_FACTOR_QCOM = 950;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 3000;
    private static final String TAG = "MediaCodecVideoEncoder";
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static MediaCodecVideoEncoderErrorCallback errorCallback;
    private static MediaCodecVideoEncoder runningInstance;
    private int colorFormat;
    private int converted_bps;
    private io.agora.rtc.gl.GlRectDrawer drawer;
    private EglBase eglBase;
    private int height;
    private Surface inputSurface;
    private int lastSetFps;
    private MediaCodec mediaCodec;
    private Thread mediaCodecThread;
    private ByteBuffer[] outputBuffers;
    private VideoCodecType type;
    private int width;
    private static Set<String> hwEncoderDisabledTypes = new HashSet();
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom."};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3."};
    private static final String[] H264_HW_EXCEPTION_MODELS = {"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] H264_HW_QCOM_EXCEPTION_MODELS = {"MI NOTE LTE", "mi note lte", "Redmi Note 4X", "1605-A01", "AOSP on HammerHead"};
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int[] supportedColorList = {19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
    private static final int[] supportedSurfaceColorList = {2130708361};
    private final Matrix rotateMatrix = new Matrix();
    private ByteBuffer configData = null;
    private long lastKeyFrameTimeMs = 0;
    private int keyFrameIntervalInMsec = 0;
    private boolean qcomExceptionModel = false;
    private ChipProperties chipProperties = null;
    private FileOutputStream fos = null;

    /* loaded from: classes3.dex */
    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    /* loaded from: classes3.dex */
    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i);
    }

    /* loaded from: classes3.dex */
    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264
    }

    private void checkOnMediaCodecThread() {
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        Logging.d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    public static void disableVp8HwCodec() {
        Logging.w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    public static void disableH264HwCodec() {
        Logging.w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static boolean isVp8HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupported() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupported() {
        try {
            if (hwEncoderDisabledTypes.contains("video/avc")) {
                return false;
            }
            return findHwEncoder("video/avc", supportedH264HwCodecPrefixes, supportedColorList) != null;
        } catch (Exception unused) {
            Logging.e(TAG, "isH264HwSupported failed!");
            return false;
        }
    }

    public static boolean isVp8HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes, supportedSurfaceColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        try {
            if (hwEncoderDisabledTypes.contains("video/avc")) {
                return false;
            }
            return findHwEncoder("video/avc", supportedH264HwCodecPrefixes, supportedSurfaceColorList) != null;
        } catch (Exception unused) {
            Logging.e(TAG, "isH264HwSupportedUsingTextures failed!");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class EncoderProperties {
        public final String codecName;
        public final int colorFormat;
        public final boolean supportedList;

        public EncoderProperties(String str, int i, boolean z) {
            this.codecName = str;
            this.colorFormat = i;
            this.supportedList = z;
        }
    }

    private static EncoderProperties findHwEncoder(String str, String[] strArr, int[] iArr) {
        try {
            return do_findHwEncoder(str, strArr, iArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static EncoderProperties do_findHwEncoder(String str, String[] strArr, int[] iArr) {
        String str2;
        boolean z;
        String[] strArr2 = strArr;
        EncoderProperties encoderProperties = null;
        if (Build.VERSION.SDK_INT < 19) {
            return null;
        }
        boolean z2 = false;
        boolean z3 = iArr[0] == 2130708361;
        if (str.equals("video/avc") && Arrays.asList(H264_HW_EXCEPTION_MODELS).contains(Build.MODEL)) {
            Logging.w(TAG, "Model: " + Build.MODEL + " has black listed H.264 encoder.");
            return null;
        }
        Logging.i(TAG, "Model: " + Build.MODEL);
        Logging.i(TAG, "hardware: " + Build.HARDWARE);
        int i = 0;
        while (i < MediaCodecList.getCodecCount()) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                int length = supportedTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        str2 = encoderProperties;
                        break;
                    }
                    if (supportedTypes[i2].equals(str)) {
                        str2 = codecInfoAt.getName();
                        break;
                    }
                    i2++;
                }
                if (str2 != 0) {
                    if (checkMinSDKVersion(str2, z3)) {
                        Logging.i(TAG, "Found candidate encoder " + str2);
                        int length2 = strArr2.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                z = false;
                                break;
                            }
                            if (str2.startsWith(strArr2[i3])) {
                                z = true;
                                break;
                            }
                            i3++;
                        }
                        if (z || z3) {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            for (int i4 : capabilitiesForType.colorFormats) {
                                if (21 == i4) {
                                    z2 = true;
                                }
                                Logging.d(TAG, "   Color: 0x" + Integer.toHexString(i4));
                            }
                            for (int i5 : iArr) {
                                for (int i6 : capabilitiesForType.colorFormats) {
                                    if (i6 == i5) {
                                        if (i6 == 19 && z2 && (str2.startsWith("OMX.IMG.TOPAZ.") || str2.startsWith("OMX.hisi.") || str2.startsWith("OMX.k3."))) {
                                            Logging.i(TAG, "TOPAZ,force use COLOR_FormatYUV420SemiPlanar");
                                            Logging.i(TAG, "Found target encoder for mime " + str + " : " + str2 + ". Color: 0x" + Integer.toHexString(21));
                                            return new EncoderProperties(str2, 21, z);
                                        }
                                        Logging.i(TAG, "Found target encoder for mime " + str + " : " + str2 + ". Color: 0x" + Integer.toHexString(i6));
                                        return new EncoderProperties(str2, i6, z);
                                    }
                                }
                            }
                        }
                    } else {
                        Logging.e(TAG, "Check min sdk version failed, " + str2);
                    }
                }
            }
            i++;
            strArr2 = strArr;
            z2 = false;
            encoderProperties = null;
        }
        return encoderProperties;
    }

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoEncoder mediaCodecVideoEncoder = runningInstance;
        if (mediaCodecVideoEncoder == null || (thread = mediaCodecVideoEncoder.mediaCodecThread) == null) {
            return;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace.length > 0) {
            Logging.d(TAG, "MediaCodecVideoEncoder stacks trace:");
            for (StackTraceElement stackTraceElement : stackTrace) {
                Logging.d(TAG, stackTraceElement.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class ChipProperties {
        public final int baseFrameRate;
        public final BitrateAdjustmentType bitrateAdjustmentType;
        public final String chipName;
        public final int highProfileMinSdkVersion;
        public final int initFrameRate;
        public final boolean isNeedResetWhenDownBps;

        ChipProperties(String str, BitrateAdjustmentType bitrateAdjustmentType, boolean z, int i, int i2, int i3) {
            this.chipName = str;
            this.bitrateAdjustmentType = bitrateAdjustmentType;
            this.isNeedResetWhenDownBps = z;
            this.baseFrameRate = i;
            this.initFrameRate = i2;
            this.highProfileMinSdkVersion = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception unused) {
            return null;
        }
    }

    boolean initEncode(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, EGLContext eGLContext) {
        try {
            if (createEncoder(i, i2, i3, i4, i5, i6, i7, i8, eGLContext != null)) {
                if (eGLContext != null) {
                    this.eglBase = new EglBase14(new EglBase14.Context(eGLContext), EglBase.CONFIG_RECORDABLE);
                    Surface createInputSurface = this.mediaCodec.createInputSurface();
                    this.inputSurface = createInputSurface;
                    this.eglBase.createSurface(createInputSurface);
                    this.drawer = new io.agora.rtc.gl.GlRectDrawer();
                }
                this.mediaCodec.start();
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                Logging.d(TAG, "Output buffers: " + this.outputBuffers.length);
                return true;
            }
            Logging.e(TAG, "failed to create hardware encoder!!");
            return false;
        } catch (Exception e) {
            Logging.e(TAG, "failed to create hardware encoder,", e);
            return false;
        }
    }

    boolean initEncode(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, javax.microedition.khronos.egl.EGLContext eGLContext) {
        try {
            if (createEncoder(i, i2, i3, i4, i5, i6, i7, i8, eGLContext != null)) {
                if (eGLContext != null) {
                    this.eglBase = new EglBase10(new EglBase10.Context(eGLContext), EglBase.CONFIG_RECORDABLE);
                    Surface createInputSurface = this.mediaCodec.createInputSurface();
                    this.inputSurface = createInputSurface;
                    this.eglBase.createSurface(createInputSurface);
                    this.drawer = new io.agora.rtc.gl.GlRectDrawer();
                }
                this.mediaCodec.start();
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                Logging.d(TAG, "Output buffers: " + this.outputBuffers.length);
                return true;
            }
            Logging.e(TAG, "failed to create hardware encoder!!");
            return false;
        } catch (Exception e) {
            Logging.e(TAG, "failed to create hardware encoder,", e);
            return false;
        }
    }

    private boolean createEncoder(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) throws RuntimeException {
        EncoderProperties encoderProperties;
        int i9 = i5;
        int i10 = i7;
        Logging.i(TAG, "Java initEncode: " + VideoCodecType.values()[i] + " : " + i2 + " x " + i3 + ". @ " + i4 + " kbps. Fps: " + i9 + " key interval: " + i10 + "s. Encode from texture : " + z);
        this.width = i2;
        this.height = i3;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("Forgot to release()?");
        }
        if (i9 < 1) {
            i9 = 1;
        }
        if (i10 < 1) {
            i10 = 1;
        }
        this.lastSetFps = i9;
        this.keyFrameIntervalInMsec = i10 * 1000;
        VideoCodecType videoCodecType = VideoCodecType.values()[i];
        String str = "video/avc";
        if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP8) {
            encoderProperties = findHwEncoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, z ? supportedSurfaceColorList : supportedColorList);
            str = "video/x-vnd.on2.vp8";
        } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
            encoderProperties = findHwEncoder("video/x-vnd.on2.vp9", supportedH264HwCodecPrefixes, z ? supportedSurfaceColorList : supportedColorList);
            str = "video/x-vnd.on2.vp9";
        } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
            encoderProperties = findHwEncoder("video/avc", supportedH264HwCodecPrefixes, z ? supportedSurfaceColorList : supportedColorList);
        } else {
            encoderProperties = null;
            str = null;
        }
        if (encoderProperties == null) {
            throw new RuntimeException("Can not find HW encoder for " + videoCodecType);
        }
        runningInstance = this;
        this.colorFormat = encoderProperties.colorFormat;
        this.chipProperties = getChipProperties(encoderProperties.codecName, i9);
        Logging.i(TAG, "Color format: " + this.colorFormat);
        this.converted_bps = convertBitRate(i4, i9);
        this.mediaCodecThread = Thread.currentThread();
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, i2, i3);
        if (Build.VERSION.SDK_INT >= this.chipProperties.highProfileMinSdkVersion && i8 == 100) {
            Logging.i(TAG, "Set high profile and level");
            createVideoFormat.setInteger(Scopes.PROFILE, 8);
            createVideoFormat.setInteger(FirebaseAnalytics.Param.LEVEL, 512);
        }
        createVideoFormat.setInteger("bitrate", this.converted_bps);
        if (!this.qcomExceptionModel) {
            createVideoFormat.setInteger("bitrate-mode", 1);
        }
        createVideoFormat.setInteger("color-format", encoderProperties.colorFormat);
        if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.NO_ADJUSTMENT) {
            createVideoFormat.setInteger("frame-rate", i6);
        } else {
            createVideoFormat.setInteger("frame-rate", this.chipProperties.initFrameRate);
        }
        createVideoFormat.setInteger("i-frame-interval", i10 + 1);
        Logging.d(TAG, "  Format: " + createVideoFormat);
        MediaCodec createByCodecName = createByCodecName(encoderProperties.codecName);
        this.mediaCodec = createByCodecName;
        this.type = videoCodecType;
        if (createByCodecName == null) {
            throw new RuntimeException("Can not create media encoder");
        }
        createByCodecName.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        return true;
    }

    ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        Logging.d(TAG, "Input buffers: " + inputBuffers.length);
        return inputBuffers;
    }

    boolean encodeBuffer(boolean z, int i, int i2, long j) {
        checkOnMediaCodecThread();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.lastKeyFrameTimeMs == 0) {
            this.lastKeyFrameTimeMs = elapsedRealtime;
        }
        if (!z) {
            try {
                if (elapsedRealtime - this.lastKeyFrameTimeMs >= this.keyFrameIntervalInMsec) {
                }
                this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
                return true;
            } catch (IllegalStateException e) {
                Logging.e(TAG, "encodeBuffer failed", e);
                return false;
            }
        }
        if (z) {
            Logging.i(TAG, "Sync frame request");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.mediaCodec.setParameters(bundle);
        this.lastKeyFrameTimeMs = elapsedRealtime;
        this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b7 A[Catch: RuntimeException -> 0x0028, TryCatch #0 {RuntimeException -> 0x0028, blocks: (B:29:0x001c, B:9:0x0043, B:15:0x008b, B:17:0x00b7, B:18:0x00da, B:26:0x00c9, B:7:0x002d, B:8:0x0032), top: B:28:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9 A[Catch: RuntimeException -> 0x0028, TryCatch #0 {RuntimeException -> 0x0028, blocks: (B:29:0x001c, B:9:0x0043, B:15:0x008b, B:17:0x00b7, B:18:0x00da, B:26:0x00c9, B:7:0x002d, B:8:0x0032), top: B:28:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean encodeTexture(boolean z, int i, int i2, float[] fArr, int i3, int i4, int i5, int i6, int i7, long j) {
        int i8;
        int i9;
        checkOnMediaCodecThread();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.lastKeyFrameTimeMs == 0) {
            this.lastKeyFrameTimeMs = elapsedRealtime;
        }
        if (!z) {
            try {
                if (elapsedRealtime - this.lastKeyFrameTimeMs >= this.keyFrameIntervalInMsec) {
                }
                Logging.d(TAG, "enter encodeTexture:" + i3 + "x" + i4 + "->" + this.width + "x" + this.height);
                this.eglBase.makeCurrent();
                GLES20.glClear(16384);
                if (i7 != 90 && i7 != 270) {
                    i9 = i3;
                    i8 = i4;
                    this.rotateMatrix.reset();
                    this.rotateMatrix.preTranslate(0.5f, 0.5f);
                    this.rotateMatrix.preRotate(i7);
                    this.rotateMatrix.preTranslate(-0.5f, -0.5f);
                    Matrix convertMatrixToAndroidGraphicsMatrix = io.agora.rtc.gl.RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                    convertMatrixToAndroidGraphicsMatrix.preConcat(this.rotateMatrix);
                    float[] convertMatrixFromAndroidGraphicsMatrix = io.agora.rtc.gl.RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix);
                    if (i2 != 10) {
                        this.drawer.drawRgb(i, convertMatrixFromAndroidGraphicsMatrix, i9, i8, 0, 0, this.width, this.height, i5, i6);
                    } else {
                        this.drawer.drawOes(i, convertMatrixFromAndroidGraphicsMatrix, i9, i8, 0, 0, this.width, this.height, i5, i6);
                    }
                    this.eglBase.swapBuffers();
                    return true;
                }
                i8 = i3;
                i9 = i4;
                this.rotateMatrix.reset();
                this.rotateMatrix.preTranslate(0.5f, 0.5f);
                this.rotateMatrix.preRotate(i7);
                this.rotateMatrix.preTranslate(-0.5f, -0.5f);
                Matrix convertMatrixToAndroidGraphicsMatrix2 = io.agora.rtc.gl.RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                convertMatrixToAndroidGraphicsMatrix2.preConcat(this.rotateMatrix);
                float[] convertMatrixFromAndroidGraphicsMatrix2 = io.agora.rtc.gl.RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix2);
                if (i2 != 10) {
                }
                this.eglBase.swapBuffers();
                return true;
            } catch (RuntimeException e) {
                Logging.e(TAG, "encodeTexture failed", e);
                return false;
            }
        }
        if (z) {
            Logging.i(TAG, "Sync frame request");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.mediaCodec.setParameters(bundle);
        this.lastKeyFrameTimeMs = elapsedRealtime;
        Logging.d(TAG, "enter encodeTexture:" + i3 + "x" + i4 + "->" + this.width + "x" + this.height);
        this.eglBase.makeCurrent();
        GLES20.glClear(16384);
        if (i7 != 90) {
            i9 = i3;
            i8 = i4;
            this.rotateMatrix.reset();
            this.rotateMatrix.preTranslate(0.5f, 0.5f);
            this.rotateMatrix.preRotate(i7);
            this.rotateMatrix.preTranslate(-0.5f, -0.5f);
            Matrix convertMatrixToAndroidGraphicsMatrix22 = io.agora.rtc.gl.RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
            convertMatrixToAndroidGraphicsMatrix22.preConcat(this.rotateMatrix);
            float[] convertMatrixFromAndroidGraphicsMatrix22 = io.agora.rtc.gl.RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix22);
            if (i2 != 10) {
            }
            this.eglBase.swapBuffers();
            return true;
        }
        i8 = i3;
        i9 = i4;
        this.rotateMatrix.reset();
        this.rotateMatrix.preTranslate(0.5f, 0.5f);
        this.rotateMatrix.preRotate(i7);
        this.rotateMatrix.preTranslate(-0.5f, -0.5f);
        Matrix convertMatrixToAndroidGraphicsMatrix222 = io.agora.rtc.gl.RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        convertMatrixToAndroidGraphicsMatrix222.preConcat(this.rotateMatrix);
        float[] convertMatrixFromAndroidGraphicsMatrix222 = io.agora.rtc.gl.RendererCommon.convertMatrixFromAndroidGraphicsMatrix(convertMatrixToAndroidGraphicsMatrix222);
        if (i2 != 10) {
        }
        this.eglBase.swapBuffers();
        return true;
    }

    private static int distance(float f, float f2, float f3, float f4) {
        return (int) Math.round(Math.hypot(f3 - f, f4 - f2));
    }

    void release() {
        Logging.i(TAG, "Java releaseEncoder");
        checkOnMediaCodecThread();
        final C1CaughtException c1CaughtException = new C1CaughtException();
        boolean z = false;
        if (this.mediaCodec != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() { // from class: io.agora.rtc.video.MediaCodecVideoEncoder.1
                @Override // java.lang.Runnable
                public void run() {
                    Logging.i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread");
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.stop();
                    } catch (Exception e) {
                        Logging.e(MediaCodecVideoEncoder.TAG, "Media encoder stop failed", e);
                    }
                    try {
                        MediaCodecVideoEncoder.this.mediaCodec.release();
                    } catch (Exception e2) {
                        Logging.e(MediaCodecVideoEncoder.TAG, "Media encoder release failed", e2);
                        c1CaughtException.e = e2;
                    }
                    Logging.i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread done");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 3000L)) {
                Logging.e(TAG, "Media encoder release timeout");
                z = true;
            }
            this.mediaCodec = null;
        }
        this.mediaCodecThread = null;
        io.agora.rtc.gl.GlRectDrawer glRectDrawer = this.drawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.drawer = null;
        }
        EglBase eglBase = this.eglBase;
        if (eglBase != null) {
            eglBase.release();
            this.eglBase = null;
        }
        Surface surface = this.inputSurface;
        if (surface != null) {
            surface.release();
            this.inputSurface = null;
        }
        runningInstance = null;
        if (z) {
            codecErrors++;
            if (errorCallback != null) {
                Logging.e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
            }
            throw new RuntimeException("Media encoder release timeout.");
        }
        if (c1CaughtException.e != null) {
            RuntimeException runtimeException = new RuntimeException(c1CaughtException.e);
            runtimeException.setStackTrace(ThreadUtils.concatStackTraces(c1CaughtException.e.getStackTrace(), runtimeException.getStackTrace()));
            throw runtimeException;
        }
        Logging.i(TAG, "Java releaseEncoder done");
    }

    /* renamed from: io.agora.rtc.video.MediaCodecVideoEncoder$1CaughtException, reason: invalid class name */
    /* loaded from: classes3.dex */
    class C1CaughtException {
        Exception e;

        C1CaughtException() {
        }
    }

    private static boolean checkMinSDKVersion(String str, boolean z) {
        return z ? Build.VERSION.SDK_INT >= 19 : str.startsWith("OMX.qcom.") ? Build.VERSION.SDK_INT >= 19 : str.startsWith("OMX.MTK.") ? Build.VERSION.SDK_INT >= 21 : str.startsWith("OMX.Exynos.") ? Build.VERSION.SDK_INT >= 21 : str.startsWith("OMX.IMG.TOPAZ.") ? Build.VERSION.SDK_INT >= 21 : str.startsWith("OMX.k3.") ? Build.VERSION.SDK_INT >= 21 : Build.VERSION.SDK_INT >= 21;
    }

    private ChipProperties getChipProperties(String str, int i) {
        if (str.startsWith("OMX.qcom.")) {
            if (Arrays.asList(H264_HW_QCOM_EXCEPTION_MODELS).contains(Build.MODEL)) {
                Logging.w(TAG, "Qcom Exception Model: " + Build.MODEL);
                this.qcomExceptionModel = true;
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, true, i, i, 21);
            }
            this.qcomExceptionModel = false;
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
        }
        if (str.startsWith("OMX.MTK.")) {
            String str2 = Build.HARDWARE;
            Logging.i(TAG, "MTK hardware: " + str2);
            if (str2.equalsIgnoreCase("mt6763") || str2.equalsIgnoreCase("mt6763t")) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 21);
            }
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
        }
        if (str.startsWith("OMX.Exynos.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
        }
        if (str.startsWith("OMX.IMG.TOPAZ.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        }
        if (str.startsWith("OMX.hisi.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        }
        if (str.startsWith("OMX.k3.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
        }
        Logging.i(TAG, "getChipProperties from unsupported chip list");
        return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i, i, 23);
    }

    private int convertBitRate(int i, int i2) {
        if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
            return ((i * KBPS_TO_BPS_FACTOR) * this.chipProperties.baseFrameRate) / i2;
        }
        return this.chipProperties.chipName.startsWith("OMX.qcom.") ? i * KBPS_TO_BPS_FACTOR_QCOM : i * KBPS_TO_BPS_FACTOR;
    }

    private boolean setRates(int i, int i2) {
        checkOnMediaCodecThread();
        Logging.d(TAG, "Bwe setRates: " + i + " kbps");
        if (i2 <= 0) {
            i2 = this.lastSetFps;
        }
        this.lastSetFps = i2;
        int convertBitRate = convertBitRate(i, i2);
        try {
            if (convertBitRate > this.converted_bps) {
                this.converted_bps = convertBitRate;
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", this.converted_bps);
                this.mediaCodec.setParameters(bundle);
                Logging.i(TAG, "setRates up to : " + this.converted_bps + " bps(converted) " + this.lastSetFps + " fps");
            }
            int i3 = 25000;
            if (!this.chipProperties.chipName.startsWith("OMX.qcom.")) {
                i3 = 0;
            } else if (!this.qcomExceptionModel && this.converted_bps <= 200000) {
                i3 = 15000;
            }
            int i4 = this.converted_bps;
            if (convertBitRate >= i4 - i3) {
                return true;
            }
            if (this.qcomExceptionModel) {
                this.converted_bps = Math.min(convertBitRate, i4 - DefaultLoadControl.DEFAULT_MAX_BUFFER_MS);
            } else {
                this.converted_bps = convertBitRate;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("video-bitrate", this.converted_bps);
            this.mediaCodec.setParameters(bundle2);
            Logging.i(TAG, "setRates down to : " + this.converted_bps + " bps(converted) " + this.lastSetFps + " fps");
            return !this.chipProperties.isNeedResetWhenDownBps;
        } catch (IllegalStateException e) {
            Logging.e(TAG, "setRates failed", e);
            return false;
        }
    }

    int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(0L);
        } catch (IllegalStateException e) {
            Logging.e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    /* loaded from: classes3.dex */
    static class OutputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;
        public final boolean isKeyFrame;
        public final long presentationTimestampUs;
        public final int size;

        public OutputBufferInfo(int i, ByteBuffer byteBuffer, boolean z, long j, int i2) {
            this.index = i;
            this.buffer = byteBuffer;
            this.isKeyFrame = z;
            this.presentationTimestampUs = j;
            this.size = i2;
        }
    }

    OutputBufferInfo dequeueOutputBuffer() {
        checkOnMediaCodecThread();
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            boolean z = true;
            if (dequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 2) != 0) {
                    Logging.d(TAG, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                    this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                    this.outputBuffers[dequeueOutputBuffer].position(bufferInfo.offset);
                    this.outputBuffers[dequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
                    this.configData.put(this.outputBuffers[dequeueOutputBuffer]);
                    this.mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                }
            }
            int i = dequeueOutputBuffer;
            if (i < 0) {
                if (i == -3) {
                    this.outputBuffers = this.mediaCodec.getOutputBuffers();
                    return dequeueOutputBuffer();
                }
                if (i == -2) {
                    return dequeueOutputBuffer();
                }
                if (i == -1) {
                    return null;
                }
                throw new RuntimeException("dequeueOutputBuffer: " + i);
            }
            ByteBuffer duplicate = this.outputBuffers[i].duplicate();
            duplicate.position(bufferInfo.offset);
            duplicate.limit(bufferInfo.offset + bufferInfo.size);
            if ((bufferInfo.flags & 1) == 0) {
                z = false;
            }
            if (z) {
                Logging.d(TAG, "Sync frame generated");
            }
            if (z && this.type == VideoCodecType.VIDEO_CODEC_H264) {
                Logging.d(TAG, "Appending config frame of size " + this.configData.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
                this.configData.rewind();
                allocateDirect.put(this.configData);
                allocateDirect.put(duplicate);
                allocateDirect.position(0);
                return new OutputBufferInfo(i, allocateDirect, z, bufferInfo.presentationTimeUs, bufferInfo.size + this.configData.capacity());
            }
            return new OutputBufferInfo(i, duplicate.slice(), z, bufferInfo.presentationTimeUs, bufferInfo.size);
        } catch (IllegalStateException e) {
            Logging.e(TAG, "dequeueOutputBuffer failed", e);
            return new OutputBufferInfo(-1, null, false, -1L, 0);
        }
    }

    boolean releaseOutputBuffer(int i) {
        checkOnMediaCodecThread();
        try {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (IllegalStateException e) {
            Logging.e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    void dumpIntoFile(OutputBufferInfo outputBufferInfo) {
        if (this.fos == null) {
            try {
                this.fos = new FileOutputStream(String.format("/sdcard/java_dump_video_%d_%d.h264", Integer.valueOf(this.width), Integer.valueOf(this.height)), true);
            } catch (Exception unused) {
                Logging.i(TAG, "dumpIntoFile: failed to open java_dump_video.h264");
                return;
            }
        }
        if (outputBufferInfo == null || outputBufferInfo.index < 0) {
            return;
        }
        Logging.i(TAG, "Dump nal: " + outputBufferInfo.buffer);
        try {
            byte[] bArr = new byte[outputBufferInfo.buffer.remaining()];
            outputBufferInfo.buffer.get(bArr);
            this.fos.write(bArr, 0, outputBufferInfo.size);
        } catch (Exception e) {
            Logging.e(TAG, "Run: 4.1 Exception ", e);
        }
    }
}
