package com.benchmark.network;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ByteBenchNetWorkImp implements IByteBenchNetWorker {
    @Override // com.benchmark.network.IByteBenchNetWorker
    public boolean downloadFile(String str, String str2, String str3) {
        return false;
    }

    @Override // com.benchmark.network.IByteBenchNetWorker
    public ByteArrayOutputStream execute(ByteBenchRequest byteBenchRequest, ByteBenchResponse byteBenchResponse) throws IOException {
        return null;
    }

    public void setCommonParams(HashMap<String, String> hashMap) {
    }
}
