package com.bytedance.applog.monitor;

import com.bytedance.applog.monitor.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransformUtils.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    static final String f1621a = "key";

    /* renamed from: b, reason: collision with root package name */
    static final String f1622b = "state";

    /* renamed from: c, reason: collision with root package name */
    static final String f1623c = "total";
    static final String d = "duration";
    static final String e = "date";

    g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HashMap[] a(List<JSONObject> list) {
        int i;
        int i2 = c.f1602b;
        HashMap[] hashMapArr = new HashMap[i2];
        if (list != null && list.size() != 0) {
            Iterator<JSONObject> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JSONObject next = it.next();
                try {
                    int ordinal = c.a.valueOf(next.optString("key", c.a.monitor_default.name())).ordinal();
                    int ordinal2 = c.EnumC0066c.valueOf(next.optString("state", c.EnumC0066c.monitor_default.name())).ordinal();
                    int optInt = next.optInt("total", 0);
                    long optLong = next.optLong("duration", -1L);
                    long optLong2 = next.optLong(e, 0L);
                    if (optLong2 != 0) {
                        c.b bVar = new c.b(optLong2);
                        bVar.f1606a = optInt;
                        bVar.f1607b = optLong;
                        if (hashMapArr[ordinal] == null) {
                            hashMapArr[ordinal] = new HashMap();
                        }
                        hashMapArr[ordinal].put(Integer.valueOf(ordinal2), bVar);
                    }
                } catch (Throwable unused) {
                }
            }
            for (i = 0; i < i2; i++) {
                HashMap hashMap = hashMapArr[i];
                if (hashMap != null) {
                    Iterator it2 = new HashMap(hashMap).entrySet().iterator();
                    while (it2.hasNext()) {
                        c.EnumC0066c enumC0066c = null;
                        try {
                            enumC0066c = c.EnumC0066c.getStateById(((Integer) ((Map.Entry) it2.next()).getKey()).intValue());
                        } catch (Throwable unused2) {
                        }
                        c.EnumC0066c todayState = c.EnumC0066c.getTodayState(enumC0066c);
                        c.EnumC0066c oldState = c.EnumC0066c.getOldState(enumC0066c);
                        if (todayState != null && oldState != null) {
                            c.b bVar2 = (c.b) hashMap.get(Integer.valueOf(todayState.ordinal()));
                            c.b bVar3 = (c.b) hashMap.get(Integer.valueOf(oldState.ordinal()));
                            if (bVar2 != null && !f.isToday(bVar2.f1608c)) {
                                bVar3 = a(bVar2, bVar3);
                                bVar2 = new c.b();
                                bVar2.f1607b = -1L;
                            }
                            hashMap.put(Integer.valueOf(todayState.ordinal()), bVar2);
                            hashMap.put(Integer.valueOf(oldState.ordinal()), bVar3);
                        }
                    }
                }
            }
        }
        return hashMapArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<JSONObject> a(HashMap[] hashMapArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hashMapArr.length; i++) {
            HashMap hashMap = hashMapArr[i];
            if (hashMap != null && hashMap.size() != 0) {
                for (Map.Entry entry : hashMap.entrySet()) {
                    Integer num = (Integer) entry.getKey();
                    c.b bVar = (c.b) entry.getValue();
                    if (bVar != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("key", c.a.values()[i]);
                            jSONObject.put("state", c.EnumC0066c.values()[num.intValue()]);
                            jSONObject.put("total", bVar.f1606a);
                            jSONObject.put(e, bVar.f1608c);
                            if (bVar.f1607b != -1) {
                                jSONObject.put("duration", bVar.f1607b);
                            }
                            jSONObject.put("params_for_special", "applog_trace");
                            arrayList.add(jSONObject);
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<d> b(HashMap[] hashMapArr) {
        List<JSONObject> a2 = a(hashMapArr);
        ArrayList arrayList = new ArrayList();
        Iterator<JSONObject> it = a2.iterator();
        while (it.hasNext()) {
            arrayList.add(new d(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static HashMap[] a(HashMap[]... hashMapArr) {
        HashMap[] hashMapArr2 = new HashMap[c.f1602b];
        for (HashMap[] hashMapArr3 : hashMapArr) {
            for (int i = 0; i < hashMapArr3.length; i++) {
                HashMap hashMap = hashMapArr3[i];
                if (hashMap != null && hashMap.size() != 0) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        Integer num = (Integer) entry.getKey();
                        c.b bVar = null;
                        try {
                            bVar = (c.b) entry.getValue();
                        } catch (Throwable unused) {
                        }
                        HashMap hashMap2 = hashMapArr2[i];
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap(4);
                            hashMapArr2[i] = hashMap2;
                        }
                        c.b bVar2 = (c.b) hashMap2.get(num);
                        if (bVar2 == null) {
                            bVar2 = new c.b();
                            bVar2.f1607b = -1L;
                        }
                        if (bVar != null) {
                            bVar2.f1606a += bVar.f1606a;
                            if (bVar2.f1607b == -1) {
                                bVar2.f1607b = bVar.f1607b;
                            } else {
                                long j = bVar.f1607b;
                                long j2 = bVar2.f1607b;
                                if (j != -1) {
                                    j2 += bVar.f1607b;
                                }
                                bVar2.f1607b = j2;
                            }
                            hashMap2.put(num, bVar2);
                        }
                    }
                }
            }
        }
        return hashMapArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c.b a(c.b bVar, c.b bVar2) {
        if (bVar == null && bVar2 == null) {
            return null;
        }
        if (bVar == null) {
            return bVar2;
        }
        if (bVar2 == null) {
            return bVar;
        }
        bVar.f1606a += bVar2.f1606a;
        bVar.f1608c = Math.max(bVar.f1608c, bVar2.f1608c);
        if (bVar.f1607b == -1) {
            bVar.f1607b = bVar2.f1607b;
        } else {
            long j = bVar2.f1607b;
            long j2 = bVar.f1607b;
            if (j != -1) {
                j2 += bVar2.f1607b;
            }
            bVar.f1607b = j2;
        }
        return bVar;
    }
}
