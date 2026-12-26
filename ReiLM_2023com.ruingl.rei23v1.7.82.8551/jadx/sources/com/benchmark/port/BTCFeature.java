package com.benchmark.port;

/* loaded from: classes.dex */
public class BTCFeature {
    public String mKey;
    public BTCFeatureKind mKind;
    public static BTCFeature DEVICE_OVERALL_SCORE = new BTCFeature("overall_score", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_CPU_SCORE = new BTCFeature("cpu_score", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_GPU_SCORE = new BTCFeature("gpu_score", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_MEMORY_SCORE = new BTCFeature("memory_score", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_VIDEO_SCORE = new BTCFeature("video_score", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_IO_SCORE = new BTCFeature("io_score", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_VIDEO_PLAY_SCENE_SCORE = new BTCFeature(BTCFeatureKey.VIDEO_PLAY_SCENE_SCORE, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_APP_LAUNCH_SCENE_SCORE = new BTCFeature(BTCFeatureKey.APP_LAUNCH_SCENE_SCORE, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_VIDEO_RECORD_SCENE_SCORE = new BTCFeature(BTCFeatureKey.VIDEO_RECORD_SCENE_SCORE, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_VIRTUAL_MEMORY = new BTCFeature(BTCFeatureKey.RUNTIME_VIRTUAL_MEMORY, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_TEMPERATURE = new BTCFeature(BTCFeatureKey.RUNTIME_TEMPERATURE, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_BATTERY_LEVEL = new BTCFeature("battery", BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_CPU_SPEED = new BTCFeature(BTCFeatureKey.RUNTIME_CPU_SPEED, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_CPU_PROCESS_USAGE = new BTCFeature(BTCFeatureKey.RUNTIME_CPU_PROCESS_USAGE, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_REMAIN_MEMORY = new BTCFeature(BTCFeatureKey.RUNTIME_REMAIN_MEMORY, BTCFeatureKind.FLOAT);
    public static BTCFeature DEVICE_RUNTIME_BATTERYEL_ECTRICCURRENT = new BTCFeature(BTCFeatureKey.RUNTIME_BATTERYEL_ECTRICCURRENT, BTCFeatureKind.FLOAT);

    /* loaded from: classes.dex */
    public enum BTCFeatureKind {
        UNKNOWN,
        FLOAT,
        STRING,
        BOOLEAN
    }

    private BTCFeature(String str, BTCFeatureKind bTCFeatureKind) {
        this.mKey = str;
        this.mKind = bTCFeatureKind;
    }
}
