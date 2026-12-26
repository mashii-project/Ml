package a.e.a.g;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.oplus.ocs.base.common.api.Api;
import com.oplus.ocs.base.internal.ClientSettings;

/* loaded from: classes.dex */
public class m extends Api.AbstractClientBuilder {
    @Override // com.oplus.ocs.base.common.api.Api.AbstractClientBuilder
    public Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj) {
        Log.d("HyperBoostClientBuilder", "buildClient");
        return new a(context, looper);
    }
}
