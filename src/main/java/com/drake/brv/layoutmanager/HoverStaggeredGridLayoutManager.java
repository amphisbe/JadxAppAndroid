package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import r3.d;
import v3.h;
import v3.i;

/* JADX INFO: loaded from: classes2.dex */
public class HoverStaggeredGridLayoutManager extends StaggeredGridLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f19183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f19185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f19186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19190h;

    public HoverStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f19184b = new ArrayList(0);
        this.f19185c = new h(this);
        this.f19187e = -1;
        this.f19188f = -1;
        this.f19189g = 0;
        this.f19190h = true;
    }

    public static int k(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager, int i7) {
        ArrayList arrayList = hoverStaggeredGridLayoutManager.f19184b;
        int size = arrayList.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) / 2;
            if (i10 > 0) {
                int i11 = i10 - 1;
                if (((Integer) arrayList.get(i11)).intValue() >= i7) {
                    size = i11;
                }
            }
            if (((Integer) arrayList.get(i10)).intValue() >= i7) {
                return i10;
            }
            i9 = i10 + 1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f19190h;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return super.canScrollVertically() && this.f19190h;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        m();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        l();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        m();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        l();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        m();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
        l();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i7) {
        m();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i7);
        l();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        m();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        l();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        m();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        l();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        m();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        l();
        return iComputeVerticalScrollRange;
    }

    public final void l() {
        View view = this.f19186d;
        if (view != null) {
            attachView(view);
        }
    }

    public final void m() {
        View view = this.f19186d;
        if (view != null) {
            detachView(view);
        }
    }

    public final int n(int i7) {
        ArrayList arrayList = this.f19184b;
        int size = arrayList.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) / 2;
            if (((Integer) arrayList.get(i10)).intValue() > i7) {
                size = i10 - 1;
            } else {
                if (((Integer) arrayList.get(i10)).intValue() >= i7) {
                    return i10;
                }
                i9 = i10 + 1;
            }
        }
        return -1;
    }

    public final int o(int i7) {
        ArrayList arrayList = this.f19184b;
        int size = arrayList.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) / 2;
            if (((Integer) arrayList.get(i10)).intValue() <= i7) {
                if (i10 < arrayList.size() - 1) {
                    i9 = i10 + 1;
                    if (((Integer) arrayList.get(i9)).intValue() <= i7) {
                    }
                }
                return i10;
            }
            size = i10 - 1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        r(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        r(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i7, recycler, state);
        l();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        super.onLayoutChildren(recycler, state);
        l();
        if (state.isPreLayout()) {
            return;
        }
        s(recycler, true);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof i) {
            i iVar = (i) parcelable;
            this.f19188f = iVar.f38119b;
            this.f19189g = iVar.f38120c;
            parcelable = iVar.f38118a;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        i iVar = new i();
        iVar.f38118a = super.onSaveInstanceState();
        iVar.f38119b = this.f19188f;
        iVar.f38120c = this.f19189g;
        return iVar;
    }

    public final void p(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    public final void q(RecyclerView.Recycler recycler) {
        View view = this.f19186d;
        this.f19186d = null;
        this.f19187e = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        this.f19183a.getClass();
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    public final void r(RecyclerView.Adapter adapter) {
        d dVar = this.f19183a;
        h hVar = this.f19185c;
        if (dVar != null) {
            dVar.unregisterAdapterDataObserver(hVar);
        }
        if (!(adapter instanceof d)) {
            this.f19183a = null;
            this.f19184b.clear();
        } else {
            d dVar2 = (d) adapter;
            this.f19183a = dVar2;
            dVar2.registerAdapterDataObserver(hVar);
            hVar.onChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(androidx.recyclerview.widget.RecyclerView.Recycler r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.layoutmanager.HoverStaggeredGridLayoutManager.s(androidx.recyclerview.widget.RecyclerView$Recycler, boolean):void");
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i7, recycler, state);
        l();
        if (iScrollHorizontallyBy != 0) {
            s(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i7) {
        scrollToPositionWithOffset(i7, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public final void scrollToPositionWithOffset(int i7, int i9) {
        this.f19188f = -1;
        this.f19189g = Integer.MIN_VALUE;
        int iO = o(i7);
        if (iO == -1 || n(i7) != -1) {
            super.scrollToPositionWithOffset(i7, i9);
            return;
        }
        int i10 = i7 - 1;
        if (n(i10) != -1) {
            super.scrollToPositionWithOffset(i10, i9);
            return;
        }
        if (this.f19186d == null || iO != n(this.f19187e)) {
            this.f19188f = i7;
            this.f19189g = i9;
            super.scrollToPositionWithOffset(i7, i9);
        } else {
            if (i9 == Integer.MIN_VALUE) {
                i9 = 0;
            }
            super.scrollToPositionWithOffset(i7, this.f19186d.getHeight() + i9);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i7, recycler, state);
        l();
        if (iScrollVerticallyBy != 0) {
            s(recycler, false);
        }
        return iScrollVerticallyBy;
    }
}
