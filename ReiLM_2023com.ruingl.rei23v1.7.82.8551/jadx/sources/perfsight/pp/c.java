package perfsight.pp;

import com.bytedance.ttgame.perfsight.adapter.ICache;
import com.ss.android.common.applog.AppLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Cache.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ttgame/perfsight/core/Cache;", "Lcom/bytedance/ttgame/perfsight/adapter/ICache;", "()V", "cache", "getLong", "", AppLog.KEY_ENCRYPT_RESP_KEY, "", "default", "getString", "putLong", "", "value", "putString", "data", "set", "impl", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class c implements ICache {

    /* renamed from: a, reason: collision with root package name */
    public static final c f4219a = new c();

    /* renamed from: b, reason: collision with root package name */
    private static ICache f4220b = new k();

    private c() {
    }

    public final void a(ICache impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        f4220b = impl;
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public long getLong(String key, long r3) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f4220b.getLong(key, r3);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public String getString(String key, String r3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(r3, "default");
        return f4220b.getString(key, r3);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public void putLong(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        f4220b.putLong(key, value);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public void putString(String key, String data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        f4220b.putString(key, data);
    }
}
