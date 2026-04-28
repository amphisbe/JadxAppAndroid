package androidx.appcompat.widget;

import C1.p;
import D2.F;
import I5.h;
import M.AbstractC0561e0;
import M.C0584q;
import M.InterfaceC0576m;
import M.InterfaceC0585s;
import R0.G;
import a2.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.C0750a0;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import l.j;
import m.C3890o;
import m.MenuC3888m;
import n.C3961e0;
import n.C3968i;
import n.C4000y;
import n.InterfaceC3983p0;
import n.R0;
import n.g1;
import n.i1;
import n.j1;
import n.k1;
import n.l1;
import n.n1;
import n.o1;
import n.r1;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0576m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f9369A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f9370B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f9371C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ArrayList f9372D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayList f9373E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int[] f9374F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C0584q f9375G;
    public ArrayList H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public k1 f9376I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Z6.a f9377J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public n1 f9378K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C3968i f9379L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public i1 f9380M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public F f9381N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Z6.a f9382O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f9383P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public OnBackInvokedCallback f9384Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public OnBackInvokedDispatcher f9385R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f9386S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p f9387T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f9388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3961e0 f9389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3961e0 f9390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4000y f9391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f9392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f9393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f9394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4000y f9395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f9396i;
    public Context j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9397l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9398m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f9399n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f9400o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9401p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9402q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public R0 f9405t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9406u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9408w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f9409x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f9410y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f9411z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i7 = 0; i7 < menu.size(); i7++) {
            arrayList.add(menu.getItem(i7));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new j(getContext());
    }

    public static j1 h() {
        j1 j1Var = new j1(-2, -2);
        j1Var.f34745b = 0;
        j1Var.f34744a = 8388627;
        return j1Var;
    }

    public static j1 i(ViewGroup.LayoutParams layoutParams) {
        boolean z3 = layoutParams instanceof j1;
        if (z3) {
            j1 j1Var = (j1) layoutParams;
            j1 j1Var2 = new j1(j1Var);
            j1Var2.f34745b = 0;
            j1Var2.f34745b = j1Var.f34745b;
            return j1Var2;
        }
        if (z3) {
            j1 j1Var3 = new j1((j1) layoutParams);
            j1Var3.f34745b = 0;
            return j1Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            j1 j1Var4 = new j1(layoutParams);
            j1Var4.f34745b = 0;
            return j1Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        j1 j1Var5 = new j1(marginLayoutParams);
        j1Var5.f34745b = 0;
        ((ViewGroup.MarginLayoutParams) j1Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) j1Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) j1Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) j1Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return j1Var5;
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i7, ArrayList arrayList) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        boolean z3 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, getLayoutDirection());
        arrayList.clear();
        if (!z3) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                j1 j1Var = (j1) childAt.getLayoutParams();
                if (j1Var.f34745b == 0 && v(childAt) && j(j1Var.f34744a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt2 = getChildAt(i10);
            j1 j1Var2 = (j1) childAt2.getLayoutParams();
            if (j1Var2.f34745b == 0 && v(childAt2) && j(j1Var2.f34744a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    @Override // M.InterfaceC0576m
    public final void addMenuProvider(InterfaceC0585s interfaceC0585s) {
        C0584q c0584q = this.f9375G;
        c0584q.f5550b.add(interfaceC0585s);
        c0584q.f5549a.run();
    }

    public final void b(View view, boolean z3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        j1 j1VarH = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (j1) layoutParams;
        j1VarH.f34745b = 1;
        if (!z3 || this.f9396i == null) {
            addView(view, j1VarH);
        } else {
            view.setLayoutParams(j1VarH);
            this.f9373E.add(view);
        }
    }

    public final void c() {
        if (this.f9395h == null) {
            C4000y c4000y = new C4000y(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f9395h = c4000y;
            c4000y.setImageDrawable(this.f9393f);
            this.f9395h.setContentDescription(this.f9394g);
            j1 j1VarH = h();
            j1VarH.f34744a = (this.f9399n & 112) | 8388611;
            j1VarH.f34745b = 2;
            this.f9395h.setLayoutParams(j1VarH);
            this.f9395h.setOnClickListener(new h(this, 5));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof j1);
    }

    public final void d() {
        if (this.f9405t == null) {
            R0 r02 = new R0();
            r02.f34635a = 0;
            r02.f34636b = 0;
            r02.f34637c = Integer.MIN_VALUE;
            r02.f34638d = Integer.MIN_VALUE;
            r02.f34639e = 0;
            r02.f34640f = 0;
            r02.f34641g = false;
            r02.f34642h = false;
            this.f9405t = r02;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f9388a;
        if (actionMenuView.f9287p == null) {
            MenuC3888m menuC3888m = (MenuC3888m) actionMenuView.getMenu();
            if (this.f9380M == null) {
                this.f9380M = new i1(this);
            }
            this.f9388a.setExpandedActionViewsExclusive(true);
            menuC3888m.b(this.f9380M, this.j);
            x();
        }
    }

    public final void f() {
        if (this.f9388a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f9388a = actionMenuView;
            actionMenuView.setPopupTheme(this.k);
            this.f9388a.setOnMenuItemClickListener(this.f9377J);
            ActionMenuView actionMenuView2 = this.f9388a;
            F f5 = this.f9381N;
            G g10 = new G(this, 25);
            actionMenuView2.f9292u = f5;
            actionMenuView2.f9293v = g10;
            j1 j1VarH = h();
            j1VarH.f34744a = (this.f9399n & 112) | 8388613;
            this.f9388a.setLayoutParams(j1VarH);
            b(this.f9388a, false);
        }
    }

    public final void g() {
        if (this.f9391d == null) {
            this.f9391d = new C4000y(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            j1 j1VarH = h();
            j1VarH.f34744a = (this.f9399n & 112) | 8388611;
            this.f9391d.setLayoutParams(j1VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C4000y c4000y = this.f9395h;
        if (c4000y != null) {
            return c4000y.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C4000y c4000y = this.f9395h;
        if (c4000y != null) {
            return c4000y.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        R0 r02 = this.f9405t;
        if (r02 != null) {
            return r02.f34641g ? r02.f34635a : r02.f34636b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i7 = this.f9407v;
        return i7 != Integer.MIN_VALUE ? i7 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        R0 r02 = this.f9405t;
        if (r02 != null) {
            return r02.f34635a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        R0 r02 = this.f9405t;
        if (r02 != null) {
            return r02.f34636b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        R0 r02 = this.f9405t;
        if (r02 != null) {
            return r02.f34641g ? r02.f34636b : r02.f34635a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i7 = this.f9406u;
        return i7 != Integer.MIN_VALUE ? i7 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC3888m menuC3888m;
        ActionMenuView actionMenuView = this.f9388a;
        return (actionMenuView == null || (menuC3888m = actionMenuView.f9287p) == null || !menuC3888m.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f9407v, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f9406u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f9392e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f9392e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f9388a.getMenu();
    }

    public View getNavButtonView() {
        return this.f9391d;
    }

    public CharSequence getNavigationContentDescription() {
        C4000y c4000y = this.f9391d;
        if (c4000y != null) {
            return c4000y.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C4000y c4000y = this.f9391d;
        if (c4000y != null) {
            return c4000y.getDrawable();
        }
        return null;
    }

    public C3968i getOuterActionMenuPresenter() {
        return this.f9379L;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f9388a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.j;
    }

    public int getPopupTheme() {
        return this.k;
    }

    public CharSequence getSubtitle() {
        return this.f9410y;
    }

    public final TextView getSubtitleTextView() {
        return this.f9390c;
    }

    public CharSequence getTitle() {
        return this.f9409x;
    }

    public int getTitleMarginBottom() {
        return this.f9404s;
    }

    public int getTitleMarginEnd() {
        return this.f9402q;
    }

    public int getTitleMarginStart() {
        return this.f9401p;
    }

    public int getTitleMarginTop() {
        return this.f9403r;
    }

    public final TextView getTitleTextView() {
        return this.f9389b;
    }

    public InterfaceC3983p0 getWrapper() {
        if (this.f9378K == null) {
            this.f9378K = new n1(this, true);
        }
        return this.f9378K;
    }

    public final int j(int i7) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    public final int k(int i7, View view) {
        j1 j1Var = (j1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i7 > 0 ? (measuredHeight - i7) / 2 : 0;
        int i10 = j1Var.f34744a & 112;
        if (i10 != 16 && i10 != 48 && i10 != 80) {
            i10 = this.f9408w & 112;
        }
        if (i10 == 48) {
            return getPaddingTop() - i9;
        }
        if (i10 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) j1Var).bottomMargin) - i9;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i11 = ((ViewGroup.MarginLayoutParams) j1Var).topMargin;
        if (iMax < i11) {
            iMax = i11;
        } else {
            int i12 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i13 = ((ViewGroup.MarginLayoutParams) j1Var).bottomMargin;
            if (i12 < i13) {
                iMax = Math.max(0, iMax - (i13 - i12));
            }
        }
        return paddingTop + iMax;
    }

    public void n(int i7) {
        getMenuInflater().inflate(i7, getMenu());
    }

    public final void o() {
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.f9375G.f5550b.iterator();
        while (it2.hasNext()) {
            ((C0750a0) ((InterfaceC0585s) it2.next())).f9990a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        x();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f9387T);
        x();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f9371C = false;
        }
        if (!this.f9371C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f9371C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f9371C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x029b A[LOOP:0: B:106:0x0299->B:107:0x029b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b8 A[LOOP:1: B:109:0x02b6->B:110:0x02b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d6 A[LOOP:2: B:112:0x02d4->B:113:0x02d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0325 A[LOOP:3: B:121:0x0323->B:122:0x0325, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0222  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        int iL;
        int iMax;
        int iCombineMeasuredStates;
        int iL2;
        int iM;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = r1.a(this);
        int i10 = !zA ? 1 : 0;
        int i11 = 0;
        if (v(this.f9391d)) {
            u(this.f9391d, i7, 0, i9, this.f9400o);
            iL = l(this.f9391d) + this.f9391d.getMeasuredWidth();
            iMax = Math.max(0, m(this.f9391d) + this.f9391d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f9391d.getMeasuredState());
        } else {
            iL = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (v(this.f9395h)) {
            u(this.f9395h, i7, 0, i9, this.f9400o);
            iL = l(this.f9395h) + this.f9395h.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f9395h) + this.f9395h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f9395h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iL);
        int iMax4 = Math.max(0, currentContentInsetStart - iL);
        int[] iArr = this.f9374F;
        iArr[zA ? 1 : 0] = iMax4;
        if (v(this.f9388a)) {
            u(this.f9388a, i7, iMax3, i9, this.f9400o);
            iL2 = l(this.f9388a) + this.f9388a.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f9388a) + this.f9388a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f9388a.getMeasuredState());
        } else {
            iL2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iL2);
        iArr[i10] = Math.max(0, currentContentInsetEnd - iL2);
        if (v(this.f9396i)) {
            iMax5 += t(this.f9396i, i7, iMax5, i9, 0, iArr);
            iMax = Math.max(iMax, m(this.f9396i) + this.f9396i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f9396i.getMeasuredState());
        }
        if (v(this.f9392e)) {
            iMax5 += t(this.f9392e, i7, iMax5, i9, 0, iArr);
            iMax = Math.max(iMax, m(this.f9392e) + this.f9392e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f9392e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((j1) childAt.getLayoutParams()).f34745b == 0 && v(childAt)) {
                iMax5 += t(childAt, i7, iMax5, i9, 0, iArr);
                iMax = Math.max(iMax, m(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i13 = this.f9403r + this.f9404s;
        int i14 = this.f9401p + this.f9402q;
        if (v(this.f9389b)) {
            t(this.f9389b, i7, iMax5 + i14, i9, i13, iArr);
            int iL3 = l(this.f9389b) + this.f9389b.getMeasuredWidth();
            iM = m(this.f9389b) + this.f9389b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f9389b.getMeasuredState());
            iMax2 = iL3;
        } else {
            iM = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (v(this.f9390c)) {
            iMax2 = Math.max(iMax2, t(this.f9390c, i7, iMax5 + i14, i9, iM + i13, iArr));
            iM += m(this.f9390c) + this.f9390c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f9390c.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iM);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i7, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i9, iCombineMeasuredStates2 << 16);
        if (!this.f9383P) {
            i11 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            View childAt2 = getChildAt(i15);
            if (v(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i11 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof l1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l1 l1Var = (l1) parcelable;
        super.onRestoreInstanceState(l1Var.getSuperState());
        ActionMenuView actionMenuView = this.f9388a;
        MenuC3888m menuC3888m = actionMenuView != null ? actionMenuView.f9287p : null;
        int i7 = l1Var.f34763a;
        if (i7 != 0 && this.f9380M != null && menuC3888m != null && (menuItemFindItem = menuC3888m.findItem(i7)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (l1Var.f34764b) {
            p pVar = this.f9387T;
            removeCallbacks(pVar);
            post(pVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        d();
        R0 r02 = this.f9405t;
        boolean z3 = i7 == 1;
        if (z3 == r02.f34641g) {
            return;
        }
        r02.f34641g = z3;
        if (!r02.f34642h) {
            r02.f34635a = r02.f34639e;
            r02.f34636b = r02.f34640f;
            return;
        }
        if (z3) {
            int i9 = r02.f34638d;
            if (i9 == Integer.MIN_VALUE) {
                i9 = r02.f34639e;
            }
            r02.f34635a = i9;
            int i10 = r02.f34637c;
            if (i10 == Integer.MIN_VALUE) {
                i10 = r02.f34640f;
            }
            r02.f34636b = i10;
            return;
        }
        int i11 = r02.f34637c;
        if (i11 == Integer.MIN_VALUE) {
            i11 = r02.f34639e;
        }
        r02.f34635a = i11;
        int i12 = r02.f34638d;
        if (i12 == Integer.MIN_VALUE) {
            i12 = r02.f34640f;
        }
        r02.f34636b = i12;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C3890o c3890o;
        l1 l1Var = new l1(super.onSaveInstanceState());
        i1 i1Var = this.f9380M;
        if (i1Var != null && (c3890o = i1Var.f34742b) != null) {
            l1Var.f34763a = c3890o.f34395a;
        }
        l1Var.f34764b = q();
        return l1Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f9370B = false;
        }
        if (!this.f9370B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f9370B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f9370B = false;
        }
        return true;
    }

    public final boolean p(View view) {
        return view.getParent() == this || this.f9373E.contains(view);
    }

    public final boolean q() {
        C3968i c3968i;
        ActionMenuView actionMenuView = this.f9388a;
        return (actionMenuView == null || (c3968i = actionMenuView.f9291t) == null || !c3968i.k()) ? false : true;
    }

    public final int r(View view, int i7, int i9, int[] iArr) {
        j1 j1Var = (j1) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) j1Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i10) + i7;
        iArr[0] = Math.max(0, -i10);
        int iK = k(i9, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iK, iMax + measuredWidth, view.getMeasuredHeight() + iK);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) j1Var).rightMargin + iMax;
    }

    @Override // M.InterfaceC0576m
    public final void removeMenuProvider(InterfaceC0585s interfaceC0585s) {
        this.f9375G.b(interfaceC0585s);
    }

    public final int s(View view, int i7, int i9, int[] iArr) {
        j1 j1Var = (j1) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) j1Var).rightMargin - iArr[1];
        int iMax = i7 - Math.max(0, i10);
        iArr[1] = Math.max(0, -i10);
        int iK = k(i9, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iK, iMax, view.getMeasuredHeight() + iK);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) j1Var).leftMargin);
    }

    public void setBackInvokedCallbackEnabled(boolean z3) {
        if (this.f9386S != z3) {
            this.f9386S = z3;
            x();
        }
    }

    public void setCollapseContentDescription(int i7) {
        setCollapseContentDescription(i7 != 0 ? getContext().getText(i7) : null);
    }

    public void setCollapseIcon(int i7) {
        setCollapseIcon(AbstractC4550a.o(getContext(), i7));
    }

    public void setCollapsible(boolean z3) {
        this.f9383P = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i7) {
        if (i7 < 0) {
            i7 = Integer.MIN_VALUE;
        }
        if (i7 != this.f9407v) {
            this.f9407v = i7;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i7) {
        if (i7 < 0) {
            i7 = Integer.MIN_VALUE;
        }
        if (i7 != this.f9406u) {
            this.f9406u = i7;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i7) {
        setLogo(AbstractC4550a.o(getContext(), i7));
    }

    public void setLogoDescription(int i7) {
        setLogoDescription(getContext().getText(i7));
    }

    public void setNavigationContentDescription(int i7) {
        setNavigationContentDescription(i7 != 0 ? getContext().getText(i7) : null);
    }

    public void setNavigationIcon(int i7) {
        setNavigationIcon(AbstractC4550a.o(getContext(), i7));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f9391d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(k1 k1Var) {
        this.f9376I = k1Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f9388a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i7) {
        if (this.k != i7) {
            this.k = i7;
            if (i7 == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i7);
            }
        }
    }

    public void setSubtitle(int i7) {
        setSubtitle(getContext().getText(i7));
    }

    public void setSubtitleTextColor(int i7) {
        setSubtitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setTitle(int i7) {
        setTitle(getContext().getText(i7));
    }

    public void setTitleMarginBottom(int i7) {
        this.f9404s = i7;
        requestLayout();
    }

    public void setTitleMarginEnd(int i7) {
        this.f9402q = i7;
        requestLayout();
    }

    public void setTitleMarginStart(int i7) {
        this.f9401p = i7;
        requestLayout();
    }

    public void setTitleMarginTop(int i7) {
        this.f9403r = i7;
        requestLayout();
    }

    public void setTitleTextColor(int i7) {
        setTitleTextColor(ColorStateList.valueOf(i7));
    }

    public final int t(View view, int i7, int i9, int i10, int i11, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i12 = marginLayoutParams.leftMargin - iArr[0];
        int i13 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i13) + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        iArr[1] = Math.max(0, -i13);
        view.measure(ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + iMax + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void u(View view, int i7, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i11 >= 0) {
            if (mode != 0) {
                i11 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i11);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean v(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean w() {
        C3968i c3968i;
        ActionMenuView actionMenuView = this.f9388a;
        return (actionMenuView == null || (c3968i = actionMenuView.f9291t) == null || !c3968i.l()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() {
        /*
            r4 = this;
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L4f
            android.window.OnBackInvokedDispatcher r1 = n.h1.a(r4)
            n.i1 r2 = r4.f9380M
            if (r2 == 0) goto L23
            m.o r2 = r2.f34742b
            if (r2 == 0) goto L23
            if (r1 == 0) goto L23
            java.util.WeakHashMap r2 = M.AbstractC0561e0.f5514a
            boolean r2 = r4.isAttachedToWindow()
            if (r2 == 0) goto L23
            boolean r2 = r4.f9386S
            if (r2 == 0) goto L23
            r2 = 1
            goto L24
        L23:
            r2 = r0
        L24:
            if (r2 == 0) goto L41
            android.window.OnBackInvokedDispatcher r3 = r4.f9385R
            if (r3 != 0) goto L41
            android.window.OnBackInvokedCallback r2 = r4.f9384Q
            if (r2 != 0) goto L39
            n.g1 r2 = new n.g1
            r2.<init>(r4, r0)
            android.window.OnBackInvokedCallback r0 = n.h1.b(r2)
            r4.f9384Q = r0
        L39:
            android.window.OnBackInvokedCallback r0 = r4.f9384Q
            n.h1.c(r1, r0)
            r4.f9385R = r1
            goto L4f
        L41:
            if (r2 != 0) goto L4f
            android.window.OnBackInvokedDispatcher r0 = r4.f9385R
            if (r0 == 0) goto L4f
            android.window.OnBackInvokedCallback r1 = r4.f9384Q
            n.h1.d(r0, r1)
            r0 = 0
            r4.f9385R = r0
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.x():void");
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f9408w = 8388627;
        this.f9372D = new ArrayList();
        this.f9373E = new ArrayList();
        this.f9374F = new int[2];
        this.f9375G = new C0584q(new g1(this, 1));
        this.H = new ArrayList();
        this.f9377J = new Z6.a(this, 25);
        this.f9387T = new p(this, 26);
        Context context2 = getContext();
        int[] iArr = h.a.f32498x;
        f fVarZ = f.z(context2, attributeSet, iArr, R.attr.toolbarStyle);
        AbstractC0561e0.o(this, context, iArr, attributeSet, (TypedArray) fVarZ.f9077c, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        this.f9397l = typedArray.getResourceId(28, 0);
        this.f9398m = typedArray.getResourceId(19, 0);
        this.f9408w = typedArray.getInteger(0, 8388627);
        this.f9399n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f9404s = dimensionPixelOffset;
        this.f9403r = dimensionPixelOffset;
        this.f9402q = dimensionPixelOffset;
        this.f9401p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f9401p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f9402q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f9403r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f9404s = dimensionPixelOffset5;
        }
        this.f9400o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        R0 r02 = this.f9405t;
        r02.f34642h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            r02.f34639e = dimensionPixelSize;
            r02.f34635a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            r02.f34640f = dimensionPixelSize2;
            r02.f34636b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            r02.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f9406u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f9407v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f9393f = fVarZ.s(4);
        this.f9394g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableS = fVarZ.s(16);
        if (drawableS != null) {
            setNavigationIcon(drawableS);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableS2 = fVarZ.s(11);
        if (drawableS2 != null) {
            setLogo(drawableS2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(fVarZ.r(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(fVarZ.r(20));
        }
        if (typedArray.hasValue(14)) {
            n(typedArray.getResourceId(14, 0));
        }
        fVarZ.B();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        j1 j1Var = new j1(context, attributeSet);
        j1Var.f34744a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.a.f32478b);
        j1Var.f34744a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        j1Var.f34745b = 0;
        return j1Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C4000y c4000y = this.f9395h;
        if (c4000y != null) {
            c4000y.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f9395h.setImageDrawable(drawable);
        } else {
            C4000y c4000y = this.f9395h;
            if (c4000y != null) {
                c4000y.setImageDrawable(this.f9393f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f9392e == null) {
                this.f9392e = new AppCompatImageView(getContext());
            }
            if (!p(this.f9392e)) {
                b(this.f9392e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f9392e;
            if (appCompatImageView != null && p(appCompatImageView)) {
                removeView(this.f9392e);
                this.f9373E.remove(this.f9392e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f9392e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f9392e == null) {
            this.f9392e = new AppCompatImageView(getContext());
        }
        AppCompatImageView appCompatImageView = this.f9392e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        C4000y c4000y = this.f9391d;
        if (c4000y != null) {
            c4000y.setContentDescription(charSequence);
            o1.a(this.f9391d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!p(this.f9391d)) {
                b(this.f9391d, true);
            }
        } else {
            C4000y c4000y = this.f9391d;
            if (c4000y != null && p(c4000y)) {
                removeView(this.f9391d);
                this.f9373E.remove(this.f9391d);
            }
        }
        C4000y c4000y2 = this.f9391d;
        if (c4000y2 != null) {
            c4000y2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C3961e0 c3961e0 = this.f9390c;
            if (c3961e0 != null && p(c3961e0)) {
                removeView(this.f9390c);
                this.f9373E.remove(this.f9390c);
            }
        } else {
            if (this.f9390c == null) {
                Context context = getContext();
                C3961e0 c3961e02 = new C3961e0(context, null);
                this.f9390c = c3961e02;
                c3961e02.setSingleLine();
                this.f9390c.setEllipsize(TextUtils.TruncateAt.END);
                int i7 = this.f9398m;
                if (i7 != 0) {
                    this.f9390c.setTextAppearance(context, i7);
                }
                ColorStateList colorStateList = this.f9369A;
                if (colorStateList != null) {
                    this.f9390c.setTextColor(colorStateList);
                }
            }
            if (!p(this.f9390c)) {
                b(this.f9390c, true);
            }
        }
        C3961e0 c3961e03 = this.f9390c;
        if (c3961e03 != null) {
            c3961e03.setText(charSequence);
        }
        this.f9410y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f9369A = colorStateList;
        C3961e0 c3961e0 = this.f9390c;
        if (c3961e0 != null) {
            c3961e0.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C3961e0 c3961e0 = this.f9389b;
            if (c3961e0 != null && p(c3961e0)) {
                removeView(this.f9389b);
                this.f9373E.remove(this.f9389b);
            }
        } else {
            if (this.f9389b == null) {
                Context context = getContext();
                C3961e0 c3961e02 = new C3961e0(context, null);
                this.f9389b = c3961e02;
                c3961e02.setSingleLine();
                this.f9389b.setEllipsize(TextUtils.TruncateAt.END);
                int i7 = this.f9397l;
                if (i7 != 0) {
                    this.f9389b.setTextAppearance(context, i7);
                }
                ColorStateList colorStateList = this.f9411z;
                if (colorStateList != null) {
                    this.f9389b.setTextColor(colorStateList);
                }
            }
            if (!p(this.f9389b)) {
                b(this.f9389b, true);
            }
        }
        C3961e0 c3961e03 = this.f9389b;
        if (c3961e03 != null) {
            c3961e03.setText(charSequence);
        }
        this.f9409x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f9411z = colorStateList;
        C3961e0 c3961e0 = this.f9389b;
        if (c3961e0 != null) {
            c3961e0.setTextColor(colorStateList);
        }
    }
}
