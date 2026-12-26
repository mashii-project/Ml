package org.fmod;

import android.media.AudioTrack;
import android.util.Log;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class FMODAudioDevice implements Runnable {
    private static int h = 0;
    private static int i = 1;
    private static int j = 2;
    private static int k = 3;

    /* renamed from: a, reason: collision with root package name */
    private volatile Thread f4191a = null;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f4192b = false;

    /* renamed from: c, reason: collision with root package name */
    private AudioTrack f4193c = null;
    private boolean d = false;
    private ByteBuffer e = null;
    private byte[] f = null;

    /* renamed from: g, reason: collision with root package name */
    private volatile a f4194g;

    private native int fmodGetInfo(int i2);

    private native int fmodProcess(ByteBuffer byteBuffer);

    private void releaseAudioTrack() {
        AudioTrack audioTrack = this.f4193c;
        if (audioTrack != null) {
            if (audioTrack.getState() == 1) {
                this.f4193c.stop();
            }
            this.f4193c.release();
            this.f4193c = null;
        }
        this.e = null;
        this.f = null;
        this.d = false;
    }

    public synchronized void close() {
        stop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public native int fmodProcessMicData(ByteBuffer byteBuffer, int i2);

    public boolean isRunning() {
        return this.f4191a != null && this.f4191a.isAlive();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i2 = 3;
        while (this.f4192b) {
            if (!this.d && i2 > 0) {
                releaseAudioTrack();
                int fmodGetInfo = fmodGetInfo(h);
                int round = Math.round(AudioTrack.getMinBufferSize(fmodGetInfo, 3, 2) * 1.1f) & (-4);
                int fmodGetInfo2 = fmodGetInfo(i);
                int fmodGetInfo3 = fmodGetInfo(j) * fmodGetInfo2 * 4;
                AudioTrack audioTrack = new AudioTrack(3, fmodGetInfo, 3, 2, fmodGetInfo3 > round ? fmodGetInfo3 : round, 1);
                this.f4193c = audioTrack;
                boolean z = audioTrack.getState() == 1;
                this.d = z;
                if (z) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fmodGetInfo2 * 2 * 2);
                    this.e = allocateDirect;
                    this.f = new byte[allocateDirect.capacity()];
                    this.f4193c.play();
                    i2 = 3;
                } else {
                    Log.e("FMOD", "AudioTrack failed to initialize (status " + this.f4193c.getState() + ")");
                    releaseAudioTrack();
                    i2 += -1;
                }
            }
            if (this.d) {
                if (fmodGetInfo(k) == 1) {
                    fmodProcess(this.e);
                    ByteBuffer byteBuffer = this.e;
                    byteBuffer.get(this.f, 0, byteBuffer.capacity());
                    this.f4193c.write(this.f, 0, this.e.capacity());
                    this.e.position(0);
                } else {
                    releaseAudioTrack();
                }
            }
        }
        releaseAudioTrack();
    }

    public synchronized void start() {
        if (this.f4191a != null) {
            stop();
        }
        this.f4191a = new Thread(this, "FMODAudioDevice");
        this.f4191a.setPriority(10);
        this.f4192b = true;
        this.f4191a.start();
        if (this.f4194g != null) {
            this.f4194g.b();
        }
    }

    public synchronized int startAudioRecord(int i2, int i3, int i4) {
        if (this.f4194g == null) {
            this.f4194g = new a(this, i2, i3);
            this.f4194g.b();
        }
        return this.f4194g.a();
    }

    public synchronized void stop() {
        while (this.f4191a != null) {
            this.f4192b = false;
            try {
                this.f4191a.join();
                this.f4191a = null;
            } catch (InterruptedException unused) {
            }
        }
        if (this.f4194g != null) {
            this.f4194g.c();
        }
    }

    public synchronized void stopAudioRecord() {
        if (this.f4194g != null) {
            this.f4194g.c();
            this.f4194g = null;
        }
    }
}
