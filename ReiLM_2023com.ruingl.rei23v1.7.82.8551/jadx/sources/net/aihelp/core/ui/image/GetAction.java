package net.aihelp.core.ui.image;

import android.graphics.Bitmap;
import net.aihelp.core.ui.image.Picasso;

/* loaded from: classes3.dex */
class GetAction extends Action<Void> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // net.aihelp.core.ui.image.Action
    public void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
    }

    @Override // net.aihelp.core.ui.image.Action
    public void error(Exception exc) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GetAction(Picasso picasso, Request request, int i, int i2, Object obj, String str) {
        super(picasso, null, request, i, i2, 0, null, str, obj, false);
    }
}
