package net.aihelp.ui.widget;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import net.aihelp.core.ui.image.Picasso;
import net.aihelp.core.ui.image.TargetAdapter;
import net.aihelp.core.ui.loading.indicator.LoadingIndicatorView;
import net.aihelp.data.model.cs.ConversationMsg;
import net.aihelp.utils.DomainSupportHelper;
import net.aihelp.utils.ResResolver;
import net.aihelp.utils.TLog;

/* loaded from: classes3.dex */
public class AIHelpLoadingImageView extends FrameLayout {
    private AppCompatImageView imageView;
    private boolean isLoading;
    private boolean isVideo;
    private AppCompatImageView ivPlay;
    private LoadingIndicatorView loadingView;
    private View maskView;

    public boolean isLoading() {
        return this.isLoading;
    }

    public void setLoading(boolean z) {
        this.isLoading = z;
    }

    public AppCompatImageView getRealImageView() {
        return this.imageView;
    }

    public AIHelpLoadingImageView(Context context) {
        super(context);
    }

    public AIHelpLoadingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getAttributes(context, attributeSet);
        init(context);
    }

    public AIHelpLoadingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        getAttributes(context, attributeSet);
        init(context);
    }

    private void getAttributes(Context context, AttributeSet attributeSet) {
        int[] styleable = ResResolver.getStyleable("aihelp_widget");
        if (styleable != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, styleable, 0, 0);
            this.isVideo = obtainStyledAttributes.getBoolean(ResResolver.getStyleableFieldIndex("aihelp_widget", "aihelp_widget_is_video"), false);
            obtainStyledAttributes.recycle();
        }
    }

    private void init(Context context) {
        setLayoutTransition(new LayoutTransition());
        setBackground(AppCompatResources.getDrawable(context, ResResolver.getDrawableId("aihelp_bg_uploading_mask")));
        setForegroundGravity(17);
        View inflate = inflate(context, ResResolver.getLayoutId("aihelp_loading_image_view"), this);
        this.imageView = (AppCompatImageView) inflate.findViewById(ResResolver.getViewId("aihelp_image_view"));
        this.ivPlay = (AppCompatImageView) inflate.findViewById(ResResolver.getViewId("aihelp_iv_play"));
        this.maskView = inflate.findViewById(ResResolver.getViewId("aihelp_v_mask"));
        this.loadingView = (LoadingIndicatorView) inflate.findViewById(ResResolver.getViewId("aihelp_loading_view"));
        updateLoadingStatus(true);
    }

    public void updateLoadingStatus(boolean z) {
        this.maskView.setVisibility(z ? 0 : 8);
        this.loadingView.setVisibility(z ? 0 : 8);
        if (this.isVideo) {
            this.ivPlay.setVisibility(z ? 8 : 0);
        }
        setLoading(z);
    }

    public void loadIntoImageView(Context context, final ConversationMsg conversationMsg) {
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        final String correctDomain = DomainSupportHelper.correctDomain(this.isVideo ? conversationMsg.getVideoThumbnail() : conversationMsg.getMsgContent());
        if (conversationMsg.getMsgStatus() == 1003 && (this.isVideo || !conversationMsg.isMessageFromServer())) {
            updateLoadingStatus(false);
        }
        if (conversationMsg.getImageSize() != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = this.imageView.getLayoutParams();
            int i = conversationMsg.getImageSize()[0];
            layoutParams2.width = i;
            layoutParams.width = i;
            int i2 = conversationMsg.getImageSize()[1];
            layoutParams2.height = i2;
            layoutParams.height = i2;
            setLayoutParams(layoutParams);
            this.imageView.setLayoutParams(layoutParams2);
            Picasso.get().load(correctDomain).fit().into(this.imageView);
            return;
        }
        Picasso.get().load(correctDomain).into(new TargetAdapter() { // from class: net.aihelp.ui.widget.AIHelpLoadingImageView.1
            @Override // net.aihelp.core.ui.image.TargetAdapter, net.aihelp.core.ui.image.Target
            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                TLog.e("onBitmapLoaded " + bitmap.getWidth() + ", " + bitmap.getHeight() + ", " + loadedFrom.name());
                if (conversationMsg.getImageSize() == null) {
                    int[] iArr = new int[2];
                    ViewGroup.LayoutParams layoutParams3 = AIHelpLoadingImageView.this.getLayoutParams();
                    float max = Math.max(bitmap.getWidth(), bitmap.getHeight()) / 700.0f;
                    if (max < 1.0f) {
                        max = 1.0f;
                    }
                    double d = max;
                    int width = bitmap.getWidth() / ((int) Math.ceil(d));
                    AIHelpLoadingImageView aIHelpLoadingImageView = AIHelpLoadingImageView.this;
                    int max2 = Math.max(width, aIHelpLoadingImageView.dip2px(aIHelpLoadingImageView.getContext(), 50.0d));
                    layoutParams3.width = max2;
                    iArr[0] = max2;
                    int height = bitmap.getHeight() / ((int) Math.ceil(d));
                    AIHelpLoadingImageView aIHelpLoadingImageView2 = AIHelpLoadingImageView.this;
                    int max3 = Math.max(height, aIHelpLoadingImageView2.dip2px(aIHelpLoadingImageView2.getContext(), 50.0d));
                    layoutParams3.height = max3;
                    iArr[1] = max3;
                    conversationMsg.setImageSize(iArr);
                    AIHelpLoadingImageView.this.setLayoutParams(layoutParams3);
                }
                Picasso.get().load(correctDomain).fit().into(AIHelpLoadingImageView.this.imageView);
                AIHelpLoadingImageView.this.updateLoadingStatus(false);
            }
        });
    }

    public int dip2px(Context context, double d) {
        double d2 = context.getResources().getDisplayMetrics().density;
        Double.isNaN(d2);
        return (int) ((d * d2) + 0.5d);
    }

    public void showPlayButton(boolean z) {
        this.ivPlay.setVisibility(z ? 0 : 8);
    }
}
