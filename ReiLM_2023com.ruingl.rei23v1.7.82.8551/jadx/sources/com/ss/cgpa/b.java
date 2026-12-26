package com.ss.cgpa;

import android.util.Log;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.security.MessageDigest;
import java.util.zip.CRC32;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class b {
    private static String j = a.class.getName();

    /* renamed from: a, reason: collision with root package name */
    private String f3781a = a("c6ccd8");

    /* renamed from: b, reason: collision with root package name */
    private String f3782b = a("c6ccd8a6cacac9a6d7d2d8caaac9fafdf3f0f5fe");

    /* renamed from: c, reason: collision with root package name */
    private SecretKeySpec f3783c = null;
    private String d = a("c3ccd8");
    private String e = a("c3ccd8a6cacac9a6d7d2d8caaac9fafdf3f0f5fe");
    private SecretKey f = null;

    /* renamed from: g, reason: collision with root package name */
    private String f3784g = a("a2b9b3d1");
    private String h = a("d4c1caa4bdbcbd");
    private String i = b.class.getName();

    /* loaded from: classes3.dex */
    static class a {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.cgpa.b$b, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C0138b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3785a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3786b;

        static {
            int[] iArr = new int[d.values().length];
            f3786b = iArr;
            try {
                iArr[d.DES56.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3786b[d.DES64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[c.values().length];
            f3785a = iArr2;
            try {
                iArr2[c.AES128.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3785a[c.AES192.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3785a[c.AES256.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public enum c {
        AES128(128),
        AES192(PsExtractor.AUDIO_STREAM),
        AES256(256);

        c(int i) {
        }
    }

    /* loaded from: classes3.dex */
    public enum d {
        DES56(56),
        DES64(64);

        d(int i) {
        }
    }

    public static String a(String str) {
        try {
            return new String(a(tt.g.p.f.n.b.a(str)));
        } catch (Exception e) {
            Log.e(j, e.toString());
            return null;
        }
    }

    private static byte[] a() {
        byte[] bArr = new byte[16];
        for (int i = TsExtractor.TS_STREAM_TYPE_E_AC3; i < 151; i++) {
            bArr[i - 135] = (byte) i;
        }
        return bArr;
    }

    private byte[] a(c cVar, byte[] bArr) {
        StringBuilder sb;
        String c2;
        String sb2;
        int i = C0138b.f3785a[cVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                if (32 == bArr.length) {
                    return bArr;
                }
                sb2 = d(bArr);
                return sb2.getBytes();
            }
            if (24 == bArr.length) {
                return bArr;
            }
            sb = new StringBuilder();
            sb.append(c(bArr));
            sb.append(c(d(bArr).getBytes()));
            c2 = c(e(bArr).getBytes());
        } else {
            if (16 == bArr.length) {
                return bArr;
            }
            sb = new StringBuilder();
            sb.append(c(bArr));
            c2 = c(d(bArr).getBytes());
        }
        sb.append(c2);
        sb2 = sb.toString();
        return sb2.getBytes();
    }

    private byte[] a(d dVar, byte[] bArr) {
        String c2;
        int i = C0138b.f3786b[dVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            if (bArr.length % 8 <= 0) {
                return bArr;
            }
            c2 = d(bArr);
        } else {
            if (8 == bArr.length) {
                return bArr;
            }
            c2 = c(bArr);
        }
        return c2.getBytes();
    }

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        byte[] a2 = a();
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) ((bArr[i] ^ a2[i % a2.length]) ^ (i & 255));
        }
        return bArr2;
    }

    public byte[] a(byte[] bArr, c cVar, byte[] bArr2) {
        return b(bArr, new SecretKeySpec(a(cVar, bArr2), this.f3781a));
    }

    public byte[] a(byte[] bArr, SecretKeySpec secretKeySpec) {
        try {
            Cipher cipher = Cipher.getInstance(this.f3782b);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Log.e(this.i, e.toString());
            return null;
        }
    }

    public String b(String str) {
        return tt.g.p.f.n.c.c(str);
    }

    public void b(c cVar, byte[] bArr) {
        this.f3783c = new SecretKeySpec(a(cVar, bArr), this.f3781a);
    }

    public void b(d dVar, byte[] bArr) {
        try {
            this.f = SecretKeyFactory.getInstance(this.d).generateSecret(new DESKeySpec(a(dVar, bArr)));
        } catch (Exception e) {
            Log.e(this.i, e.toString());
        }
    }

    public byte[] b(byte[] bArr) {
        return a(bArr, this.f3783c);
    }

    public byte[] b(byte[] bArr, SecretKeySpec secretKeySpec) {
        try {
            Cipher cipher = Cipher.getInstance(this.f3782b);
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Log.e(this.i, e.toString());
            return null;
        }
    }

    public String c(byte[] bArr) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        return String.format(this.f3784g, Long.valueOf(crc32.getValue()));
    }

    public String d(byte[] bArr) {
        return tt.g.p.f.n.c.b(bArr);
    }

    public String e(byte[] bArr) {
        return tt.g.p.f.n.c.d(bArr);
    }

    public String f(byte[] bArr) {
        try {
            return tt.g.p.f.n.b.b(MessageDigest.getInstance(this.h).digest(bArr));
        } catch (Exception e) {
            Log.e(this.i, e.toString());
            return null;
        }
    }

    public byte[] g(byte[] bArr) {
        return b(bArr, this.f3783c);
    }

    public byte[] h(byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance(this.e);
            cipher.init(1, this.f);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Log.e(this.i, e.toString());
            return null;
        }
    }
}
