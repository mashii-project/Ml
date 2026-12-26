package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class co {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3099a = new com.google.android.play.core.internal.ag("MergeSliceTaskHandler");

    /* renamed from: b, reason: collision with root package name */
    private final au f3100b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public co(au auVar) {
        this.f3100b = auVar;
    }

    private static void b(File file, File file2) {
        if (!file.isDirectory()) {
            if (file2.exists()) {
                String valueOf = String.valueOf(file2);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51);
                sb.append("File clashing with existing file from other slice: ");
                sb.append(valueOf);
                throw new bk(sb.toString());
            }
            if (file.renameTo(file2)) {
                return;
            }
            String valueOf2 = String.valueOf(file);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 21);
            sb2.append("Unable to move file: ");
            sb2.append(valueOf2);
            throw new bk(sb2.toString());
        }
        file2.mkdirs();
        for (File file3 : file.listFiles()) {
            b(file3, new File(file2, file3.getName()));
        }
        if (file.delete()) {
            return;
        }
        String valueOf3 = String.valueOf(file);
        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 28);
        sb3.append("Unable to delete directory: ");
        sb3.append(valueOf3);
        throw new bk(sb3.toString());
    }

    public final void a(cn cnVar) {
        File i = this.f3100b.i(cnVar.k, cnVar.f3096a, cnVar.f3097b, cnVar.f3098c);
        if (!i.exists()) {
            throw new bk(String.format("Cannot find verified files for slice %s.", cnVar.f3098c), cnVar.j);
        }
        File j = this.f3100b.j(cnVar.k, cnVar.f3096a, cnVar.f3097b);
        if (!j.exists()) {
            j.mkdirs();
        }
        b(i, j);
        try {
            this.f3100b.l(cnVar.k, cnVar.f3096a, cnVar.f3097b, this.f3100b.k(cnVar.k, cnVar.f3096a, cnVar.f3097b) + 1);
        } catch (IOException e) {
            f3099a.b("Writing merge checkpoint failed with %s.", e.getMessage());
            throw new bk("Writing merge checkpoint failed.", e, cnVar.j);
        }
    }
}
