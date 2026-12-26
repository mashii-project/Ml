package com.google.android.play.core.internal;

import android.util.Log;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class be implements ay {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f3235a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public be() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public be(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public be(char[] cArr) {
    }

    @Override // com.google.android.play.core.internal.ay
    public final boolean a(Object obj, File file, File file2) {
        int i = this.f3235a;
        if (i != 0) {
            if (i != 1) {
                return true;
            }
            return new File((String) bh.g(obj.getClass(), String.class, File.class, file, File.class, file2)).exists();
        }
        try {
            return !((Boolean) bh.f(Class.forName("dalvik.system.DexFile"), Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
            return false;
        }
    }
}
