package perfsight.pp;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.ttgame.perfsight.adapter.ICache;
import com.bytedance.ttgame.perfsight.core.ContextProvider;
import com.ss.android.common.applog.AppLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultCache.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0002J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/ttgame/perfsight/impl/DefaultCache;", "Lcom/bytedance/ttgame/perfsight/adapter/ICache;", "()V", "getLong", "", AppLog.KEY_ENCRYPT_RESP_KEY, "", "default", "getRepo", "Landroid/content/SharedPreferences;", "getString", "putLong", "", "value", "putString", "data", "Companion", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class k implements ICache {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4250a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    public static final String f4251b = "perfSight_config";

    /* compiled from: DefaultCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ttgame/perfsight/impl/DefaultCache$Companion;", "", "()V", "repo", "", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final SharedPreferences a() {
        Context context = ContextProvider.INSTANCE.get();
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences(f4251b, 0) : null;
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public long getLong(String key, long r3) {
        Intrinsics.checkNotNullParameter(key, "key");
        return a().getLong(key, r3);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public String getString(String key, String r3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(r3, "default");
        return a().getString(key, r3);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public void putLong(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        a().edit().putLong(key, value).apply();
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ICache
    public void putString(String key, String data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        a().edit().putString(key, data).apply();
    }
}
