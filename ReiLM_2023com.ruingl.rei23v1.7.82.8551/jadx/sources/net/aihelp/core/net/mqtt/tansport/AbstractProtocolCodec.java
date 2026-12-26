package net.aihelp.core.net.mqtt.tansport;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SocketChannel;
import java.util.Arrays;
import java.util.LinkedList;
import net.aihelp.core.net.mqtt.hawtbuf.Buffer;
import net.aihelp.core.net.mqtt.hawtbuf.DataByteArrayOutputStream;
import net.aihelp.core.net.mqtt.tansport.ProtocolCodec;
import net.aihelp.core.net.mqtt.tansport.SslTransport;
import net.aihelp.core.net.mqtt.util.BufferPool;
import net.aihelp.core.net.mqtt.util.BufferPools;

/* loaded from: classes3.dex */
public abstract class AbstractProtocolCodec implements ProtocolCodec {
    protected BufferPools bufferPools;
    protected int lastReadIoSize;
    protected Action nextDecodeAction;
    protected DataByteArrayOutputStream nextWriteBuffer;
    protected ByteBuffer readBuffer;
    protected BufferPool readBufferPool;
    protected int readEnd;
    protected int readStart;
    protected BufferPool writeBufferPool;
    protected int writeBufferSize = 65536;
    protected long writeCounter = 0;
    protected GatheringByteChannel writeChannel = null;
    protected long lastWriteIoSize = 0;
    protected LinkedList<ByteBuffer> writeBuffer = new LinkedList<>();
    private long writeBufferRemaining = 0;
    protected long readCounter = 0;
    protected int readBufferSize = 65536;
    protected ReadableByteChannel readChannel = null;
    protected ByteBuffer directReadBuffer = null;

    /* loaded from: classes3.dex */
    public interface Action {
        Object apply() throws IOException;
    }

    protected abstract void encode(Object obj) throws IOException;

    protected abstract Action initialDecodeAction();

    protected void onBufferFlushed(ByteBuffer byteBuffer) {
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public void setTransport(Transport transport) {
        this.writeChannel = (GatheringByteChannel) transport.getWriteChannel();
        this.readChannel = transport.getReadChannel();
        if (this.nextDecodeAction == null) {
            this.nextDecodeAction = initialDecodeAction();
        }
        if (transport instanceof TcpTransport) {
            TcpTransport tcpTransport = (TcpTransport) transport;
            this.writeBufferSize = tcpTransport.getSendBufferSize();
            this.readBufferSize = tcpTransport.getReceiveBufferSize();
        } else if (transport instanceof UdpTransport) {
            UdpTransport udpTransport = (UdpTransport) transport;
            this.writeBufferSize = udpTransport.getSendBufferSize();
            this.readBufferSize = udpTransport.getReceiveBufferSize();
        } else {
            try {
                GatheringByteChannel gatheringByteChannel = this.writeChannel;
                if (gatheringByteChannel instanceof SocketChannel) {
                    this.writeBufferSize = ((SocketChannel) gatheringByteChannel).socket().getSendBufferSize();
                    this.readBufferSize = ((SocketChannel) this.readChannel).socket().getReceiveBufferSize();
                } else if (gatheringByteChannel instanceof SslTransport.SSLChannel) {
                    this.writeBufferSize = ((SslTransport.SSLChannel) this.readChannel).socket().getSendBufferSize();
                    this.readBufferSize = ((SslTransport.SSLChannel) this.writeChannel).socket().getReceiveBufferSize();
                }
            } catch (SocketException unused) {
            }
        }
        BufferPools bufferPools = this.bufferPools;
        if (bufferPools != null) {
            this.readBufferPool = bufferPools.getBufferPool(this.readBufferSize);
            this.writeBufferPool = this.bufferPools.getBufferPool(this.writeBufferSize);
        }
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public int getReadBufferSize() {
        return this.readBufferSize;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public int getWriteBufferSize() {
        return this.writeBufferSize;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public boolean full() {
        return this.writeBufferRemaining >= ((long) this.writeBufferSize);
    }

    public boolean isEmpty() {
        DataByteArrayOutputStream dataByteArrayOutputStream;
        return this.writeBufferRemaining == 0 && ((dataByteArrayOutputStream = this.nextWriteBuffer) == null || dataByteArrayOutputStream.size() == 0);
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public long getWriteCounter() {
        return this.writeCounter;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public long getLastWriteSize() {
        return this.lastWriteIoSize;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public ProtocolCodec.BufferState write(Object obj) throws IOException {
        if (full()) {
            return ProtocolCodec.BufferState.FULL;
        }
        boolean isEmpty = isEmpty();
        if (this.nextWriteBuffer == null) {
            this.nextWriteBuffer = allocateNextWriteBuffer();
        }
        encode(obj);
        double size = this.nextWriteBuffer.size();
        double d = this.writeBufferSize;
        Double.isNaN(d);
        if (size >= d * 0.75d) {
            flushNextWriteBuffer();
        }
        if (isEmpty) {
            return ProtocolCodec.BufferState.WAS_EMPTY;
        }
        return ProtocolCodec.BufferState.NOT_EMPTY;
    }

    private DataByteArrayOutputStream allocateNextWriteBuffer() {
        if (this.writeBufferPool != null) {
            return new DataByteArrayOutputStream(this.writeBufferPool.checkout()) { // from class: net.aihelp.core.net.mqtt.tansport.AbstractProtocolCodec.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // net.aihelp.core.net.mqtt.hawtbuf.DataByteArrayOutputStream
                public void resize(int i) {
                    byte[] bArr = this.buf;
                    super.resize(i);
                    if (bArr.length == AbstractProtocolCodec.this.writeBufferPool.getBufferSize()) {
                        AbstractProtocolCodec.this.writeBufferPool.checkin(bArr);
                    }
                }
            };
        }
        return new DataByteArrayOutputStream(this.writeBufferSize);
    }

    protected void writeDirect(ByteBuffer byteBuffer) throws IOException {
        int position = this.nextWriteBuffer.position();
        int remaining = byteBuffer.remaining();
        if (this.nextWriteBuffer.getData().length - position > remaining) {
            byteBuffer.get(this.nextWriteBuffer.getData(), position, remaining);
            this.nextWriteBuffer.position(position + remaining);
            return;
        }
        DataByteArrayOutputStream dataByteArrayOutputStream = this.nextWriteBuffer;
        if (dataByteArrayOutputStream != null && dataByteArrayOutputStream.size() != 0) {
            flushNextWriteBuffer();
        }
        this.writeBuffer.add(byteBuffer);
        this.writeBufferRemaining += byteBuffer.remaining();
    }

    protected void flushNextWriteBuffer() {
        DataByteArrayOutputStream allocateNextWriteBuffer = allocateNextWriteBuffer();
        this.writeBuffer.add(this.nextWriteBuffer.toBuffer().toByteBuffer());
        this.writeBufferRemaining += r1.remaining();
        this.nextWriteBuffer = allocateNextWriteBuffer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a0, code lost:
    
        r0 = r6.writeBufferPool;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a2, code lost:
    
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a4, code lost:
    
        r1 = r6.nextWriteBuffer;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a6, code lost:
    
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a8, code lost:
    
        r0.checkin(r1.getData());
        r6.nextWriteBuffer = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b4, code lost:
    
        return net.aihelp.core.net.mqtt.tansport.ProtocolCodec.BufferState.EMPTY;
     */
    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ProtocolCodec.BufferState flush() throws IOException {
        while (true) {
            if (this.writeBufferRemaining != 0) {
                if (this.writeBuffer.size() == 1) {
                    ByteBuffer first = this.writeBuffer.getFirst();
                    long write = this.writeChannel.write(first);
                    this.lastWriteIoSize = write;
                    if (write == 0) {
                        return ProtocolCodec.BufferState.NOT_EMPTY;
                    }
                    this.writeBufferRemaining -= write;
                    this.writeCounter += write;
                    if (!first.hasRemaining()) {
                        onBufferFlushed(this.writeBuffer.removeFirst());
                    }
                } else {
                    LinkedList<ByteBuffer> linkedList = this.writeBuffer;
                    ByteBuffer[] byteBufferArr = (ByteBuffer[]) linkedList.toArray(new ByteBuffer[linkedList.size()]);
                    long write2 = this.writeChannel.write(byteBufferArr, 0, byteBufferArr.length);
                    this.lastWriteIoSize = write2;
                    if (write2 == 0) {
                        return ProtocolCodec.BufferState.NOT_EMPTY;
                    }
                    this.writeBufferRemaining -= write2;
                    this.writeCounter += write2;
                    while (!this.writeBuffer.isEmpty() && !this.writeBuffer.getFirst().hasRemaining()) {
                        onBufferFlushed(this.writeBuffer.removeFirst());
                    }
                }
            } else {
                DataByteArrayOutputStream dataByteArrayOutputStream = this.nextWriteBuffer;
                if (dataByteArrayOutputStream == null || dataByteArrayOutputStream.size() == 0) {
                    break;
                }
                flushNextWriteBuffer();
            }
        }
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public void unread(byte[] bArr) {
        ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
        this.readBuffer = allocate;
        allocate.put(bArr);
        this.readCounter += bArr.length;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public long getReadCounter() {
        return this.readCounter;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    public long getLastReadSize() {
        return this.lastReadIoSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x007d  */
    @Override // net.aihelp.core.net.mqtt.tansport.ProtocolCodec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object read() throws IOException {
        int i;
        boolean z;
        ByteBuffer byteBuffer;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int read;
        Object obj = null;
        while (obj == null) {
            if (this.directReadBuffer != null) {
                while (this.directReadBuffer.hasRemaining()) {
                    int read2 = this.readChannel.read(this.directReadBuffer);
                    this.lastReadIoSize = read2;
                    this.readCounter += read2;
                    if (read2 == -1) {
                        throw new EOFException("Peer disconnected");
                    }
                    if (read2 == 0) {
                        return null;
                    }
                }
                obj = this.nextDecodeAction.apply();
            } else {
                ByteBuffer byteBuffer2 = this.readBuffer;
                if (byteBuffer2 == null || this.readEnd >= byteBuffer2.position()) {
                    ByteBuffer byteBuffer3 = this.readBuffer;
                    if (byteBuffer3 != null) {
                        i = byteBuffer3.position();
                        if (this.readBufferPool != null && this.readStart == 0 && this.readBuffer.capacity() == this.readBufferPool.getBufferSize()) {
                            z = true;
                            byteBuffer = this.readBuffer;
                            if (byteBuffer != null || byteBuffer.remaining() == 0) {
                                int i5 = this.readStart;
                                i2 = i - i5;
                                i3 = this.readEnd - i5;
                                if (i3 <= i2) {
                                    i4 = Math.max(this.readBufferSize, i3);
                                } else {
                                    i4 = this.readBufferSize + i2;
                                }
                                if (i2 <= 0) {
                                    byte[] array = this.readBuffer.array();
                                    int i6 = this.readStart;
                                    bArr = Arrays.copyOfRange(array, i6, i4 + i6);
                                } else {
                                    BufferPool bufferPool = this.readBufferPool;
                                    if (bufferPool != null && i4 == bufferPool.getBufferSize()) {
                                        bArr = this.readBufferPool.checkout();
                                    } else {
                                        bArr = new byte[i4];
                                    }
                                }
                                if (z) {
                                    this.readBufferPool.checkin(this.readBuffer.array());
                                }
                                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                                this.readBuffer = wrap;
                                wrap.position(i2);
                                this.readStart = 0;
                                this.readEnd = i3;
                            }
                            read = this.readChannel.read(this.readBuffer);
                            this.lastReadIoSize = read;
                            long j = this.readCounter + read;
                            this.readCounter = j;
                            if (read != -1) {
                                this.readCounter = j + 1;
                                throw new EOFException("Peer disconnected");
                            }
                            if (read == 0) {
                                if (this.readStart == this.readBuffer.position()) {
                                    if (z) {
                                        this.readBufferPool.checkin(this.readBuffer.array());
                                    }
                                    this.readStart = 0;
                                    this.readEnd = 0;
                                    this.readBuffer = null;
                                }
                                return null;
                            }
                            if (this.readBuffer.hasRemaining() && this.readEnd <= this.readBuffer.position()) {
                                ByteBuffer wrap2 = ByteBuffer.wrap(Arrays.copyOfRange(this.readBuffer.array(), 0, this.readBuffer.position()));
                                wrap2.position(this.readBuffer.position());
                                if (z) {
                                    this.readBufferPool.checkin(this.readBuffer.array());
                                }
                                this.readBuffer = wrap2;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    z = false;
                    byteBuffer = this.readBuffer;
                    if (byteBuffer != null) {
                    }
                    int i52 = this.readStart;
                    i2 = i - i52;
                    i3 = this.readEnd - i52;
                    if (i3 <= i2) {
                    }
                    if (i2 <= 0) {
                    }
                    if (z) {
                    }
                    ByteBuffer wrap3 = ByteBuffer.wrap(bArr);
                    this.readBuffer = wrap3;
                    wrap3.position(i2);
                    this.readStart = 0;
                    this.readEnd = i3;
                    read = this.readChannel.read(this.readBuffer);
                    this.lastReadIoSize = read;
                    long j2 = this.readCounter + read;
                    this.readCounter = j2;
                    if (read != -1) {
                    }
                }
                obj = this.nextDecodeAction.apply();
            }
        }
        return obj;
    }

    protected Buffer readUntil(Byte b2) throws ProtocolException {
        return readUntil(b2, -1);
    }

    protected Buffer readUntil(Byte b2, int i) throws ProtocolException {
        return readUntil(b2, i, "Maximum protocol buffer length exeeded");
    }

    protected Buffer readUntil(Byte b2, int i, String str) throws ProtocolException {
        byte[] array = this.readBuffer.array();
        Buffer buffer = new Buffer(array, this.readEnd, this.readBuffer.position() - this.readEnd);
        int indexOf = buffer.indexOf(b2.byteValue());
        if (indexOf >= 0) {
            int i2 = this.readStart;
            int i3 = this.readEnd + indexOf + 1;
            this.readEnd = i3;
            this.readStart = i3;
            int i4 = i3 - i2;
            if (i >= 0 && i4 > i) {
                throw new ProtocolException(str);
            }
            return new Buffer(array, i2, i4);
        }
        int i5 = this.readEnd + buffer.length;
        this.readEnd = i5;
        if (i < 0 || i5 - this.readStart <= i) {
            return null;
        }
        throw new ProtocolException(str);
    }

    protected Buffer readBytes(int i) {
        this.readEnd = this.readStart + i;
        int position = this.readBuffer.position();
        int i2 = this.readEnd;
        if (position < i2) {
            return null;
        }
        int i3 = this.readStart;
        this.readStart = i2;
        return new Buffer(this.readBuffer.array(), i3, i);
    }

    protected Buffer peekBytes(int i) {
        this.readEnd = this.readStart + i;
        if (this.readBuffer.position() < this.readEnd) {
            return null;
        }
        this.readEnd = this.readStart;
        return new Buffer(this.readBuffer.array(), this.readStart, i);
    }

    protected Boolean readDirect(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int position = this.readBuffer.position();
            int min = Math.min(position - this.readStart, byteBuffer.remaining());
            byte[] array = this.readBuffer.array();
            byteBuffer.put(array, this.readStart, min);
            int i = this.readStart;
            int i2 = position - (i + min);
            if (i2 > 0) {
                System.arraycopy(array, min + i, array, i, i2);
            }
            this.readBuffer.position(this.readStart + i2);
        }
        if (byteBuffer.hasRemaining()) {
            this.directReadBuffer = byteBuffer;
            return false;
        }
        this.directReadBuffer = null;
        byteBuffer.flip();
        return true;
    }

    public BufferPools getBufferPools() {
        return this.bufferPools;
    }

    public void setBufferPools(BufferPools bufferPools) {
        this.bufferPools = bufferPools;
        if (bufferPools != null) {
            this.readBufferPool = bufferPools.getBufferPool(this.readBufferSize);
            this.writeBufferPool = bufferPools.getBufferPool(this.writeBufferSize);
        } else {
            this.readBufferPool = null;
            this.writeBufferPool = null;
        }
    }
}
