package m;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.formal.shortsky.R;
import java.util.WeakHashMap;
import n.C3997w0;
import n.N0;

/* JADX INFO: renamed from: m.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC3874E extends AbstractC3896u implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuC3888m f34292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3885j f34293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N0 f34297h;
    public C3897v k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f34299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f34300m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public InterfaceC3900y f34301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f34302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34304q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34305r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f34307t;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC3880e f34298i = new ViewTreeObserverOnGlobalLayoutListenerC3880e(this, 1);
    public final d6.l j = new d6.l(this, 2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34306s = 0;

    public ViewOnKeyListenerC3874E(int i7, Context context, View view, MenuC3888m menuC3888m, boolean z3) {
        this.f34291b = context;
        this.f34292c = menuC3888m;
        this.f34294e = z3;
        this.f34293d = new C3885j(menuC3888m, LayoutInflater.from(context), z3, R.layout.abc_popup_menu_item_layout);
        this.f34296g = i7;
        Resources resources = context.getResources();
        this.f34295f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f34299l = view;
        this.f34297h = new N0(context, null, i7);
        menuC3888m.b(this, context);
    }

    @Override // m.InterfaceC3901z
    public final void a(MenuC3888m menuC3888m, boolean z3) {
        if (menuC3888m != this.f34292c) {
            return;
        }
        dismiss();
        InterfaceC3900y interfaceC3900y = this.f34301n;
        if (interfaceC3900y != null) {
            interfaceC3900y.a(menuC3888m, z3);
        }
    }

    @Override // m.InterfaceC3873D
    public final boolean b() {
        return !this.f34303p && this.f34297h.f34606z.isShowing();
    }

    @Override // m.InterfaceC3901z
    public final void d(InterfaceC3900y interfaceC3900y) {
        this.f34301n = interfaceC3900y;
    }

    @Override // m.InterfaceC3873D
    public final void dismiss() {
        if (b()) {
            this.f34297h.dismiss();
        }
    }

    @Override // m.InterfaceC3901z
    public final void e() {
        this.f34304q = false;
        C3885j c3885j = this.f34293d;
        if (c3885j != null) {
            c3885j.notifyDataSetChanged();
        }
    }

    @Override // m.InterfaceC3901z
    public final boolean h() {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean i(SubMenuC3875F subMenuC3875F) {
        if (subMenuC3875F.hasVisibleItems()) {
            View view = this.f34300m;
            C3899x c3899x = new C3899x(this.f34296g, this.f34291b, view, subMenuC3875F, this.f34294e);
            InterfaceC3900y interfaceC3900y = this.f34301n;
            c3899x.f34439h = interfaceC3900y;
            AbstractC3896u abstractC3896u = c3899x.f34440i;
            if (abstractC3896u != null) {
                abstractC3896u.d(interfaceC3900y);
            }
            boolean zT = AbstractC3896u.t(subMenuC3875F);
            c3899x.f34438g = zT;
            AbstractC3896u abstractC3896u2 = c3899x.f34440i;
            if (abstractC3896u2 != null) {
                abstractC3896u2.n(zT);
            }
            c3899x.j = this.k;
            this.k = null;
            this.f34292c.c(false);
            N0 n02 = this.f34297h;
            int width = n02.f34588f;
            int iK = n02.k();
            int i7 = this.f34306s;
            View view2 = this.f34299l;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            if ((Gravity.getAbsoluteGravity(i7, view2.getLayoutDirection()) & 7) == 5) {
                width += this.f34299l.getWidth();
            }
            if (!c3899x.b()) {
                if (c3899x.f34436e != null) {
                    c3899x.d(width, iK, true, true);
                }
            }
            InterfaceC3900y interfaceC3900y2 = this.f34301n;
            if (interfaceC3900y2 != null) {
                interfaceC3900y2.g(subMenuC3875F);
            }
            return true;
        }
        return false;
    }

    @Override // m.AbstractC3896u
    public final void j(MenuC3888m menuC3888m) {
    }

    @Override // m.AbstractC3896u
    public final void l(View view) {
        this.f34299l = view;
    }

    @Override // m.InterfaceC3873D
    public final C3997w0 m() {
        return this.f34297h.f34585c;
    }

    @Override // m.AbstractC3896u
    public final void n(boolean z3) {
        this.f34293d.f34362c = z3;
    }

    @Override // m.AbstractC3896u
    public final void o(int i7) {
        this.f34306s = i7;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f34303p = true;
        this.f34292c.c(true);
        ViewTreeObserver viewTreeObserver = this.f34302o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f34302o = this.f34300m.getViewTreeObserver();
            }
            this.f34302o.removeGlobalOnLayoutListener(this.f34298i);
            this.f34302o = null;
        }
        this.f34300m.removeOnAttachStateChangeListener(this.j);
        C3897v c3897v = this.k;
        if (c3897v != null) {
            c3897v.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i7 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // m.AbstractC3896u
    public final void p(int i7) {
        this.f34297h.f34588f = i7;
    }

    @Override // m.AbstractC3896u
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.k = (C3897v) onDismissListener;
    }

    @Override // m.AbstractC3896u
    public final void r(boolean z3) {
        this.f34307t = z3;
    }

    @Override // m.AbstractC3896u
    public final void s(int i7) {
        this.f34297h.h(i7);
    }

    @Override // m.InterfaceC3873D
    public final void show() {
        View view;
        if (b()) {
            return;
        }
        if (this.f34303p || (view = this.f34299l) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f34300m = view;
        N0 n02 = this.f34297h;
        n02.f34606z.setOnDismissListener(this);
        n02.f34596p = this;
        n02.f34605y = true;
        n02.f34606z.setFocusable(true);
        View view2 = this.f34300m;
        boolean z3 = this.f34302o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f34302o = viewTreeObserver;
        if (z3) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f34298i);
        }
        view2.addOnAttachStateChangeListener(this.j);
        n02.f34595o = view2;
        n02.f34592l = this.f34306s;
        boolean z7 = this.f34304q;
        Context context = this.f34291b;
        C3885j c3885j = this.f34293d;
        if (!z7) {
            this.f34305r = AbstractC3896u.k(c3885j, context, this.f34295f);
            this.f34304q = true;
        }
        n02.p(this.f34305r);
        n02.f34606z.setInputMethodMode(2);
        Rect rect = this.f34430a;
        n02.f34604x = rect != null ? new Rect(rect) : null;
        n02.show();
        C3997w0 c3997w0 = n02.f34585c;
        c3997w0.setOnKeyListener(this);
        if (this.f34307t) {
            MenuC3888m menuC3888m = this.f34292c;
            if (menuC3888m.f34377m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c3997w0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC3888m.f34377m);
                }
                frameLayout.setEnabled(false);
                c3997w0.addHeaderView(frameLayout, null, false);
            }
        }
        n02.l(c3885j);
        n02.show();
    }
}
