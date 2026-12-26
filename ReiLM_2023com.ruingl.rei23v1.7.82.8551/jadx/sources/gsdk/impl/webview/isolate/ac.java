package gsdk.impl.webview.isolate;

import android.app.Activity;
import com.bytedance.ttgame.module.webview.api.IExitWebViewCallback;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WebActivityManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ttgame/module/webview/base/WebActivityManager;", "", "()V", "activityStack", "Ljava/util/Stack;", "Landroid/app/Activity;", "addActivity", "", "activity", "clearActivity", "closeActivity", "getActivityCount", "", "removeActivity", "Companion", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class ac {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4051a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final Lazy f4052c = LazyKt.lazy(b.f4054a);
    private static IExitWebViewCallback d;
    private static i e;

    /* renamed from: b, reason: collision with root package name */
    private final Stack<Activity> f4053b;

    private ac() {
        this.f4053b = new Stack<>();
    }

    public /* synthetic */ ac(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: WebActivityManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/ttgame/module/webview/base/WebActivityManager$Companion;", "", "()V", "instance", "Lcom/bytedance/ttgame/module/webview/base/WebActivityManager;", "getInstance", "()Lcom/bytedance/ttgame/module/webview/base/WebActivityManager;", "instance$delegate", "Lkotlin/Lazy;", "mCloseCallback", "Lcom/bytedance/ttgame/module/webview/IWebAidlCallback;", "getMCloseCallback", "()Lcom/bytedance/ttgame/module/webview/IWebAidlCallback;", "setMCloseCallback", "(Lcom/bytedance/ttgame/module/webview/IWebAidlCallback;)V", "mExitCallback", "Lcom/bytedance/ttgame/module/webview/api/IExitWebViewCallback;", "getMExitCallback", "()Lcom/bytedance/ttgame/module/webview/api/IExitWebViewCallback;", "setMExitCallback", "(Lcom/bytedance/ttgame/module/webview/api/IExitWebViewCallback;)V", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class a {
        public final ac a() {
            Lazy lazy = ac.f4052c;
            a aVar = ac.f4051a;
            return (ac) lazy.getValue();
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(IExitWebViewCallback iExitWebViewCallback) {
            ac.d = iExitWebViewCallback;
        }

        public final IExitWebViewCallback b() {
            return ac.d;
        }

        public final void a(i iVar) {
            ac.e = iVar;
        }

        public final i c() {
            return ac.e;
        }
    }

    /* compiled from: WebActivityManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ttgame/module/webview/base/WebActivityManager;", "invoke"}, k = 3, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    static final class b extends Lambda implements Function0<ac> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f4054a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ac invoke() {
            return new ac(null);
        }
    }

    public final void a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f4053b.add(activity);
    }

    public final void b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.f4053b.contains(activity) && activity.isFinishing()) {
            this.f4053b.remove(activity);
        }
    }

    public final void c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    public final int a() {
        return this.f4053b.size();
    }

    public final void b() {
        Iterator<Activity> it = this.f4053b.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (next != null && !next.isFinishing()) {
                next.finish();
            }
        }
    }
}
