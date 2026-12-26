package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class da implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    static final FilenameFilter f3135a = new da();

    private da() {
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        boolean matches;
        matches = db.f3136a.matcher(str).matches();
        return matches;
    }
}
