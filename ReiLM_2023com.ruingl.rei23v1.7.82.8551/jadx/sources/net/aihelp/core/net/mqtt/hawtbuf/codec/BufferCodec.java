package net.aihelp.core.net.mqtt.hawtbuf.codec;

import net.aihelp.core.net.mqtt.hawtbuf.Buffer;

/* loaded from: classes3.dex */
public class BufferCodec extends AbstractBufferCodec<Buffer> {
    public static final BufferCodec INSTANCE = new BufferCodec();

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.AbstractBufferCodec
    protected Buffer createBuffer(byte[] bArr) {
        return new Buffer(bArr);
    }
}
