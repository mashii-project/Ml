package perfsight.pp;

import android.os.SystemClock;
import com.bytedance.ttgame.perfsight.core.UtilsKt;
import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: Scene.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u0010\u001a\u00020\u0015R*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/ttgame/perfsight/core/Scene;", "", "name", "", "sample", "(Ljava/lang/String;Ljava/lang/String;)V", "agents", "Ljava/util/ArrayList;", "Lcom/bytedance/ttgame/perfsight/core/AgentDelegate;", "Lkotlin/collections/ArrayList;", "getAgents", "()Ljava/util/ArrayList;", "setAgents", "(Ljava/util/ArrayList;)V", "getName", "()Ljava/lang/String;", "start", "", com.bytedance.tracing.internal.e.KEY_TAGS, "Lorg/json/JSONObject;", "end", "", "putTag", "k", "v", "json", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final String f4247a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4248b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<b> f4249c;
    private JSONObject d;
    private long e;

    public j(String name, String sample) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sample, "sample");
        this.f4247a = name;
        this.f4248b = sample;
        this.f4249c = new ArrayList<>();
    }

    public final void a(ArrayList<b> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.f4249c = arrayList;
    }

    public final ArrayList<b> b() {
        return this.f4249c;
    }

    /* renamed from: c, reason: from getter */
    public final String getF4247a() {
        return this.f4247a;
    }

    public final void d() {
        this.e = SystemClock.uptimeMillis();
        Iterator<T> it = this.f4249c.iterator();
        while (it.hasNext()) {
            ((b) it.next()).f();
        }
    }

    public final void a() {
        HashMap<String, Object> hashMap = new HashMap<>();
        long uptimeMillis = SystemClock.uptimeMillis() - this.e;
        Iterator<b> it = this.f4249c.iterator();
        while (it.hasNext()) {
            b next = it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("interval", next.getF4216b());
            for (Map.Entry<String, Data> entry : next.a(uptimeMillis).entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().g());
            }
            JSONObject a2 = next.a();
            if (a2 != null) {
                UtilsKt.merge(jSONObject, a2);
            }
            hashMap.put(next.c(), jSONObject);
        }
        hashMap.put("cost", Long.valueOf(uptimeMillis));
        hashMap.put("scene", this.f4247a);
        hashMap.put("sample", this.f4248b);
        hashMap.put(NativeProtocol.WEB_DIALOG_PARAMS, this.d);
        i.f4243a.a().a(hashMap);
    }

    public /* synthetic */ j(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, str2);
    }

    public final void a(String k, String v) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.d == null) {
            this.d = new JSONObject();
        }
        JSONObject jSONObject = this.d;
        if (jSONObject != null) {
            jSONObject.put(k, v);
        }
    }

    public final void a(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.length() > 0) {
            if (this.d == null) {
                this.d = new JSONObject();
            }
            JSONObject jSONObject = this.d;
            if (jSONObject != null) {
                UtilsKt.merge(jSONObject, json);
            }
        }
    }
}
