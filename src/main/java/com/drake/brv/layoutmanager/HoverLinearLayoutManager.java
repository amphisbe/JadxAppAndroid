package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import r3.d;
import v3.e;
import v3.f;
import w3.C4554d;

/* JADX INFO: loaded from: classes2.dex */
public class HoverLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f19174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f19176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f19177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19182i;

    public HoverLinearLayoutManager(Context context, int i7, boolean z3) {
        super(context, i7, z3);
        this.f19175b = new ArrayList(0);
        this.f19176c = new e(this);
        this.f19178e = -1;
        this.f19179f = -1;
        this.f19180g = 0;
        this.f19181h = true;
        this.f19182i = 0;
    }

    public static int k(HoverLinearLayoutManager hoverLinearLayoutManager, int i7) {
        ArrayList arrayList = hoverLinearLayoutManager.f19175b;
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f19181h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return super.canScrollVertically() && this.f19181h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        m();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        l();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        m();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        l();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        m();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
        l();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i7) {
        m();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i7);
        l();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        m();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        l();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        m();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        l();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        m();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        l();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstCompletelyVisibleItemPosition() {
        m();
        int iFindFirstCompletelyVisibleItemPosition = super.findFirstCompletelyVisibleItemPosition();
        l();
        return iFindFirstCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findFirstVisibleItemPosition() {
        m();
        int iFindFirstVisibleItemPosition = super.findFirstVisibleItemPosition();
        l();
        return iFindFirstVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastCompletelyVisibleItemPosition() {
        m();
        int iFindLastCompletelyVisibleItemPosition = super.findLastCompletelyVisibleItemPosition();
        l();
        return iFindLastCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final int findLastVisibleItemPosition() {
        m();
        int iFindLastVisibleItemPosition = super.findLastVisibleItemPosition();
        l();
        return iFindLastVisibleItemPosition;
    }

    public final void l() {
        View view;
        int i7 = this.f19182i + 1;
        this.f19182i = i7;
        if (i7 != 1 || (view = this.f19177d) == null) {
            return;
        }
        attachView(view);
    }

    public final void m() {
        View view;
        int i7 = this.f19182i - 1;
        this.f19182i = i7;
        if (i7 != 0 || (view = this.f19177d) == null) {
            return;
        }
        detachView(view);
    }

    public final int n(int i7) {
        ArrayList arrayList = this.f19175b;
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
        ArrayList arrayList = this.f19175b;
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

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        r(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        r(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final View onFocusSearchFailed(View view, int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i7, recycler, state);
        l();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        super.onLayoutChildren(recycler, state);
        l();
        if (state.isPreLayout()) {
            return;
        }
        s(recycler, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof f) {
            f fVar = (f) parcelable;
            this.f19179f = fVar.f38113b;
            this.f19180g = fVar.f38114c;
            parcelable = fVar.f38112a;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        f fVar = new f();
        fVar.f38112a = super.onSaveInstanceState();
        fVar.f38113b = this.f19179f;
        fVar.f38114c = this.f19180g;
        return fVar;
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
        View view = this.f19177d;
        this.f19177d = null;
        this.f19178e = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        this.f19174a.getClass();
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    public final void r(RecyclerView.Adapter adapter) {
        d dVar = this.f19174a;
        e eVar = this.f19176c;
        if (dVar != null) {
            dVar.unregisterAdapterDataObserver(eVar);
        }
        if (!(adapter instanceof d)) {
            this.f19174a = null;
            this.f19175b.clear();
        } else {
            d dVar2 = (d) adapter;
            this.f19174a = dVar2;
            dVar2.registerAdapterDataObserver(eVar);
            eVar.onChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(androidx.recyclerview.widget.RecyclerView.Recycler r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.layoutmanager.HoverLinearLayoutManager.s(androidx.recyclerview.widget.RecyclerView$Recycler, boolean):void");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i7, recycler, state);
        l();
        if (iScrollHorizontallyBy != 0) {
            s(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i7) {
        scrollToPositionWithOffset(i7, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void scrollToPositionWithOffset(int i7, int i9) {
        this.f19179f = -1;
        this.f19180g = Integer.MIN_VALUE;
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
        if (this.f19177d == null || iO != n(this.f19178e)) {
            this.f19179f = i7;
            this.f19180g = i9;
            super.scrollToPositionWithOffset(i7, i9);
        } else {
            if (i9 == Integer.MIN_VALUE) {
                i9 = 0;
            }
            super.scrollToPositionWithOffset(i7, this.f19177d.getHeight() + i9);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i7, recycler, state);
        l();
        if (iScrollVerticallyBy != 0) {
            s(recycler, false);
        }
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i7) {
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        C4554d c4554d = new C4554d(context);
        c4554d.setTargetPosition(i7);
        startSmoothScroll(c4554d);
    }

    public HoverLinearLayoutManager(Context context, AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f19175b = new ArrayList(0);
        this.f19176c = new e(this);
        this.f19178e = -1;
        this.f19179f = -1;
        this.f19180g = 0;
        this.f19181h = true;
        this.f19182i = 0;
    }
}
