package com.bytedance.apm.data.ui;

import com.bytedance.apm.structure.b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ActionRecord.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f790a;

    /* renamed from: b, reason: collision with root package name */
    private b<JSONObject> f791b = new b<>(20);

    private a() {
    }

    public static a getInstance() {
        if (f790a == null) {
            synchronized (a.class) {
                if (f790a == null) {
                    f790a = new a();
                }
            }
        }
        return f790a;
    }

    public void addRecord(JSONObject jSONObject) {
        this.f791b.enqueue(jSONObject);
    }

    public List<JSONObject> getRecords() {
        return this.f791b.toList();
    }
}
