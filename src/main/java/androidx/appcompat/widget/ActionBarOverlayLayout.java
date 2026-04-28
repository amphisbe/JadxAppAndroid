package androidx.appcompat.widget;

import M.A0;
import M.AbstractC0561e0;
import M.B0;
import M.C0;
import M.C0591y;
import M.InterfaceC0588v;
import M.InterfaceC0589w;
import M.InterfaceC0590x;
import M.J0;
import M.L0;
import M.P;
import M.S;
import M.z0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.formal.shortsky.R;
import i.C3646H;
import java.util.WeakHashMap;
import l.l;
import m.InterfaceC3900y;
import m.MenuC3888m;
import n.C3958d;
import n.C3968i;
import n.InterfaceC3956c;
import n.InterfaceC3981o0;
import n.InterfaceC3983p0;
import n.RunnableC3954b;
import n.i1;
import n.n1;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC3981o0, InterfaceC0590x, InterfaceC0588v, InterfaceC0589w {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f9260B = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0591y f9261A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f9264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f9265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3983p0 f9266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f9267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9270i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f9273n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f9274o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f9275p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public L0 f9276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public L0 f9277r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public L0 f9278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public L0 f9279t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public InterfaceC3956c f9280u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f9281v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f9282w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final G5.a f9283x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RunnableC3954b f9284y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RunnableC3954b f9285z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9263b = 0;
        this.f9273n = new Rect();
        this.f9274o = new Rect();
        this.f9275p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        L0 l0 = L0.f5488b;
        this.f9276q = l0;
        this.f9277r = l0;
        this.f9278s = l0;
        this.f9279t = l0;
        this.f9283x = new G5.a(this, 10);
        this.f9284y = new RunnableC3954b(this, 0);
        this.f9285z = new RunnableC3954b(this, 1);
        i(context);
        this.f9261A = new C0591y();
    }

    public static boolean g(View view, Rect rect, boolean z3) {
        boolean z7;
        C3958d c3958d = (C3958d) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) c3958d).leftMargin;
        int i9 = rect.left;
        if (i7 != i9) {
            ((ViewGroup.MarginLayoutParams) c3958d).leftMargin = i9;
            z7 = true;
        } else {
            z7 = false;
        }
        int i10 = ((ViewGroup.MarginLayoutParams) c3958d).topMargin;
        int i11 = rect.top;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) c3958d).topMargin = i11;
            z7 = true;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) c3958d).rightMargin;
        int i13 = rect.right;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) c3958d).rightMargin = i13;
            z7 = true;
        }
        if (z3) {
            int i14 = ((ViewGroup.MarginLayoutParams) c3958d).bottomMargin;
            int i15 = rect.bottom;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) c3958d).bottomMargin = i15;
                return true;
            }
        }
        return z7;
    }

    @Override // M.InterfaceC0588v
    public final void a(int i7, View view) {
        if (i7 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // M.InterfaceC0588v
    public final void b(View view, View view2, int i7, int i9) {
        if (i9 == 0) {
            onNestedScrollAccepted(view, view2, i7);
        }
    }

    @Override // M.InterfaceC0588v
    public final void c(View view, int i7, int i9, int[] iArr, int i10) {
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3958d;
    }

    @Override // M.InterfaceC0589w
    public final void d(View view, int i7, int i9, int i10, int i11, int i12, int[] iArr) {
        e(view, i7, i9, i10, i11, i12);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f9267f == null || this.f9268g) {
            return;
        }
        if (this.f9265d.getVisibility() == 0) {
            translationY = (int) (this.f9265d.getTranslationY() + this.f9265d.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f9267f.setBounds(0, translationY, getWidth(), this.f9267f.getIntrinsicHeight() + translationY);
        this.f9267f.draw(canvas);
    }

    @Override // M.InterfaceC0588v
    public final void e(View view, int i7, int i9, int i10, int i11, int i12) {
        if (i12 == 0) {
            onNestedScroll(view, i7, i9, i10, i11);
        }
    }

    @Override // M.InterfaceC0588v
    public final boolean f(View view, View view2, int i7, int i9) {
        return i9 == 0 && onStartNestedScroll(view, view2, i7);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C3958d(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C3958d(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f9265d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0591y c0591y = this.f9261A;
        return c0591y.f5578b | c0591y.f5577a;
    }

    public CharSequence getTitle() {
        k();
        return ((n1) this.f9266e).f34780a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f9284y);
        removeCallbacks(this.f9285z);
        ViewPropertyAnimator viewPropertyAnimator = this.f9282w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f9260B);
        this.f9262a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f9267f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f9268g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f9281v = new OverScroller(context);
    }

    public final void j(int i7) {
        k();
        if (i7 == 2) {
            ((n1) this.f9266e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i7 == 5) {
            ((n1) this.f9266e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i7 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        InterfaceC3983p0 wrapper;
        if (this.f9264c == null) {
            this.f9264c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f9265d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC3983p0) {
                wrapper = (InterfaceC3983p0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f9266e = wrapper;
        }
    }

    public final void l(MenuC3888m menuC3888m, InterfaceC3900y interfaceC3900y) {
        k();
        n1 n1Var = (n1) this.f9266e;
        C3968i c3968i = n1Var.f34790m;
        Toolbar toolbar = n1Var.f34780a;
        if (c3968i == null) {
            n1Var.f34790m = new C3968i(toolbar.getContext());
        }
        C3968i c3968i2 = n1Var.f34790m;
        c3968i2.f34724e = interfaceC3900y;
        if (menuC3888m == null && toolbar.f9388a == null) {
            return;
        }
        toolbar.f();
        MenuC3888m menuC3888m2 = toolbar.f9388a.f9287p;
        if (menuC3888m2 == menuC3888m) {
            return;
        }
        if (menuC3888m2 != null) {
            menuC3888m2.r(toolbar.f9379L);
            menuC3888m2.r(toolbar.f9380M);
        }
        if (toolbar.f9380M == null) {
            toolbar.f9380M = new i1(toolbar);
        }
        c3968i2.f34734q = true;
        if (menuC3888m != null) {
            menuC3888m.b(c3968i2, toolbar.j);
            menuC3888m.b(toolbar.f9380M, toolbar.j);
        } else {
            c3968i2.c(toolbar.j, null);
            toolbar.f9380M.c(toolbar.j, null);
            c3968i2.e();
            toolbar.f9380M.e();
        }
        toolbar.f9388a.setPopupTheme(toolbar.k);
        toolbar.f9388a.setPresenter(c3968i2);
        toolbar.f9379L = c3968i2;
        toolbar.x();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        L0 l0H = L0.h(this, windowInsets);
        boolean zG = g(this.f9265d, new Rect(l0H.b(), l0H.d(), l0H.c(), l0H.a()), false);
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        Rect rect = this.f9273n;
        S.b(this, l0H, rect);
        int i7 = rect.left;
        int i9 = rect.top;
        int i10 = rect.right;
        int i11 = rect.bottom;
        J0 j02 = l0H.f5489a;
        L0 l0M = j02.m(i7, i9, i10, i11);
        this.f9276q = l0M;
        boolean z3 = true;
        if (!this.f9277r.equals(l0M)) {
            this.f9277r = this.f9276q;
            zG = true;
        }
        Rect rect2 = this.f9274o;
        if (rect2.equals(rect)) {
            z3 = zG;
        } else {
            rect2.set(rect);
        }
        if (z3) {
            requestLayout();
        }
        return j02.a().f5489a.c().f5489a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        P.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C3958d c3958d = (C3958d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = ((ViewGroup.MarginLayoutParams) c3958d).leftMargin + paddingLeft;
                int i14 = ((ViewGroup.MarginLayoutParams) c3958d).topMargin + paddingTop;
                childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.f9265d, i7, 0, i9, 0);
        C3958d c3958d = (C3958d) this.f9265d.getLayoutParams();
        int iMax = Math.max(0, this.f9265d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3958d).leftMargin + ((ViewGroup.MarginLayoutParams) c3958d).rightMargin);
        int iMax2 = Math.max(0, this.f9265d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3958d).topMargin + ((ViewGroup.MarginLayoutParams) c3958d).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f9265d.getMeasuredState());
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        boolean z3 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z3) {
            measuredHeight = this.f9262a;
            if (this.f9270i && this.f9265d.getTabContainer() != null) {
                measuredHeight += this.f9262a;
            }
        } else {
            measuredHeight = this.f9265d.getVisibility() != 8 ? this.f9265d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f9273n;
        Rect rect2 = this.f9275p;
        rect2.set(rect);
        L0 l0 = this.f9276q;
        this.f9278s = l0;
        if (this.f9269h || z3) {
            E.d dVarB = E.d.b(l0.b(), this.f9278s.d() + measuredHeight, this.f9278s.c(), this.f9278s.a());
            L0 l02 = this.f9278s;
            int i10 = Build.VERSION.SDK_INT;
            C0 b02 = i10 >= 30 ? new B0(l02) : i10 >= 29 ? new A0(l02) : new z0(l02);
            b02.g(dVarB);
            this.f9278s = b02.b();
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
            this.f9278s = l0.f5489a.m(0, measuredHeight, 0, 0);
        }
        g(this.f9264c, rect2, true);
        if (!this.f9279t.equals(this.f9278s)) {
            L0 l03 = this.f9278s;
            this.f9279t = l03;
            AbstractC0561e0.b(this.f9264c, l03);
        }
        measureChildWithMargins(this.f9264c, i7, 0, i9, 0);
        C3958d c3958d2 = (C3958d) this.f9264c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f9264c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3958d2).leftMargin + ((ViewGroup.MarginLayoutParams) c3958d2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f9264c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3958d2).topMargin + ((ViewGroup.MarginLayoutParams) c3958d2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f9264c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i7, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i9, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f5, float f10, boolean z3) {
        if (!this.j || !z3) {
            return false;
        }
        this.f9281v.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f9281v.getFinalY() > this.f9265d.getHeight()) {
            h();
            this.f9285z.run();
        } else {
            h();
            this.f9284y.run();
        }
        this.k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f5, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i9, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i9, int i10, int i11) {
        int i12 = this.f9271l + i9;
        this.f9271l = i12;
        setActionBarHideOffset(i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        C3646H c3646h;
        l lVar;
        this.f9261A.f5577a = i7;
        this.f9271l = getActionBarHideOffset();
        h();
        InterfaceC3956c interfaceC3956c = this.f9280u;
        if (interfaceC3956c == null || (lVar = (c3646h = (C3646H) interfaceC3956c).f32996t) == null) {
            return;
        }
        lVar.a();
        c3646h.f32996t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        if ((i7 & 2) == 0 || this.f9265d.getVisibility() != 0) {
            return false;
        }
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.j || this.k) {
            return;
        }
        if (this.f9271l <= this.f9265d.getHeight()) {
            h();
            postDelayed(this.f9284y, 600L);
        } else {
            h();
            postDelayed(this.f9285z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i7) {
        super.onWindowSystemUiVisibilityChanged(i7);
        k();
        int i9 = this.f9272m ^ i7;
        this.f9272m = i7;
        boolean z3 = (i7 & 4) == 0;
        boolean z7 = (i7 & 256) != 0;
        InterfaceC3956c interfaceC3956c = this.f9280u;
        if (interfaceC3956c != null) {
            C3646H c3646h = (C3646H) interfaceC3956c;
            c3646h.f32992p = !z7;
            if (z3 || !z7) {
                if (c3646h.f32993q) {
                    c3646h.f32993q = false;
                    c3646h.t(true);
                }
            } else if (!c3646h.f32993q) {
                c3646h.f32993q = true;
                c3646h.t(true);
            }
        }
        if ((i9 & 256) == 0 || this.f9280u == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        P.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        this.f9263b = i7;
        InterfaceC3956c interfaceC3956c = this.f9280u;
        if (interfaceC3956c != null) {
            ((C3646H) interfaceC3956c).f32991o = i7;
        }
    }

    public void setActionBarHideOffset(int i7) {
        h();
        this.f9265d.setTranslationY(-Math.max(0, Math.min(i7, this.f9265d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC3956c interfaceC3956c) {
        this.f9280u = interfaceC3956c;
        if (getWindowToken() != null) {
            ((C3646H) this.f9280u).f32991o = this.f9263b;
            int i7 = this.f9272m;
            if (i7 != 0) {
                onWindowSystemUiVisibilityChanged(i7);
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                P.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f9270i = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.j) {
            this.j = z3;
            if (z3) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i7) {
        k();
        n1 n1Var = (n1) this.f9266e;
        n1Var.f34783d = i7 != 0 ? AbstractC4550a.o(n1Var.f34780a.getContext(), i7) : null;
        n1Var.c();
    }

    public void setLogo(int i7) {
        k();
        n1 n1Var = (n1) this.f9266e;
        n1Var.f34784e = i7 != 0 ? AbstractC4550a.o(n1Var.f34780a.getContext(), i7) : null;
        n1Var.c();
    }

    public void setOverlayMode(boolean z3) {
        this.f9269h = z3;
        this.f9268g = z3 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i7) {
    }

    @Override // n.InterfaceC3981o0
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((n1) this.f9266e).k = callback;
    }

    @Override // n.InterfaceC3981o0
    public void setWindowTitle(CharSequence charSequence) {
        k();
        n1 n1Var = (n1) this.f9266e;
        if (n1Var.f34786g) {
            return;
        }
        n1Var.f34787h = charSequence;
        if ((n1Var.f34781b & 8) != 0) {
            Toolbar toolbar = n1Var.f34780a;
            toolbar.setTitle(charSequence);
            if (n1Var.f34786g) {
                AbstractC0561e0.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C3958d(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        n1 n1Var = (n1) this.f9266e;
        n1Var.f34783d = drawable;
        n1Var.c();
    }
}
