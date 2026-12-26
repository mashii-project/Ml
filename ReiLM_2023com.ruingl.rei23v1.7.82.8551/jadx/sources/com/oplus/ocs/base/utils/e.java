package com.oplus.ocs.base.utils;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class e {

    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Object f3597a;

        /* renamed from: b, reason: collision with root package name */
        private List<String> f3598b = new ArrayList();

        public a(Object obj) {
            this.f3597a = d.a(obj);
        }

        public final a a(String str, Object obj) {
            this.f3598b.add(d.a(str + "=" + obj));
            return this;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f3597a.getClass().getSimpleName());
            sb.append('{');
            int size = this.f3598b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f3598b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static a a(Object obj) {
        return new a(obj);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
