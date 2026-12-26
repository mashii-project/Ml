package net.aihelp.core.net.mqtt.tansport;

/* loaded from: classes3.dex */
public interface TransportServerListener {
    void onAccept(Transport transport) throws Exception;

    void onAcceptError(Exception exc);
}
