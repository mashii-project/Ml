package com.RenderHeads.AVProVideo;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bytedance.librarian.c;
import com.google.android.exoplayer2.upstream.AssetDataSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class AVPro_AssetDataSource implements DataSource {
    private long bytesRemaining;
    private InputStream inputStream;
    private final AssetManager m_AssetManager;
    private long m_FileOffset;
    private boolean opened;
    private Uri uri;

    public void addTransferListener(TransferListener transferListener) {
    }

    public AVPro_AssetDataSource(long j, Context context) {
        this.m_AssetManager = context.getAssets();
        this.m_FileOffset = j;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        this.uri = null;
        try {
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                inputStream.close();
            }
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
            }
        } catch (IOException unused) {
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
            }
        } catch (Throwable th) {
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws AssetDataSource.AssetDataSourceException {
        long j;
        try {
            Uri uri = dataSpec.uri;
            this.uri = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith(c.a.SEPARATOR)) {
                path = path.substring(1);
            }
            this.inputStream = this.m_AssetManager.open(path, 1);
            j = dataSpec.position + this.m_FileOffset;
        } catch (IOException unused) {
        }
        if (this.inputStream.skip(j) < j) {
            throw new EOFException();
        }
        if (dataSpec.length != -1) {
            this.bytesRemaining = dataSpec.length;
        } else {
            long available = this.inputStream.available();
            this.bytesRemaining = available;
            if (available == 2147483647L) {
                this.bytesRemaining = -1L;
            }
        }
        this.opened = true;
        return this.bytesRemaining;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read;
        if (i2 == 0) {
            return 0;
        }
        long j = this.bytesRemaining;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException unused) {
                read = -1;
            }
        }
        read = this.inputStream.read(bArr, i, i2);
        if (read == -1) {
            if (this.bytesRemaining == -1) {
                return -1;
            }
            throw new EOFException();
        }
        long j2 = this.bytesRemaining;
        if (j2 != -1) {
            this.bytesRemaining = j2 - read;
        }
        return read;
    }
}
