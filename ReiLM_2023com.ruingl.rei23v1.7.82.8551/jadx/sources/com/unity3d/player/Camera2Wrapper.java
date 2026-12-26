package com.unity3d.player;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;

/* loaded from: classes3.dex */
public class Camera2Wrapper implements d {

    /* renamed from: a, reason: collision with root package name */
    private Context f3833a;

    /* renamed from: b, reason: collision with root package name */
    private b f3834b = null;

    /* renamed from: c, reason: collision with root package name */
    private final int f3835c = 100;

    public Camera2Wrapper(Context context) {
        this.f3833a = context;
        initCamera2Jni();
    }

    private static int a(float f) {
        return (int) Math.min(Math.max((f * 2000.0f) - 1000.0f, -900.0f), 900.0f);
    }

    private final native void deinitCamera2Jni();

    private final native void initCamera2Jni();

    private final native void nativeFrameReady(Object obj, Object obj2, Object obj3, int i, int i2, int i3);

    private final native void nativeSurfaceTextureReady(Object obj);

    public final void a() {
        deinitCamera2Jni();
        closeCamera2();
    }

    @Override // com.unity3d.player.d
    public final void a(Object obj) {
        nativeSurfaceTextureReady(obj);
    }

    @Override // com.unity3d.player.d
    public final void a(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        nativeFrameReady(obj, obj2, obj3, i, i2, i3);
    }

    protected void closeCamera2() {
        b bVar = this.f3834b;
        if (bVar != null) {
            bVar.b();
        }
        this.f3834b = null;
    }

    protected int getCamera2Count() {
        if (k.f3961a) {
            return b.a(this.f3833a);
        }
        return 0;
    }

    protected int[] getCamera2Resolutions(int i) {
        if (k.f3961a) {
            return b.d(this.f3833a, i);
        }
        return null;
    }

    protected int getCamera2SensorOrientation(int i) {
        if (k.f3961a) {
            return b.a(this.f3833a, i);
        }
        return 0;
    }

    protected Object getCameraFocusArea(float f, float f2) {
        int a2 = a(f);
        int a3 = a(1.0f - f2);
        return new Camera.Area(new Rect(a2 - 100, a3 - 100, a2 + 100, a3 + 100), 1000);
    }

    protected Rect getFrameSizeCamera2() {
        b bVar = this.f3834b;
        return bVar != null ? bVar.a() : new Rect();
    }

    protected boolean initializeCamera2(int i, int i2, int i3, int i4, int i5) {
        if (!k.f3961a || this.f3834b != null || UnityPlayer.currentActivity == null) {
            return false;
        }
        b bVar = new b(this);
        this.f3834b = bVar;
        return bVar.a(this.f3833a, i, i2, i3, i4, i5);
    }

    protected boolean isCamera2AutoFocusPointSupported(int i) {
        if (k.f3961a) {
            return b.c(this.f3833a, i);
        }
        return false;
    }

    protected boolean isCamera2FrontFacing(int i) {
        if (k.f3961a) {
            return b.b(this.f3833a, i);
        }
        return false;
    }

    protected void pauseCamera2() {
        b bVar = this.f3834b;
        if (bVar != null) {
            bVar.d();
        }
    }

    protected boolean setAutoFocusPoint(float f, float f2) {
        b bVar;
        if (!k.f3961a || (bVar = this.f3834b) == null) {
            return false;
        }
        return bVar.a(f, f2);
    }

    protected void startCamera2() {
        b bVar = this.f3834b;
        if (bVar != null) {
            bVar.c();
        }
    }

    protected void stopCamera2() {
        b bVar = this.f3834b;
        if (bVar != null) {
            bVar.e();
        }
    }
}
