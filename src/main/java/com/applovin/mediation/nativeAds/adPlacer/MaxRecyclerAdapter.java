package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.applovin.impl.s4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class MaxRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements MaxAdPlacer.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaxAdPlacer f16514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RecyclerView.Adapter f16515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f16516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView f16517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s4 f16518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MaxAdPlacer.Listener f16519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f16520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AdPositionBehavior f16521h;

    public enum AdPositionBehavior {
        DYNAMIC_EXCEPT_ON_APPEND,
        DYNAMIC,
        FIXED
    }

    public static class MaxAdRecyclerViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f16523a;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.f16523a = (ViewGroup) view.findViewById(R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.f16523a;
        }
    }

    public class a implements s4.a {
        public a() {
        }

        @Override // com.applovin.impl.s4.a
        public void a(int i7, int i9) {
            MaxRecyclerAdapter.this.f16514a.updateFillablePositions(i7, Math.min(MaxRecyclerAdapter.this.f16520g + i9, MaxRecyclerAdapter.this.getItemCount() - 1));
        }
    }

    public class b extends RecyclerView.AdapterDataObserver {
        private b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i7, int i9) {
            int adjustedPosition = MaxRecyclerAdapter.this.f16514a.getAdjustedPosition(i7);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(adjustedPosition, (MaxRecyclerAdapter.this.f16514a.getAdjustedPosition((i7 + i9) - 1) - adjustedPosition) + 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i7, int i9) {
            boolean z3 = i7 + i9 >= MaxRecyclerAdapter.this.f16515b.getItemCount();
            if (MaxRecyclerAdapter.this.f16521h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f16521h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z3)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.f16514a.getAdjustedPosition(i7);
            for (int i10 = 0; i10 < i9; i10++) {
                MaxRecyclerAdapter.this.f16514a.insertItem(adjustedPosition);
            }
            MaxRecyclerAdapter.this.notifyItemRangeInserted(adjustedPosition, i9);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i7, int i9, int i10) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i7, int i9) {
            int itemCount = MaxRecyclerAdapter.this.f16515b.getItemCount();
            boolean z3 = i7 + i9 >= itemCount;
            if (MaxRecyclerAdapter.this.f16521h == AdPositionBehavior.FIXED || (MaxRecyclerAdapter.this.f16521h == AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND && z3)) {
                MaxRecyclerAdapter.this.notifyDataSetChanged();
                return;
            }
            int adjustedPosition = MaxRecyclerAdapter.this.f16514a.getAdjustedPosition(i7);
            int adjustedCount = MaxRecyclerAdapter.this.f16514a.getAdjustedCount(itemCount + i9);
            for (int i10 = 0; i10 < i9; i10++) {
                MaxRecyclerAdapter.this.f16514a.removeItem(adjustedPosition);
            }
            int adjustedCount2 = MaxRecyclerAdapter.this.f16514a.getAdjustedCount(itemCount);
            int size = adjustedCount - adjustedCount2;
            Collection<Integer> collectionClearTrailingAds = MaxRecyclerAdapter.this.f16514a.clearTrailingAds(adjustedCount2 - 1);
            if (!collectionClearTrailingAds.isEmpty()) {
                size += collectionClearTrailingAds.size();
            }
            MaxRecyclerAdapter.this.notifyItemRangeRemoved(adjustedPosition - (size - i9), size);
        }

        public /* synthetic */ b(MaxRecyclerAdapter maxRecyclerAdapter, a aVar) {
            this();
        }
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, RecyclerView.Adapter adapter, Activity activity) {
        b bVar = new b(this, null);
        this.f16516c = bVar;
        this.f16520g = 8;
        this.f16521h = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        MaxAdPlacer maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, activity);
        this.f16514a = maxAdPlacer;
        maxAdPlacer.setListener(this);
        super.setHasStableIds(adapter.hasStableIds());
        this.f16515b = adapter;
        adapter.registerAdapterDataObserver(bVar);
    }

    public void destroy() {
        try {
            this.f16515b.unregisterAdapterDataObserver(this.f16516c);
        } catch (Exception unused) {
        }
        this.f16514a.destroy();
        s4 s4Var = this.f16518e;
        if (s4Var != null) {
            s4Var.a();
        }
    }

    public MaxAdPlacer getAdPlacer() {
        return this.f16514a;
    }

    public int getAdjustedPosition(int i7) {
        return this.f16514a.getAdjustedPosition(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16514a.getAdjustedCount(this.f16515b.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i7) {
        if (this.f16515b.hasStableIds()) {
            return this.f16514a.isFilledPosition(i7) ? this.f16514a.getAdItemId(i7) : this.f16515b.getItemId(this.f16514a.getOriginalPosition(i7));
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        if (this.f16514a.isAdPosition(i7)) {
            return -42;
        }
        return this.f16515b.getItemViewType(this.f16514a.getOriginalPosition(i7));
    }

    public int getOriginalPosition(int i7) {
        return this.f16514a.getOriginalPosition(i7);
    }

    public void loadAds() {
        this.f16514a.loadAds();
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f16519f;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdLoaded(int i7) {
        notifyItemChanged(i7);
        MaxAdPlacer.Listener listener = this.f16519f;
        if (listener != null) {
            listener.onAdLoaded(i7);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRemoved(int i7) {
        MaxAdPlacer.Listener listener = this.f16519f;
        if (listener != null) {
            listener.onAdRemoved(i7);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.f16519f;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f16517d = recyclerView;
        s4 s4Var = new s4(recyclerView);
        this.f16518e = s4Var;
        s4Var.a(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        this.f16518e.a(viewHolder.itemView, i7);
        if (!this.f16514a.isAdPosition(i7)) {
            this.f16515b.onBindViewHolder(viewHolder, this.f16514a.getOriginalPosition(i7));
            return;
        }
        AppLovinSdkUtils.Size adSize = this.f16514a.getAdSize(i7, a(i7));
        ViewGroup containerView = ((MaxAdRecyclerViewHolder) viewHolder).getContainerView();
        ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
        if (adSize == AppLovinSdkUtils.Size.ZERO) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            containerView.setLayoutParams(layoutParams);
        } else {
            layoutParams.width = adSize.getWidth() < 0 ? adSize.getWidth() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getWidth());
            layoutParams.height = adSize.getHeight() < 0 ? adSize.getHeight() : AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getHeight());
            containerView.setLayoutParams(layoutParams);
            this.f16514a.renderAd(i7, containerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        if (i7 != -42) {
            return this.f16515b.onCreateViewHolder(viewGroup, i7);
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.max_native_ad_recycler_view_item, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        RecyclerView.LayoutManager layoutManager = this.f16517d.getLayoutManager();
        if (layoutManager == null || !layoutManager.canScrollHorizontally()) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
        }
        viewInflate.setLayoutParams(layoutParams);
        return new MaxAdRecyclerViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f16517d = null;
        s4 s4Var = this.f16518e;
        if (s4Var != null) {
            s4Var.a();
            this.f16518e = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        return viewHolder instanceof MaxAdRecyclerViewHolder ? super.onFailedToRecycleView(viewHolder) : this.f16515b.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewAttachedToWindow(viewHolder);
        } else {
            this.f16515b.onViewAttachedToWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewDetachedFromWindow(viewHolder);
        } else {
            this.f16515b.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        s4 s4Var = this.f16518e;
        if (s4Var != null) {
            s4Var.b(viewHolder.itemView);
        }
        if (!(viewHolder instanceof MaxAdRecyclerViewHolder)) {
            this.f16515b.onViewRecycled(viewHolder);
            return;
        }
        if (this.f16514a.isFilledPosition(viewHolder.getBindingAdapterPosition())) {
            ((MaxAdRecyclerViewHolder) viewHolder).getContainerView().removeAllViews();
        }
        super.onViewRecycled(viewHolder);
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.f16521h = adPositionBehavior;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean z3) {
        super.setHasStableIds(z3);
        this.f16515b.unregisterAdapterDataObserver(this.f16516c);
        this.f16515b.setHasStableIds(z3);
        this.f16515b.registerAdapterDataObserver(this.f16516c);
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.f16519f = listener;
    }

    public void setLookAhead(int i7) {
        this.f16520g = i7;
    }

    private int a(int i7) {
        int iPxToDp = AppLovinSdkUtils.pxToDp(this.f16517d.getContext(), this.f16517d.getWidth());
        RecyclerView.LayoutManager layoutManager = this.f16517d.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager)) {
            return layoutManager instanceof StaggeredGridLayoutManager ? iPxToDp / ((StaggeredGridLayoutManager) layoutManager).getSpanCount() : iPxToDp;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        return (iPxToDp / gridLayoutManager.getSpanCount()) * gridLayoutManager.getSpanSizeLookup().getSpanSize(i7);
    }
}
