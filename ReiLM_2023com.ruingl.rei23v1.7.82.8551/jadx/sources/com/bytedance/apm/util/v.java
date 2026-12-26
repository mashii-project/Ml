package com.bytedance.apm.util;

/* compiled from: Pair.java */
/* loaded from: classes.dex */
public class v<F, S> {
    public F first;
    public S second;

    public v(F f, S s) {
        this.first = f;
        this.second = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return u.equals(vVar.first, this.first) && u.equals(vVar.second, this.second);
    }

    public int hashCode() {
        F f = this.first;
        int hashCode = f == null ? 0 : f.hashCode();
        S s = this.second;
        return hashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.first) + " " + this.second + "}";
    }

    public static <A, B> v<A, B> create(A a2, B b2) {
        return new v<>(a2, b2);
    }
}
