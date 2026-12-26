package com.bytedance.ttgame.module.crash;

import android.util.Pair;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface INetworkClient {
    String get(String str, Map<String, String> map);

    String post(String str, List<Pair<String, String>> list, Map<String, String> map);

    String post(String str, byte[] bArr, Map<String, String> map);
}
