package io.agora.rtc.mediaio;

/* loaded from: classes3.dex */
public interface IVideoSource {
    int getBufferType();

    void onDispose();

    boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer);

    boolean onStart();

    void onStop();
}
