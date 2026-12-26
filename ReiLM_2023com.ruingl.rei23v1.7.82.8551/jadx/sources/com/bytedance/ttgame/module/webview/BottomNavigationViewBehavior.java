package com.bytedance.ttgame.module.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes2.dex */
public class BottomNavigationViewBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a, reason: collision with root package name */
    private int f2731a;

    /* renamed from: b, reason: collision with root package name */
    private a f2732b;

    /* loaded from: classes2.dex */
    public interface a {
        void a(View view, View view2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return true;
    }

    public BottomNavigationViewBehavior() {
        this.f2731a = 0;
    }

    public BottomNavigationViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2731a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).topMargin = coordinatorLayout.getMeasuredHeight() - view.getMeasuredHeight();
        return super.onLayoutChild(coordinatorLayout, view, i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        super.onNestedPreScroll(coordinatorLayout, view, view2, i, i2, iArr, i3);
        boolean z = i2 > 0 && view.getTranslationY() >= ((float) view.getHeight());
        if ((i2 < 0 && view.getTranslationY() <= 0.0f) || z) {
            return;
        }
        int i4 = this.f2731a + i2;
        this.f2731a = i4;
        int i5 = i4 >= 0 ? i4 : 0;
        this.f2731a = i5;
        int height = i5 > view.getHeight() ? view.getHeight() : this.f2731a;
        this.f2731a = height;
        view.setTranslationY(height);
        a aVar = this.f2732b;
        if (aVar != null) {
            aVar.a(view, view2);
        }
    }

    public void a(a aVar) {
        this.f2732b = aVar;
    }

    public void a() {
        this.f2731a = 0;
    }
}
