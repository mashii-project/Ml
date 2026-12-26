package a.m.g.g.g.a;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class g {

    /* renamed from: g, reason: collision with root package name */
    public Map<String, Map<String, String>> f119g = new HashMap();

    /* renamed from: a.m.g.g.g.a.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0012g {

        /* renamed from: a, reason: collision with root package name */
        public Object f120a;

        /* renamed from: g, reason: collision with root package name */
        public String f121g;

        public C0012g(String str, Object obj) {
            this.f121g = str;
            this.f120a = obj;
        }
    }

    public Object g(String str, Object obj) {
        return obj;
    }

    public Map<String, String> g(String str) {
        if (!this.f119g.containsKey(str)) {
            str = "default";
        }
        return this.f119g.get(str);
    }
}
