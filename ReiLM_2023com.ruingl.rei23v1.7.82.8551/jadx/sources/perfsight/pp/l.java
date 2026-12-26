package perfsight.pp;

import android.util.Log;
import com.bytedance.ttgame.perfsight.adapter.ILogger;
import com.bytedance.ttgame.perfsight.core.Constant;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultLogger.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/ttgame/perfsight/impl/DefaultLogger;", "Lcom/bytedance/ttgame/perfsight/adapter/ILogger;", "()V", "d", "", FirebaseAnalytics.Param.CONTENT, "", "e", "v", "w", "perfsight_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class l implements ILogger {
    @Override // com.bytedance.ttgame.perfsight.adapter.ILogger
    public void d(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Log.d(Constant.TAG, content);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ILogger
    public void e(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Log.e(Constant.TAG, content);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ILogger
    public void v(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Log.v(Constant.TAG, content);
    }

    @Override // com.bytedance.ttgame.perfsight.adapter.ILogger
    public void w(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Log.w(Constant.TAG, content);
    }
}
