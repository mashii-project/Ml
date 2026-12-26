package com.google.android.play.core.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import com.google.android.play.core.splitcompat.SplitCompat;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class at implements com.google.android.play.core.splitinstall.f {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3223a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.splitcompat.c f3224b;

    /* renamed from: c, reason: collision with root package name */
    private final av f3225c;
    private final Executor d;
    private final com.google.android.play.core.splitcompat.p e;

    public at(Context context, Executor executor, av avVar, com.google.android.play.core.splitcompat.c cVar, com.google.android.play.core.splitcompat.p pVar) {
        this.f3223a = context;
        this.f3224b = cVar;
        this.f3225c = avVar;
        this.d = executor;
        this.e = pVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void c(at atVar, com.google.android.play.core.splitinstall.d dVar) {
        try {
            if (SplitCompat.a(com.google.android.play.core.splitcompat.p.c(atVar.f3223a))) {
                Log.i("SplitCompat", "Splits installed.");
                dVar.a();
            } else {
                Log.e("SplitCompat", "Emulating splits failed.");
                dVar.c(-12);
            }
        } catch (Exception e) {
            Log.e("SplitCompat", "Error emulating splits.", e);
            dVar.c(-12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void d(at atVar, List list, com.google.android.play.core.splitinstall.d dVar) {
        Integer e = atVar.e(list);
        if (e == null) {
            return;
        }
        if (e.intValue() == 0) {
            dVar.b();
        } else {
            dVar.c(e.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0129 A[Catch: Exception -> 0x012d, TRY_LEAVE, TryCatch #4 {Exception -> 0x012d, blocks: (B:3:0x0004, B:91:0x0129, B:97:0x0126, B:102:0x0123, B:99:0x011e, B:6:0x0016, B:10:0x0024, B:11:0x002d, B:13:0x0033, B:15:0x005b, B:19:0x006e, B:22:0x007a, B:33:0x0099, B:49:0x00b0, B:52:0x00ad, B:54:0x0068, B:59:0x00b1, B:61:0x00b6, B:64:0x00c0, B:66:0x00c8, B:69:0x00d0, B:70:0x00de, B:72:0x00e2, B:74:0x00ee, B:75:0x0114, B:79:0x00f7, B:82:0x00fb, B:85:0x0102), top: B:2:0x0004, inners: #1, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Integer e(List<Intent> list) {
        FileLock fileLock;
        String str;
        File[] listFiles;
        try {
            FileChannel channel = new RandomAccessFile(this.f3224b.f(), "rw").getChannel();
            Integer num = null;
            try {
                try {
                    fileLock = channel.tryLock();
                } catch (OverlappingFileLockException unused) {
                    fileLock = null;
                }
                if (fileLock != null) {
                    int i = 0;
                    try {
                        Log.i("SplitCompat", "Copying splits.");
                        for (Intent intent : list) {
                            String stringExtra = intent.getStringExtra("split_id");
                            AssetFileDescriptor openAssetFileDescriptor = this.f3223a.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                            File b2 = this.f3224b.b(stringExtra);
                            if ((!b2.exists() || b2.length() == openAssetFileDescriptor.getLength()) && b2.exists()) {
                            }
                            if (this.f3224b.c(stringExtra).exists()) {
                                continue;
                            } else {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(openAssetFileDescriptor.createInputStream());
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(b2);
                                    try {
                                        byte[] bArr = new byte[4096];
                                        while (true) {
                                            int read = bufferedInputStream.read(bArr);
                                            if (read <= 0) {
                                                break;
                                            }
                                            fileOutputStream.write(bArr, 0, read);
                                        }
                                        fileOutputStream.close();
                                        bufferedInputStream.close();
                                    } finally {
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (Throwable th2) {
                                        bz.a(th, th2);
                                    }
                                    throw th;
                                }
                            }
                        }
                        Log.i("SplitCompat", "Splits copied.");
                        try {
                            listFiles = this.f3224b.g().listFiles();
                            try {
                            } catch (Exception e) {
                                Log.e("SplitCompat", "Error verifying splits.", e);
                            }
                        } catch (IOException e2) {
                            e = e2;
                            str = "Cannot access directory for unverified splits.";
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str = "Error copying splits.";
                    }
                    if (this.f3225c.a(listFiles)) {
                        if (this.f3225c.b(listFiles)) {
                            try {
                                File[] listFiles2 = this.f3224b.g().listFiles();
                                Arrays.sort(listFiles2);
                                int length = listFiles2.length;
                                while (true) {
                                    length--;
                                    if (length < 0) {
                                        break;
                                    }
                                    File file = listFiles2[length];
                                    file.renameTo(this.f3224b.d(file));
                                }
                                Log.i("SplitCompat", "Splits verified.");
                            } catch (IOException e4) {
                                e = e4;
                                str = "Cannot write verified split.";
                                Log.e("SplitCompat", str, e);
                                i = -13;
                                num = Integer.valueOf(i);
                                fileLock.release();
                                if (channel != null) {
                                }
                                return num;
                            }
                            num = Integer.valueOf(i);
                            fileLock.release();
                        }
                    }
                    Log.e("SplitCompat", "Split verification failed.");
                    i = -11;
                    num = Integer.valueOf(i);
                    fileLock.release();
                }
                if (channel != null) {
                    channel.close();
                }
                return num;
            } finally {
            }
        } catch (Exception e5) {
            Log.e("SplitCompat", "Error locking files.", e5);
            return -13;
        }
    }

    @Override // com.google.android.play.core.splitinstall.f
    public final void a(List<Intent> list, com.google.android.play.core.splitinstall.d dVar) {
        if (!SplitCompat.b()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.d.execute(new as(this, list, dVar));
    }
}
