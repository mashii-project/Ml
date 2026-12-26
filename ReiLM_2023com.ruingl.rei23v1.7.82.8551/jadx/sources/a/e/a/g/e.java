package a.e.a.g;

import android.content.Context;
import android.util.Log;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.Feature;
import com.oplus.ocs.base.common.api.Api;
import com.oplus.ocs.base.common.api.OplusApi;
import com.oplus.ocs.base.internal.ClientSettings;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class e extends OplusApi<Api.ApiOptions.NoOptions, e> {

    /* renamed from: g, reason: collision with root package name */
    public static final List<Feature> f74g = new ArrayList();
    public static final Api.ClientKey<a> m;
    public static u o;
    public static e r;
    public static final Api.AbstractClientBuilder<a, Api.ApiOptions.NoOptions> t;
    public static final Api<Api.ApiOptions.NoOptions> u;

    static {
        Api.ClientKey<a> clientKey = new Api.ClientKey<>();
        m = clientKey;
        m mVar = new m();
        t = mVar;
        u = new Api<>("HyperBoostClient.API", mVar, clientKey);
        r = null;
        o = null;
    }

    public e(Context context, u uVar) {
        super(context, u, (Api.ApiOptions) null, new ClientSettings(context.getPackageName(), 100001, f74g));
        o = uVar;
        uVar.g(context);
        checkCapability();
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public void checkAuthResult(CapabilityInfo capabilityInfo) {
        Log.i("HyperBoostUnitClient", "callback result");
        o.g(capabilityInfo.getAuthResult());
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public int getVersion() {
        return 100006;
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public boolean hasFeature(String str) {
        return true;
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public void init() {
    }
}
