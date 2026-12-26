package net.aihelp.core.net.mqtt.codec;

import java.io.IOException;
import java.net.ProtocolException;
import net.aihelp.core.net.mqtt.client.QoS;
import net.aihelp.core.net.mqtt.hawtbuf.Buffer;
import net.aihelp.core.net.mqtt.hawtbuf.DataByteArrayInputStream;
import net.aihelp.core.net.mqtt.hawtbuf.DataByteArrayOutputStream;
import net.aihelp.core.net.mqtt.hawtbuf.UTF8Buffer;

/* loaded from: classes3.dex */
public final class MessageSupport {

    /* loaded from: classes3.dex */
    public interface Acked extends Message {
        Acked dup(boolean z);

        boolean dup();

        Acked messageId(short s);

        short messageId();

        QoS qos();
    }

    /* loaded from: classes3.dex */
    public interface Message {
        /* renamed from: decode */
        Message mo1440decode(MQTTFrame mQTTFrame) throws ProtocolException;

        MQTTFrame encode();

        byte messageType();
    }

    private MessageSupport() throws InstantiationException {
        throw new InstantiationException("This class is not for instantiation");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static UTF8Buffer readUTF(DataByteArrayInputStream dataByteArrayInputStream) throws ProtocolException {
        int readUnsignedShort = dataByteArrayInputStream.readUnsignedShort();
        if (readUnsignedShort < 0) {
            throw new ProtocolException("Invalid message encoding");
        }
        Buffer readBuffer = dataByteArrayInputStream.readBuffer(readUnsignedShort);
        if (readBuffer == null || readBuffer.length != readUnsignedShort) {
            throw new ProtocolException("Invalid message encoding");
        }
        return readBuffer.utf8();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void writeUTF(DataByteArrayOutputStream dataByteArrayOutputStream, Buffer buffer) throws IOException {
        dataByteArrayOutputStream.writeShort(buffer.length);
        dataByteArrayOutputStream.write(buffer);
    }

    /* loaded from: classes3.dex */
    public static abstract class AckBase {
        private short messageId;

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract byte messageType();

        /* JADX INFO: Access modifiers changed from: protected */
        public AckBase decode(MQTTFrame mQTTFrame) throws ProtocolException {
            this.messageId = new DataByteArrayInputStream(mQTTFrame.buffers[0]).readShort();
            return this;
        }

        public MQTTFrame encode() {
            try {
                DataByteArrayOutputStream dataByteArrayOutputStream = new DataByteArrayOutputStream(2);
                dataByteArrayOutputStream.writeShort(this.messageId);
                MQTTFrame mQTTFrame = new MQTTFrame();
                mQTTFrame.commandType((int) messageType());
                return mQTTFrame.buffer(dataByteArrayOutputStream.toBuffer());
            } catch (IOException unused) {
                throw new RuntimeException("The impossible happened");
            }
        }

        public short messageId() {
            return this.messageId;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public AckBase messageId(short s) {
            this.messageId = s;
            return this;
        }

        public String toString() {
            return getClass().getSimpleName() + "{messageId=" + ((int) this.messageId) + '}';
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class EmptyBase {
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: decode */
        public EmptyBase mo1440decode(MQTTFrame mQTTFrame) throws ProtocolException {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract byte messageType();

        public MQTTFrame encode() {
            return new MQTTFrame().commandType((int) messageType());
        }
    }

    /* loaded from: classes3.dex */
    public static class HeaderBase {
        protected byte header;

        /* JADX INFO: Access modifiers changed from: protected */
        public byte header() {
            return this.header;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HeaderBase header(byte b2) {
            this.header = b2;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public byte messageType() {
            return (byte) ((this.header & 240) >>> 4);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HeaderBase commandType(int i) {
            byte b2 = (byte) (this.header & 15);
            this.header = b2;
            this.header = (byte) (((i << 4) & 240) | b2);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public QoS qos() {
            return QoS.values()[(this.header & 6) >>> 1];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HeaderBase qos(QoS qoS) {
            byte b2 = (byte) (this.header & 249);
            this.header = b2;
            this.header = (byte) (((qoS.ordinal() << 1) & 6) | b2);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public boolean dup() {
            return (this.header & 8) > 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HeaderBase dup(boolean z) {
            if (z) {
                this.header = (byte) (this.header | 8);
            } else {
                this.header = (byte) (this.header & 247);
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public boolean retain() {
            return (this.header & 1) > 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public HeaderBase retain(boolean z) {
            if (z) {
                this.header = (byte) (this.header | 1);
            } else {
                this.header = (byte) (this.header & 254);
            }
            return this;
        }
    }
}
