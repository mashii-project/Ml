package com.unity3d.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;

/* loaded from: classes3.dex */
public final class m extends View {

    /* renamed from: a, reason: collision with root package name */
    final int f3973a;

    /* renamed from: b, reason: collision with root package name */
    final int f3974b;

    /* renamed from: c, reason: collision with root package name */
    Bitmap f3975c;
    Bitmap d;

    /* renamed from: com.unity3d.player.m$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3976a;

        static {
            int[] iArr = new int[a.a().length];
            f3976a = iArr;
            try {
                iArr[a.f3977a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3976a[a.f3978b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3976a[a.f3979c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes3.dex */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f3977a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f3978b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f3979c = 3;
        private static final /* synthetic */ int[] d = {1, 2, 3};

        public static int[] a() {
            return (int[]) d.clone();
        }
    }

    public m(Context context, int i) {
        super(context);
        this.f3973a = i;
        int identifier = getResources().getIdentifier("unity_static_splash", "drawable", getContext().getPackageName());
        this.f3974b = identifier;
        if (identifier != 0) {
            forceLayout();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f3975c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f3975c = null;
        }
        Bitmap bitmap2 = this.d;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.d = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x006a, code lost:
    
        if (r14 < r12) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f3974b == 0) {
            return;
        }
        if (this.f3975c == null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            this.f3975c = BitmapFactory.decodeResource(getResources(), this.f3974b, options);
        }
        int width = this.f3975c.getWidth();
        int height = this.f3975c.getHeight();
        int width2 = getWidth();
        int height2 = getHeight();
        if (width2 == 0 || height2 == 0) {
            return;
        }
        float f = width / height;
        float f2 = width2;
        float f3 = height2;
        boolean z2 = f2 / f3 <= f;
        int[] iArr = AnonymousClass1.f3976a;
        int i5 = this.f3973a;
        int i6 = iArr[i5 - 1];
        if (i6 != 1) {
            if (i6 == 2 || i6 == 3) {
                if ((i5 == a.f3979c) ^ z2) {
                    height = (int) (f2 / f);
                    width = width2;
                }
                width = (int) (f3 * f);
                height = height2;
            }
        } else if (width2 < width) {
            height = (int) (f2 / f);
            width = width2;
        }
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            if (bitmap.getWidth() == width && this.d.getHeight() == height) {
                return;
            }
            Bitmap bitmap2 = this.d;
            if (bitmap2 != this.f3975c) {
                bitmap2.recycle();
                this.d = null;
            }
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f3975c, width, height, true);
        this.d = createScaledBitmap;
        createScaledBitmap.setDensity(getResources().getDisplayMetrics().densityDpi);
        ColorDrawable colorDrawable = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), this.d);
        bitmapDrawable.setGravity(17);
        setBackground(new LayerDrawable(new Drawable[]{colorDrawable, bitmapDrawable}));
    }
}
