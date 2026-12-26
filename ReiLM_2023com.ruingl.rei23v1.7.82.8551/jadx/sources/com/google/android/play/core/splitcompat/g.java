package com.google.android.play.core.splitcompat;

import android.util.Log;
import com.google.android.play.core.internal.bz;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f3303a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f3304b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ZipFile f3305c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(Set set, q qVar, ZipFile zipFile) {
        this.f3303a = set;
        this.f3304b = qVar;
        this.f3305c = zipFile;
    }

    @Override // com.google.android.play.core.splitcompat.i
    public final void a(j jVar, File file, boolean z) throws IOException {
        this.f3303a.add(file);
        if (z) {
            return;
        }
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", this.f3304b.b(), jVar.f3306a, this.f3304b.a().getAbsolutePath(), jVar.f3307b.getName(), file.getAbsolutePath()));
        ZipFile zipFile = this.f3305c;
        ZipEntry zipEntry = jVar.f3307b;
        int i = k.f3308a;
        byte[] bArr = new byte[4096];
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            }
            fileOutputStream.close();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    bz.a(th, th2);
                }
            }
            throw th;
        }
    }
}
