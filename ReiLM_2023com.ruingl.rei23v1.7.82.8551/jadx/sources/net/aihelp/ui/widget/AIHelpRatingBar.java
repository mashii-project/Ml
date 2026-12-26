package net.aihelp.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import net.aihelp.common.CustomConfig;
import net.aihelp.utils.ResResolver;
import net.aihelp.utils.Styles;

/* loaded from: classes3.dex */
public class AIHelpRatingBar extends View {
    private int mCurrGrade;
    private Bitmap mFocusedDrawable;
    private int mGradeLevel;
    private OnStatusChangedListener mListener;
    private int mSpacing;
    private int mStarHeight;
    private int mStarWidth;
    private Bitmap mUnfocusedDrawable;

    /* loaded from: classes3.dex */
    public interface OnStatusChangedListener {
        void onRateStatusChanged(int i);
    }

    public int getSelectGrade() {
        return this.mCurrGrade;
    }

    public boolean isFullStar() {
        return this.mCurrGrade == this.mGradeLevel;
    }

    public AIHelpRatingBar(Context context) {
        this(context, null);
    }

    public AIHelpRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AIHelpRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mStarWidth = 30;
        this.mStarHeight = 30;
        int[] styleable = ResResolver.getStyleable("aihelp_rating_bar");
        if (styleable != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, styleable);
            int resourceId = obtainStyledAttributes.getResourceId(ResResolver.getStyleableFieldIndex("aihelp_rating_bar", "aihelp_rating_bar_focused"), ResResolver.getDrawableId("aihelp_svg_star_selected"));
            int resourceId2 = obtainStyledAttributes.getResourceId(ResResolver.getStyleableFieldIndex("aihelp_rating_bar", "aihelp_rating_bar_unfocused"), ResResolver.getDrawableId("aihelp_svg_star_unselected"));
            this.mSpacing = obtainStyledAttributes.getDimensionPixelSize(ResResolver.getStyleableFieldIndex("aihelp_rating_bar", "aihelp_rating_bar_horizontal_spacing"), dip2px(context, 27.0d));
            this.mGradeLevel = obtainStyledAttributes.getInt(ResResolver.getStyleableFieldIndex("aihelp_rating_bar", "aihelp_rating_bar_grade_level"), 5);
            this.mCurrGrade = obtainStyledAttributes.getInt(ResResolver.getStyleableFieldIndex("aihelp_rating_bar", "aihelp_rating_bar_default_grade"), this.mGradeLevel);
            obtainStyledAttributes.recycle();
            if (resourceId != 0) {
                this.mFocusedDrawable = getDrawableBitmap(context, resourceId, Styles.getColor(CustomConfig.CommonSetting.highlightedColor));
            }
            if (resourceId2 != 0) {
                this.mUnfocusedDrawable = getDrawableBitmap(context, resourceId2, Styles.getColorWithAlpha(CustomConfig.CommonSetting.highlightedColor, 0.20000000298023224d));
            }
            Bitmap bitmap = this.mFocusedDrawable;
            if (bitmap != null) {
                this.mStarWidth = bitmap.getWidth();
                this.mStarHeight = this.mFocusedDrawable.getHeight();
            }
        }
    }

    protected int dip2px(Context context, double d) {
        if (context == null) {
            return (int) d;
        }
        double d2 = context.getResources().getDisplayMetrics().density;
        Double.isNaN(d2);
        return (int) ((d * d2) + 0.5d);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.mStarWidth;
        int i4 = this.mGradeLevel;
        setMeasuredDimension((i3 * i4) + (this.mSpacing * (i4 - 1)), this.mStarHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mFocusedDrawable == null || this.mUnfocusedDrawable == null) {
            return;
        }
        for (int i = 0; i < this.mGradeLevel; i++) {
            int i2 = this.mStarWidth;
            int i3 = i2 * i;
            if (i > 0) {
                i3 = (this.mSpacing * i) + (i2 * i);
            }
            if (this.mCurrGrade > i) {
                canvas.drawBitmap(this.mFocusedDrawable, i3, 0.0f, (Paint) null);
            } else {
                canvas.drawBitmap(this.mUnfocusedDrawable, i3, 0.0f, (Paint) null);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        if (this.mFocusedDrawable != null && this.mUnfocusedDrawable != null && ((action = motionEvent.getAction()) == 1 || action == 2)) {
            float x = motionEvent.getX();
            if (x < 0.0f) {
                x = 0.0f;
            }
            int width = ((int) (x / (this.mFocusedDrawable.getWidth() + this.mSpacing))) + 1;
            if (width < 0) {
                width = 1;
            } else {
                int i = this.mGradeLevel;
                if (width > i) {
                    width = i;
                }
            }
            if (this.mCurrGrade == width) {
                return true;
            }
            this.mCurrGrade = width;
            OnStatusChangedListener onStatusChangedListener = this.mListener;
            if (onStatusChangedListener != null) {
                onStatusChangedListener.onRateStatusChanged(width);
            }
            invalidate();
        }
        return true;
    }

    public static Bitmap getDrawableBitmap(Context context, int i, int i2) {
        VectorDrawableCompat create = VectorDrawableCompat.create(context.getResources(), i, null);
        if (create != null) {
            DrawableCompat.setTint(DrawableCompat.wrap(create).mutate(), i2);
        }
        Bitmap createBitmap = Bitmap.createBitmap(create.getIntrinsicWidth(), create.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        create.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        create.draw(canvas);
        return createBitmap;
    }

    public void setOnStatusChangedListener(OnStatusChangedListener onStatusChangedListener) {
        this.mListener = onStatusChangedListener;
    }
}
