package perfsight.pp;

import android.util.ArrayMap;
import com.bytedance.crash.Business;
import com.bytedance.ttgame.perfsight.adapter.IAgent;
import com.bytedance.ttgame.perfsight.adapter.IAgentPlugin;
import com.bytedance.ttgame.perfsight.core.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: AgentDelegate.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0006\u0010\u001f\u001a\u00020\nJ\u0006\u0010 \u001a\u00020!J\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010#\u001a\u00020$R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR.\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000f¨\u0006%"}, d2 = {"Lcom/bytedance/ttgame/perfsight/core/AgentDelegate;", "", "agent", "Lcom/bytedance/ttgame/perfsight/adapter/IAgent;", "interval", "", "type", "detail", "(Lcom/bytedance/ttgame/perfsight/adapter/IAgent;III)V", "TAG", "", "buffer", "", "Lcom/bytedance/ttgame/perfsight/core/Data;", "getInterval", "()I", Business.PLUGIN, "Ljava/util/ArrayList;", "Lcom/bytedance/ttgame/perfsight/adapter/IAgentPlugin;", "Lkotlin/collections/ArrayList;", "getPlugin", "()Ljava/util/ArrayList;", "setPlugin", "(Ljava/util/ArrayList;)V", "stopped", "Ljava/util/concurrent/atomic/AtomicBoolean;", "task", "Ljava/util/concurrent/ScheduledFuture;", "getType", "beforeUpload", "Lorg/json/JSONObject;", "getName", "start", "", "stop", "cost", "", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final IAgent f4215a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4216b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4217c;
    private final int d;
    private final String e;
    private final Map<String, Data> f;

    /* renamed from: g, reason: collision with root package name */
    private ScheduledFuture<?> f4218g;
    private final AtomicBoolean h;
    private ArrayList<IAgentPlugin> i;

    public b(IAgent agent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        this.f4215a = agent;
        this.f4216b = i;
        this.f4217c = i2;
        this.d = i3;
        this.e = "AgentWrapper";
        this.f = new HashMap();
        this.h = new AtomicBoolean(false);
    }

    public final void a(ArrayList<IAgentPlugin> arrayList) {
        this.i = arrayList;
    }

    /* renamed from: b, reason: from getter */
    public final int getF4216b() {
        return this.f4216b;
    }

    public final String c() {
        return this.f4215a.getName();
    }

    public final ArrayList<IAgentPlugin> d() {
        return this.i;
    }

    /* renamed from: e, reason: from getter */
    public final int getF4217c() {
        return this.f4217c;
    }

    public final void f() {
        Runnable runnable = new Runnable() { // from class: perfsight.pp.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                b.a(b.this);
            }
        };
        ScheduledExecutorService a2 = h.f4240a.a();
        this.f4218g = a2 != null ? a2.scheduleAtFixedRate(runnable, 0L, this.f4216b, TimeUnit.MILLISECONDS) : null;
        this.f4215a.onStart();
        ArrayList<IAgentPlugin> arrayList = this.i;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((IAgentPlugin) it.next()).onStart();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(b this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            ArrayMap<String, Double> a2 = g.f4237a.a(this$0.f4215a, this$0.f4216b);
            if (a2 == null) {
                Logger.INSTANCE.w("sample data null and will stop agent = " + this$0.c());
                this$0.a(0L);
                return;
            }
            if (!this$0.h.get()) {
                Set<String> keySet = a2.keySet();
                Intrinsics.checkNotNullExpressionValue(keySet, "data.keys");
                for (String it : keySet) {
                    Data data = this$0.f.get(it);
                    if (data == null) {
                        Double d = a2.get(it);
                        if (d != null) {
                            Data data2 = new Data(d.doubleValue(), d.doubleValue(), d.doubleValue(), d.doubleValue(), d.doubleValue());
                            if (this$0.d == 1) {
                                data2.a(d.doubleValue());
                            }
                            Map<String, Data> map = this$0.f;
                            Intrinsics.checkNotNullExpressionValue(it, "it");
                            map.put(it, data2);
                            data2.f();
                        }
                    } else {
                        Double d2 = a2.get(it);
                        if (d2 != null) {
                            if (this$0.d == 1) {
                                data.a(d2.doubleValue());
                            }
                            data.f(d2.doubleValue());
                            data.f();
                        }
                    }
                }
            }
            ArrayList<IAgentPlugin> arrayList = this$0.i;
            if (arrayList != null) {
                Iterator<T> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((IAgentPlugin) it2.next()).onSampleData(a2);
                }
            }
        } catch (Throwable th) {
            Logger.INSTANCE.e(this$0.e, "sample data failed " + th);
        }
    }

    public /* synthetic */ b(IAgent iAgent, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(iAgent, (i4 & 2) != 0 ? 1000 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    public final Map<String, Data> a(long j) {
        if (this.h.compareAndSet(false, true)) {
            ScheduledFuture<?> scheduledFuture = this.f4218g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.f4215a.onStop(j);
            ArrayList<IAgentPlugin> arrayList = this.i;
            if (arrayList != null) {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((IAgentPlugin) it.next()).onStop();
                }
            }
        }
        return this.f;
    }

    public final JSONObject a() {
        return this.f4215a.getDataBeforeEnd();
    }
}
