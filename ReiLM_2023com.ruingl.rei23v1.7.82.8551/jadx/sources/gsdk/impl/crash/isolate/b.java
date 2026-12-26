package gsdk.impl.crash.isolate;

import android.util.Log;
import android.util.Pair;
import com.bytedance.common.utility.k;
import com.bytedance.ttgame.module.crash.CrashInitConfig;
import com.bytedance.ttgame.module.crash.CrashService;
import com.bytedance.ttgame.module.crash.OnNetworkClientListener;
import com.facebook.internal.NativeProtocol;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: DefaultOkHttpClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J3\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J<\u0010\u000b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016JN\u0010\u000b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010\u0018\u00010\u000f2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001e\u0010\u0011\u001a\u00020\u00122\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0002J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/ttgame/module/crash/DefaultOkHttpClient;", "Lcom/bytedance/common/utility/NetworkClient;", "()V", "TAG", "", "get", "url", "requestHeaders", "", "ctx", "Lcom/bytedance/common/utility/NetworkClient$ReqContext;", "post", "data", "", NativeProtocol.WEB_DIALOG_PARAMS, "", "Landroid/util/Pair;", "setHeaders", "Lokhttp3/Headers;", "uploadMonitor", "", "success", "", "monitor", "Lcom/bytedance/ttgame/module/crash/OnNetworkClientListener;", "crash_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class b extends k {

    /* renamed from: a, reason: collision with root package name */
    private final String f4028a = "DefaultOkHttpClient";

    @Override // com.bytedance.common.utility.k
    public String get(String str, Map<String, String> map, k.a aVar) {
        HttpUrl parse;
        OnNetworkClientListener networkClientListener;
        OnNetworkClientListener networkClientListener2;
        Log.d(this.f4028a, "request get: " + str);
        String str2 = (String) null;
        OkHttpClient build = new OkHttpClient.Builder().readTimeout(100L, TimeUnit.SECONDS).connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).build();
        Request.Builder builder = new Request.Builder();
        if (str != null) {
            try {
                parse = HttpUrl.INSTANCE.parse(str);
            } catch (Throwable th) {
                Log.e(this.f4028a, "get request failed");
                th.printStackTrace();
            }
        } else {
            parse = null;
        }
        Intrinsics.checkNotNull(parse);
        Response execute = build.newCall(builder.url(parse.newBuilder().build()).get().headers(a(map)).build()).execute();
        if (execute.isSuccessful()) {
            CrashService crashService = CrashService.getInstance();
            Intrinsics.checkNotNullExpressionValue(crashService, "CrashService.getInstance()");
            CrashInitConfig config = crashService.getConfig();
            if (config != null && (networkClientListener2 = config.getNetworkClientListener()) != null) {
                a(true, str, networkClientListener2);
            }
        } else {
            CrashService crashService2 = CrashService.getInstance();
            Intrinsics.checkNotNullExpressionValue(crashService2, "CrashService.getInstance()");
            CrashInitConfig config2 = crashService2.getConfig();
            if (config2 != null && (networkClientListener = config2.getNetworkClientListener()) != null) {
                a(false, str, networkClientListener);
            }
        }
        ResponseBody body = execute.body();
        str2 = body != null ? body.string() : null;
        return str2 != null ? str2 : "";
    }

    @Override // com.bytedance.common.utility.k
    public String post(String str, List<Pair<String, String>> list, Map<String, String> map, k.a aVar) {
        HttpUrl parse;
        OnNetworkClientListener networkClientListener;
        OnNetworkClientListener networkClientListener2;
        Log.d(this.f4028a, "request post: " + str);
        String str2 = (String) null;
        OkHttpClient build = new OkHttpClient.Builder().readTimeout(100L, TimeUnit.SECONDS).connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).build();
        Request.Builder builder = new Request.Builder();
        if (str != null) {
            try {
                parse = HttpUrl.INSTANCE.parse(str);
            } catch (Throwable th) {
                Log.e(this.f4028a, "post request failed");
                th.printStackTrace();
            }
        } else {
            parse = null;
        }
        Intrinsics.checkNotNull(parse);
        HttpUrl.Builder newBuilder = parse.newBuilder();
        FormBody.Builder builder2 = new FormBody.Builder(null, 1, null);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = pair.first;
                Intrinsics.checkNotNullExpressionValue(obj, "it.first");
                Object obj2 = pair.second;
                Intrinsics.checkNotNullExpressionValue(obj2, "it.second");
                builder2.add((String) obj, (String) obj2);
            }
        }
        Response execute = build.newCall(builder.url(newBuilder.build()).post(builder2.build()).headers(a(map)).build()).execute();
        if (execute.isSuccessful()) {
            CrashService crashService = CrashService.getInstance();
            Intrinsics.checkNotNullExpressionValue(crashService, "CrashService.getInstance()");
            CrashInitConfig config = crashService.getConfig();
            if (config != null && (networkClientListener2 = config.getNetworkClientListener()) != null) {
                a(true, str, networkClientListener2);
            }
        } else {
            CrashService crashService2 = CrashService.getInstance();
            Intrinsics.checkNotNullExpressionValue(crashService2, "CrashService.getInstance()");
            CrashInitConfig config2 = crashService2.getConfig();
            if (config2 != null && (networkClientListener = config2.getNetworkClientListener()) != null) {
                a(false, str, networkClientListener);
            }
        }
        ResponseBody body = execute.body();
        str2 = body != null ? body.string() : null;
        return str2 != null ? str2 : "";
    }

    @Override // com.bytedance.common.utility.k
    public String post(String str, byte[] bArr, Map<String, String> map, k.a aVar) {
        HttpUrl parse;
        OnNetworkClientListener networkClientListener;
        OnNetworkClientListener networkClientListener2;
        Log.d(this.f4028a, "request post: " + str);
        String str2 = (String) null;
        OkHttpClient build = new OkHttpClient.Builder().readTimeout(100L, TimeUnit.SECONDS).connectTimeout(60L, TimeUnit.SECONDS).writeTimeout(60L, TimeUnit.SECONDS).build();
        Request.Builder builder = new Request.Builder();
        if (str != null) {
            try {
                parse = HttpUrl.INSTANCE.parse(str);
            } catch (Throwable th) {
                Log.e(this.f4028a, "post request failed");
                th.printStackTrace();
            }
        } else {
            parse = null;
        }
        Intrinsics.checkNotNull(parse);
        HttpUrl.Builder newBuilder = parse.newBuilder();
        RequestBody.Companion companion = RequestBody.INSTANCE;
        Intrinsics.checkNotNull(bArr);
        Response execute = build.newCall(builder.url(newBuilder.build()).post(RequestBody.Companion.create$default(companion, (MediaType) null, bArr, 0, 0, 12, (Object) null)).headers(a(map)).build()).execute();
        if (execute.isSuccessful()) {
            CrashService crashService = CrashService.getInstance();
            Intrinsics.checkNotNullExpressionValue(crashService, "CrashService.getInstance()");
            CrashInitConfig config = crashService.getConfig();
            if (config != null && (networkClientListener2 = config.getNetworkClientListener()) != null) {
                a(true, str, networkClientListener2);
            }
        } else {
            CrashService crashService2 = CrashService.getInstance();
            Intrinsics.checkNotNullExpressionValue(crashService2, "CrashService.getInstance()");
            CrashInitConfig config2 = crashService2.getConfig();
            if (config2 != null && (networkClientListener = config2.getNetworkClientListener()) != null) {
                a(false, str, networkClientListener);
            }
        }
        ResponseBody body = execute.body();
        str2 = body != null ? body.string() : null;
        return str2 != null ? str2 : "";
    }

    private final void a(boolean z, String str, OnNetworkClientListener onNetworkClientListener) {
        HashMap hashMap = new HashMap();
        hashMap.put("success", String.valueOf(z));
        hashMap.put("url", str);
        if (onNetworkClientListener != null) {
            onNetworkClientListener.onFinished(hashMap);
        }
    }

    private final Headers a(Map<String, String> map) {
        Set<String> keySet;
        Headers.Builder builder = new Headers.Builder();
        if (map != null && (keySet = map.keySet()) != null) {
            for (String str : keySet) {
                String str2 = map.get(str);
                if (str2 != null) {
                    builder.add(str, str2);
                }
            }
        }
        return builder.build();
    }
}
