package net.aihelp.core.ui.loading.helper;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import net.aihelp.utils.ResResolver;

/* loaded from: classes3.dex */
public class VaryViewHelperController {
    private final VaryViewHelper helper;
    private Context mContext;

    public VaryViewHelperController(View view) {
        this(new VaryViewHelper(view));
        this.mContext = view.getContext();
    }

    private VaryViewHelperController(VaryViewHelper varyViewHelper) {
        this.helper = varyViewHelper;
    }

    public void showLoading(String str) {
        View inflate = this.helper.inflate(ResResolver.getLayoutId("aihelp_layout_progress_loading"));
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(ResResolver.getViewId("aihelp_loading_progress"));
        if (Build.VERSION.SDK_INT < 21) {
            Drawable mutate = progressBar.getIndeterminateDrawable().mutate();
            mutate.setColorFilter(ContextCompat.getColor(this.mContext, ResResolver.getColorId("aihelp_color_main")), PorterDuff.Mode.SRC_IN);
            progressBar.setIndeterminateDrawable(mutate);
        }
        TextView textView = (TextView) inflate.findViewById(ResResolver.getViewId("aihelp_loading_msg"));
        if (TextUtils.isEmpty(str)) {
            str = ResResolver.getString("aihelp_faq_fetching_faqs");
        }
        textView.setText(str);
        this.helper.showLayout(inflate);
    }

    public void showEmpty(int... iArr) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        this.helper.showLayout(this.helper.inflate(iArr[0]));
    }

    public void showEmpty(View view) {
        if (view != null) {
            this.helper.showLayout(view);
        }
    }

    public void showNetworkError() {
        View inflate = this.helper.inflate(ResResolver.getLayoutId("aihelp_layout_network_err"));
        ((TextView) inflate.findViewById(ResResolver.getViewId("aihelp_tv_title"))).setText(ResResolver.getString("aihelp_network_error_msg"));
        ((TextView) inflate.findViewById(ResResolver.getViewId("aihelp_tv_sub_title"))).setText(ResResolver.getString("aihelp_network_no_connect"));
        this.helper.showLayout(inflate);
    }

    public void restore() {
        this.helper.restoreView();
    }
}
