package a.g.g.g.g.r;

import a.g.g.g.g.g;

/* loaded from: classes.dex */
public class g extends a.r.g.e.g {
    @Override // a.r.g.e.g
    public void g(int level) {
        char c2 = (level < 1 || level > 4) ? (level < 5 || level > 7) ? (char) 0 : (char) 2 : (char) 1;
        if (c2 == 0) {
            g.C0006g.f94g.notifyFrequency(0);
        } else if (c2 == 1) {
            g.C0006g.f94g.notifyFrequency(1);
        } else {
            if (c2 != 2) {
                return;
            }
            g.C0006g.f94g.notifyFrequency(2);
        }
    }
}
