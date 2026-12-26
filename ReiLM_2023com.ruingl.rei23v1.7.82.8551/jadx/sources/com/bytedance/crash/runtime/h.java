package com.bytedance.crash.runtime;

import android.content.Context;
import com.bytedance.crash.ICommonParams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DefaultCommonParams.java */
/* loaded from: classes.dex */
public class h {
    public static d getDefaultParams(Context context) {
        return new d(context, new ICommonParams() { // from class: com.bytedance.crash.runtime.h.1
            @Override // com.bytedance.crash.ICommonParams
            public String getDeviceId() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public List<String> getPatchInfo() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public Map<String, Integer> getPluginInfo() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public String getSessionId() {
                return null;
            }

            @Override // com.bytedance.crash.ICommonParams
            public long getUserId() {
                return 0L;
            }

            @Override // com.bytedance.crash.ICommonParams
            public Map<String, Object> getCommonParams() {
                return new HashMap();
            }
        });
    }
}
