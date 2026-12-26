package net.aihelp.core.net.mqtt.hawtbuf.codec;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes3.dex */
public class VarLongCodec implements Codec<Long> {
    public static final VarLongCodec INSTANCE = new VarLongCodec();

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public Long deepCopy(Long l) {
        return l;
    }

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public int getFixedSize() {
        return -1;
    }

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public boolean isDeepCopySupported() {
        return true;
    }

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public boolean isEstimatedSizeSupported() {
        return true;
    }

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public void encode(Long l, DataOutput dataOutput) throws IOException {
        long longValue = l.longValue();
        while (((-128) & longValue) != 0) {
            dataOutput.writeByte((((int) longValue) & 127) | 128);
            longValue >>>= 7;
        }
        dataOutput.writeByte((int) longValue);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public Long decode(DataInput dataInput) throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & ByteCompanionObject.MAX_VALUE) << i;
            if ((dataInput.readByte() & ByteCompanionObject.MIN_VALUE) == 0) {
                return Long.valueOf(j);
            }
        }
        throw new ProtocolException("Encountered a malformed variable int");
    }

    @Override // net.aihelp.core.net.mqtt.hawtbuf.codec.Codec
    public int estimatedSize(Long l) {
        long longValue = l.longValue();
        if (((-128) & longValue) == 0) {
            return 1;
        }
        if (((-16384) & longValue) == 0) {
            return 2;
        }
        if (((-2097152) & longValue) == 0) {
            return 3;
        }
        if (((-268435456) & longValue) == 0) {
            return 4;
        }
        if (((-34359738368L) & longValue) == 0) {
            return 5;
        }
        if (((-4398046511104L) & longValue) == 0) {
            return 6;
        }
        if (((-562949953421312L) & longValue) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & longValue) == 0) {
            return 8;
        }
        return (longValue & Long.MIN_VALUE) == 0 ? 9 : 10;
    }
}
