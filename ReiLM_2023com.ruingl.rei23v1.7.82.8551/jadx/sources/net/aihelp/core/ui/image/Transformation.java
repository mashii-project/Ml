package net.aihelp.core.ui.image;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public interface Transformation {
    String key();

    Bitmap transform(Bitmap bitmap);
}
