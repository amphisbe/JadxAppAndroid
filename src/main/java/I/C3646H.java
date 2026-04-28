package i;

import M.AbstractC0561e0;
import M.C0581o0;
import M.P;
import M.S;
import Za.J;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import d4.C3303a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.AbstractC3833b;
import l.InterfaceC3832a;
import m.C3890o;
import m.MenuC3888m;
import n.InterfaceC3956c;
import n.InterfaceC3983p0;
import n.i1;
import n.n1;

/* JADX INFO: renamed from: i.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3646H extends AbstractC3647a implements InterfaceC3956c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f32979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f32980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Activity f32981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarOverlayLayout f32982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActionBarContainer f32983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC3983p0 f32984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActionBarContextView f32985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f32986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f32987i;
    public C3645G j;
    public C3645G k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public J f32988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f32990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f32992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f32993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f32995s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public l.l f32996t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f32997u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f32998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C3644F f32999w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C3644F f33000x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C3303a f33001y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f32978z = new AccelerateInterpolator();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final DecelerateInterpolator f32977A = new DecelerateInterpolator();

    public C3646H(Activity activity, boolean z3) {
        new ArrayList();
        this.f32990n = new ArrayList();
        this.f32991o = 0;
        this.f32992p = true;
        this.f32995s = true;
        this.f32999w = new C3644F(this, 0);
        this.f33000x = new C3644F(this, 1);
        this.f33001y = new C3303a(this, 9);
        this.f32981c = activity;
        View decorView = activity.getWindow().getDecorView();
        r(decorView);
        if (z3) {
            return;
        }
        this.f32986h = decorView.findViewById(R.id.content);
    }

    @Override // i.AbstractC3647a
    public final boolean b() {
        i1 i1Var;
        InterfaceC3983p0 interfaceC3983p0 = this.f32984f;
        if (interfaceC3983p0 == null || (i1Var = ((n1) interfaceC3983p0).f34780a.f9380M) == null || i1Var.f34742b == null) {
            return false;
        }
        i1 i1Var2 = ((n1) interfaceC3983p0).f34780a.f9380M;
        C3890o c3890o = i1Var2 == null ? null : i1Var2.f34742b;
        if (c3890o == null) {
            return true;
        }
        c3890o.collapseActionView();
        return true;
    }

    @Override // i.AbstractC3647a
    public final void c(boolean z3) {
        if (z3 == this.f32989m) {
            return;
        }
        this.f32989m = z3;
        ArrayList arrayList = this.f32990n;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // i.AbstractC3647a
    public final int d() {
        return ((n1) this.f32984f).f34781b;
    }

    @Override // i.AbstractC3647a
    public final Context e() {
        if (this.f32980b == null) {
            TypedValue typedValue = new TypedValue();
            this.f32979a.getTheme().resolveAttribute(com.formal.shortsky.R.attr.actionBarWidgetTheme, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                this.f32980b = new ContextThemeWrapper(this.f32979a, i7);
            } else {
                this.f32980b = this.f32979a;
            }
        }
        return this.f32980b;
    }

    @Override // i.AbstractC3647a
    public final void g() {
        s(this.f32979a.getResources().getBoolean(com.formal.shortsky.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // i.AbstractC3647a
    public final boolean i(int i7, KeyEvent keyEvent) {
        MenuC3888m menuC3888m;
        C3645G c3645g = this.j;
        if (c3645g == null || (menuC3888m = c3645g.f32973d) == null) {
            return false;
        }
        menuC3888m.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuC3888m.performShortcut(i7, keyEvent, 0);
    }

    @Override // i.AbstractC3647a
    public final void l(boolean z3) {
        if (this.f32987i) {
            return;
        }
        m(z3);
    }

    @Override // i.AbstractC3647a
    public final void m(boolean z3) {
        int i7 = z3 ? 4 : 0;
        n1 n1Var = (n1) this.f32984f;
        int i9 = n1Var.f34781b;
        this.f32987i = true;
        n1Var.a((i7 & 4) | (i9 & (-5)));
    }

    @Override // i.AbstractC3647a
    public final void n(boolean z3) {
        l.l lVar;
        this.f32997u = z3;
        if (z3 || (lVar = this.f32996t) == null) {
            return;
        }
        lVar.a();
    }

    @Override // i.AbstractC3647a
    public final void o(CharSequence charSequence) {
        n1 n1Var = (n1) this.f32984f;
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

    @Override // i.AbstractC3647a
    public final AbstractC3833b p(J j) {
        C3645G c3645g = this.j;
        if (c3645g != null) {
            c3645g.a();
        }
        this.f32982d.setHideOnContentScrollEnabled(false);
        this.f32985g.e();
        C3645G c3645g2 = new C3645G(this, this.f32985g.getContext(), j);
        MenuC3888m menuC3888m = c3645g2.f32973d;
        menuC3888m.w();
        try {
            if (!((InterfaceC3832a) c3645g2.f32974e.f8936b).l(c3645g2, menuC3888m)) {
                return null;
            }
            this.j = c3645g2;
            c3645g2.h();
            this.f32985g.c(c3645g2);
            q(true);
            return c3645g2;
        } finally {
            menuC3888m.v();
        }
    }

    public final void q(boolean z3) {
        C0581o0 c0581o0I;
        C0581o0 c0581o0I2;
        if (z3) {
            if (!this.f32994r) {
                this.f32994r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f32982d;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                t(false);
            }
        } else if (this.f32994r) {
            this.f32994r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f32982d;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            t(false);
        }
        ActionBarContainer actionBarContainer = this.f32983e;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        if (!actionBarContainer.isLaidOut()) {
            if (z3) {
                ((n1) this.f32984f).f34780a.setVisibility(4);
                this.f32985g.setVisibility(0);
                return;
            } else {
                ((n1) this.f32984f).f34780a.setVisibility(0);
                this.f32985g.setVisibility(8);
                return;
            }
        }
        if (z3) {
            n1 n1Var = (n1) this.f32984f;
            c0581o0I = AbstractC0561e0.a(n1Var.f34780a);
            c0581o0I.a(0.0f);
            c0581o0I.c(100L);
            c0581o0I.d(new l.k(n1Var, 4));
            c0581o0I2 = this.f32985g.i(0, 200L);
        } else {
            n1 n1Var2 = (n1) this.f32984f;
            C0581o0 c0581o0A = AbstractC0561e0.a(n1Var2.f34780a);
            c0581o0A.a(1.0f);
            c0581o0A.c(200L);
            c0581o0A.d(new l.k(n1Var2, 0));
            c0581o0I = this.f32985g.i(8, 100L);
            c0581o0I2 = c0581o0A;
        }
        l.l lVar = new l.l();
        ArrayList arrayList = lVar.f34100a;
        arrayList.add(c0581o0I);
        View view = (View) c0581o0I.f5546a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) c0581o0I2.f5546a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(c0581o0I2);
        lVar.b();
    }

    public final void r(View view) {
        InterfaceC3983p0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.formal.shortsky.R.id.decor_content_parent);
        this.f32982d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.formal.shortsky.R.id.action_bar);
        if (callbackFindViewById instanceof InterfaceC3983p0) {
            wrapper = (InterfaceC3983p0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f32984f = wrapper;
        this.f32985g = (ActionBarContextView) view.findViewById(com.formal.shortsky.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.formal.shortsky.R.id.action_bar_container);
        this.f32983e = actionBarContainer;
        InterfaceC3983p0 interfaceC3983p0 = this.f32984f;
        if (interfaceC3983p0 == null || this.f32985g == null || actionBarContainer == null) {
            throw new IllegalStateException(C3646H.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((n1) interfaceC3983p0).f34780a.getContext();
        this.f32979a = context;
        if ((((n1) this.f32984f).f34781b & 4) != 0) {
            this.f32987i = true;
        }
        int i7 = context.getApplicationInfo().targetSdkVersion;
        this.f32984f.getClass();
        s(context.getResources().getBoolean(com.formal.shortsky.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f32979a.obtainStyledAttributes(null, h.a.f32477a, com.formal.shortsky.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f32982d;
            if (!actionBarOverlayLayout2.f9269h) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f32998v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f32983e;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            S.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void s(boolean z3) {
        if (z3) {
            this.f32983e.setTabContainer(null);
            ((n1) this.f32984f).getClass();
        } else {
            ((n1) this.f32984f).getClass();
            this.f32983e.setTabContainer(null);
        }
        this.f32984f.getClass();
        ((n1) this.f32984f).f34780a.setCollapsible(false);
        this.f32982d.setHasNonEmbeddedTabs(false);
    }

    public final void t(boolean z3) {
        int i7 = 1;
        boolean z7 = this.f32994r || !this.f32993q;
        View view = this.f32986h;
        C3303a c3303a = this.f33001y;
        if (!z7) {
            if (this.f32995s) {
                this.f32995s = false;
                l.l lVar = this.f32996t;
                if (lVar != null) {
                    lVar.a();
                }
                int i9 = this.f32991o;
                C3644F c3644f = this.f32999w;
                if (i9 != 0 || (!this.f32997u && !z3)) {
                    c3644f.c();
                    return;
                }
                this.f32983e.setAlpha(1.0f);
                this.f32983e.setTransitioning(true);
                l.l lVar2 = new l.l();
                float f5 = -this.f32983e.getHeight();
                if (z3) {
                    this.f32983e.getLocationInWindow(new int[]{0, 0});
                    f5 -= r12[1];
                }
                C0581o0 c0581o0A = AbstractC0561e0.a(this.f32983e);
                c0581o0A.e(f5);
                View view2 = (View) c0581o0A.f5546a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(c3303a != null ? new E5.b(i7, c3303a, view2) : null);
                }
                boolean z10 = lVar2.f34104e;
                ArrayList arrayList = lVar2.f34100a;
                if (!z10) {
                    arrayList.add(c0581o0A);
                }
                if (this.f32992p && view != null) {
                    C0581o0 c0581o0A2 = AbstractC0561e0.a(view);
                    c0581o0A2.e(f5);
                    if (!lVar2.f34104e) {
                        arrayList.add(c0581o0A2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f32978z;
                boolean z11 = lVar2.f34104e;
                if (!z11) {
                    lVar2.f34102c = accelerateInterpolator;
                }
                if (!z11) {
                    lVar2.f34101b = 250L;
                }
                if (!z11) {
                    lVar2.f34103d = c3644f;
                }
                this.f32996t = lVar2;
                lVar2.b();
                return;
            }
            return;
        }
        if (this.f32995s) {
            return;
        }
        this.f32995s = true;
        l.l lVar3 = this.f32996t;
        if (lVar3 != null) {
            lVar3.a();
        }
        this.f32983e.setVisibility(0);
        int i10 = this.f32991o;
        C3644F c3644f2 = this.f33000x;
        if (i10 == 0 && (this.f32997u || z3)) {
            this.f32983e.setTranslationY(0.0f);
            float f10 = -this.f32983e.getHeight();
            if (z3) {
                this.f32983e.getLocationInWindow(new int[]{0, 0});
                f10 -= r12[1];
            }
            this.f32983e.setTranslationY(f10);
            l.l lVar4 = new l.l();
            C0581o0 c0581o0A3 = AbstractC0561e0.a(this.f32983e);
            c0581o0A3.e(0.0f);
            View view3 = (View) c0581o0A3.f5546a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(c3303a != null ? new E5.b(i7, c3303a, view3) : null);
            }
            boolean z12 = lVar4.f34104e;
            ArrayList arrayList2 = lVar4.f34100a;
            if (!z12) {
                arrayList2.add(c0581o0A3);
            }
            if (this.f32992p && view != null) {
                view.setTranslationY(f10);
                C0581o0 c0581o0A4 = AbstractC0561e0.a(view);
                c0581o0A4.e(0.0f);
                if (!lVar4.f34104e) {
                    arrayList2.add(c0581o0A4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f32977A;
            boolean z13 = lVar4.f34104e;
            if (!z13) {
                lVar4.f34102c = decelerateInterpolator;
            }
            if (!z13) {
                lVar4.f34101b = 250L;
            }
            if (!z13) {
                lVar4.f34103d = c3644f2;
            }
            this.f32996t = lVar4;
            lVar4.b();
        } else {
            this.f32983e.setAlpha(1.0f);
            this.f32983e.setTranslationY(0.0f);
            if (this.f32992p && view != null) {
                view.setTranslationY(0.0f);
            }
            c3644f2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f32982d;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            P.c(actionBarOverlayLayout);
        }
    }

    public C3646H(Dialog dialog) {
        new ArrayList();
        this.f32990n = new ArrayList();
        this.f32991o = 0;
        this.f32992p = true;
        this.f32995s = true;
        this.f32999w = new C3644F(this, 0);
        this.f33000x = new C3644F(this, 1);
        this.f33001y = new C3303a(this, 9);
        r(dialog.getWindow().getDecorView());
    }
}
