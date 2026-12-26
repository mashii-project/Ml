package com.bytedance.frameworks.gpm.gameturbo;

/* loaded from: classes.dex */
public interface GameTurboCallback {
    public static final int HighLimit = 2;
    public static final int LowLimit = 1;
    public static final int Normal = 0;

    void notifyFrequency(int frequency);

    void notifyTemperature(String temperature);

    void onSuccess(boolean success);
}
