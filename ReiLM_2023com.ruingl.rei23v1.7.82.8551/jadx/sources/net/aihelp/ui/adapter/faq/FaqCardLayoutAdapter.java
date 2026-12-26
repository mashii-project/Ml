package net.aihelp.ui.adapter.faq;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.aihelp.common.CustomConfig;
import net.aihelp.core.ui.image.Picasso;
import net.aihelp.data.model.faq.FaqListEntity;
import net.aihelp.ui.faq.IFaqEventListener;
import net.aihelp.ui.widget.AIHelpServiceEntrance;
import net.aihelp.ui.wrapper.FaqSelectedListenerWrapper;
import net.aihelp.utils.ListUtil;
import net.aihelp.utils.ResResolver;

/* loaded from: classes3.dex */
public class FaqCardLayoutAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int VIEW_TYPE_CS_ENTRANCE = 1;
    private Bundle bundle;
    private final Context context;
    private IFaqEventListener faqEventListener;
    private final boolean isFooterVisible;
    private boolean isGridLayout;
    private final List<FaqListEntity> mDataSources;
    private FaqSelectedListenerWrapper mListener;

    public void setup(Bundle bundle, IFaqEventListener iFaqEventListener) {
        this.bundle = bundle;
        this.faqEventListener = iFaqEventListener;
    }

    public FaqCardLayoutAdapter(Context context) {
        this(context, false);
    }

    public FaqCardLayoutAdapter(Context context, boolean z) {
        this.mDataSources = new ArrayList();
        this.context = context;
        this.isFooterVisible = z;
    }

    public void update(List<FaqListEntity> list) {
        this.mDataSources.clear();
        if (!ListUtil.isListEmpty(list)) {
            this.mDataSources.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void setOnFaqSelectedListener(FaqSelectedListenerWrapper faqSelectedListenerWrapper) {
        this.mListener = faqSelectedListenerWrapper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.isFooterVisible && i == getItemCount() - 1) {
            return 1;
        }
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new CSEntranceViewHolder(LayoutInflater.from(this.context).inflate(ResResolver.getLayoutId("aihelp_ada_faq_cs_entrance"), viewGroup, false));
        }
        return new ItemViewHolder(LayoutInflater.from(this.context).inflate(ResResolver.getLayoutId(this.isGridLayout ? "aihelp_ada_faq_grid_list" : "aihelp_ada_faq_linear_list"), viewGroup, false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        if (r0 != 6) goto L18;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof ItemViewHolder) {
            final FaqListEntity faqListEntity = this.mDataSources.get(i);
            int displayType = faqListEntity.getDisplayType();
            if (displayType != 1) {
                if (displayType == 2 || displayType == 3) {
                    convertFaqSectionOrQuestionList(viewHolder, faqListEntity);
                } else if (displayType == 4) {
                    convertSearchMatchingList(viewHolder, faqListEntity);
                }
                viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.aihelp.ui.adapter.faq.FaqCardLayoutAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (FaqCardLayoutAdapter.this.mListener != null) {
                            switch (faqListEntity.getDisplayType()) {
                                case 1:
                                case 2:
                                    FaqCardLayoutAdapter.this.mListener.onIntentToSubSectionOrQuestionList(faqListEntity);
                                    return;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    FaqCardLayoutAdapter.this.mListener.onIntentToQuestionContent(faqListEntity.getId(), faqListEntity.getQuery());
                                    return;
                                default:
                                    return;
                            }
                        }
                    }
                });
            }
            convertFaqHomeList(viewHolder, faqListEntity);
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.aihelp.ui.adapter.faq.FaqCardLayoutAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (FaqCardLayoutAdapter.this.mListener != null) {
                        switch (faqListEntity.getDisplayType()) {
                            case 1:
                            case 2:
                                FaqCardLayoutAdapter.this.mListener.onIntentToSubSectionOrQuestionList(faqListEntity);
                                return;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                FaqCardLayoutAdapter.this.mListener.onIntentToQuestionContent(faqListEntity.getId(), faqListEntity.getQuery());
                                return;
                            default:
                                return;
                        }
                    }
                }
            });
        }
        if (viewHolder instanceof CSEntranceViewHolder) {
            ((CSEntranceViewHolder) viewHolder).csService.setup(this.bundle, this.faqEventListener);
        }
    }

    private void convertFaqHomeList(RecyclerView.ViewHolder viewHolder, FaqListEntity faqListEntity) {
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        boolean z = faqListEntity.getDisplayType() == 6 && CustomConfig.HelpCenter.isFaqHotTopicItemIconVisible;
        boolean z2 = faqListEntity.getDisplayType() == 1 && CustomConfig.HelpCenter.isFaqSectionItemIconVisible;
        if (z || z2) {
            itemViewHolder.ivTitle.setVisibility(0);
            if (!TextUtils.isEmpty(faqListEntity.getIconUrl())) {
                Picasso.get().load(faqListEntity.getIconUrl()).into(itemViewHolder.ivTitle);
            }
        }
        itemViewHolder.tvTitle.setText(faqListEntity.getTitle());
        itemViewHolder.tvTitle.setTextColor(Color.parseColor(CustomConfig.CommonSetting.textColor));
        itemViewHolder.tvTitle.setTextSize(15.0f);
    }

    private void convertFaqSectionOrQuestionList(RecyclerView.ViewHolder viewHolder, FaqListEntity faqListEntity) {
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        itemViewHolder.ivTitle.setVisibility(8);
        itemViewHolder.tvTitle.setText(faqListEntity.getTitle());
        itemViewHolder.tvTitle.setTextColor(Color.parseColor(CustomConfig.CommonSetting.textColor));
        itemViewHolder.tvTitle.setTextSize(15.0f);
    }

    private void convertSearchMatchingList(RecyclerView.ViewHolder viewHolder, FaqListEntity faqListEntity) {
        try {
            ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
            itemViewHolder.ivTitle.setVisibility(8);
            itemViewHolder.tvTitle.setTextColor(Color.parseColor(CustomConfig.CommonSetting.textColor));
            itemViewHolder.tvTitle.setTextSize(15.0f);
            String query = faqListEntity.getQuery();
            String title = faqListEntity.getTitle();
            if (!TextUtils.isEmpty(query)) {
                String lowerCase = query.toLowerCase();
                String lowerCase2 = title.toLowerCase();
                int parseColor = Color.parseColor(CustomConfig.CommonSetting.highlightedColor);
                SpannableString spannableString = new SpannableString(title);
                for (int indexOf = TextUtils.indexOf(lowerCase2, lowerCase, 0); indexOf >= 0; indexOf = TextUtils.indexOf(lowerCase2, lowerCase, indexOf + lowerCase.length())) {
                    spannableString.setSpan(new ForegroundColorSpan(parseColor), indexOf, Math.min(lowerCase.length() + indexOf, lowerCase2.length()), 33);
                }
                itemViewHolder.tvTitle.setText(spannableString);
                return;
            }
            itemViewHolder.tvTitle.setText(title);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.isGridLayout = recyclerView.getLayoutManager() instanceof GridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.isFooterVisible) {
            return this.mDataSources.size() + 1;
        }
        return this.mDataSources.size();
    }

    /* loaded from: classes3.dex */
    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        ImageView ivTitle;
        TextView tvTitle;

        public ItemViewHolder(View view) {
            super(view);
            this.ivTitle = (ImageView) view.findViewById(ResResolver.getViewId("aihelp_iv_title"));
            this.tvTitle = (TextView) view.findViewById(ResResolver.getViewId("aihelp_tv_title"));
        }
    }

    /* loaded from: classes3.dex */
    public static class CSEntranceViewHolder extends RecyclerView.ViewHolder {
        AIHelpServiceEntrance csService;

        public CSEntranceViewHolder(View view) {
            super(view);
            this.csService = (AIHelpServiceEntrance) view.findViewById(ResResolver.getViewId("aihelp_cs_entrance"));
        }
    }
}
