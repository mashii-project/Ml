package com.bytedance.apm6.consumer.slardar.send;

import com.bytedance.apm6.consumer.slardar.send.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UploadLogManager.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1337a = "debug_sender_number";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1338b = "debug_sender_sid";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1339c = "debug_total_bytes";
    private static final String d = "debug_total_count";
    private static final String e = "debug_merge_file_count";
    private static final String f = "debug_left_file_count";

    /* renamed from: g, reason: collision with root package name */
    private static final String f1340g = "debug_second_file_count";
    private static final String h = "_debug_self";
    private static AtomicInteger i = new AtomicInteger(0);
    private static final List<String> j = Arrays.asList("tracing");
    private static final List<f> k;
    private static final f.a l;
    private static final f.c m;
    private static final f.b n;

    g() {
    }

    static {
        f.a aVar = new f.a();
        l = aVar;
        f.c cVar = new f.c();
        m = cVar;
        f.b bVar = new f.b();
        n = bVar;
        ArrayList arrayList = new ArrayList();
        k = arrayList;
        arrayList.add(aVar);
        arrayList.add(cVar);
        arrayList.add(bVar);
    }

    public static List<f> getUploadType() {
        return k;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012b A[Catch: all -> 0x01b9, TryCatch #4 {all -> 0x01b9, blocks: (B:3:0x0004, B:4:0x0015, B:6:0x001b, B:8:0x0031, B:10:0x003d, B:13:0x0051, B:15:0x005e, B:17:0x0064, B:18:0x0067, B:19:0x0079, B:21:0x007f, B:25:0x0091, B:27:0x0097, B:30:0x009f, B:33:0x00a3, B:34:0x00af, B:47:0x00b7, B:49:0x00bd, B:52:0x00c7, B:55:0x00cd, B:58:0x00d8, B:61:0x00f7, B:62:0x0108, B:64:0x010e, B:37:0x0123, B:39:0x012b, B:40:0x0133, B:42:0x0139, B:43:0x0141, B:45:0x015a, B:92:0x016c, B:93:0x017a, B:95:0x0180, B:97:0x0194, B:99:0x019a), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0139 A[Catch: all -> 0x01b9, TryCatch #4 {all -> 0x01b9, blocks: (B:3:0x0004, B:4:0x0015, B:6:0x001b, B:8:0x0031, B:10:0x003d, B:13:0x0051, B:15:0x005e, B:17:0x0064, B:18:0x0067, B:19:0x0079, B:21:0x007f, B:25:0x0091, B:27:0x0097, B:30:0x009f, B:33:0x00a3, B:34:0x00af, B:47:0x00b7, B:49:0x00bd, B:52:0x00c7, B:55:0x00cd, B:58:0x00d8, B:61:0x00f7, B:62:0x0108, B:64:0x010e, B:37:0x0123, B:39:0x012b, B:40:0x0133, B:42:0x0139, B:43:0x0141, B:45:0x015a, B:92:0x016c, B:93:0x017a, B:95:0x0180, B:97:0x0194, B:99:0x019a), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e A[Catch: all -> 0x01b9, TryCatch #4 {all -> 0x01b9, blocks: (B:3:0x0004, B:4:0x0015, B:6:0x001b, B:8:0x0031, B:10:0x003d, B:13:0x0051, B:15:0x005e, B:17:0x0064, B:18:0x0067, B:19:0x0079, B:21:0x007f, B:25:0x0091, B:27:0x0097, B:30:0x009f, B:33:0x00a3, B:34:0x00af, B:47:0x00b7, B:49:0x00bd, B:52:0x00c7, B:55:0x00cd, B:58:0x00d8, B:61:0x00f7, B:62:0x0108, B:64:0x010e, B:37:0x0123, B:39:0x012b, B:40:0x0133, B:42:0x0139, B:43:0x0141, B:45:0x015a, B:92:0x016c, B:93:0x017a, B:95:0x0180, B:97:0x0194, B:99:0x019a), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<f, byte[]> serialize(List<com.bytedance.apm6.consumer.slardar.persistent.a> list, int i2) {
        String str;
        int i3;
        HashMap hashMap;
        List list2;
        HashMap hashMap2;
        JSONObject optJSONObject;
        Map map;
        String[] list3;
        String str2 = h;
        try {
            HashMap hashMap3 = new HashMap();
            long size = list.size();
            long j2 = 0;
            long j3 = 0;
            for (com.bytedance.apm6.consumer.slardar.persistent.a aVar : list) {
                long startID = aVar.getStartID();
                List list4 = (List) hashMap3.get(Long.valueOf(startID));
                if (list4 == null) {
                    list4 = new ArrayList();
                    hashMap3.put(Long.valueOf(startID), list4);
                }
                j2 += aVar.getTotalBytes();
                j3 += aVar.getTotalCount();
                list4.addAll(aVar.getLogList());
            }
            a(hashMap3);
            File b2 = a.a().b();
            int length = (b2 == null || (list3 = b2.list()) == null) ? 0 : list3.length;
            HashMap hashMap4 = new HashMap();
            ArrayList arrayList = new ArrayList();
            Iterator it = hashMap3.keySet().iterator();
            while (it.hasNext()) {
                Long l2 = (Long) it.next();
                List list5 = (List) hashMap3.get(l2);
                if (list5 != null) {
                    HashMap hashMap5 = hashMap3;
                    int i4 = 0;
                    while (i4 < list5.size()) {
                        Iterator it2 = it;
                        try {
                            list2 = list5;
                            try {
                                JSONObject jSONObject = new JSONObject(new String(((com.bytedance.apm6.consumer.slardar.persistent.b) list5.get(i4)).getData()));
                                f a2 = a(jSONObject);
                                if (a2 instanceof f.b) {
                                    try {
                                        optJSONObject = jSONObject.optJSONObject(str2);
                                        if (optJSONObject == null) {
                                            optJSONObject = new JSONObject();
                                            jSONObject.put(str2, optJSONObject);
                                        }
                                        str = str2;
                                    } catch (Exception unused) {
                                        str = str2;
                                    }
                                    try {
                                        i3 = i4;
                                        try {
                                            optJSONObject.put(f1337a, i.getAndIncrement());
                                            hashMap2 = hashMap4;
                                        } catch (Exception unused2) {
                                            hashMap2 = hashMap4;
                                        }
                                        try {
                                            optJSONObject.put(f1338b, com.bytedance.apm6.foundation.context.a.getStartId());
                                            optJSONObject.put(f1339c, j2);
                                            optJSONObject.put(d, j3);
                                            optJSONObject.put(e, size);
                                            optJSONObject.put(f1340g, length);
                                            try {
                                                optJSONObject.put(f, i2);
                                            } catch (Exception unused3) {
                                            }
                                        } catch (Exception unused4) {
                                            if (jSONObject.has("seq_no")) {
                                            }
                                            hashMap = hashMap2;
                                            map = (Map) hashMap.get(a2);
                                            if (map == null) {
                                            }
                                            if (!map.containsKey(l2)) {
                                            }
                                            ((JSONArray) map.get(l2)).put(jSONObject);
                                            hashMap4 = hashMap;
                                            i4 = i3 + 1;
                                            it = it2;
                                            list5 = list2;
                                            str2 = str;
                                        }
                                    } catch (Exception unused5) {
                                        i3 = i4;
                                        hashMap2 = hashMap4;
                                        if (jSONObject.has("seq_no")) {
                                        }
                                        hashMap = hashMap2;
                                        map = (Map) hashMap.get(a2);
                                        if (map == null) {
                                        }
                                        if (!map.containsKey(l2)) {
                                        }
                                        ((JSONArray) map.get(l2)).put(jSONObject);
                                        hashMap4 = hashMap;
                                        i4 = i3 + 1;
                                        it = it2;
                                        list5 = list2;
                                        str2 = str;
                                    }
                                    if (jSONObject.has("seq_no")) {
                                        arrayList.add(String.valueOf(jSONObject.get("seq_no")));
                                    }
                                    hashMap = hashMap2;
                                } else {
                                    str = str2;
                                    i3 = i4;
                                    hashMap = hashMap4;
                                }
                                map = (Map) hashMap.get(a2);
                                if (map == null) {
                                    map = new HashMap();
                                    hashMap.put(a2, map);
                                }
                                if (!map.containsKey(l2)) {
                                    map.put(l2, new JSONArray());
                                }
                                ((JSONArray) map.get(l2)).put(jSONObject);
                            } catch (Exception unused6) {
                                str = str2;
                                i3 = i4;
                                hashMap = hashMap4;
                                hashMap4 = hashMap;
                                i4 = i3 + 1;
                                it = it2;
                                list5 = list2;
                                str2 = str;
                            }
                        } catch (Exception unused7) {
                            str = str2;
                            i3 = i4;
                            hashMap = hashMap4;
                            list2 = list5;
                        }
                        hashMap4 = hashMap;
                        i4 = i3 + 1;
                        it = it2;
                        list5 = list2;
                        str2 = str;
                    }
                    hashMap3 = hashMap5;
                }
            }
            HashMap hashMap6 = hashMap4;
            HashMap hashMap7 = new HashMap();
            for (f fVar : hashMap6.keySet()) {
                hashMap7.put(fVar, fVar.serialize((HashMap) hashMap6.get(fVar)));
            }
            if (com.bytedance.apm.logging.a.getInnerLogger() != null) {
                com.bytedance.apm.logging.a.getInnerLogger().d(com.bytedance.apm6.consumer.slardar.b.TAG, "seqNoList:" + arrayList.toString());
            }
            return hashMap7;
        } catch (Throwable th) {
            com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "LogSender serialize failed.", th);
            return null;
        }
    }

    private static void a(Map<Long, List<com.bytedance.apm6.consumer.slardar.persistent.b>> map) {
        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "sendLog: input sendList merged into " + map.size() + " group(s)");
            int i2 = 0;
            for (Long l2 : map.keySet()) {
                List<com.bytedance.apm6.consumer.slardar.persistent.b> list = map.get(l2);
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "----------------");
                com.bytedance.apm6.consumer.slardar.header.a headerInfo = com.bytedance.apm6.consumer.slardar.header.b.getInstance().getHeaderInfo(String.valueOf(l2));
                String str = com.bytedance.apm6.consumer.slardar.b.TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("group ");
                int i3 = i2 + 1;
                sb.append(i2);
                sb.append(" header:");
                sb.append(headerInfo);
                com.bytedance.apm6.util.log.b.d(str, sb.toString());
                for (int i4 = 0; i4 < list.size(); i4++) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "  log[" + i4 + "]=" + list.get(i4).toString());
                }
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "----------------");
                i2 = i3;
            }
        }
    }

    private static f a(JSONObject jSONObject) {
        String optString = jSONObject.optString("log_type");
        if (com.bytedance.apm6.consumer.slardar.b.EXCEPTION_TYPE.contains(optString)) {
            return l;
        }
        if (j.contains(optString)) {
            return m;
        }
        return n;
    }
}
