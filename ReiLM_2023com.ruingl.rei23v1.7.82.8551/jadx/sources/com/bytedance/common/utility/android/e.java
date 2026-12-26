package com.bytedance.common.utility.android;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.common.utility.Logger;

/* compiled from: ShakeDetector.java */
/* loaded from: classes.dex */
public class e implements SensorEventListener {
    public static final boolean ENABLE_SHAKER = false;

    /* renamed from: g, reason: collision with root package name */
    private static final float f1690g = 2.0f;
    private static final int h = 100;
    private static final int i = 500;
    private static final int j = 800;
    private static final int k = 1000;
    private static final int l = 3;
    private static final int m = 1500;
    private static final int q = 10;

    /* renamed from: a, reason: collision with root package name */
    b f1691a;

    /* renamed from: b, reason: collision with root package name */
    SensorManager f1692b;

    /* renamed from: c, reason: collision with root package name */
    Sensor f1693c;
    private float d;
    private float e;
    private float f;
    private long n;
    private long o;
    private a p;

    /* compiled from: ShakeDetector.java */
    /* loaded from: classes.dex */
    public interface a {
        void onShake();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public e(Context context, a aVar) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor != null && sensorEvent.sensor.getType() == 1) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.o < 1500) {
                return;
            }
            long j2 = currentTimeMillis - this.n;
            if (j2 > 100) {
                this.n = currentTimeMillis;
                float f = sensorEvent.values[0];
                float f2 = sensorEvent.values[1];
                float f3 = sensorEvent.values[2];
                this.f = this.e;
                float sqrt = (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
                this.e = sqrt;
                this.d = (this.d * 0.9f) + (sqrt - this.f);
                Logger.d("Shaker", j2 + " " + this.d + " " + f + " " + f2 + " " + f3);
                this.f1691a.a(this.d, currentTimeMillis);
                if (Math.abs(this.d) <= f1690g || !this.f1691a.a(currentTimeMillis)) {
                    return;
                }
                this.f1691a.a();
                this.o = currentTimeMillis;
                a aVar = this.p;
                if (aVar != null) {
                    aVar.onShake();
                }
            }
        }
    }

    /* compiled from: ShakeDetector.java */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        int f1694a = 0;

        /* renamed from: b, reason: collision with root package name */
        final float[] f1695b;

        /* renamed from: c, reason: collision with root package name */
        final long[] f1696c;
        int d;

        b(int i) {
            this.d = i;
            this.f1695b = new float[i];
            this.f1696c = new long[i];
        }

        void a() {
            this.f1694a = 0;
            for (int i = 0; i < this.d; i++) {
                this.f1696c[i] = 0;
            }
        }

        void a(float f, long j) {
            float[] fArr = this.f1695b;
            int i = this.f1694a;
            fArr[i] = f;
            this.f1696c[i] = j;
            this.f1694a = (i + 1) % this.d;
        }

        boolean a(long j) {
            int i = this.f1694a;
            long j2 = 0;
            long j3 = 0;
            int i2 = 0;
            int i3 = 0;
            boolean z = true;
            while (true) {
                int i4 = this.d;
                if (i2 >= i4) {
                    return false;
                }
                i--;
                if (i < 0) {
                    i = i4 - 1;
                }
                long j4 = this.f1696c[i];
                if (j4 <= 0 || j - j4 > 1000) {
                    return false;
                }
                if (j2 > 0 && j2 - j4 > 800) {
                    return false;
                }
                if (j3 > 0 && j3 - j4 > 500) {
                    return false;
                }
                float f = this.f1695b[i];
                if (Math.abs(f) >= e.f1690g) {
                    boolean z2 = f > 0.0f;
                    if (i3 == 0 || z2 != z) {
                        i3++;
                        z = z2;
                        j2 = j4;
                    }
                    if (i3 >= 3) {
                        return true;
                    }
                    j3 = j4;
                }
                i2++;
            }
        }
    }
}
