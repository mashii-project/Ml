package com.bytedance.crash.util;

import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JSONWriter.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private final Writer f2252a;

    /* renamed from: b, reason: collision with root package name */
    private final List<a> f2253b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONWriter.java */
    /* loaded from: classes.dex */
    public enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public String toString() {
        return "";
    }

    private r(Writer writer) {
        this.f2252a = writer;
    }

    private r a() {
        return a(a.EMPTY_ARRAY, "[");
    }

    private r b() {
        return a(a.EMPTY_ARRAY, a.NONEMPTY_ARRAY, "]");
    }

    private r c() {
        return a(a.EMPTY_OBJECT, "{");
    }

    private r d() {
        return a(a.EMPTY_OBJECT, a.NONEMPTY_OBJECT, "}");
    }

    private r a(a aVar, String str) {
        g();
        this.f2253b.add(aVar);
        this.f2252a.write(str);
        return this;
    }

    private r a(a aVar, a aVar2, String str) {
        e();
        this.f2253b.remove(r1.size() - 1);
        this.f2252a.write(str);
        return this;
    }

    private a e() {
        return this.f2253b.get(r0.size() - 1);
    }

    private void a(a aVar) {
        this.f2253b.set(r0.size() - 1, aVar);
    }

    private r a(Object obj) {
        if (obj instanceof JSONArray) {
            a((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            a((JSONObject) obj);
            return this;
        }
        g();
        if (obj == null || obj == JSONObject.NULL) {
            this.f2252a.write("null");
        } else if (obj instanceof Boolean) {
            this.f2252a.write(String.valueOf(obj));
        } else if (obj instanceof Number) {
            this.f2252a.write(JSONObject.numberToString((Number) obj));
        } else {
            a(obj.toString());
        }
        return this;
    }

    public r value(boolean z) {
        g();
        this.f2252a.write(String.valueOf(z));
        return this;
    }

    public r value(double d) {
        g();
        this.f2252a.write(JSONObject.numberToString(Double.valueOf(d)));
        return this;
    }

    public r value(long j) {
        g();
        this.f2252a.write(String.valueOf(j));
        return this;
    }

    private void a(String str) {
        this.f2252a.write("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\f') {
                if (charAt != '\r') {
                    if (charAt == '\"' || charAt == '/' || charAt == '\\') {
                        this.f2252a.write(92);
                        this.f2252a.write(charAt);
                    } else {
                        switch (charAt) {
                            case '\b':
                                this.f2252a.write("\\b");
                                break;
                            case '\t':
                                this.f2252a.write("\\t");
                                break;
                            case '\n':
                                this.f2252a.write("\\n");
                                break;
                            default:
                                if (charAt <= 31) {
                                    this.f2252a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                                    break;
                                } else {
                                    this.f2252a.write(charAt);
                                    break;
                                }
                        }
                    }
                } else {
                    this.f2252a.write("\\r");
                }
            } else {
                this.f2252a.write("\\f");
            }
        }
        this.f2252a.write("\"");
    }

    private r b(String str) {
        f();
        a(str);
        return this;
    }

    private void f() {
        a e = e();
        if (e == a.NONEMPTY_OBJECT) {
            this.f2252a.write(44);
        } else if (e != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        a(a.DANGLING_KEY);
    }

    private void g() {
        if (this.f2253b.isEmpty()) {
            return;
        }
        a e = e();
        if (e == a.EMPTY_ARRAY) {
            a(a.NONEMPTY_ARRAY);
            return;
        }
        if (e == a.NONEMPTY_ARRAY) {
            this.f2252a.write(44);
        } else if (e == a.DANGLING_KEY) {
            this.f2252a.write(":");
            a(a.NONEMPTY_OBJECT);
        } else if (e != a.NULL) {
            throw new JSONException("Nesting problem");
        }
    }

    public static void writeTo(JSONObject jSONObject, Writer writer) {
        new r(writer).a(jSONObject);
        writer.flush();
    }

    public static void writeTo(JSONArray jSONArray, Writer writer) {
        new r(writer).a(jSONArray);
        writer.flush();
    }

    private void a(JSONObject jSONObject) {
        c();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            b(next).a(jSONObject.get(next));
        }
        d();
    }

    private void a(JSONArray jSONArray) {
        a();
        for (int i = 0; i < jSONArray.length(); i++) {
            a(jSONArray.get(i));
        }
        b();
    }
}
