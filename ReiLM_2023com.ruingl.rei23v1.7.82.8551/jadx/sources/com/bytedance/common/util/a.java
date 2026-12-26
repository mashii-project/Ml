package com.bytedance.common.util;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.os.Build;

/* compiled from: GingerBreadV10Compat.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    static final C0068a f1667a;

    /* compiled from: GingerBreadV10Compat.java */
    /* renamed from: com.bytedance.common.util.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0068a {
        C0068a() {
        }

        public Bitmap createVideoThumbnail(String str, int i, int i2) {
            return ThumbnailUtils.createVideoThumbnail(str, i);
        }

        public Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
            return ThumbnailUtils.createVideoThumbnail(str, i);
        }
    }

    /* compiled from: GingerBreadV10Compat.java */
    /* loaded from: classes.dex */
    static class b extends C0068a {
        b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[RETURN] */
        @Override // com.bytedance.common.util.a.C0068a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Bitmap createVideoThumbnail(String str, int i, int i2) {
            Bitmap bitmap;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    bitmap = mediaMetadataRetriever.getFrameAtTime(-1L);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (RuntimeException unused) {
                    }
                } catch (RuntimeException unused2) {
                    bitmap = null;
                    if (bitmap == null) {
                    }
                }
            } catch (IllegalArgumentException | RuntimeException unused3) {
                mediaMetadataRetriever.release();
                bitmap = null;
                if (bitmap == null) {
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (RuntimeException unused4) {
                }
                throw th;
            }
            if (bitmap == null) {
                return null;
            }
            return bitmap;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
        @Override // com.bytedance.common.util.a.C0068a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
            Bitmap bitmap;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    bitmap = mediaMetadataRetriever.getFrameAtTime(-1L);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (RuntimeException unused) {
                    }
                } catch (RuntimeException unused2) {
                    bitmap = null;
                    if (bitmap == null) {
                    }
                }
            } catch (IllegalArgumentException | RuntimeException unused3) {
                mediaMetadataRetriever.release();
                bitmap = null;
                if (bitmap == null) {
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (RuntimeException unused4) {
                }
                throw th;
            }
            if (bitmap == null) {
                return null;
            }
            return Bitmap.createScaledBitmap(bitmap, i2, i3, true);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 10) {
            f1667a = new b();
        } else {
            f1667a = new C0068a();
        }
    }

    public static Bitmap createVideoThumbnail(String str, int i, int i2) {
        return f1667a.createVideoThumbnail(str, i, i2);
    }

    public static Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
        return f1667a.createVideoThumbnail(str, i, i2, i3);
    }
}
