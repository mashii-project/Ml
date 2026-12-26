package com.bytedance.apm.impl;

import com.bytedance.apm.util.h;
import com.bytedance.apm.util.m;
import com.bytedance.frameworks.baselib.network.http.exception.c;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.d;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class DefaultTTNetImpl implements IHttpService {
    @Override // com.bytedance.services.apm.api.IHttpService
    public d doPost(String str, byte[] bArr, Map<String, String> map) {
        int i;
        Call<TypedInput> report = ((RetrofitMonitorService) com.bytedance.ttnet.utils.d.createSsService(str, RetrofitMonitorService.class)).report(str, new TypedByteArray("application/json; charset=utf-8", bArr, new String[0]), convertHeaderMap(map), false);
        HashMap hashMap = new HashMap();
        byte[] bArr2 = null;
        try {
            SsResponse execute = report.execute();
            bArr2 = toByteArray(((TypedInput) execute.body()).in());
            List<Header> headers = execute.headers();
            if (!m.isEmpty(headers)) {
                for (Header header : headers) {
                    hashMap.put(header.getName(), header.getValue());
                }
            }
            i = execute.code();
        } catch (Throwable th) {
            try {
                r2 = th instanceof c ? th.getStatusCode() : 0;
                if (th instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.b) {
                    i = ((com.bytedance.frameworks.baselib.network.http.cronet.impl.b) th).getStatusCode();
                }
            } catch (Exception unused) {
            }
            i = r2;
        }
        return new d(i, hashMap, bArr2);
    }

    private List<Header> convertHeaderMap(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public d doGet(String str, Map<String, String> map) {
        SsResponse execute = ((RetrofitMonitorService) com.bytedance.ttnet.utils.d.createSsService(str, RetrofitMonitorService.class)).fetch(str, map, false).execute();
        return new d(execute.code(), toByteArray(((TypedInput) execute.body()).in()));
    }

    @Override // com.bytedance.services.apm.api.IHttpService
    public d uploadFiles(String str, List<File> list, Map<String, String> map) {
        return doUploadFiles(str, list, map);
    }

    private d doUploadFiles(String str, List<File> list, Map<String, String> map) {
        return h.uploadFiles(str, list, map);
    }

    public static byte[] toByteArray(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        if (inputStream != null) {
            inputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
