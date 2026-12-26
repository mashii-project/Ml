package com.moba.unityplugin.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.moba.unityplugin.R;

/* loaded from: classes2.dex */
public class PromptDialog extends Dialog {
    private static final Bitmap.Config BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    private static final int DEFAULT_RADIUS = 6;
    public static final int DIALOG_TYPE_DEFAULT = 0;
    public static final int DIALOG_TYPE_HELP = 1;
    public static final int DIALOG_TYPE_INFO = 0;
    public static final int DIALOG_TYPE_SUCCESS = 3;
    public static final int DIALOG_TYPE_WARNING = 4;
    public static final int DIALOG_TYPE_WRONG = 2;
    private AnimationSet mAnimIn;
    private AnimationSet mAnimOut;
    private CharSequence mBtnText;
    private CharSequence mContent;
    private TextView mContentTv;
    private int mDialogType;
    private View mDialogView;
    private boolean mIsShowAnim;
    private OnPositiveListener mOnPositiveListener;
    private TextView mPositiveBtn;
    private CharSequence mTitle;
    private TextView mTitleTv;

    /* loaded from: classes2.dex */
    public interface OnPositiveListener {
        void onClick(PromptDialog promptDialog);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    public PromptDialog(Context context) {
        this(context, 0);
    }

    public PromptDialog(Context context, int i) {
        super(context, R.style.color_dialog);
        init();
    }

    private void init() {
        this.mAnimIn = ColorDialogAnimationLoader.getInAnimation(getContext());
        this.mAnimOut = ColorDialogAnimationLoader.getOutAnimation(getContext());
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initListener();
    }

    private void initView() {
        View inflate = View.inflate(getContext(), R.layout.layout_promptdialog, null);
        setContentView(inflate);
        resizeDialog();
        this.mDialogView = getWindow().getDecorView().findViewById(android.R.id.content);
        this.mTitleTv = (TextView) inflate.findViewById(R.id.tvTitle);
        this.mContentTv = (TextView) inflate.findViewById(R.id.tvContent);
        this.mPositiveBtn = (TextView) inflate.findViewById(R.id.btnPositive);
        View findViewById = findViewById(R.id.llBtnGroup);
        ((ImageView) inflate.findViewById(R.id.logoIv)).setBackgroundResource(getLogoResId(this.mDialogType));
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.topLayout);
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, DisplayUtil.dp2px(getContext(), 10.0f)));
        double d = DisplayUtil.getScreenSize(getContext()).x;
        Double.isNaN(d);
        imageView.setImageBitmap(createTriangel((int) (d * 0.7d), DisplayUtil.dp2px(getContext(), 10.0f)));
        linearLayout.addView(imageView);
        setBtnBackground(this.mPositiveBtn);
        setBottomCorners(findViewById);
        float dp2px = DisplayUtil.dp2px(getContext(), 6.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{dp2px, dp2px, dp2px, dp2px, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.getPaint().setColor(getContext().getResources().getColor(getColorResId(this.mDialogType)));
        ((LinearLayout) findViewById(R.id.llTop)).setBackgroundDrawable(shapeDrawable);
        this.mTitleTv.setText(this.mTitle);
        this.mContentTv.setText(this.mContent);
        this.mPositiveBtn.setText(this.mBtnText);
    }

    private void resizeDialog() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        double d = DisplayUtil.getScreenSize(getContext()).x;
        Double.isNaN(d);
        attributes.width = (int) (d * 0.6d);
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        startWithAnimation(this.mIsShowAnim);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        dismissWithAnimation(this.mIsShowAnim);
    }

    private void startWithAnimation(boolean z) {
        if (z) {
            this.mDialogView.startAnimation(this.mAnimIn);
        }
    }

    private void dismissWithAnimation(boolean z) {
        if (z) {
            this.mDialogView.startAnimation(this.mAnimOut);
        } else {
            super.dismiss();
        }
    }

    private int getLogoResId(int i) {
        if (i == 0) {
            return R.mipmap.ic_info;
        }
        if (i == 0) {
            return R.mipmap.ic_info;
        }
        if (1 == i) {
            return R.mipmap.ic_help;
        }
        if (2 == i) {
            return R.mipmap.ic_wrong;
        }
        if (3 == i) {
            return R.mipmap.ic_success;
        }
        if (4 == i) {
            return R.mipmap.icon_warning;
        }
        return R.mipmap.ic_info;
    }

    private int getColorResId(int i) {
        if (i == 0) {
            return R.color.color_type_info;
        }
        if (i == 0) {
            return R.color.color_type_info;
        }
        if (1 == i) {
            return R.color.color_type_help;
        }
        if (2 == i) {
            return R.color.color_type_wrong;
        }
        if (3 == i) {
            return R.color.color_type_success;
        }
        if (4 == i) {
            return R.color.color_type_wrong;
        }
        return R.color.color_type_info;
    }

    private int getSelBtn(int i) {
        if (i == 0) {
            return R.drawable.sel_btn;
        }
        if (i == 0) {
            return R.drawable.sel_btn_info;
        }
        if (1 == i) {
            return R.drawable.sel_btn_help;
        }
        if (2 == i) {
            return R.drawable.sel_btn_wrong;
        }
        if (3 == i) {
            return R.drawable.sel_btn_success;
        }
        if (4 == i) {
            return R.drawable.sel_btn_warning;
        }
        return R.drawable.sel_btn;
    }

    private void initAnimListener() {
        this.mAnimOut.setAnimationListener(new Animation.AnimationListener() { // from class: com.moba.unityplugin.ui.PromptDialog.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                PromptDialog.this.mDialogView.post(new Runnable() { // from class: com.moba.unityplugin.ui.PromptDialog.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PromptDialog.this.callDismiss();
                    }
                });
            }
        });
    }

    private void initListener() {
        this.mPositiveBtn.setOnClickListener(new View.OnClickListener() { // from class: com.moba.unityplugin.ui.PromptDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PromptDialog.this.mOnPositiveListener != null) {
                    PromptDialog.this.mOnPositiveListener.onClick(PromptDialog.this);
                }
            }
        });
        initAnimListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callDismiss() {
        super.dismiss();
    }

    private Bitmap createTriangel(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return getBitmap(i, i2, getContext().getResources().getColor(getColorResId(this.mDialogType)));
    }

    private Bitmap getBitmap(int i, int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, BITMAP_CONFIG);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(i3);
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        float f = i;
        path.lineTo(f, 0.0f);
        float f2 = i2;
        path.lineTo(f, f2);
        path.lineTo(0.0f, f2);
        path.close();
        canvas.drawPath(path, paint);
        return createBitmap;
    }

    private void setBtnBackground(TextView textView) {
        textView.setTextColor(createColorStateList(getContext().getResources().getColor(getColorResId(this.mDialogType)), getContext().getResources().getColor(R.color.color_dialog_gray)));
        textView.setBackgroundDrawable(getContext().getResources().getDrawable(getSelBtn(this.mDialogType)));
    }

    private void setBottomCorners(View view) {
        float dp2px = DisplayUtil.dp2px(getContext(), 6.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, dp2px, dp2px, dp2px, dp2px}, null, null));
        shapeDrawable.getPaint().setColor(-1);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        view.setBackgroundDrawable(shapeDrawable);
    }

    private ColorStateList createColorStateList(int i, int i2) {
        return createColorStateList(i, i2, ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK);
    }

    private ColorStateList createColorStateList(int i, int i2, int i3, int i4) {
        return new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, new int[]{android.R.attr.state_enabled, android.R.attr.state_focused}, new int[]{android.R.attr.state_enabled}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_window_focused}, new int[0]}, new int[]{i2, i3, i, i3, i4, i});
    }

    public PromptDialog setAnimationEnable(boolean z) {
        this.mIsShowAnim = z;
        return this;
    }

    public PromptDialog setTitleText(CharSequence charSequence) {
        this.mTitle = charSequence;
        return this;
    }

    public PromptDialog setTitleText(int i) {
        return setTitleText(getContext().getString(i));
    }

    public PromptDialog setContentText(CharSequence charSequence) {
        this.mContent = charSequence;
        return this;
    }

    public PromptDialog setContentText(int i) {
        return setContentText(getContext().getString(i));
    }

    public TextView getTitleTextView() {
        return this.mTitleTv;
    }

    public TextView getContentTextView() {
        return this.mContentTv;
    }

    public PromptDialog setDialogType(int i) {
        this.mDialogType = i;
        return this;
    }

    public int getDialogType() {
        return this.mDialogType;
    }

    public PromptDialog setPositiveListener(CharSequence charSequence, OnPositiveListener onPositiveListener) {
        this.mBtnText = charSequence;
        return setPositiveListener(onPositiveListener);
    }

    public PromptDialog setPositiveListener(int i, OnPositiveListener onPositiveListener) {
        return setPositiveListener(getContext().getString(i), onPositiveListener);
    }

    public PromptDialog setPositiveListener(OnPositiveListener onPositiveListener) {
        this.mOnPositiveListener = onPositiveListener;
        return this;
    }

    public PromptDialog setAnimationIn(AnimationSet animationSet) {
        this.mAnimIn = animationSet;
        return this;
    }

    public PromptDialog setAnimationOut(AnimationSet animationSet) {
        this.mAnimOut = animationSet;
        initAnimListener();
        return this;
    }
}
