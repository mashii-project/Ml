package com.bytedance.apm6.consumer.slardar.send;

import com.bytedance.apm6.util.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: UploadLogInfo.java */
/* loaded from: classes.dex */
interface f {
    String getName();

    List<String> getUrls();

    byte[] serialize(HashMap<Long, JSONArray> hashMap);

    /* compiled from: UploadLogInfo.java */
    /* loaded from: classes.dex */
    public static class a implements f {
        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public String getName() {
            return "exception";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public List<String> getUrls() {
            return com.bytedance.apm6.consumer.slardar.send.c.getInstance().j();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public byte[] serialize(HashMap<Long, JSONArray> hashMap) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator<Long> it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    JSONArray jSONArray2 = hashMap.get(it.next());
                    if (jSONArray2 != null) {
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            jSONArray.put(jSONArray2.get(i));
                        }
                    }
                }
                jSONObject.put("header", com.bytedance.apm6.consumer.slardar.header.d.serialize(com.bytedance.apm6.consumer.slardar.header.b.getInstance().getHeaderInfo(String.valueOf(com.bytedance.apm6.consumer.slardar.header.d.getUniqueHeaderId()))));
                jSONObject.put("data", jSONArray);
                return k.safeGetBytes(jSONObject.toString());
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* compiled from: UploadLogInfo.java */
    /* loaded from: classes.dex */
    public static class c implements f {
        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public String getName() {
            return "trace";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public List<String> getUrls() {
            return com.bytedance.apm6.consumer.slardar.send.c.getInstance().i();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public byte[] serialize(HashMap<Long, JSONArray> hashMap) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator<Long> it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    JSONArray jSONArray2 = hashMap.get(it.next());
                    if (jSONArray2 != null) {
                        for (int i = 0; i < jSONArray2.length(); i++) {
                            try {
                                List<Object> stripData = com.bytedance.apm6.util.b.stripData(jSONArray2.getJSONObject(i));
                                if (!com.bytedance.apm6.util.g.isEmpty(stripData)) {
                                    for (Object obj : stripData) {
                                        jSONArray.put(obj);
                                        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                                            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, ":" + obj);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "serialize", e);
                            }
                        }
                    }
                }
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "jsonArray:" + jSONArray);
                }
                jSONObject.put("header", com.bytedance.apm6.consumer.slardar.header.d.serialize(com.bytedance.apm6.consumer.slardar.header.b.getInstance().getHeaderInfo(String.valueOf(com.bytedance.apm6.consumer.slardar.header.d.getUniqueHeaderId()))));
                jSONObject.put("data", jSONArray);
                return k.safeGetBytes(jSONObject.toString());
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* compiled from: UploadLogInfo.java */
    /* loaded from: classes.dex */
    public static class b implements f {
        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public String getName() {
            return "log";
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public List<String> getUrls() {
            return com.bytedance.apm6.consumer.slardar.send.c.getInstance().h();
        }

        @Override // com.bytedance.apm6.consumer.slardar.send.f
        public byte[] serialize(HashMap<Long, JSONArray> hashMap) {
            com.bytedance.apm6.consumer.slardar.header.a headerInfo;
            try {
                JSONArray jSONArray = new JSONArray();
                for (Long l : hashMap.keySet()) {
                    com.bytedance.apm6.consumer.slardar.header.a headerInfo2 = com.bytedance.apm6.consumer.slardar.header.b.getInstance().getHeaderInfo(String.valueOf(l));
                    if (headerInfo2 == null) {
                        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                            com.bytedance.apm6.util.log.b.w(com.bytedance.apm6.consumer.slardar.b.TAG, "HeaderInfo null for key " + l);
                        }
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", hashMap.get(l));
                        jSONObject.put("header", com.bytedance.apm6.consumer.slardar.header.d.serialize(headerInfo2));
                        jSONArray.put(jSONObject);
                    }
                }
                JSONArray b2 = com.bytedance.apm6.consumer.slardar.send.b.a().b();
                if (b2 != null && b2.length() > 0 && (headerInfo = com.bytedance.apm6.consumer.slardar.header.b.getInstance().getHeaderInfo(String.valueOf(com.bytedance.apm6.consumer.slardar.header.d.getUniqueHeaderId()))) != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("data", b2);
                    jSONObject2.put("header", com.bytedance.apm6.consumer.slardar.header.d.serialize(headerInfo));
                    jSONArray.put(jSONObject2);
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("list", jSONArray);
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "request:" + jSONObject3);
                }
                com.bytedance.apm6.service.tob.a aVar = (com.bytedance.apm6.service.tob.a) com.bytedance.apm6.service.d.getService(com.bytedance.apm6.service.tob.a.class);
                if (aVar != null) {
                    jSONObject3 = aVar.changeReportData(jSONObject3);
                }
                return k.safeGetBytes(jSONObject3.toString());
            } catch (Exception unused) {
                return null;
            }
        }
    }
}
