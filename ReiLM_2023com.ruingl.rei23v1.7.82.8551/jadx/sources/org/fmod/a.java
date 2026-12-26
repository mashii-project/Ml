package org.fmod;

import android.media.AudioRecord;
import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final FMODAudioDevice f4195a;

    /* renamed from: b, reason: collision with root package name */
    private final ByteBuffer f4196b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4197c;
    private final int d;
    private final int e = 2;
    private volatile Thread f;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f4198g;
    private AudioRecord h;
    private boolean i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(FMODAudioDevice fMODAudioDevice, int i, int i2) {
        this.f4195a = fMODAudioDevice;
        this.f4197c = i;
        this.d = i2;
        this.f4196b = ByteBuffer.allocateDirect(AudioRecord.getMinBufferSize(i, i2, 2));
    }

    private void d() {
        AudioRecord audioRecord = this.h;
        if (audioRecord != null) {
            if (audioRecord.getState() == 1) {
                this.h.stop();
            }
            this.h.release();
            this.h = null;
        }
        this.f4196b.position(0);
        this.i = false;
    }

    public final int a() {
        return this.f4196b.capacity();
    }

    public final void b() {
        if (this.f != null) {
            c();
        }
        this.f4198g = true;
        this.f = new Thread(this);
        this.f.start();
    }

    public final void c() {
        while (this.f != null) {
            this.f4198g = false;
            try {
                this.f.join();
                this.f = null;
            } catch (InterruptedException unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 3;
        while (this.f4198g) {
            if (!this.i && i > 0) {
                d();
                AudioRecord audioRecord = new AudioRecord(1, this.f4197c, this.d, this.e, this.f4196b.capacity());
                this.h = audioRecord;
                boolean z = audioRecord.getState() == 1;
                this.i = z;
                if (z) {
                    this.f4196b.position(0);
                    this.h.startRecording();
                    i = 3;
                } else {
                    Log.e("FMOD", "AudioRecord failed to initialize (status " + this.h.getState() + ")");
                    i += -1;
                    d();
                }
            }
            if (this.i && this.h.getRecordingState() == 3) {
                AudioRecord audioRecord2 = this.h;
                ByteBuffer byteBuffer = this.f4196b;
                this.f4195a.fmodProcessMicData(this.f4196b, audioRecord2.read(byteBuffer, byteBuffer.capacity()));
                this.f4196b.position(0);
            }
        }
        d();
    }
}
