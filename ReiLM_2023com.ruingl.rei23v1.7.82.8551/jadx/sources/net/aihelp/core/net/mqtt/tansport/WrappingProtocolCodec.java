package net.aihelp.core.net.mqtt.tansport;

/* loaded from: classes3.dex */
public interface WrappingProtocolCodec extends ProtocolCodec {
    ProtocolCodec getNext();

    void setNext(ProtocolCodec protocolCodec);
}
