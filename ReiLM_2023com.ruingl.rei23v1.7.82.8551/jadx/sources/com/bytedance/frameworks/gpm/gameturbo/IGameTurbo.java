package com.bytedance.frameworks.gpm.gameturbo;

import android.content.Context;

/* loaded from: classes.dex */
public interface IGameTurbo {
    void endGame();

    void getSystemStatus();

    String getVersion();

    void init(Context context, GameTurboCallback callback);

    boolean isSupported();

    @Deprecated
    void registerCallback(GameTurboCallback callback);

    void setCoreThreadID(int threadID);

    void setNetworkLatency(int networkLatency);

    void setNonCoreThreadId(int threadId);

    void setNumberOfPlayersOnScreen(int playerNum);

    void setQualityLevel(int qualityLevel);

    void setResolutionLevel(int resolutionLevel);

    void setTargetFPS(int targetFPS);

    void startGame();

    void startScene(int sceneID);

    void updateBespokeStatus(String value);
}
