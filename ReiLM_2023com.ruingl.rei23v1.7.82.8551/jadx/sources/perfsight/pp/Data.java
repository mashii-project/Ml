package perfsight.pp;

import com.bytedance.ttgame.perfsight.core.UtilsKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: Data.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J;\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010+\u001a\u00020,J\t\u0010-\u001a\u00020\u0014HÖ\u0001J\u000e\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020\u0003J\t\u00100\u001a\u000201HÖ\u0001J\u000e\u00102\u001a\u00020'2\u0006\u0010/\u001a\u00020\u0003R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010\u0012¨\u00063"}, d2 = {"Lcom/bytedance/ttgame/perfsight/core/Data;", "", "start", "", "stop", "peak", "avg", com.bytedance.apm.constant.i.PERF_DISK_TOTAL, "(DDDDD)V", "array", "", "getArray", "()Ljava/util/List;", "setArray", "(Ljava/util/List;)V", "getAvg", "()D", "setAvg", "(D)V", com.bytedance.apm.util.i.TAG, "", "getI", "()I", "setI", "(I)V", "getPeak", "setPeak", "getStart", "getStop", "setStop", "getTotal", "setTotal", "component1", "component2", "component3", "component4", "component5", "copy", "count", "", "equals", "", "other", "finish", "Lorg/json/JSONObject;", "hashCode", "put2Array", "d", "toString", "", "updateData", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: perfsight.pp.e, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class Data {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final double start;

    /* renamed from: b, reason: collision with root package name and from toString */
    private double stop;

    /* renamed from: c, reason: collision with root package name and from toString */
    private double peak;

    /* renamed from: d, reason: from toString */
    private double avg;

    /* renamed from: e, reason: from toString */
    private double total;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private List<Double> f4228g;

    public Data(double d, double d2, double d3, double d4, double d5) {
        this.start = d;
        this.stop = d2;
        this.peak = d3;
        this.avg = d4;
        this.total = d5;
    }

    /* renamed from: a, reason: from getter */
    public final double getStart() {
        return this.start;
    }

    public final Data a(double d, double d2, double d3, double d4, double d5) {
        return new Data(d, d2, d3, d4, d5);
    }

    public final void a(int i) {
        this.f = i;
    }

    /* renamed from: b, reason: from getter */
    public final double getStop() {
        return this.stop;
    }

    public final void b(double d) {
        this.avg = d;
    }

    /* renamed from: c, reason: from getter */
    public final double getPeak() {
        return this.peak;
    }

    public final void c(double d) {
        this.peak = d;
    }

    /* renamed from: d, reason: from getter */
    public final double getAvg() {
        return this.avg;
    }

    public final void d(double d) {
        this.stop = d;
    }

    /* renamed from: e, reason: from getter */
    public final double getTotal() {
        return this.total;
    }

    public final void e(double d) {
        this.total = d;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Data)) {
            return false;
        }
        Data data = (Data) other;
        return Intrinsics.areEqual((Object) Double.valueOf(this.start), (Object) Double.valueOf(data.start)) && Intrinsics.areEqual((Object) Double.valueOf(this.stop), (Object) Double.valueOf(data.stop)) && Intrinsics.areEqual((Object) Double.valueOf(this.peak), (Object) Double.valueOf(data.peak)) && Intrinsics.areEqual((Object) Double.valueOf(this.avg), (Object) Double.valueOf(data.avg)) && Intrinsics.areEqual((Object) Double.valueOf(this.total), (Object) Double.valueOf(data.total));
    }

    public final void f() {
        this.f++;
    }

    public final JSONObject g() {
        double d;
        int i = this.f;
        if (i != 0) {
            double d2 = this.total;
            double d3 = i;
            Double.isNaN(d3);
            d = d2 / d3;
        } else {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        this.avg = d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("start", this.start);
        jSONObject.put("stop", this.stop);
        jSONObject.put("peak", this.peak);
        jSONObject.put("avg", UtilsKt.twoDigit(this.avg));
        List<Double> list = this.f4228g;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                jSONObject.put("array", this.f4228g);
            }
        }
        return jSONObject;
    }

    public final List<Double> h() {
        return this.f4228g;
    }

    public int hashCode() {
        return (((((((e$$ExternalSyntheticBackport0.m(this.start) * 31) + e$$ExternalSyntheticBackport0.m(this.stop)) * 31) + e$$ExternalSyntheticBackport0.m(this.peak)) * 31) + e$$ExternalSyntheticBackport0.m(this.avg)) * 31) + e$$ExternalSyntheticBackport0.m(this.total);
    }

    public final double i() {
        return this.avg;
    }

    /* renamed from: j, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public final double k() {
        return this.peak;
    }

    public final double l() {
        return this.start;
    }

    public final double m() {
        return this.stop;
    }

    public final double n() {
        return this.total;
    }

    public String toString() {
        return "Data(start=" + this.start + ", stop=" + this.stop + ", peak=" + this.peak + ", avg=" + this.avg + ", total=" + this.total + ')';
    }

    public final void a(List<Double> list) {
        this.f4228g = list;
    }

    public final void f(double d) {
        this.stop = d;
        if (d > this.peak) {
            this.peak = d;
        }
        this.total += d;
    }

    public final void a(double d) {
        if (this.f4228g == null) {
            this.f4228g = new ArrayList();
        }
        List<Double> list = this.f4228g;
        Intrinsics.checkNotNull(list);
        list.add(Double.valueOf(d));
    }
}
