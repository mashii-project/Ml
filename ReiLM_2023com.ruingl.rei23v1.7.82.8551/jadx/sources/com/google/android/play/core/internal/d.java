package com.google.android.play.core.internal;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    private final FileChannel f3253a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3254b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3255c;

    public d(FileChannel fileChannel, long j, long j2) {
        this.f3253a = fileChannel;
        this.f3254b = j;
        this.f3255c = j2;
    }

    @Override // com.google.android.play.core.internal.c
    public final long a() {
        return this.f3255c;
    }

    @Override // com.google.android.play.core.internal.c
    public final void b(MessageDigest[] messageDigestArr, long j, int i) throws IOException {
        MappedByteBuffer map = this.f3253a.map(FileChannel.MapMode.READ_ONLY, this.f3254b + j, i);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }
}
