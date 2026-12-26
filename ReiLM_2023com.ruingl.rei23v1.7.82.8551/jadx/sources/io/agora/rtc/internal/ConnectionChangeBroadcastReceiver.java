package io.agora.rtc.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class ConnectionChangeBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<RtcEngineImpl> mEngine;

    public ConnectionChangeBroadcastReceiver(RtcEngineImpl rtcEngineImpl) {
        this.mEngine = new WeakReference<>(rtcEngineImpl);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        RtcEngineImpl rtcEngineImpl = this.mEngine.get();
        if (rtcEngineImpl == null) {
            Logging.w("rtc engine is not ready");
        } else {
            rtcEngineImpl.notifyNetworkChange();
        }
    }
}
