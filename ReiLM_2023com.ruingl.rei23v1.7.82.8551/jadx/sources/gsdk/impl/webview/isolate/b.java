package gsdk.impl.webview.isolate;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bytedance.ttgame.module.webview.api.WebViewService;
import com.facebook.appevents.codeless.internal.Constants;

/* compiled from: AndroidBug5497Workaround.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private View f4120a;

    /* renamed from: b, reason: collision with root package name */
    private int f4121b;

    /* renamed from: c, reason: collision with root package name */
    private FrameLayout.LayoutParams f4122c;
    private int d;
    private int e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4123g = true;
    private int h;

    public static void a(Activity activity) {
        new b(activity);
    }

    private b(Activity activity) {
        this.h = activity.getResources().getDimensionPixelSize(activity.getResources().getIdentifier("status_bar_height", "dimen", Constants.PLATFORM));
        WebViewService.INSTANCE.getInstance().webviewLogPrint("statusBarHeight", "height:" + this.h, 1);
        View childAt = ((FrameLayout) activity.findViewById(R.id.content)).getChildAt(0);
        this.f4120a = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: gsdk.impl.webview.isolate.b.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (b.this.f4123g) {
                    b bVar = b.this;
                    bVar.d = bVar.f4120a.getHeight();
                    b bVar2 = b.this;
                    bVar2.e = bVar2.f4120a.getWidth();
                    b.this.f4123g = false;
                }
                if (b.this.c()) {
                    b bVar3 = b.this;
                    bVar3.f = Math.min(bVar3.d, b.this.e);
                } else {
                    b bVar4 = b.this;
                    bVar4.f = Math.max(bVar4.d, b.this.e);
                }
                WebViewService.INSTANCE.getInstance().webviewLogPrint("onGlobalLayout", "currentHeight:" + b.this.f, 1);
                b.this.a();
            }
        });
        this.f4122c = (FrameLayout.LayoutParams) this.f4120a.getLayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        int b2 = b();
        WebViewService.INSTANCE.getInstance().webviewLogPrint("usableHeightNow", "usableHeightNow:" + b2, 1);
        if (b2 != this.f4121b) {
            int height = this.f4120a.getRootView().getHeight();
            int i = height - b2;
            if (i > height / 4) {
                if (Build.VERSION.SDK_INT >= 19) {
                    this.f4122c.height = (height - i) + this.h;
                } else {
                    this.f4122c.height = height - i;
                }
            } else {
                this.f4122c.height = this.f;
            }
            this.f4120a.requestLayout();
            this.f4121b = b2;
        }
    }

    private int b() {
        Rect rect = new Rect();
        this.f4120a.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c() {
        Rect rect = new Rect();
        this.f4120a.getRootView().getWindowVisibleDisplayFrame(rect);
        return rect.width() > rect.height();
    }
}
