package tt.g.p.f.n;

/* loaded from: classes3.dex */
public class n0 {
    public static String a(String str) {
        byte length = (byte) str.length();
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ length);
        }
        return new String(bytes, 0, bytes.length);
    }
}
