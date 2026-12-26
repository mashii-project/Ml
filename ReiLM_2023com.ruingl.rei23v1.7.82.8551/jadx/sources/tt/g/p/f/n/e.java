package tt.g.p.f.n;

/* loaded from: classes3.dex */
public class e extends Thread {

    /* renamed from: a, reason: collision with root package name */
    g f4259a;

    /* renamed from: b, reason: collision with root package name */
    f f4260b;

    public e(g gVar, f fVar) {
        this.f4259a = gVar;
        this.f4260b = fVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            this.f4259a.f();
            this.f4260b.a(this.f4259a.c());
        } catch (Exception e) {
            this.f4260b.a(e);
        }
    }
}
