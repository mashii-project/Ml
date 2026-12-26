package perfsight.pp;

import android.os.SystemClock;
import android.util.ArrayMap;
import com.bytedance.ttgame.perfsight.adapter.IAgent;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalAgentData.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ.\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R&\u0010\u0003\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ttgame/perfsight/core/GlobalAgentData;", "", "()V", "lastAgentData", "", "", "Landroid/util/ArrayMap;", "", "lastAgentSampleTimeStamp", "", "getOnceData", "agent", "Lcom/bytedance/ttgame/perfsight/adapter/IAgent;", "interval", "", "sampleFreshData", "now", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f4237a = new g();

    /* renamed from: b, reason: collision with root package name */
    private static Map<String, ArrayMap<String, Double>> f4238b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static Map<String, Long> f4239c = new ConcurrentHashMap();

    private g() {
    }

    public final ArrayMap<String, Double> a(IAgent agent, int i) {
        ArrayMap<String, Double> arrayMap;
        Intrinsics.checkNotNullParameter(agent, "agent");
        long uptimeMillis = SystemClock.uptimeMillis();
        if (d.f4221a.d()) {
            Long l = f4239c.get(agent.getName());
            if (l != null) {
                long longValue = uptimeMillis - l.longValue();
                if ((0 <= longValue && longValue < ((long) (i + (-5)))) && (arrayMap = f4238b.get(agent.getName())) != null) {
                    agent.getCacheData(arrayMap);
                    return arrayMap;
                }
                return a(agent, uptimeMillis, i);
            }
            return a(agent, uptimeMillis, i);
        }
        return agent.sampleData(i);
    }

    private final ArrayMap<String, Double> a(IAgent iAgent, long j, int i) {
        ArrayMap<String, Double> sampleData = iAgent.sampleData(i);
        if (sampleData == null) {
            return null;
        }
        f4238b.put(iAgent.getName(), sampleData);
        f4239c.put(iAgent.getName(), Long.valueOf(j));
        return sampleData;
    }
}
