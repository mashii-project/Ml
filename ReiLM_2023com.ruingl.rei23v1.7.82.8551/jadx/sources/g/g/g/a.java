package g.g.g;

import a.r.a.g;
import android.os.Handler;
import android.util.SparseArray;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a extends g.AbstractBinderC0014g {

    /* renamed from: a, reason: collision with root package name */
    public static a f4016a;

    /* renamed from: g, reason: collision with root package name */
    public static final SparseArray<Class> f4017g;
    public final Object e = new Object();
    public boolean u = true;
    public Handler r = m.g();
    public int t = 0;
    public SparseArray<ArrayList<g.g.g.e.g>> m = new SparseArray<>();

    static {
        SparseArray<Class> sparseArray = new SparseArray<>();
        f4017g = sparseArray;
        sparseArray.put(1, a.r.g.e.g.class);
    }

    public static a r() {
        if (f4016a == null) {
            synchronized (a.class) {
                if (f4016a == null) {
                    f4016a = new a();
                }
            }
        }
        return f4016a;
    }
}
