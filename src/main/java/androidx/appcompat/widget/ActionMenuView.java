package androidx.appcompat.widget;

import D2.F;
import R0.G;
import Z5.e;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import m.C3890o;
import m.InterfaceC3871B;
import m.InterfaceC3886k;
import m.InterfaceC3887l;
import m.InterfaceC3900y;
import m.MenuC3888m;
import n.A0;
import n.C3960e;
import n.C3966h;
import n.C3968i;
import n.C3972k;
import n.InterfaceC3970j;
import n.InterfaceC3974l;
import n.r1;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements InterfaceC3887l, InterfaceC3871B {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public InterfaceC3974l f9286A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuC3888m f9287p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f9288q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9289r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9290s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3968i f9291t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public F f9292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public InterfaceC3886k f9293v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f9294w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f9295x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f9296y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f9297z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f9296y = (int) (56.0f * f5);
        this.f9297z = (int) (f5 * 4.0f);
        this.f9288q = context;
        this.f9289r = 0;
    }

    public static C3972k l() {
        C3972k c3972k = new C3972k(-2, -2);
        c3972k.f34746a = false;
        ((LinearLayout.LayoutParams) c3972k).gravity = 16;
        return c3972k;
    }

    public static C3972k m(ViewGroup.LayoutParams layoutParams) {
        C3972k c3972k;
        if (layoutParams == null) {
            return l();
        }
        if (layoutParams instanceof C3972k) {
            C3972k c3972k2 = (C3972k) layoutParams;
            c3972k = new C3972k(c3972k2);
            c3972k.f34746a = c3972k2.f34746a;
        } else {
            c3972k = new C3972k(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c3972k).gravity <= 0) {
            ((LinearLayout.LayoutParams) c3972k).gravity = 16;
        }
        return c3972k;
    }

    @Override // m.InterfaceC3887l
    public final boolean a(C3890o c3890o) {
        return this.f9287p.q(c3890o, null, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3972k;
    }

    @Override // m.InterfaceC3871B
    public final void d(MenuC3888m menuC3888m) {
        this.f9287p = menuC3888m;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public Menu getMenu() {
        if (this.f9287p == null) {
            Context context = getContext();
            MenuC3888m menuC3888m = new MenuC3888m(context);
            this.f9287p = menuC3888m;
            menuC3888m.f34371e = new G(this, 24);
            C3968i c3968i = new C3968i(context);
            this.f9291t = c3968i;
            c3968i.f34729l = true;
            c3968i.f34730m = true;
            InterfaceC3900y eVar = this.f9292u;
            if (eVar == null) {
                eVar = new e(29);
            }
            c3968i.f34724e = eVar;
            this.f9287p.b(c3968i, this.f9288q);
            C3968i c3968i2 = this.f9291t;
            c3968i2.f34727h = this;
            this.f9287p = c3968i2.f34722c;
        }
        return this.f9287p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C3968i c3968i = this.f9291t;
        C3966h c3966h = c3968i.f34728i;
        if (c3966h != null) {
            return c3966h.getDrawable();
        }
        if (c3968i.k) {
            return c3968i.j;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f9289r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ A0 generateDefaultLayoutParams() {
        return l();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: i */
    public final A0 generateLayoutParams(AttributeSet attributeSet) {
        return new C3972k(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ A0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i7) {
        boolean zG = false;
        if (i7 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i7 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i7);
        if (i7 < getChildCount() && (childAt instanceof InterfaceC3970j)) {
            zG = ((InterfaceC3970j) childAt).g();
        }
        return (i7 <= 0 || !(childAt2 instanceof InterfaceC3970j)) ? zG : zG | ((InterfaceC3970j) childAt2).h();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C3968i c3968i = this.f9291t;
        if (c3968i != null) {
            c3968i.e();
            if (this.f9291t.k()) {
                this.f9291t.j();
                this.f9291t.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C3968i c3968i = this.f9291t;
        if (c3968i != null) {
            c3968i.j();
            C3960e c3960e = c3968i.f34737t;
            if (c3960e == null || !c3960e.b()) {
                return;
            }
            c3960e.f34440i.dismiss();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int width;
        int paddingLeft;
        if (!this.f9294w) {
            super.onLayout(z3, i7, i9, i10, i11);
            return;
        }
        int childCount = getChildCount();
        int i12 = (i11 - i9) / 2;
        int dividerWidth = getDividerWidth();
        int i13 = i10 - i7;
        int paddingRight = (i13 - getPaddingRight()) - getPaddingLeft();
        boolean zA = r1.a(this);
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                C3972k c3972k = (C3972k) childAt.getLayoutParams();
                if (c3972k.f34746a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i16)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c3972k).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c3972k).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i17 = i12 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i17, width, measuredHeight + i17);
                    paddingRight -= measuredWidth;
                    i14 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c3972k).leftMargin) + ((LinearLayout.LayoutParams) c3972k).rightMargin;
                    n(i16);
                    i15++;
                }
            }
        }
        if (childCount == 1 && i14 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i18 = (i13 / 2) - (measuredWidth2 / 2);
            int i19 = i12 - (measuredHeight2 / 2);
            childAt2.layout(i18, i19, measuredWidth2 + i18, measuredHeight2 + i19);
            return;
        }
        int i20 = i15 - (i14 ^ 1);
        int iMax = Math.max(0, i20 > 0 ? paddingRight / i20 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i21 = 0; i21 < childCount; i21++) {
                View childAt3 = getChildAt(i21);
                C3972k c3972k2 = (C3972k) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c3972k2.f34746a) {
                    int i22 = width2 - ((LinearLayout.LayoutParams) c3972k2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i23 = i12 - (measuredHeight3 / 2);
                    childAt3.layout(i22 - measuredWidth3, i23, i22, measuredHeight3 + i23);
                    width2 = i22 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c3972k2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt4 = getChildAt(i24);
            C3972k c3972k3 = (C3972k) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c3972k3.f34746a) {
                int i25 = paddingLeft2 + ((LinearLayout.LayoutParams) c3972k3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i26 = i12 - (measuredHeight4 / 2);
                childAt4.layout(i25, i26, i25 + measuredWidth4, measuredHeight4 + i26);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) c3972k3).rightMargin + iMax + i25;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i7, int i9) {
        int i10;
        boolean z3;
        int i11;
        boolean z7;
        int i12;
        int i13;
        int i14;
        ?? r42;
        int i15;
        int i16;
        int i17;
        MenuC3888m menuC3888m;
        boolean z10 = this.f9294w;
        boolean z11 = View.MeasureSpec.getMode(i7) == 1073741824;
        this.f9294w = z11;
        if (z10 != z11) {
            this.f9295x = 0;
        }
        int size = View.MeasureSpec.getSize(i7);
        if (this.f9294w && (menuC3888m = this.f9287p) != null && size != this.f9295x) {
            this.f9295x = size;
            menuC3888m.p(true);
        }
        int childCount = getChildCount();
        if (!this.f9294w || childCount <= 0) {
            for (int i18 = 0; i18 < childCount; i18++) {
                C3972k c3972k = (C3972k) getChildAt(i18).getLayoutParams();
                ((LinearLayout.LayoutParams) c3972k).rightMargin = 0;
                ((LinearLayout.LayoutParams) c3972k).leftMargin = 0;
            }
            super.onMeasure(i7, i9);
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i7);
        int size3 = View.MeasureSpec.getSize(i9);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, paddingBottom, -2);
        int i19 = size2 - paddingRight;
        int i20 = this.f9296y;
        int i21 = i19 / i20;
        int i22 = i19 % i20;
        if (i21 == 0) {
            setMeasuredDimension(i19, 0);
            return;
        }
        int i23 = (i22 / i21) + i20;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i24 = 0;
        int iMax2 = 0;
        int i25 = 0;
        boolean z12 = false;
        int i26 = 0;
        long j = 0;
        while (true) {
            i10 = this.f9297z;
            if (i25 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i25);
            int i27 = size3;
            int i28 = i19;
            if (childAt.getVisibility() == 8) {
                i15 = mode;
                i16 = paddingBottom;
            } else {
                boolean z13 = childAt instanceof ActionMenuItemView;
                int i29 = i24 + 1;
                if (z13) {
                    childAt.setPadding(i10, 0, i10, 0);
                }
                C3972k c3972k2 = (C3972k) childAt.getLayoutParams();
                c3972k2.f34751f = false;
                c3972k2.f34748c = 0;
                c3972k2.f34747b = 0;
                c3972k2.f34749d = false;
                ((LinearLayout.LayoutParams) c3972k2).leftMargin = 0;
                ((LinearLayout.LayoutParams) c3972k2).rightMargin = 0;
                c3972k2.f34750e = z13 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i30 = c3972k2.f34746a ? 1 : i21;
                C3972k c3972k3 = (C3972k) childAt.getLayoutParams();
                i15 = mode;
                i16 = paddingBottom;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z13 ? (ActionMenuItemView) childAt : null;
                boolean z14 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                if (i30 <= 0 || (z14 && i30 < 2)) {
                    i17 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i30 * i23, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i17 = measuredWidth / i23;
                    if (measuredWidth % i23 != 0) {
                        i17++;
                    }
                    if (z14 && i17 < 2) {
                        i17 = 2;
                    }
                }
                c3972k3.f34749d = !c3972k3.f34746a && z14;
                c3972k3.f34747b = i17;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i17 * i23, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i17);
                if (c3972k2.f34749d) {
                    i26++;
                }
                if (c3972k2.f34746a) {
                    z12 = true;
                }
                i21 -= i17;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i17 == 1) {
                    j |= (long) (1 << i25);
                }
                i24 = i29;
            }
            i25++;
            size3 = i27;
            i19 = i28;
            paddingBottom = i16;
            mode = i15;
        }
        int i31 = mode;
        int i32 = i19;
        int i33 = size3;
        boolean z15 = z12 && i24 == 2;
        boolean z16 = false;
        while (i26 > 0 && i21 > 0) {
            int i34 = Integer.MAX_VALUE;
            int i35 = 0;
            int i36 = 0;
            long j9 = 0;
            while (i36 < childCount2) {
                C3972k c3972k4 = (C3972k) getChildAt(i36).getLayoutParams();
                boolean z17 = z16;
                if (c3972k4.f34749d) {
                    int i37 = c3972k4.f34747b;
                    if (i37 < i34) {
                        j9 = 1 << i36;
                        i34 = i37;
                        i35 = 1;
                    } else if (i37 == i34) {
                        j9 |= 1 << i36;
                        i35++;
                    }
                }
                i36++;
                z16 = z17;
            }
            z3 = z16;
            j |= j9;
            if (i35 > i21) {
                break;
            }
            int i38 = i34 + 1;
            int i39 = 0;
            while (i39 < childCount2) {
                View childAt2 = getChildAt(i39);
                C3972k c3972k5 = (C3972k) childAt2.getLayoutParams();
                int i40 = iMax;
                int i41 = childMeasureSpec;
                int i42 = childCount2;
                long j10 = 1 << i39;
                if ((j9 & j10) != 0) {
                    if (z15 && c3972k5.f34750e) {
                        r42 = 1;
                        r42 = 1;
                        if (i21 == 1) {
                            childAt2.setPadding(i10 + i23, 0, i10, 0);
                        }
                    } else {
                        r42 = 1;
                    }
                    c3972k5.f34747b += r42;
                    c3972k5.f34751f = r42;
                    i21--;
                } else if (c3972k5.f34747b == i38) {
                    j |= j10;
                }
                i39++;
                childMeasureSpec = i41;
                iMax = i40;
                childCount2 = i42;
            }
            z16 = true;
        }
        z3 = z16;
        int i43 = iMax;
        int i44 = childMeasureSpec;
        int i45 = childCount2;
        boolean z18 = !z12 && i24 == 1;
        if (i21 <= 0 || j == 0 || (i21 >= i24 - 1 && !z18 && iMax2 <= 1)) {
            i11 = i45;
            z7 = z3;
        } else {
            float fBitCount = Long.bitCount(j);
            if (!z18) {
                if ((j & 1) != 0 && !((C3972k) getChildAt(0).getLayoutParams()).f34750e) {
                    fBitCount -= 0.5f;
                }
                int i46 = i45 - 1;
                if ((j & ((long) (1 << i46))) != 0 && !((C3972k) getChildAt(i46).getLayoutParams()).f34750e) {
                    fBitCount -= 0.5f;
                }
            }
            int i47 = fBitCount > 0.0f ? (int) ((i21 * i23) / fBitCount) : 0;
            boolean z19 = z3;
            i11 = i45;
            for (int i48 = 0; i48 < i11; i48++) {
                if ((j & ((long) (1 << i48))) != 0) {
                    View childAt3 = getChildAt(i48);
                    C3972k c3972k6 = (C3972k) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c3972k6.f34748c = i47;
                        c3972k6.f34751f = true;
                        if (i48 == 0 && !c3972k6.f34750e) {
                            ((LinearLayout.LayoutParams) c3972k6).leftMargin = (-i47) / 2;
                        }
                        z19 = true;
                    } else {
                        if (c3972k6.f34746a) {
                            c3972k6.f34748c = i47;
                            c3972k6.f34751f = true;
                            ((LinearLayout.LayoutParams) c3972k6).rightMargin = (-i47) / 2;
                            z19 = true;
                        } else {
                            if (i48 != 0) {
                                ((LinearLayout.LayoutParams) c3972k6).leftMargin = i47 / 2;
                            }
                            if (i48 != i11 - 1) {
                                ((LinearLayout.LayoutParams) c3972k6).rightMargin = i47 / 2;
                            }
                        }
                    }
                }
            }
            z7 = z19;
        }
        if (z7) {
            int i49 = 0;
            while (i49 < i11) {
                View childAt4 = getChildAt(i49);
                C3972k c3972k7 = (C3972k) childAt4.getLayoutParams();
                if (c3972k7.f34751f) {
                    i14 = i44;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c3972k7.f34747b * i23) + c3972k7.f34748c, 1073741824), i14);
                } else {
                    i14 = i44;
                }
                i49++;
                i44 = i14;
            }
        }
        if (i31 != 1073741824) {
            i13 = i32;
            i12 = i43;
        } else {
            i12 = i33;
            i13 = i32;
        }
        setMeasuredDimension(i13, i12);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f9291t.f34734q = z3;
    }

    public void setOnMenuItemClickListener(InterfaceC3974l interfaceC3974l) {
        this.f9286A = interfaceC3974l;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C3968i c3968i = this.f9291t;
        C3966h c3966h = c3968i.f34728i;
        if (c3966h != null) {
            c3966h.setImageDrawable(drawable);
        } else {
            c3968i.k = true;
            c3968i.j = drawable;
        }
    }

    public void setOverflowReserved(boolean z3) {
        this.f9290s = z3;
    }

    public void setPopupTheme(int i7) {
        if (this.f9289r != i7) {
            this.f9289r = i7;
            if (i7 == 0) {
                this.f9288q = getContext();
            } else {
                this.f9288q = new ContextThemeWrapper(getContext(), i7);
            }
        }
    }

    public void setPresenter(C3968i c3968i) {
        this.f9291t = c3968i;
        c3968i.f34727h = this;
        this.f9287p = c3968i.f34722c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C3972k(getContext(), attributeSet);
    }
}
