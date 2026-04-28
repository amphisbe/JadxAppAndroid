package com.google.android.flexbox;

import A0.o;
import A5.a;
import A5.b;
import A5.c;
import A5.d;
import A5.e;
import A5.g;
import A5.l;
import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public class FlexboxLayout extends ViewGroup implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f19996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f19997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19998i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f20000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseIntArray f20001n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f20002o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f20003p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o f20004q;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19995f = -1;
        this.f20002o = new e(this);
        this.f20003p = new ArrayList();
        this.f20004q = new o(1, false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f233a, 0, 0);
        this.f19990a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f19991b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f19992c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.f19993d = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f19994e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f19995f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i7 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i7 != 0) {
            this.j = i7;
            this.f19998i = i7;
        }
        int i9 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i9 != 0) {
            this.j = i9;
        }
        int i10 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i10 != 0) {
            this.f19998i = i10;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // A5.a
    public final void a(c cVar) {
        if (j()) {
            if ((this.j & 4) > 0) {
                int i7 = cVar.f175e;
                int i9 = this.f19999l;
                cVar.f175e = i7 + i9;
                cVar.f176f += i9;
                return;
            }
            return;
        }
        if ((this.f19998i & 4) > 0) {
            int i10 = cVar.f175e;
            int i11 = this.k;
            cVar.f175e = i10 + i11;
            cVar.f176f += i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (this.f20001n == null) {
            this.f20001n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f20001n;
        e eVar = this.f20002o;
        a aVar = (a) eVar.f190b;
        int flexItemCount = aVar.getFlexItemCount();
        ArrayList arrayListH = eVar.h(flexItemCount);
        d dVar = new d();
        if (view == null || !(layoutParams instanceof b)) {
            dVar.f188b = 1;
        } else {
            dVar.f188b = ((b) layoutParams).getOrder();
        }
        if (i7 == -1 || i7 == flexItemCount || i7 >= aVar.getFlexItemCount()) {
            dVar.f187a = flexItemCount;
        } else {
            dVar.f187a = i7;
            for (int i9 = i7; i9 < flexItemCount; i9++) {
                ((d) arrayListH.get(i9)).f187a++;
            }
        }
        arrayListH.add(dVar);
        this.f20000m = e.A(flexItemCount + 1, arrayListH, sparseIntArray);
        super.addView(view, i7, layoutParams);
    }

    @Override // A5.a
    public final int b(int i7, int i9, int i10) {
        return ViewGroup.getChildMeasureSpec(i7, i9, i10);
    }

    @Override // A5.a
    public final View c(int i7) {
        return getChildAt(i7);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g;
    }

    @Override // A5.a
    public final int d(int i7, int i9, int i10) {
        return ViewGroup.getChildMeasureSpec(i7, i9, i10);
    }

    @Override // A5.a
    public final int e(View view) {
        return 0;
    }

    @Override // A5.a
    public final View f(int i7) {
        return o(i7);
    }

    @Override // A5.a
    public final void g(int i7, View view) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        g gVar = new g(context, attributeSet);
        gVar.f196a = 1;
        gVar.f197b = 0.0f;
        gVar.f198c = 1.0f;
        gVar.f199d = -1;
        gVar.f200e = -1.0f;
        gVar.f201f = -1;
        gVar.f202g = -1;
        gVar.f203h = 16777215;
        gVar.f204i = 16777215;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f234b);
        gVar.f196a = typedArrayObtainStyledAttributes.getInt(8, 1);
        gVar.f197b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        gVar.f198c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        gVar.f199d = typedArrayObtainStyledAttributes.getInt(0, -1);
        gVar.f200e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        gVar.f201f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        gVar.f202g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
        gVar.f203h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
        gVar.f204i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
        gVar.j = typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.recycle();
        return gVar;
    }

    @Override // A5.a
    public int getAlignContent() {
        return this.f19994e;
    }

    @Override // A5.a
    public int getAlignItems() {
        return this.f19993d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f19996g;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f19997h;
    }

    @Override // A5.a
    public int getFlexDirection() {
        return this.f19990a;
    }

    @Override // A5.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f20003p.size());
        for (c cVar : this.f20003p) {
            if (cVar.a() != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // A5.a
    public List<c> getFlexLinesInternal() {
        return this.f20003p;
    }

    @Override // A5.a
    public int getFlexWrap() {
        return this.f19991b;
    }

    public int getJustifyContent() {
        return this.f19992c;
    }

    @Override // A5.a
    public int getLargestMainSize() {
        Iterator it = this.f20003p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((c) it.next()).f175e);
        }
        return iMax;
    }

    @Override // A5.a
    public int getMaxLine() {
        return this.f19995f;
    }

    public int getShowDividerHorizontal() {
        return this.f19998i;
    }

    public int getShowDividerVertical() {
        return this.j;
    }

    @Override // A5.a
    public int getSumOfCrossSize() {
        int size = this.f20003p.size();
        int i7 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            c cVar = (c) this.f20003p.get(i9);
            if (q(i9)) {
                i7 += j() ? this.k : this.f19999l;
            }
            if (r(i9)) {
                i7 += j() ? this.k : this.f19999l;
            }
            i7 += cVar.f177g;
        }
        return i7;
    }

    @Override // A5.a
    public final int h(View view, int i7, int i9) {
        int i10;
        int i11;
        if (j()) {
            i10 = p(i7, i9) ? this.f19999l : 0;
            if ((this.j & 4) <= 0) {
                return i10;
            }
            i11 = this.f19999l;
        } else {
            i10 = p(i7, i9) ? this.k : 0;
            if ((this.f19998i & 4) <= 0) {
                return i10;
            }
            i11 = this.k;
        }
        return i10 + i11;
    }

    @Override // A5.a
    public final void i(View view, int i7, int i9, c cVar) {
        if (p(i7, i9)) {
            if (j()) {
                int i10 = cVar.f175e;
                int i11 = this.f19999l;
                cVar.f175e = i10 + i11;
                cVar.f176f += i11;
                return;
            }
            int i12 = cVar.f175e;
            int i13 = this.k;
            cVar.f175e = i12 + i13;
            cVar.f176f += i13;
        }
    }

    @Override // A5.a
    public final boolean j() {
        int i7 = this.f19990a;
        return i7 == 0 || i7 == 1;
    }

    public final void k(Canvas canvas, boolean z3, boolean z7) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f20003p.size();
        for (int i7 = 0; i7 < size; i7++) {
            c cVar = (c) this.f20003p.get(i7);
            for (int i9 = 0; i9 < cVar.f178h; i9++) {
                int i10 = cVar.f183o + i9;
                View viewO = o(i10);
                if (viewO != null && viewO.getVisibility() != 8) {
                    g gVar = (g) viewO.getLayoutParams();
                    if (p(i10, i9)) {
                        n(canvas, z3 ? viewO.getRight() + ((ViewGroup.MarginLayoutParams) gVar).rightMargin : (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) gVar).leftMargin) - this.f19999l, cVar.f172b, cVar.f177g);
                    }
                    if (i9 == cVar.f178h - 1 && (this.j & 4) > 0) {
                        n(canvas, z3 ? (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) gVar).leftMargin) - this.f19999l : viewO.getRight() + ((ViewGroup.MarginLayoutParams) gVar).rightMargin, cVar.f172b, cVar.f177g);
                    }
                }
            }
            if (q(i7)) {
                m(canvas, paddingLeft, z7 ? cVar.f174d : cVar.f172b - this.k, iMax);
            }
            if (r(i7) && (this.f19998i & 4) > 0) {
                m(canvas, paddingLeft, z7 ? cVar.f172b - this.k : cVar.f174d, iMax);
            }
        }
    }

    public final void l(Canvas canvas, boolean z3, boolean z7) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f20003p.size();
        for (int i7 = 0; i7 < size; i7++) {
            c cVar = (c) this.f20003p.get(i7);
            for (int i9 = 0; i9 < cVar.f178h; i9++) {
                int i10 = cVar.f183o + i9;
                View viewO = o(i10);
                if (viewO != null && viewO.getVisibility() != 8) {
                    g gVar = (g) viewO.getLayoutParams();
                    if (p(i10, i9)) {
                        m(canvas, cVar.f171a, z7 ? viewO.getBottom() + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin : (viewO.getTop() - ((ViewGroup.MarginLayoutParams) gVar).topMargin) - this.k, cVar.f177g);
                    }
                    if (i9 == cVar.f178h - 1 && (this.f19998i & 4) > 0) {
                        m(canvas, cVar.f171a, z7 ? (viewO.getTop() - ((ViewGroup.MarginLayoutParams) gVar).topMargin) - this.k : viewO.getBottom() + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin, cVar.f177g);
                    }
                }
            }
            if (q(i7)) {
                n(canvas, z3 ? cVar.f173c : cVar.f171a - this.f19999l, paddingTop, iMax);
            }
            if (r(i7) && (this.j & 4) > 0) {
                n(canvas, z3 ? cVar.f171a - this.f19999l : cVar.f173c, paddingTop, iMax);
            }
        }
    }

    public final void m(Canvas canvas, int i7, int i9, int i10) {
        Drawable drawable = this.f19996g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i7, i9, i10 + i7, this.k + i9);
        this.f19996g.draw(canvas);
    }

    public final void n(Canvas canvas, int i7, int i9, int i10) {
        Drawable drawable = this.f19997h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i7, i9, this.f19999l + i7, i10 + i9);
        this.f19997h.draw(canvas);
    }

    public final View o(int i7) {
        if (i7 < 0) {
            return null;
        }
        int[] iArr = this.f20000m;
        if (i7 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i7]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f19997h == null && this.f19996g == null) {
            return;
        }
        if (this.f19998i == 0 && this.j == 0) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int layoutDirection = getLayoutDirection();
        int i7 = this.f19990a;
        if (i7 == 0) {
            k(canvas, layoutDirection == 1, this.f19991b == 2);
            return;
        }
        if (i7 == 1) {
            k(canvas, layoutDirection != 1, this.f19991b == 2);
            return;
        }
        if (i7 == 2) {
            boolean z3 = layoutDirection == 1;
            if (this.f19991b == 2) {
                z3 = !z3;
            }
            l(canvas, z3, false);
            return;
        }
        if (i7 != 3) {
            return;
        }
        boolean z7 = layoutDirection == 1;
        if (this.f19991b == 2) {
            z7 = !z7;
        }
        l(canvas, z7, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        boolean z7;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int layoutDirection = getLayoutDirection();
        int i12 = this.f19990a;
        if (i12 == 0) {
            s(i7, i9, i10, i11, layoutDirection == 1);
            return;
        }
        if (i12 == 1) {
            s(i7, i9, i10, i11, layoutDirection != 1);
            return;
        }
        if (i12 == 2) {
            z7 = layoutDirection == 1;
            t(this.f19991b == 2 ? true ^ z7 : z7, false, i7, i9, i10, i11);
        } else if (i12 == 3) {
            z7 = layoutDirection == 1;
            t(this.f19991b == 2 ? true ^ z7 : z7, true, i7, i9, i10, i11);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f19990a);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        if (this.f20001n == null) {
            this.f20001n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f20001n;
        e eVar = this.f20002o;
        a aVar = (a) eVar.f190b;
        int flexItemCount = aVar.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.f20001n;
            int flexItemCount2 = ((a) eVar.f190b).getFlexItemCount();
            this.f20000m = e.A(flexItemCount2, eVar.h(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View viewC = aVar.c(i10);
            if (viewC != null && ((b) viewC.getLayoutParams()).getOrder() != sparseIntArray.get(i10)) {
                SparseIntArray sparseIntArray22 = this.f20001n;
                int flexItemCount22 = ((a) eVar.f190b).getFlexItemCount();
                this.f20000m = e.A(flexItemCount22, eVar.h(flexItemCount22), sparseIntArray22);
                break;
            }
        }
        int i11 = this.f19990a;
        o oVar = this.f20004q;
        if (i11 != 0 && i11 != 1) {
            if (i11 != 2 && i11 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f19990a);
            }
            this.f20003p.clear();
            oVar.f53c = null;
            oVar.f52b = 0;
            this.f20002o.d(this.f20004q, i9, i7, Integer.MAX_VALUE, 0, -1, null);
            this.f20003p = (List) oVar.f53c;
            eVar.n(i7, i9, 0);
            eVar.l(i7, i9, getPaddingRight() + getPaddingLeft());
            eVar.D(0);
            u(this.f19990a, i7, i9, oVar.f52b);
            return;
        }
        this.f20003p.clear();
        oVar.f53c = null;
        oVar.f52b = 0;
        this.f20002o.d(this.f20004q, i7, i9, Integer.MAX_VALUE, 0, -1, null);
        this.f20003p = (List) oVar.f53c;
        eVar.n(i7, i9, 0);
        if (this.f19993d == 3) {
            for (c cVar : this.f20003p) {
                int iMax = Integer.MIN_VALUE;
                for (int i12 = 0; i12 < cVar.f178h; i12++) {
                    View viewO = o(cVar.f183o + i12);
                    if (viewO != null && viewO.getVisibility() != 8) {
                        g gVar = (g) viewO.getLayoutParams();
                        iMax = this.f19991b != 2 ? Math.max(iMax, viewO.getMeasuredHeight() + Math.max(cVar.f180l - viewO.getBaseline(), ((ViewGroup.MarginLayoutParams) gVar).topMargin) + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) : Math.max(iMax, viewO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + Math.max(viewO.getBaseline() + (cVar.f180l - viewO.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) gVar).bottomMargin));
                    }
                }
                cVar.f177g = iMax;
            }
        }
        eVar.l(i7, i9, getPaddingBottom() + getPaddingTop());
        eVar.D(0);
        u(this.f19990a, i7, i9, oVar.f52b);
    }

    public final boolean p(int i7, int i9) {
        for (int i10 = 1; i10 <= i9; i10++) {
            View viewO = o(i7 - i10);
            if (viewO != null && viewO.getVisibility() != 8) {
                return j() ? (this.j & 2) != 0 : (this.f19998i & 2) != 0;
            }
        }
        return j() ? (this.j & 1) != 0 : (this.f19998i & 1) != 0;
    }

    public final boolean q(int i7) {
        if (i7 < 0 || i7 >= this.f20003p.size()) {
            return false;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            if (((c) this.f20003p.get(i9)).a() > 0) {
                return j() ? (this.f19998i & 2) != 0 : (this.j & 2) != 0;
            }
        }
        return j() ? (this.f19998i & 1) != 0 : (this.j & 1) != 0;
    }

    public final boolean r(int i7) {
        if (i7 < 0 || i7 >= this.f20003p.size()) {
            return false;
        }
        for (int i9 = i7 + 1; i9 < this.f20003p.size(); i9++) {
            if (((c) this.f20003p.get(i9)).a() > 0) {
                return false;
            }
        }
        return j() ? (this.f19998i & 4) != 0 : (this.j & 4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(int r29, int r30, int r31, int r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.s(int, int, int, int, boolean):void");
    }

    public void setAlignContent(int i7) {
        if (this.f19994e != i7) {
            this.f19994e = i7;
            requestLayout();
        }
    }

    public void setAlignItems(int i7) {
        if (this.f19993d != i7) {
            this.f19993d = i7;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f19996g) {
            return;
        }
        this.f19996g = drawable;
        if (drawable != null) {
            this.k = drawable.getIntrinsicHeight();
        } else {
            this.k = 0;
        }
        if (this.f19996g == null && this.f19997h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f19997h) {
            return;
        }
        this.f19997h = drawable;
        if (drawable != null) {
            this.f19999l = drawable.getIntrinsicWidth();
        } else {
            this.f19999l = 0;
        }
        if (this.f19996g == null && this.f19997h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i7) {
        if (this.f19990a != i7) {
            this.f19990a = i7;
            requestLayout();
        }
    }

    @Override // A5.a
    public void setFlexLines(List<c> list) {
        this.f20003p = list;
    }

    public void setFlexWrap(int i7) {
        if (this.f19991b != i7) {
            this.f19991b = i7;
            requestLayout();
        }
    }

    public void setJustifyContent(int i7) {
        if (this.f19992c != i7) {
            this.f19992c = i7;
            requestLayout();
        }
    }

    public void setMaxLine(int i7) {
        if (this.f19995f != i7) {
            this.f19995f = i7;
            requestLayout();
        }
    }

    public void setShowDivider(int i7) {
        setShowDividerVertical(i7);
        setShowDividerHorizontal(i7);
    }

    public void setShowDividerHorizontal(int i7) {
        if (i7 != this.f19998i) {
            this.f19998i = i7;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i7) {
        if (i7 != this.j) {
            this.j = i7;
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.t(boolean, boolean, int, int, int, int):void");
    }

    public final void u(int i7, int i9, int i10, int i11) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (i7 == 0 || i7 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i7 != 2 && i7 != 3) {
                throw new IllegalArgumentException(AbstractC3879d.k(i7, "Invalid flex direction: "));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i11 = View.combineMeasuredStates(i11, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i9, i11);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i9, i11);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(AbstractC3879d.k(mode, "Unknown width mode is set: "));
            }
            if (size < largestMainSize) {
                i11 = View.combineMeasuredStates(i11, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i9, i11);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i11 = View.combineMeasuredStates(i11, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i10, i11);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i10, i11);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException(AbstractC3879d.k(mode2, "Unknown height mode is set: "));
            }
            if (size2 < paddingBottom) {
                i11 = View.combineMeasuredStates(i11, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i10, i11);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            g gVar = (g) layoutParams;
            g gVar2 = new g(gVar);
            gVar2.f196a = 1;
            gVar2.f197b = 0.0f;
            gVar2.f198c = 1.0f;
            gVar2.f199d = -1;
            gVar2.f200e = -1.0f;
            gVar2.f201f = -1;
            gVar2.f202g = -1;
            gVar2.f203h = 16777215;
            gVar2.f204i = 16777215;
            gVar2.f196a = gVar.f196a;
            gVar2.f197b = gVar.f197b;
            gVar2.f198c = gVar.f198c;
            gVar2.f199d = gVar.f199d;
            gVar2.f200e = gVar.f200e;
            gVar2.f201f = gVar.f201f;
            gVar2.f202g = gVar.f202g;
            gVar2.f203h = gVar.f203h;
            gVar2.f204i = gVar.f204i;
            gVar2.j = gVar.j;
            return gVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            g gVar3 = new g((ViewGroup.MarginLayoutParams) layoutParams);
            gVar3.f196a = 1;
            gVar3.f197b = 0.0f;
            gVar3.f198c = 1.0f;
            gVar3.f199d = -1;
            gVar3.f200e = -1.0f;
            gVar3.f201f = -1;
            gVar3.f202g = -1;
            gVar3.f203h = 16777215;
            gVar3.f204i = 16777215;
            return gVar3;
        }
        g gVar4 = new g(layoutParams);
        gVar4.f196a = 1;
        gVar4.f197b = 0.0f;
        gVar4.f198c = 1.0f;
        gVar4.f199d = -1;
        gVar4.f200e = -1.0f;
        gVar4.f201f = -1;
        gVar4.f202g = -1;
        gVar4.f203h = 16777215;
        gVar4.f204i = 16777215;
        return gVar4;
    }
}
