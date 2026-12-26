package com.google.android.play.core.review;

import com.google.android.play.core.tasks.j;

/* loaded from: classes2.dex */
final class e extends j {
    /* JADX INFO: Access modifiers changed from: package-private */
    public e() {
        super("Play Store app is either not installed or not the official version");
    }

    @Override // com.google.android.play.core.tasks.j
    public final int getErrorCode() {
        return -1;
    }
}
