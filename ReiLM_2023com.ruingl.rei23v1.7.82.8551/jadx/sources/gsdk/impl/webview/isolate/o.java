package gsdk.impl.webview.isolate;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;

/* compiled from: KeyBoardManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/ttgame/module/webview/TTGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mRootView", "Landroid/view/View;", "mListener", "Lcom/bytedance/ttgame/module/webview/IKeyBordListener;", "(Landroid/view/View;Lcom/bytedance/ttgame/module/webview/IKeyBordListener;)V", "SOFT_KEY_BOARD_MIN_HEIGHT", "", "mIsInpuUp", "", "mLastVisibleHeight", "getMLastVisibleHeight", "()I", "setMLastVisibleHeight", "(I)V", "mScreenRect", "Landroid/graphics/Rect;", "onGlobalLayout", "", "release", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class o implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: b, reason: collision with root package name */
    private int f4158b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4159c;
    private View e;
    private h f;

    /* renamed from: a, reason: collision with root package name */
    private final int f4157a = 200;
    private Rect d = new Rect();

    public o(View view, h hVar) {
        this.e = view;
        this.f = hVar;
    }

    /* renamed from: a, reason: from getter */
    public final int getF4158b() {
        return this.f4158b;
    }

    public final void a(int i) {
        this.f4158b = i;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rect = new Rect();
        View view = this.e;
        if (view != null) {
            view.getWindowVisibleDisplayFrame(rect);
        }
        if (this.d.height() == 0 || this.d.width() == 0) {
            this.d.right = rect.right;
            this.d.bottom = rect.bottom;
        }
        int height = rect.height();
        if (this.f4158b == 0) {
            this.f4158b = height;
        }
        if (this.f4159c || !(height == this.d.height() || height == this.d.width())) {
            if (Math.abs(this.f4158b - height) >= this.f4157a) {
                if (this.f4158b > height) {
                    this.f4159c = true;
                    h hVar = this.f;
                    if (hVar != null) {
                        hVar.a();
                    }
                } else {
                    this.f4159c = false;
                    h hVar2 = this.f;
                    if (hVar2 != null) {
                        hVar2.b();
                    }
                }
            }
            this.f4158b = height;
        }
    }

    public final void b() {
        this.e = (View) null;
        this.f = (h) null;
    }
}
