package com.bytedance.apm.util;

import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsonUtils.java */
/* loaded from: classes.dex */
public class l {
    public static JSONObject copyJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<String> keys = jSONObject.keys();
        if (keys == null) {
            return null;
        }
        while (keys.hasNext()) {
            linkedList.add(keys.next());
        }
        try {
            return new JSONObject(jSONObject, (String[]) linkedList.toArray(new String[0]));
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public static JSONObject copyJson2(JSONObject jSONObject) {
        Iterator<String> keys;
        if (jSONObject == null || (keys = jSONObject.keys()) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        while (keys.hasNext()) {
            String next = keys.next();
            jSONObject2.put(next, jSONObject.opt(next));
        }
        return jSONObject2;
    }

    public static JSONObject copyJson2(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys;
        if (jSONObject == null || jSONObject2 == null || (keys = jSONObject2.keys()) == null) {
            return null;
        }
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.isNull(next)) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
        return jSONObject;
    }

    public static void combineJson(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static boolean isEmpty(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    public static boolean isEmpty(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static boolean hasData(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    public static boolean hasData(JSONArray jSONArray) {
        return jSONArray != null && jSONArray.length() > 0;
    }

    public static int calc(JSONObject jSONObject) {
        try {
            b bVar = new b();
            a.writeTo(jSONObject, bVar);
            return bVar.length;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int calc(JSONArray jSONArray) {
        if (jSONArray == null) {
            return 0;
        }
        try {
            b bVar = new b();
            a.writeTo(jSONArray, bVar);
            return bVar.length;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* compiled from: JsonUtils.java */
    /* loaded from: classes.dex */
    private static class b extends Writer {
        public int length;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        private b() {
            this.length = 0;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            this.length += i2;
        }

        @Override // java.io.Writer
        public void write(int i) {
            this.length++;
        }

        @Override // java.io.Writer
        public void write(String str) {
            this.length += str.length();
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            this.length += cArr.length;
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) {
            this.length += i2;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c2) {
            this.length++;
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            this.length += charSequence.length();
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i, int i2) {
            this.length += i2 - i;
            return this;
        }
    }

    /* compiled from: JsonUtils.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        final Writer f1223a;

        /* renamed from: b, reason: collision with root package name */
        private final List<EnumC0056a> f1224b = new ArrayList();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: JsonUtils.java */
        /* renamed from: com.bytedance.apm.util.l$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public enum EnumC0056a {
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

        public a(Writer writer) {
            this.f1223a = writer;
        }

        public a array() {
            return a(EnumC0056a.EMPTY_ARRAY, "[");
        }

        public a endArray() {
            return a(EnumC0056a.EMPTY_ARRAY, EnumC0056a.NONEMPTY_ARRAY, "]");
        }

        public a object() {
            return a(EnumC0056a.EMPTY_OBJECT, "{");
        }

        public a endObject() {
            return a(EnumC0056a.EMPTY_OBJECT, EnumC0056a.NONEMPTY_OBJECT, "}");
        }

        a a(EnumC0056a enumC0056a, String str) {
            c();
            this.f1224b.add(enumC0056a);
            this.f1223a.write(str);
            return this;
        }

        a a(EnumC0056a enumC0056a, EnumC0056a enumC0056a2, String str) {
            a();
            this.f1224b.remove(r1.size() - 1);
            this.f1223a.write(str);
            return this;
        }

        private EnumC0056a a() {
            return this.f1224b.get(r0.size() - 1);
        }

        private void a(EnumC0056a enumC0056a) {
            this.f1224b.set(r0.size() - 1, enumC0056a);
        }

        public a value(Object obj) {
            if (obj instanceof JSONArray) {
                a((JSONArray) obj);
                return this;
            }
            if (obj instanceof JSONObject) {
                a((JSONObject) obj);
                return this;
            }
            c();
            if (obj == null || obj == JSONObject.NULL) {
                this.f1223a.write("null");
            } else if (obj instanceof Boolean) {
                this.f1223a.write(String.valueOf(obj));
            } else if (obj instanceof Number) {
                this.f1223a.write(JSONObject.numberToString((Number) obj));
            } else {
                a(obj.toString());
            }
            return this;
        }

        public a value(boolean z) {
            c();
            this.f1223a.write(String.valueOf(z));
            return this;
        }

        public a value(double d) {
            c();
            this.f1223a.write(JSONObject.numberToString(Double.valueOf(d)));
            return this;
        }

        public a value(long j) {
            c();
            this.f1223a.write(String.valueOf(j));
            return this;
        }

        private void a(String str) {
            this.f1223a.write("\"");
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt != '\f') {
                    if (charAt != '\r') {
                        if (charAt == '\"' || charAt == '/' || charAt == '\\') {
                            this.f1223a.write(92);
                            this.f1223a.write(charAt);
                        } else {
                            switch (charAt) {
                                case '\b':
                                    this.f1223a.write("\\b");
                                    break;
                                case '\t':
                                    this.f1223a.write("\\t");
                                    break;
                                case '\n':
                                    this.f1223a.write("\\n");
                                    break;
                                default:
                                    if (charAt <= 31) {
                                        this.f1223a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                                        break;
                                    } else {
                                        this.f1223a.write(charAt);
                                        break;
                                    }
                            }
                        }
                    } else {
                        this.f1223a.write("\\r");
                    }
                } else {
                    this.f1223a.write("\\f");
                }
            }
            this.f1223a.write("\"");
        }

        public a key(String str) {
            b();
            a(str);
            return this;
        }

        private void b() {
            EnumC0056a a2 = a();
            if (a2 == EnumC0056a.NONEMPTY_OBJECT) {
                this.f1223a.write(44);
            } else if (a2 != EnumC0056a.EMPTY_OBJECT) {
                throw new JSONException("Nesting problem");
            }
            a(EnumC0056a.DANGLING_KEY);
        }

        private void c() {
            if (this.f1224b.isEmpty()) {
                return;
            }
            EnumC0056a a2 = a();
            if (a2 == EnumC0056a.EMPTY_ARRAY) {
                a(EnumC0056a.NONEMPTY_ARRAY);
                return;
            }
            if (a2 == EnumC0056a.NONEMPTY_ARRAY) {
                this.f1223a.write(44);
            } else if (a2 == EnumC0056a.DANGLING_KEY) {
                this.f1223a.write(":");
                a(EnumC0056a.NONEMPTY_OBJECT);
            } else if (a2 != EnumC0056a.NULL) {
                throw new JSONException("Nesting problem");
            }
        }

        public static void writeTo(JSONObject jSONObject, Writer writer) {
            new a(writer).a(jSONObject);
            writer.flush();
        }

        public static void writeTo(JSONArray jSONArray, Writer writer) {
            new a(writer).a(jSONArray);
            writer.flush();
        }

        private void a(JSONObject jSONObject) {
            object();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                key(next).value(jSONObject.get(next));
            }
            endObject();
        }

        private void a(JSONArray jSONArray) {
            array();
            for (int i = 0; i < jSONArray.length(); i++) {
                value(jSONArray.get(i));
            }
            endArray();
        }
    }

    public static JSONObject optJSONObject(JSONObject jSONObject, String str, String str2) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(str)) == null) {
            return null;
        }
        return optJSONObject.optJSONObject(str2);
    }

    public static JSONObject optJSONObject(JSONObject jSONObject, String str, String str2, String str3) {
        JSONObject optJSONObject = optJSONObject(jSONObject, str, str2);
        if (optJSONObject == null) {
            return null;
        }
        return optJSONObject.optJSONObject(str3);
    }

    public static int optInt(JSONObject jSONObject, String str, String str2, String str3) {
        JSONObject optJSONObject = optJSONObject(jSONObject, str, str2);
        if (optJSONObject == null) {
            return 0;
        }
        return optJSONObject.optInt(str3, 0);
    }

    public static boolean optBoolean(JSONObject jSONObject, String str, String str2, boolean z) {
        JSONObject optJSONObject;
        return (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(str)) == null) ? z : optJSONObject.optBoolean(str2, z);
    }

    public static JSONObject deepCopy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new JSONObject(jSONObject.toString());
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    public static JSONObject safeCopyJson2(JSONObject jSONObject) {
        Iterator<String> keys;
        if (jSONObject == null || (keys = jSONObject.keys()) == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
            return jSONObject2;
        } catch (Exception unused) {
            return jSONObject;
        }
    }
}
