package com.unity3d.player;

import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes3.dex */
final class p {

    /* renamed from: a, reason: collision with root package name */
    private HashMap f3984a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Class f3985b;

    /* renamed from: c, reason: collision with root package name */
    private Object f3986c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public Class[] f3987a;

        /* renamed from: b, reason: collision with root package name */
        public Method f3988b = null;

        public a(Class[] clsArr) {
            this.f3987a = clsArr;
        }
    }

    public p(Class cls, Object obj) {
        this.f3985b = null;
        this.f3986c = null;
        this.f3985b = cls;
        this.f3986c = obj;
    }

    private void a(String str, a aVar) {
        try {
            aVar.f3988b = this.f3985b.getMethod(str, aVar.f3987a);
        } catch (Exception e) {
            g.Log(6, "Exception while trying to get method " + str + ". " + e.getLocalizedMessage());
            aVar.f3988b = null;
        }
    }

    public final Object a(String str, Object... objArr) {
        StringBuilder sb;
        Object obj = null;
        if (this.f3984a.containsKey(str)) {
            a aVar = (a) this.f3984a.get(str);
            if (aVar.f3988b == null) {
                a(str, aVar);
            }
            if (aVar.f3988b != null) {
                try {
                    obj = objArr.length == 0 ? aVar.f3988b.invoke(this.f3986c, new Object[0]) : aVar.f3988b.invoke(this.f3986c, objArr);
                } catch (Exception e) {
                    g.Log(6, "Error trying to call delegated method " + str + ". " + e.getLocalizedMessage());
                }
                return obj;
            }
            sb = new StringBuilder("Unable to create method: ");
        } else {
            sb = new StringBuilder("No definition for method ");
            sb.append(str);
            str = " can be found";
        }
        sb.append(str);
        g.Log(6, sb.toString());
        return null;
    }

    public final void a(String str, Class[] clsArr) {
        this.f3984a.put(str, new a(clsArr));
    }
}
