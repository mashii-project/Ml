package net.aihelp.core.net.mqtt.tansport;

import java.io.IOException;

/* loaded from: classes3.dex */
public interface TransportListener {
    void onRefill();

    void onTransportCommand(Object obj);

    void onTransportConnected();

    void onTransportDisconnected();

    void onTransportFailure(IOException iOException);
}
