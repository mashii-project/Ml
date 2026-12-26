package gsdk.impl.webview.isolate;

import java.util.HashMap;

/* compiled from: Commands.java */
/* loaded from: classes3.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, q> f4169a = new HashMap<>();

    abstract int a();

    public HashMap<String, q> b() {
        return this.f4169a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(q qVar) {
        this.f4169a.put(qVar.name(), qVar);
    }
}
