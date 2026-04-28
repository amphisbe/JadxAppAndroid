package com.google.android.flexbox;

import A0.o;
import A5.a;
import A5.c;
import A5.e;
import A5.h;
import A5.i;
import A5.j;
import A5.k;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.example.shortsky.modules.search.SearchActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements a, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Rect f20005y = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20008c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20011f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView.Recycler f20014i;
    public RecyclerView.State j;
    public j k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public OrientationHelper f20016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OrientationHelper f20017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f20018o;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Context f20024u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f20025v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20009d = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f20012g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f20013h = new e(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f20015l = new h(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20019p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20020q = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f20021r = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f20022s = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseArray f20023t = new SparseArray();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f20026w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final o f20027x = new o(1, false);

    public FlexboxLayoutManager(SearchActivity searchActivity) {
        w(0);
        x(1);
        if (this.f20008c != 4) {
            removeAllViews();
            this.f20012g.clear();
            h hVar = this.f20015l;
            h.b(hVar);
            hVar.f208d = 0;
            this.f20008c = 4;
            requestLayout();
        }
        this.f20024u = searchActivity;
    }

    public static boolean isMeasurementUpToDate(int i7, int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (i10 > 0 && i7 != i10) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i7;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i7;
        }
        return true;
    }

    public final void A(h hVar, boolean z3, boolean z7) {
        int i7;
        if (z7) {
            v();
        } else {
            this.k.f223b = false;
        }
        if (j() || !this.f20010e) {
            this.k.f222a = this.f20016m.getEndAfterPadding() - hVar.f207c;
        } else {
            this.k.f222a = hVar.f207c - getPaddingRight();
        }
        j jVar = this.k;
        jVar.f225d = hVar.f205a;
        jVar.f229h = 1;
        jVar.f230i = 1;
        jVar.f226e = hVar.f207c;
        jVar.f227f = Integer.MIN_VALUE;
        jVar.f224c = hVar.f206b;
        if (!z3 || this.f20012g.size() <= 1 || (i7 = hVar.f206b) < 0 || i7 >= this.f20012g.size() - 1) {
            return;
        }
        c cVar = (c) this.f20012g.get(hVar.f206b);
        j jVar2 = this.k;
        jVar2.f224c++;
        jVar2.f225d += cVar.f178h;
    }

    public final void B(h hVar, boolean z3, boolean z7) {
        if (z7) {
            v();
        } else {
            this.k.f223b = false;
        }
        if (j() || !this.f20010e) {
            this.k.f222a = hVar.f207c - this.f20016m.getStartAfterPadding();
        } else {
            this.k.f222a = (this.f20025v.getWidth() - hVar.f207c) - this.f20016m.getStartAfterPadding();
        }
        j jVar = this.k;
        jVar.f225d = hVar.f205a;
        jVar.f229h = 1;
        jVar.f230i = -1;
        jVar.f226e = hVar.f207c;
        jVar.f227f = Integer.MIN_VALUE;
        int i7 = hVar.f206b;
        jVar.f224c = i7;
        if (!z3 || i7 <= 0) {
            return;
        }
        int size = this.f20012g.size();
        int i9 = hVar.f206b;
        if (size > i9) {
            c cVar = (c) this.f20012g.get(i9);
            j jVar2 = this.k;
            jVar2.f224c--;
            jVar2.f225d -= cVar.f178h;
        }
    }

    @Override // A5.a
    public final void a(c cVar) {
    }

    @Override // A5.a
    public final int b(int i7, int i9, int i10) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i9, i10, canScrollHorizontally());
    }

    @Override // A5.a
    public final View c(int i7) {
        View view = (View) this.f20023t.get(i7);
        return view != null ? view : this.f20014i.getViewForPosition(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        if (this.f20007b == 0) {
            return j();
        }
        if (j()) {
            int width = getWidth();
            View view = this.f20025v;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f20007b == 0) {
            return !j();
        }
        if (j()) {
            return true;
        }
        int height = getHeight();
        View view = this.f20025v;
        return height > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        k();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        return Math.min(this.f20016m.getTotalSpace(), this.f20016m.getDecoratedEnd(viewO) - this.f20016m.getDecoratedStart(viewM));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() != 0 && viewM != null && viewO != null) {
            int position = getPosition(viewM);
            int position2 = getPosition(viewO);
            int iAbs = Math.abs(this.f20016m.getDecoratedEnd(viewO) - this.f20016m.getDecoratedStart(viewM));
            int i7 = ((int[]) this.f20013h.f192d)[position];
            if (i7 != 0 && i7 != -1) {
                return Math.round((i7 * (iAbs / ((r4[position2] - i7) + 1))) + (this.f20016m.getStartAfterPadding() - this.f20016m.getDecoratedStart(viewM)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        View viewQ = q(0, getChildCount());
        int position = viewQ == null ? -1 : getPosition(viewQ);
        return (int) ((Math.abs(this.f20016m.getDecoratedEnd(viewO) - this.f20016m.getDecoratedStart(viewM)) / (((q(getChildCount() - 1, -1) != null ? getPosition(r4) : -1) - position) + 1)) * state.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public final PointF computeScrollVectorForPosition(int i7) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i9 = i7 < getPosition(childAt) ? -1 : 1;
        return j() ? new PointF(0.0f, i9) : new PointF(i9, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // A5.a
    public final int d(int i7, int i9, int i10) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i9, i10, canScrollVertically());
    }

    @Override // A5.a
    public final int e(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (j()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return rightDecorationWidth + leftDecorationWidth;
    }

    @Override // A5.a
    public final View f(int i7) {
        return c(i7);
    }

    public final int fixLayoutEndGap(int i7, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z3) {
        int iS;
        int endAfterPadding;
        if (j() || !this.f20010e) {
            int endAfterPadding2 = this.f20016m.getEndAfterPadding() - i7;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iS = -s(-endAfterPadding2, recycler, state);
        } else {
            int startAfterPadding = i7 - this.f20016m.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iS = s(startAfterPadding, recycler, state);
        }
        int i9 = i7 + iS;
        if (!z3 || (endAfterPadding = this.f20016m.getEndAfterPadding() - i9) <= 0) {
            return iS;
        }
        this.f20016m.offsetChildren(endAfterPadding);
        return endAfterPadding + iS;
    }

    public final int fixLayoutStartGap(int i7, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z3) {
        int iS;
        int startAfterPadding;
        if (j() || !this.f20010e) {
            int startAfterPadding2 = i7 - this.f20016m.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iS = -s(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f20016m.getEndAfterPadding() - i7;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iS = s(-endAfterPadding, recycler, state);
        }
        int i9 = i7 + iS;
        if (!z3 || (startAfterPadding = i9 - this.f20016m.getStartAfterPadding()) <= 0) {
            return iS;
        }
        this.f20016m.offsetChildren(-startAfterPadding);
        return iS - startAfterPadding;
    }

    @Override // A5.a
    public final void g(int i7, View view) {
        this.f20023t.put(i7, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        i iVar = new i(-2, -2);
        iVar.f213a = 0.0f;
        iVar.f214b = 1.0f;
        iVar.f215c = -1;
        iVar.f216d = -1.0f;
        iVar.f219g = 16777215;
        iVar.f220h = 16777215;
        return iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        i iVar = new i(context, attributeSet);
        iVar.f213a = 0.0f;
        iVar.f214b = 1.0f;
        iVar.f215c = -1;
        iVar.f216d = -1.0f;
        iVar.f219g = 16777215;
        iVar.f220h = 16777215;
        return iVar;
    }

    @Override // A5.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // A5.a
    public final int getAlignItems() {
        return this.f20008c;
    }

    @Override // A5.a
    public final int getFlexDirection() {
        return this.f20006a;
    }

    @Override // A5.a
    public final int getFlexItemCount() {
        return this.j.getItemCount();
    }

    @Override // A5.a
    public final List getFlexLinesInternal() {
        return this.f20012g;
    }

    @Override // A5.a
    public final int getFlexWrap() {
        return this.f20007b;
    }

    @Override // A5.a
    public final int getLargestMainSize() {
        if (this.f20012g.size() == 0) {
            return 0;
        }
        int size = this.f20012g.size();
        int iMax = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < size; i7++) {
            iMax = Math.max(iMax, ((c) this.f20012g.get(i7)).f175e);
        }
        return iMax;
    }

    @Override // A5.a
    public final int getMaxLine() {
        return this.f20009d;
    }

    @Override // A5.a
    public final int getSumOfCrossSize() {
        int size = this.f20012g.size();
        int i7 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            i7 += ((c) this.f20012g.get(i9)).f177g;
        }
        return i7;
    }

    @Override // A5.a
    public final int h(View view, int i7, int i9) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (j()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return bottomDecorationHeight + topDecorationHeight;
    }

    @Override // A5.a
    public final void i(View view, int i7, int i9, c cVar) {
        calculateItemDecorationsForChild(view, f20005y);
        if (j()) {
            int rightDecorationWidth = getRightDecorationWidth(view) + getLeftDecorationWidth(view);
            cVar.f175e += rightDecorationWidth;
            cVar.f176f += rightDecorationWidth;
            return;
        }
        int bottomDecorationHeight = getBottomDecorationHeight(view) + getTopDecorationHeight(view);
        cVar.f175e += bottomDecorationHeight;
        cVar.f176f += bottomDecorationHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // A5.a
    public final boolean j() {
        int i7 = this.f20006a;
        return i7 == 0 || i7 == 1;
    }

    public final void k() {
        if (this.f20016m != null) {
            return;
        }
        if (j()) {
            if (this.f20007b == 0) {
                this.f20016m = OrientationHelper.createHorizontalHelper(this);
                this.f20017n = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f20016m = OrientationHelper.createVerticalHelper(this);
                this.f20017n = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.f20007b == 0) {
            this.f20016m = OrientationHelper.createVerticalHelper(this);
            this.f20017n = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f20016m = OrientationHelper.createHorizontalHelper(this);
            this.f20017n = OrientationHelper.createVerticalHelper(this);
        }
    }

    public final int l(RecyclerView.Recycler recycler, RecyclerView.State state, j jVar) {
        int i7;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z7;
        View view;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z10;
        int i24;
        int i25;
        Rect rect;
        e eVar;
        int i26 = jVar.f227f;
        if (i26 != Integer.MIN_VALUE) {
            int i27 = jVar.f222a;
            if (i27 < 0) {
                jVar.f227f = i26 + i27;
            }
            u(recycler, jVar);
        }
        int i28 = jVar.f222a;
        boolean zJ = j();
        int i29 = i28;
        int i30 = 0;
        while (true) {
            if (i29 <= 0 && !this.k.f223b) {
                break;
            }
            List list = this.f20012g;
            int i31 = jVar.f225d;
            if (i31 < 0 || i31 >= state.getItemCount() || (i7 = jVar.f224c) < 0 || i7 >= list.size()) {
                break;
            }
            c cVar = (c) this.f20012g.get(jVar.f224c);
            jVar.f225d = cVar.f183o;
            boolean zJ2 = j();
            h hVar = this.f20015l;
            e eVar2 = this.f20013h;
            Rect rect2 = f20005y;
            if (zJ2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int width = getWidth();
                int i32 = jVar.f226e;
                if (jVar.f230i == -1) {
                    i32 -= cVar.f177g;
                }
                int i33 = jVar.f225d;
                float f5 = hVar.f208d;
                float rightDecorationWidth = paddingLeft - f5;
                float leftDecorationWidth = (width - paddingRight) - f5;
                float fMax = Math.max(0.0f, 0.0f);
                int i34 = cVar.f178h;
                i9 = i28;
                int i35 = i33;
                int i36 = 0;
                while (i35 < i33 + i34) {
                    View viewC = c(i35);
                    if (viewC == null) {
                        i22 = i36;
                        i23 = i32;
                        z10 = zJ;
                        i19 = i33;
                        i20 = i29;
                        i21 = i30;
                        i24 = i35;
                        i25 = i34;
                        rect = rect2;
                        eVar = eVar2;
                    } else {
                        i19 = i33;
                        i20 = i29;
                        if (jVar.f230i == 1) {
                            calculateItemDecorationsForChild(viewC, rect2);
                            addView(viewC);
                        } else {
                            calculateItemDecorationsForChild(viewC, rect2);
                            addView(viewC, i36);
                            i36++;
                        }
                        i21 = i30;
                        long j = ((long[]) eVar2.f193e)[i35];
                        int i37 = (int) j;
                        int i38 = (int) (j >> 32);
                        if (y(viewC, i37, i38, (i) viewC.getLayoutParams())) {
                            viewC.measure(i37, i38);
                        }
                        float leftDecorationWidth2 = getLeftDecorationWidth(viewC) + ((ViewGroup.MarginLayoutParams) r8).leftMargin + rightDecorationWidth;
                        float rightDecorationWidth2 = leftDecorationWidth - (getRightDecorationWidth(viewC) + ((ViewGroup.MarginLayoutParams) r8).rightMargin);
                        int topDecorationHeight = getTopDecorationHeight(viewC) + i32;
                        if (this.f20010e) {
                            i24 = i35;
                            i25 = i34;
                            i22 = i36;
                            rect = rect2;
                            i23 = i32;
                            eVar = eVar2;
                            z10 = zJ;
                            this.f20013h.w(viewC, cVar, Math.round(rightDecorationWidth2) - viewC.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth2), viewC.getMeasuredHeight() + topDecorationHeight);
                        } else {
                            i22 = i36;
                            i23 = i32;
                            z10 = zJ;
                            i24 = i35;
                            i25 = i34;
                            rect = rect2;
                            eVar = eVar2;
                            this.f20013h.w(viewC, cVar, Math.round(leftDecorationWidth2), topDecorationHeight, viewC.getMeasuredWidth() + Math.round(leftDecorationWidth2), viewC.getMeasuredHeight() + topDecorationHeight);
                        }
                        rightDecorationWidth = getRightDecorationWidth(viewC) + viewC.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r8).rightMargin + fMax + leftDecorationWidth2;
                        leftDecorationWidth = rightDecorationWidth2 - ((getLeftDecorationWidth(viewC) + (viewC.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r8).leftMargin)) + fMax);
                    }
                    i35 = i24 + 1;
                    rect2 = rect;
                    eVar2 = eVar;
                    i30 = i21;
                    i33 = i19;
                    i29 = i20;
                    i32 = i23;
                    i34 = i25;
                    i36 = i22;
                    zJ = z10;
                }
                z3 = zJ;
                i10 = i29;
                i11 = i30;
                jVar.f224c += this.k.f230i;
                i14 = cVar.f177g;
            } else {
                i9 = i28;
                z3 = zJ;
                i10 = i29;
                i11 = i30;
                boolean z11 = true;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i39 = jVar.f226e;
                if (jVar.f230i == -1) {
                    int i40 = cVar.f177g;
                    i13 = i39 + i40;
                    i12 = i39 - i40;
                } else {
                    i12 = i39;
                    i13 = i12;
                }
                int i41 = jVar.f225d;
                float f10 = height - paddingBottom;
                float f11 = hVar.f208d;
                float bottomDecorationHeight = paddingTop - f11;
                float topDecorationHeight2 = f10 - f11;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i42 = cVar.f178h;
                int i43 = i41;
                int i44 = 0;
                while (i43 < i41 + i42) {
                    View viewC2 = c(i43);
                    if (viewC2 == null) {
                        z7 = z11;
                        i15 = i12;
                        i16 = i43;
                        i17 = i42;
                        i18 = i41;
                    } else {
                        i15 = i12;
                        long j9 = ((long[]) eVar2.f193e)[i43];
                        int i45 = (int) j9;
                        int i46 = (int) (j9 >> 32);
                        if (y(viewC2, i45, i46, (i) viewC2.getLayoutParams())) {
                            viewC2.measure(i45, i46);
                        }
                        float topDecorationHeight3 = bottomDecorationHeight + getTopDecorationHeight(viewC2) + ((ViewGroup.MarginLayoutParams) r6).topMargin;
                        float bottomDecorationHeight2 = topDecorationHeight2 - (getBottomDecorationHeight(viewC2) + ((ViewGroup.MarginLayoutParams) r6).rightMargin);
                        if (jVar.f230i == 1) {
                            calculateItemDecorationsForChild(viewC2, rect2);
                            addView(viewC2);
                        } else {
                            calculateItemDecorationsForChild(viewC2, rect2);
                            addView(viewC2, i44);
                            i44++;
                        }
                        int i47 = i44;
                        int leftDecorationWidth3 = getLeftDecorationWidth(viewC2) + i15;
                        int rightDecorationWidth3 = i13 - getRightDecorationWidth(viewC2);
                        boolean z12 = this.f20010e;
                        if (!z12) {
                            z7 = true;
                            view = viewC2;
                            i16 = i43;
                            i17 = i42;
                            i18 = i41;
                            if (this.f20011f) {
                                this.f20013h.x(view, cVar, z12, leftDecorationWidth3, Math.round(bottomDecorationHeight2) - view.getMeasuredHeight(), view.getMeasuredWidth() + leftDecorationWidth3, Math.round(bottomDecorationHeight2));
                            } else {
                                this.f20013h.x(view, cVar, z12, leftDecorationWidth3, Math.round(topDecorationHeight3), view.getMeasuredWidth() + leftDecorationWidth3, view.getMeasuredHeight() + Math.round(topDecorationHeight3));
                            }
                        } else if (this.f20011f) {
                            z7 = true;
                            view = viewC2;
                            i16 = i43;
                            i17 = i42;
                            i18 = i41;
                            this.f20013h.x(viewC2, cVar, z12, rightDecorationWidth3 - viewC2.getMeasuredWidth(), Math.round(bottomDecorationHeight2) - viewC2.getMeasuredHeight(), rightDecorationWidth3, Math.round(bottomDecorationHeight2));
                        } else {
                            view = viewC2;
                            i16 = i43;
                            i17 = i42;
                            i18 = i41;
                            z7 = true;
                            this.f20013h.x(view, cVar, z12, rightDecorationWidth3 - view.getMeasuredWidth(), Math.round(topDecorationHeight3), rightDecorationWidth3, view.getMeasuredHeight() + Math.round(topDecorationHeight3));
                        }
                        View view2 = view;
                        topDecorationHeight2 = bottomDecorationHeight2 - ((getTopDecorationHeight(view2) + (view2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r6).bottomMargin)) + fMax2);
                        bottomDecorationHeight = getBottomDecorationHeight(view2) + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r6).topMargin + fMax2 + topDecorationHeight3;
                        i44 = i47;
                    }
                    i43 = i16 + 1;
                    z11 = z7;
                    i12 = i15;
                    i42 = i17;
                    i41 = i18;
                }
                jVar.f224c += this.k.f230i;
                i14 = cVar.f177g;
            }
            i30 = i11 + i14;
            if (z3 || !this.f20010e) {
                jVar.f226e += cVar.f177g * jVar.f230i;
            } else {
                jVar.f226e -= cVar.f177g * jVar.f230i;
            }
            i29 = i10 - cVar.f177g;
            i28 = i9;
            zJ = z3;
        }
        int i48 = i28;
        int i49 = i30;
        int i50 = jVar.f222a - i49;
        jVar.f222a = i50;
        int i51 = jVar.f227f;
        if (i51 != Integer.MIN_VALUE) {
            int i52 = i51 + i49;
            jVar.f227f = i52;
            if (i50 < 0) {
                jVar.f227f = i52 + i50;
            }
            u(recycler, jVar);
        }
        return i48 - jVar.f222a;
    }

    public final View m(int i7) {
        View viewR = r(0, getChildCount(), i7);
        if (viewR == null) {
            return null;
        }
        int i9 = ((int[]) this.f20013h.f192d)[getPosition(viewR)];
        if (i9 == -1) {
            return null;
        }
        return n(viewR, (c) this.f20012g.get(i9));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View n(android.view.View r6, A5.c r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r7 = r7.f178h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f20010e
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f20016m
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f20016m
            int r4 = r4.getDecoratedEnd(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f20016m
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f20016m
            int r4 = r4.getDecoratedStart(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.n(android.view.View, A5.c):android.view.View");
    }

    public final View o(int i7) {
        View viewR = r(getChildCount() - 1, -1, i7);
        if (viewR == null) {
            return null;
        }
        return p(viewR, (c) this.f20012g.get(((int[]) this.f20013h.f192d)[getPosition(viewR)]));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f20025v = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i7, int i9) {
        super.onItemsAdded(recyclerView, i7, i9);
        z(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsMoved(RecyclerView recyclerView, int i7, int i9, int i10) {
        super.onItemsMoved(recyclerView, i7, i9, i10);
        z(Math.min(i7, i9));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(RecyclerView recyclerView, int i7, int i9) {
        super.onItemsRemoved(recyclerView, i7, i9);
        z(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i7, int i9, Object obj) {
        super.onItemsUpdated(recyclerView, i7, i9, obj);
        z(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f3  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.Recycler r21, androidx.recyclerview.widget.RecyclerView.State r22) {
        /*
            Method dump skipped, instruction units count: 1078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.onLayoutChildren(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f20018o = null;
        this.f20019p = -1;
        this.f20020q = Integer.MIN_VALUE;
        this.f20026w = -1;
        h.b(this.f20015l);
        this.f20023t.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof k) {
            this.f20018o = (k) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final Parcelable onSaveInstanceState() {
        k kVar = this.f20018o;
        if (kVar != null) {
            k kVar2 = new k();
            kVar2.f231a = kVar.f231a;
            kVar2.f232b = kVar.f232b;
            return kVar2;
        }
        k kVar3 = new k();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            kVar3.f231a = getPosition(childAt);
            kVar3.f232b = this.f20016m.getDecoratedStart(childAt) - this.f20016m.getStartAfterPadding();
        } else {
            kVar3.f231a = -1;
        }
        return kVar3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View p(android.view.View r6, A5.c r7) {
        /*
            r5 = this;
            boolean r0 = r5.j()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f178h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f20010e
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f20016m
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f20016m
            int r4 = r4.getDecoratedStart(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f20016m
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f20016m
            int r4 = r4.getDecoratedEnd(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.p(android.view.View, A5.c):android.view.View");
    }

    public final View q(int i7, int i9) {
        int i10 = i9 > i7 ? 1 : -1;
        while (i7 != i9) {
            View childAt = getChildAt(i7);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
            boolean z3 = decoratedLeft >= width || decoratedRight >= paddingLeft;
            boolean z7 = decoratedTop >= height || decoratedBottom >= paddingTop;
            if (z3 && z7) {
                return childAt;
            }
            i7 += i10;
        }
        return null;
    }

    public final View r(int i7, int i9, int i10) {
        int position;
        k();
        if (this.k == null) {
            j jVar = new j();
            jVar.f229h = 1;
            jVar.f230i = 1;
            this.k = jVar;
        }
        int startAfterPadding = this.f20016m.getStartAfterPadding();
        int endAfterPadding = this.f20016m.getEndAfterPadding();
        int i11 = i9 <= i7 ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i7 != i9) {
            View childAt = getChildAt(i7);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i10) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f20016m.getDecoratedStart(childAt) >= startAfterPadding && this.f20016m.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i7 += i11;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int s(int r19, androidx.recyclerview.widget.RecyclerView.Recycler r20, androidx.recyclerview.widget.RecyclerView.State r21) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.s(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!j() || this.f20007b == 0) {
            int iS = s(i7, recycler, state);
            this.f20023t.clear();
            return iS;
        }
        int iT = t(i7);
        this.f20015l.f208d += iT;
        this.f20017n.offsetChildren(-iT);
        return iT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i7) {
        this.f20019p = i7;
        this.f20020q = Integer.MIN_VALUE;
        k kVar = this.f20018o;
        if (kVar != null) {
            kVar.f231a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i7, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (j() || (this.f20007b == 0 && !j())) {
            int iS = s(i7, recycler, state);
            this.f20023t.clear();
            return iS;
        }
        int iT = t(i7);
        this.f20015l.f208d += iT;
        this.f20017n.offsetChildren(-iT);
        return iT;
    }

    @Override // A5.a
    public final void setFlexLines(List list) {
        this.f20012g = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i7) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i7);
        startSmoothScroll(linearSmoothScroller);
    }

    public final int t(int i7) {
        int i9;
        if (getChildCount() == 0 || i7 == 0) {
            return 0;
        }
        k();
        boolean zJ = j();
        View view = this.f20025v;
        int width = zJ ? view.getWidth() : view.getHeight();
        int width2 = zJ ? getWidth() : getHeight();
        int layoutDirection = getLayoutDirection();
        h hVar = this.f20015l;
        if (layoutDirection == 1) {
            int iAbs = Math.abs(i7);
            if (i7 < 0) {
                return -Math.min((width2 + hVar.f208d) - width, iAbs);
            }
            i9 = hVar.f208d;
            if (i9 + i7 <= 0) {
                return i7;
            }
        } else {
            if (i7 > 0) {
                return Math.min((width2 - hVar.f208d) - width, i7);
            }
            i9 = hVar.f208d;
            if (i9 + i7 >= 0) {
                return i7;
            }
        }
        return -i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(androidx.recyclerview.widget.RecyclerView.Recycler r10, A5.j r11) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.u(androidx.recyclerview.widget.RecyclerView$Recycler, A5.j):void");
    }

    public final void v() {
        int heightMode = j() ? getHeightMode() : getWidthMode();
        this.k.f223b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    public final void w(int i7) {
        if (this.f20006a != i7) {
            removeAllViews();
            this.f20006a = i7;
            this.f20016m = null;
            this.f20017n = null;
            this.f20012g.clear();
            h hVar = this.f20015l;
            h.b(hVar);
            hVar.f208d = 0;
            requestLayout();
        }
    }

    public final void x(int i7) {
        int i9 = this.f20007b;
        if (i9 != 1) {
            if (i9 == 0) {
                removeAllViews();
                this.f20012g.clear();
                h hVar = this.f20015l;
                h.b(hVar);
                hVar.f208d = 0;
            }
            this.f20007b = 1;
            this.f20016m = null;
            this.f20017n = null;
            requestLayout();
        }
    }

    public final boolean y(View view, int i7, int i9, i iVar) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i7, ((ViewGroup.MarginLayoutParams) iVar).width) && isMeasurementUpToDate(view.getHeight(), i9, ((ViewGroup.MarginLayoutParams) iVar).height)) ? false : true;
    }

    public final void z(int i7) {
        View viewQ = q(getChildCount() - 1, -1);
        if (i7 >= (viewQ != null ? getPosition(viewQ) : -1)) {
            return;
        }
        int childCount = getChildCount();
        e eVar = this.f20013h;
        eVar.p(childCount);
        eVar.q(childCount);
        eVar.o(childCount);
        if (i7 >= ((int[]) eVar.f192d).length) {
            return;
        }
        this.f20026w = i7;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.f20019p = getPosition(childAt);
        if (j() || !this.f20010e) {
            this.f20020q = this.f20016m.getDecoratedStart(childAt) - this.f20016m.getStartAfterPadding();
        } else {
            this.f20020q = this.f20016m.getEndPadding() + this.f20016m.getDecoratedEnd(childAt);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i7, int i9) {
        super.onItemsUpdated(recyclerView, i7, i9);
        z(i7);
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i7, int i9) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i7, i9);
        int i10 = properties.orientation;
        if (i10 != 0) {
            if (i10 == 1) {
                if (properties.reverseLayout) {
                    w(3);
                } else {
                    w(2);
                }
            }
        } else if (properties.reverseLayout) {
            w(1);
        } else {
            w(0);
        }
        x(1);
        if (this.f20008c != 4) {
            removeAllViews();
            this.f20012g.clear();
            h hVar = this.f20015l;
            h.b(hVar);
            hVar.f208d = 0;
            this.f20008c = 4;
            requestLayout();
        }
        this.f20024u = context;
    }
}
