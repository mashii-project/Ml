package com.ss.cgpa;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Set;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Selector f3778a = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3779b = false;

    /* renamed from: c, reason: collision with root package name */
    private String f3780c = getClass().getName();

    private SocketChannelStream a(SelectionKey selectionKey) {
        Object attachment = selectionKey.attachment();
        if (attachment == null || !(attachment instanceof SocketChannelStream)) {
            return null;
        }
        return (SocketChannelStream) attachment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(int i) {
        if (!this.f3779b) {
            try {
                Selector selector = this.f3778a;
                if (selector != null) {
                    return selector.select(i);
                }
            } catch (Exception e) {
                Log.e(this.f3780c, e.toString());
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(String str) {
        this.f3780c = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a() {
        try {
            if (this.f3778a == null) {
                this.f3778a = Selector.open();
            }
        } catch (Exception e) {
            Log.e(this.f3780c, e.toString());
            b();
        }
        return this.f3778a != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        Selector selector = this.f3778a;
        if (selector != null) {
            try {
                selector.close();
            } catch (Exception unused) {
            }
            this.f3778a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0026, code lost:
    
        if (r3.hasRemaining() != false) goto L18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x002a -> B:12:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(SelectionKey selectionKey) {
        int read;
        SocketChannelStream a2 = a(selectionKey);
        boolean z = false;
        if (a2 == null) {
            return false;
        }
        SocketChannel socketChannel = (SocketChannel) selectionKey.channel();
        ByteBuffer readByteBuffer = a2.getReadByteBuffer();
        try {
            read = socketChannel.read(readByteBuffer);
        } catch (Exception e) {
            Log.e(this.f3780c, e.toString());
        }
        if (read <= 0) {
            if (read == 0) {
            }
            z = true;
        } else if (!a2.procByteBuffer()) {
            z = true;
        }
        if (z) {
            selectionKey.cancel();
            try {
                socketChannel.close();
                a2.close();
            } catch (Exception e2) {
                Log.e(this.f3780c, e2.toString());
            }
        } else if (a2.getWriteByteBuffer().position() > 0) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
        }
        return !z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Set<SelectionKey> c() {
        return this.f3778a.selectedKeys();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean c(SelectionKey selectionKey) {
        SocketChannelStream a2 = a(selectionKey);
        boolean z = false;
        if (a2 == null) {
            return false;
        }
        SocketChannel socketChannel = (SocketChannel) selectionKey.channel();
        ByteBuffer writeByteBuffer = a2.getWriteByteBuffer();
        writeByteBuffer.flip();
        boolean z2 = true;
        try {
            socketChannel.write(writeByteBuffer);
            if (writeByteBuffer.hasRemaining()) {
                selectionKey.interestOps(selectionKey.interestOps() | 4);
            } else {
                z = true;
            }
            z2 = z;
            z = true;
        } catch (Exception e) {
            Log.e(this.f3780c, e.toString());
        }
        writeByteBuffer.compact();
        if (z2) {
            selectionKey.interestOps(selectionKey.interestOps() & (-5));
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Selector d() {
        return this.f3778a;
    }
}
