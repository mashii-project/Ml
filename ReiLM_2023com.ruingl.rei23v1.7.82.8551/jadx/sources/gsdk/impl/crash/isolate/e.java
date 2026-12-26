package gsdk.impl.crash.isolate;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.crash.ICommonParams;
import com.bytedance.ttgame.module.crash.CrashInitConfig;
import com.bytedance.ttgame.module.crash.CrashService;
import com.ss.android.common.applog.TeaAgent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: NpthParams.java */
/* loaded from: classes3.dex */
public class e implements ICommonParams {

    /* renamed from: a, reason: collision with root package name */
    private final CrashInitConfig f4034a;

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

    public e(CrashInitConfig crashInitConfig) {
        this.f4034a = crashInitConfig;
    }

    @Override // com.bytedance.crash.ICommonParams
    public Map<String, Object> getCommonParams() {
        HashMap hashMap = new HashMap();
        hashMap.put("aid", this.f4034a.getAid());
        hashMap.put("channel", this.f4034a.getChannel());
        hashMap.putAll(CrashService.getInstance().getParams());
        return hashMap;
    }

    @Override // com.bytedance.crash.ICommonParams
    public String getDeviceId() {
        if (this.f4034a.isUseDefaultDeviceId()) {
            return TeaAgent.getServerDeviceId();
        }
        if (!TextUtils.isEmpty(this.f4034a.getDeviceId())) {
            return this.f4034a.getDeviceId();
        }
        return CrashService.getInstance().getDeviceId();
    }

    @Override // com.bytedance.crash.ICommonParams
    public long getUserId() {
        long j = 0;
        try {
            if (!this.f4034a.getUserId().isEmpty()) {
                j = Long.parseLong(this.f4034a.getUserId());
            } else if (!TextUtils.isEmpty(CrashService.getInstance().getUserId())) {
                j = Long.parseLong(CrashService.getInstance().getUserId());
            }
        } catch (Throwable th) {
            Log.e(CrashService.TAG, "npth get uid error: " + th.getMessage());
        }
        return j;
    }
}
