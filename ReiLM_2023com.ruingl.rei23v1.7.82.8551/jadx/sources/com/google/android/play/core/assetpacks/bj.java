package com.google.android.play.core.assetpacks;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bj {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3020a = new com.google.android.play.core.internal.ag("ExtractChunkTaskHandler");

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f3021b = new byte[8192];

    /* renamed from: c, reason: collision with root package name */
    private final au f3022c;
    private final com.google.android.play.core.internal.ca<t> d;
    private final com.google.android.play.core.internal.ca<ar> e;
    private final bo f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bj(au auVar, com.google.android.play.core.internal.ca<t> caVar, com.google.android.play.core.internal.ca<ar> caVar2, bo boVar) {
        this.f3022c = auVar;
        this.d = caVar;
        this.e = caVar2;
        this.f = boVar;
    }

    private final File b(bi biVar) {
        File h = this.f3022c.h(biVar.k, biVar.f3016a, biVar.f3017b, biVar.f3018c);
        if (!h.exists()) {
            h.mkdirs();
        }
        return h;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:1|(1:3)|4|5|6|(1:8)(2:124|125)|9|10|(2:12|(12:14|(1:(1:(2:18|(2:84|85))(2:86|87))(2:88|(10:90|(6:22|(4:23|(2:27|(1:36)(4:31|(1:33)|34|35))|37|(1:39)(1:64))|42|(1:44)|45|(2:47|(1:49)(2:50|(1:52)(3:53|(2:55|(1:57)(2:59|60))(1:62)|58))))|65|66|(2:78|79)|68|69|70|71|(2:73|74)(1:75))(2:91|92)))(2:93|(4:95|(4:96|(1:98)|99|(1:102)(1:108))|105|(1:107))(2:109|110))|20|(0)|65|66|(0)|68|69|70|71|(0)(0))(2:111|112))|113|(0)|65|66|(0)|68|69|70|71|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02ec, code lost:
    
        com.google.android.play.core.assetpacks.bj.f3020a.e("Could not close file for chunk %s of slice %s of pack %s.", java.lang.Integer.valueOf(r23.e), r23.f3018c, r23.k);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x017c A[Catch: all -> 0x032e, TryCatch #3 {all -> 0x032e, blocks: (B:10:0x003f, B:12:0x0045, B:14:0x0053, B:18:0x005d, B:22:0x017c, B:23:0x0185, B:25:0x018f, B:27:0x0195, B:29:0x019b, B:31:0x01a1, B:33:0x01c5, B:35:0x01d1, B:36:0x01d5, B:37:0x01dc, B:39:0x01e2, B:42:0x01e8, B:44:0x01ee, B:45:0x01fe, B:47:0x0204, B:49:0x020a, B:50:0x021d, B:52:0x0223, B:53:0x0232, B:55:0x0238, B:58:0x0279, B:59:0x0260, B:60:0x0267, B:62:0x0268, B:84:0x0077, B:85:0x0080, B:86:0x0081, B:87:0x009a, B:88:0x009b, B:90:0x00c2, B:91:0x00ce, B:92:0x00d7, B:93:0x00d8, B:95:0x00f6, B:96:0x0108, B:98:0x011b, B:99:0x0120, B:105:0x012f, B:107:0x0138, B:109:0x014f, B:110:0x0158, B:111:0x0159, B:112:0x0178), top: B:9:0x003f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0290 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(bi biVar) {
        InputStream inputStream;
        de a2;
        File j;
        long length;
        int min;
        int max;
        long j2;
        cz czVar = new cz(this.f3022c, biVar.k, biVar.f3016a, biVar.f3017b, biVar.f3018c);
        File o = this.f3022c.o(biVar.k, biVar.f3016a, biVar.f3017b, biVar.f3018c);
        if (!o.exists()) {
            o.mkdirs();
        }
        try {
            InputStream inputStream2 = biVar.i;
            InputStream gZIPInputStream = biVar.d != 1 ? inputStream2 : new GZIPInputStream(inputStream2, 8192);
            try {
                if (biVar.e > 0) {
                    cy e = czVar.e();
                    int e2 = e.e();
                    int i = biVar.e;
                    if (e2 != i - 1) {
                        throw new bk(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i), Integer.valueOf(e.e())), biVar.j);
                    }
                    int a3 = e.a();
                    if (a3 == 1) {
                        f3020a.a("Resuming zip entry from last chunk during file %s.", e.b());
                        File file = new File(e.b());
                        if (!file.exists()) {
                            throw new bk("Partial file specified in checkpoint does not exist. Corrupt directory.", biVar.j);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.seek(e.c());
                        long d = e.d();
                        while (true) {
                            min = (int) Math.min(d, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                            max = Math.max(gZIPInputStream.read(this.f3021b, 0, min), 0);
                            if (max > 0) {
                                randomAccessFile.write(this.f3021b, 0, max);
                            }
                            j2 = d - max;
                            if (j2 <= 0 || max <= 0) {
                                break;
                            } else {
                                d = j2;
                            }
                        }
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (max != min) {
                            f3020a.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            czVar.a(file.getCanonicalPath(), length2, j2, biVar.e);
                        }
                    } else {
                        if (a3 == 2) {
                            f3020a.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                            File n = this.f3022c.n(biVar.k, biVar.f3016a, biVar.f3017b, biVar.f3018c);
                            if (!n.exists()) {
                                throw new bk("Checkpoint extension file not found.", biVar.j);
                            }
                            inputStream = new SequenceInputStream(new FileInputStream(n), gZIPInputStream);
                            if (inputStream != null) {
                                bd bdVar = new bd(inputStream);
                                File b2 = b(biVar);
                                do {
                                    a2 = bdVar.a();
                                    if (!a2.g() && !bdVar.c()) {
                                        if (!a2.c() || a2.b()) {
                                            czVar.h(a2.i(), bdVar);
                                        } else {
                                            czVar.g(a2.i());
                                            File file2 = new File(b2, a2.d());
                                            file2.getParentFile().mkdirs();
                                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                            int read = bdVar.read(this.f3021b);
                                            while (read > 0) {
                                                fileOutputStream.write(this.f3021b, 0, read);
                                                read = bdVar.read(this.f3021b);
                                            }
                                            fileOutputStream.close();
                                        }
                                    }
                                    if (bdVar.b()) {
                                        break;
                                    }
                                } while (!bdVar.c());
                                if (bdVar.c()) {
                                    f3020a.a("Writing central directory metadata.", new Object[0]);
                                    czVar.h(a2.i(), inputStream);
                                }
                                if (!biVar.a()) {
                                    if (a2.g()) {
                                        f3020a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                        czVar.b(a2.i(), biVar.e);
                                    } else if (bdVar.c()) {
                                        f3020a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                        czVar.c(biVar.e);
                                    } else {
                                        if (a2.f() == 0) {
                                            f3020a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                            j = new File(b(biVar), a2.d());
                                            length = a2.e() - bdVar.d();
                                            if (j.length() != length) {
                                                throw new bk("Partial file is of unexpected size.");
                                            }
                                        } else {
                                            f3020a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                            j = czVar.j();
                                            length = j.length();
                                        }
                                        czVar.a(j.getCanonicalPath(), length, bdVar.d(), biVar.e);
                                    }
                                }
                            }
                            gZIPInputStream.close();
                            if (biVar.a()) {
                                try {
                                    czVar.d(biVar.e);
                                } catch (IOException e3) {
                                    f3020a.b("Writing extraction finished checkpoint failed with %s.", e3.getMessage());
                                    throw new bk("Writing extraction finished checkpoint failed.", e3, biVar.j);
                                }
                            }
                            f3020a.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(biVar.e), biVar.f3018c, biVar.k, Integer.valueOf(biVar.j));
                            this.d.a().e(biVar.j, biVar.k, biVar.f3018c, biVar.e);
                            biVar.i.close();
                            if (biVar.h == 3) {
                                ar a4 = this.e.a();
                                String str = biVar.k;
                                long j3 = biVar.f3019g;
                                a4.b(AssetPackState.c(str, 3, 0, j3, j3, this.f.c(str, biVar), 1, ""));
                                return;
                            }
                            return;
                        }
                        if (a3 != 3) {
                            throw new bk(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(e.a())), biVar.j);
                        }
                        f3020a.a("Resuming central directory from last chunk.", new Object[0]);
                        czVar.f(gZIPInputStream, e.c());
                        if (!biVar.a()) {
                            throw new bk("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", biVar.j);
                        }
                    }
                    inputStream = null;
                    if (inputStream != null) {
                    }
                    gZIPInputStream.close();
                    if (biVar.a()) {
                    }
                    f3020a.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(biVar.e), biVar.f3018c, biVar.k, Integer.valueOf(biVar.j));
                    this.d.a().e(biVar.j, biVar.k, biVar.f3018c, biVar.e);
                    biVar.i.close();
                    if (biVar.h == 3) {
                    }
                }
                inputStream = gZIPInputStream;
                if (inputStream != null) {
                }
                gZIPInputStream.close();
                if (biVar.a()) {
                }
                f3020a.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(biVar.e), biVar.f3018c, biVar.k, Integer.valueOf(biVar.j));
                this.d.a().e(biVar.j, biVar.k, biVar.f3018c, biVar.e);
                biVar.i.close();
                if (biVar.h == 3) {
                }
            } finally {
            }
        } catch (IOException e4) {
            f3020a.b("IOException during extraction %s.", e4.getMessage());
            throw new bk(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(biVar.e), biVar.f3018c, biVar.k, Integer.valueOf(biVar.j)), e4, biVar.j);
        }
    }
}
