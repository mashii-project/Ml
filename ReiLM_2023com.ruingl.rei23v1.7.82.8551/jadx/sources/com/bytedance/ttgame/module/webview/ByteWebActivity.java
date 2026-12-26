package com.bytedance.ttgame.module.webview;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.view.ContextThemeWrapper;
import com.bytedance.ttgame.module.webview.api.WebViewService;
import com.bytedance.ttgame.module.webview.api.common.InitConfig;
import com.bytedance.ttgame.module.webview.api.util.Aabutil;
import gsdk.impl.webview.isolate.ab;
import gsdk.impl.webview.isolate.ad;
import gsdk.impl.webview.isolate.r;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ByteWebActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\n"}, d2 = {"Lcom/bytedance/ttgame/module/webview/ByteWebActivity;", "Lcom/bytedance/ttgame/module/webview/base/BaseByteWebActivity;", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class ByteWebActivity extends ab {

    /* renamed from: a, reason: collision with root package name */
    private HashMap f2733a;

    @Override // gsdk.impl.webview.isolate.ab
    public View a(int i) {
        if (this.f2733a == null) {
            this.f2733a = new HashMap();
        }
        View view = (View) this.f2733a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f2733a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // gsdk.impl.webview.isolate.ab
    public void a() {
        HashMap hashMap = this.f2733a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Context context = ad.a(newBase);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        super.attachBaseContext(new a(resources.getConfiguration(), context, context, R.style.Base_Theme_AppCompat_Empty));
    }

    /* compiled from: ByteWebActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/ttgame/module/webview/ByteWebActivity$attachBaseContext$wrappedContext$1", "Landroidx/appcompat/view/ContextThemeWrapper;", "applyOverrideConfiguration", "", "overrideConfiguration", "Landroid/content/res/Configuration;", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public static final class a extends ContextThemeWrapper {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Configuration f2734a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2735b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Configuration configuration, Context context, Context context2, int i) {
            super(context2, i);
            this.f2734a = configuration;
            this.f2735b = context;
        }

        @Override // androidx.appcompat.view.ContextThemeWrapper
        public void applyOverrideConfiguration(Configuration overrideConfiguration) {
            if (overrideConfiguration != null) {
                overrideConfiguration.setTo(this.f2734a);
            }
            super.applyOverrideConfiguration(overrideConfiguration);
        }
    }

    @Override // gsdk.impl.webview.isolate.ab, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Aabutil.checkInject(this);
        r.a().d(getApplicationContext());
        InitConfig build = new InitConfig.Builder().isDebug(getIntent().getBooleanExtra("isDebug", false)).isDetachedProcess(true).setAid(getIntent().getStringExtra("appid")).enableWebInterceptBackPress(getIntent().getBooleanExtra("enableWebInterceptBackPress", false)).build();
        Intrinsics.checkNotNullExpressionValue(build, "InitConfig.Builder()\n   …   )\n            .build()");
        WebViewService companion = WebViewService.INSTANCE.getInstance();
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "this.application");
        companion.init(application, build);
        super.onCreate(savedInstanceState);
    }
}
