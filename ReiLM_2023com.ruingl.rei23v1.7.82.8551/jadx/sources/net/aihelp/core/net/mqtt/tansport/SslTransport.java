package net.aihelp.core.net.mqtt.tansport;

import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.WritableByteChannel;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import net.aihelp.core.net.mqtt.hawtdispatch.Task;

/* loaded from: classes3.dex */
public class SslTransport extends TcpTransport implements SecuredSession {
    private SSLEngine engine;
    private ByteBuffer readBuffer;
    private ByteBuffer readOverflowBuffer;
    private boolean readUnderflow;
    private SSLContext sslContext;
    private ByteBuffer writeBuffer;
    private boolean writeFlushing;
    private ClientAuth clientAuth = ClientAuth.WANT;
    private String disabledCypherSuites = null;
    private String enabledCipherSuites = null;
    private SSLChannel ssl_channel = new SSLChannel();

    /* loaded from: classes3.dex */
    enum ClientAuth {
        WANT,
        NEED,
        NONE
    }

    public static String protocol(String str) {
        if (str.equals("tls")) {
            return "TLS";
        }
        if (str.startsWith("tlsv")) {
            return "TLSv" + str.substring(4);
        }
        if (str.equals("ssl")) {
            return "SSL";
        }
        if (!str.startsWith("sslv")) {
            return null;
        }
        return "SSLv" + str.substring(4);
    }

    public void setSSLContext(SSLContext sSLContext) {
        this.sslContext = sSLContext;
    }

    public static SslTransport createTransport(URI uri) throws Exception {
        String protocol = protocol(uri.getScheme());
        if (protocol == null) {
            return null;
        }
        SslTransport sslTransport = new SslTransport();
        sslTransport.setSSLContext(SSLContext.getInstance(protocol));
        return sslTransport;
    }

    /* loaded from: classes3.dex */
    public class SSLChannel implements ScatteringByteChannel, GatheringByteChannel {
        public SSLChannel() {
        }

        @Override // java.nio.channels.WritableByteChannel
        public int write(ByteBuffer byteBuffer) throws IOException {
            return SslTransport.this.secure_write(byteBuffer);
        }

        @Override // java.nio.channels.ReadableByteChannel
        public int read(ByteBuffer byteBuffer) throws IOException {
            return SslTransport.this.secure_read(byteBuffer);
        }

        @Override // java.nio.channels.Channel
        public boolean isOpen() {
            return SslTransport.this.getSocketChannel().isOpen();
        }

        @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            SslTransport.this.getSocketChannel().close();
        }

        @Override // java.nio.channels.GatheringByteChannel
        public long write(ByteBuffer[] byteBufferArr, int i, int i2) throws IOException {
            if (i + i2 > byteBufferArr.length || i2 < 0 || i < 0) {
                throw new IndexOutOfBoundsException();
            }
            long j = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                ByteBuffer byteBuffer = byteBufferArr[i + i3];
                if (byteBuffer.hasRemaining()) {
                    j += write(byteBuffer);
                }
                if (byteBuffer.hasRemaining()) {
                    return j;
                }
            }
            return j;
        }

        @Override // java.nio.channels.GatheringByteChannel
        public long write(ByteBuffer[] byteBufferArr) throws IOException {
            return write(byteBufferArr, 0, byteBufferArr.length);
        }

        @Override // java.nio.channels.ScatteringByteChannel
        public long read(ByteBuffer[] byteBufferArr, int i, int i2) throws IOException {
            if (i + i2 > byteBufferArr.length || i2 < 0 || i < 0) {
                throw new IndexOutOfBoundsException();
            }
            long j = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                ByteBuffer byteBuffer = byteBufferArr[i + i3];
                if (byteBuffer.hasRemaining()) {
                    j += read(byteBuffer);
                }
                if (byteBuffer.hasRemaining()) {
                    return j;
                }
            }
            return j;
        }

        @Override // java.nio.channels.ScatteringByteChannel
        public long read(ByteBuffer[] byteBufferArr) throws IOException {
            return read(byteBufferArr, 0, byteBufferArr.length);
        }

        public Socket socket() {
            SocketChannel socketChannel = SslTransport.this.channel;
            if (socketChannel == null) {
                return null;
            }
            return socketChannel.socket();
        }
    }

    public SSLSession getSSLSession() {
        SSLEngine sSLEngine = this.engine;
        if (sSLEngine == null) {
            return null;
        }
        return sSLEngine.getSession();
    }

    @Override // net.aihelp.core.net.mqtt.tansport.SecuredSession
    public X509Certificate[] getPeerX509Certificates() {
        if (this.engine == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Certificate certificate : this.engine.getSession().getPeerCertificates()) {
                if (certificate instanceof X509Certificate) {
                    arrayList.add((X509Certificate) certificate);
                }
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (SSLPeerUnverifiedException unused) {
            return null;
        }
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport
    public void connecting(URI uri, URI uri2) throws Exception {
        SSLEngine createSSLEngine = this.sslContext.createSSLEngine(uri.getHost(), uri.getPort());
        this.engine = createSSLEngine;
        createSSLEngine.setUseClientMode(true);
        super.connecting(uri, uri2);
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport
    public void connected(SocketChannel socketChannel) throws Exception {
        boolean z;
        if (this.engine == null) {
            SSLEngine createSSLEngine = this.sslContext.createSSLEngine();
            this.engine = createSSLEngine;
            createSSLEngine.setUseClientMode(false);
            int i = AnonymousClass4.$SwitchMap$net$aihelp$core$net$mqtt$tansport$SslTransport$ClientAuth[this.clientAuth.ordinal()];
            if (i == 1) {
                this.engine.setWantClientAuth(true);
            } else if (i == 2) {
                this.engine.setNeedClientAuth(true);
            } else if (i == 3) {
                this.engine.setWantClientAuth(false);
            }
        }
        String str = this.enabledCipherSuites;
        if (str != null) {
            this.engine.setEnabledCipherSuites(splitOnCommas(str));
        } else {
            SSLEngine sSLEngine = this.engine;
            sSLEngine.setEnabledCipherSuites(sSLEngine.getSupportedCipherSuites());
        }
        String str2 = this.disabledCypherSuites;
        if (str2 != null) {
            String[] splitOnCommas = splitOnCommas(str2);
            ArrayList arrayList = new ArrayList();
            for (String str3 : this.engine.getEnabledCipherSuites()) {
                int length = splitOnCommas.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = true;
                        break;
                    } else {
                        if (str3.contains(splitOnCommas[i2])) {
                            z = false;
                            break;
                        }
                        i2++;
                    }
                }
                if (z) {
                    arrayList.add(str3);
                }
            }
            this.engine.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        super.connected(socketChannel);
    }

    private String[] splitOnCommas(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(",")) {
            arrayList.add(str2.trim());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport
    public void initializeChannel() throws Exception {
        super.initializeChannel();
        SSLSession session = this.engine.getSession();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(session.getPacketBufferSize());
        this.readBuffer = allocateDirect;
        allocateDirect.flip();
        this.writeBuffer = ByteBuffer.allocateDirect(session.getPacketBufferSize());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport
    public void onConnected() throws IOException {
        super.onConnected();
        this.engine.beginHandshake();
        handshake();
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport, net.aihelp.core.net.mqtt.tansport.Transport
    public void flush() {
        if (this.engine.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            handshake();
        } else {
            super.flush();
        }
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport, net.aihelp.core.net.mqtt.tansport.Transport
    public void drainInbound() {
        if (this.engine.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            handshake();
        } else {
            super.drainInbound();
        }
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport
    protected boolean transportFlush() throws IOException {
        while (!this.writeFlushing) {
            if (this.writeBuffer.position() == 0) {
                return true;
            }
            this.writeBuffer.flip();
            this.writeFlushing = true;
            resumeWrite();
        }
        super.getWriteChannel().write(this.writeBuffer);
        if (this.writeBuffer.hasRemaining()) {
            return false;
        }
        this.writeBuffer.clear();
        this.writeFlushing = false;
        suspendWrite();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int secure_write(ByteBuffer byteBuffer) throws IOException {
        SSLEngineResult wrap;
        if (!transportFlush()) {
            return 0;
        }
        int i = 0;
        do {
            if (!(byteBuffer.hasRemaining() ^ (this.engine.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_WRAP))) {
                break;
            }
            wrap = this.engine.wrap(byteBuffer, this.writeBuffer);
            i += wrap.bytesConsumed();
            if (!transportFlush()) {
                break;
            }
        } while (wrap.getStatus() != SSLEngineResult.Status.CLOSED);
        if (byteBuffer.remaining() == 0 && this.engine.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            this.dispatchQueue.execute(new Task() { // from class: net.aihelp.core.net.mqtt.tansport.SslTransport.1
                @Override // net.aihelp.core.net.mqtt.hawtdispatch.Task, java.lang.Runnable
                public void run() {
                    SslTransport.this.handshake();
                }
            });
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fb, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int secure_read(ByteBuffer byteBuffer) throws IOException {
        int i = 0;
        while (true) {
            if (!(byteBuffer.hasRemaining() ^ (this.engine.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_UNWRAP))) {
                break;
            }
            if (this.readOverflowBuffer != null) {
                if (!byteBuffer.hasRemaining()) {
                    return i;
                }
                int min = Math.min(byteBuffer.remaining(), this.readOverflowBuffer.remaining());
                byteBuffer.put(this.readOverflowBuffer.array(), this.readOverflowBuffer.position(), min);
                ByteBuffer byteBuffer2 = this.readOverflowBuffer;
                byteBuffer2.position(byteBuffer2.position() + min);
                if (!this.readOverflowBuffer.hasRemaining()) {
                    this.readOverflowBuffer = null;
                }
                i += min;
            } else if (this.readUnderflow) {
                int read = super.getReadChannel().read(this.readBuffer);
                if (read == -1) {
                    if (i == 0) {
                        return -1;
                    }
                    return i;
                }
                if (read == 0) {
                    return i;
                }
                this.readUnderflow = false;
                this.readBuffer.flip();
            } else {
                SSLEngineResult unwrap = this.engine.unwrap(this.readBuffer, byteBuffer);
                i += unwrap.bytesProduced();
                if (unwrap.getStatus() == SSLEngineResult.Status.BUFFER_OVERFLOW) {
                    ByteBuffer allocate = ByteBuffer.allocate(this.engine.getSession().getApplicationBufferSize());
                    this.readOverflowBuffer = allocate;
                    unwrap = this.engine.unwrap(this.readBuffer, allocate);
                    if (this.readOverflowBuffer.position() == 0) {
                        this.readOverflowBuffer = null;
                    } else {
                        this.readOverflowBuffer.flip();
                    }
                }
                int i2 = AnonymousClass4.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[unwrap.getStatus().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            this.readBuffer.compact();
                            this.readUnderflow = true;
                        } else if (i2 == 4) {
                            throw new AssertionError("Unexpected case.");
                        }
                    } else if (this.engine.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                        this.dispatchQueue.execute(new Task() { // from class: net.aihelp.core.net.mqtt.tansport.SslTransport.2
                            @Override // net.aihelp.core.net.mqtt.hawtdispatch.Task, java.lang.Runnable
                            public void run() {
                                SslTransport.this.handshake();
                            }
                        });
                    }
                } else if (i == 0) {
                    this.engine.closeInbound();
                    return -1;
                }
            }
        }
    }

    public void handshake() {
        try {
            try {
            } catch (IOException e) {
                onTransportFailure(e);
                if (this.engine.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                    return;
                }
            }
            if (!transportFlush()) {
                if (this.engine.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                    this.drainOutboundSource.merge(1);
                    super.drainInbound();
                    return;
                }
                return;
            }
            int i = AnonymousClass4.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[this.engine.getHandshakeStatus().ordinal()];
            if (i == 1) {
                final Runnable delegatedTask = this.engine.getDelegatedTask();
                if (delegatedTask != null) {
                    this.blockingExecutor.execute(new Task() { // from class: net.aihelp.core.net.mqtt.tansport.SslTransport.3
                        @Override // net.aihelp.core.net.mqtt.hawtdispatch.Task, java.lang.Runnable
                        public void run() {
                            delegatedTask.run();
                            SslTransport.this.dispatchQueue.execute(new Task() { // from class: net.aihelp.core.net.mqtt.tansport.SslTransport.3.1
                                @Override // net.aihelp.core.net.mqtt.hawtdispatch.Task, java.lang.Runnable
                                public void run() {
                                    if (SslTransport.this.isConnected()) {
                                        SslTransport.this.handshake();
                                    }
                                }
                            });
                        }
                    });
                }
            } else if (i == 2) {
                secure_write(ByteBuffer.allocate(0));
            } else if (i != 3) {
                if (i != 4 && i != 5) {
                    System.err.println("Unexpected ssl engine handshake status: " + this.engine.getHandshakeStatus());
                }
            } else if (secure_read(ByteBuffer.allocate(0)) == -1) {
                throw new EOFException("Peer disconnected during ssl handshake");
            }
            if (this.engine.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                return;
            }
            this.drainOutboundSource.merge(1);
            super.drainInbound();
        } catch (Throwable th) {
            if (this.engine.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                this.drainOutboundSource.merge(1);
                super.drainInbound();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: net.aihelp.core.net.mqtt.tansport.SslTransport$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus;
        static final /* synthetic */ int[] $SwitchMap$javax$net$ssl$SSLEngineResult$Status;
        static final /* synthetic */ int[] $SwitchMap$net$aihelp$core$net$mqtt$tansport$SslTransport$ClientAuth;

        static {
            int[] iArr = new int[SSLEngineResult.HandshakeStatus.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus = iArr;
            try {
                iArr[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[SSLEngineResult.Status.values().length];
            $SwitchMap$javax$net$ssl$SSLEngineResult$Status = iArr2;
            try {
                iArr2[SSLEngineResult.Status.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.OK.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$javax$net$ssl$SSLEngineResult$Status[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[ClientAuth.values().length];
            $SwitchMap$net$aihelp$core$net$mqtt$tansport$SslTransport$ClientAuth = iArr3;
            try {
                iArr3[ClientAuth.WANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$net$aihelp$core$net$mqtt$tansport$SslTransport$ClientAuth[ClientAuth.NEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$net$aihelp$core$net$mqtt$tansport$SslTransport$ClientAuth[ClientAuth.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport, net.aihelp.core.net.mqtt.tansport.Transport
    public ReadableByteChannel getReadChannel() {
        return this.ssl_channel;
    }

    @Override // net.aihelp.core.net.mqtt.tansport.TcpTransport, net.aihelp.core.net.mqtt.tansport.Transport
    public WritableByteChannel getWriteChannel() {
        return this.ssl_channel;
    }

    public String getClientAuth() {
        return this.clientAuth.name();
    }

    public void setClientAuth(String str) {
        this.clientAuth = ClientAuth.valueOf(str.toUpperCase());
    }

    public String getDisabledCypherSuites() {
        return this.disabledCypherSuites;
    }

    public String getEnabledCypherSuites() {
        return this.enabledCipherSuites;
    }

    public void setDisabledCypherSuites(String str) {
        this.disabledCypherSuites = str;
    }

    public void setEnabledCypherSuites(String str) {
        this.enabledCipherSuites = str;
    }
}
