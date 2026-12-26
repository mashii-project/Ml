package a.m.g.g.g.a;

/* loaded from: classes.dex */
public final class m implements t {

    /* renamed from: g, reason: collision with root package name */
    public static m f122g;

    public static synchronized m g() {
        m mVar;
        synchronized (m.class) {
            if (f122g == null) {
                f122g = new m();
            }
            mVar = f122g;
        }
        return mVar;
    }

    @Override // a.m.g.g.g.a.t
    public final String g(String str, String str2) {
        return str2;
    }
}
