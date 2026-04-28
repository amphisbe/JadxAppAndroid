package i;

import Za.J;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import l.AbstractC3833b;
import l.InterfaceC3832a;
import m.InterfaceC3886k;
import m.MenuC3888m;
import n.C3968i;

/* JADX INFO: renamed from: i.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3645G extends AbstractC3833b implements InterfaceC3886k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MenuC3888m f32973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J f32974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f32975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3646H f32976g;

    public C3645G(C3646H c3646h, Context context, J j) {
        this.f32976g = c3646h;
        this.f32972c = context;
        this.f32974e = j;
        MenuC3888m menuC3888m = new MenuC3888m(context);
        menuC3888m.f34376l = 1;
        this.f32973d = menuC3888m;
        menuC3888m.f34371e = this;
    }

    @Override // l.AbstractC3833b
    public final void a() {
        C3646H c3646h = this.f32976g;
        if (c3646h.j != this) {
            return;
        }
        if (c3646h.f32993q) {
            c3646h.k = this;
            c3646h.f32988l = this.f32974e;
        } else {
            this.f32974e.n(this);
        }
        this.f32974e = null;
        c3646h.q(false);
        ActionBarContextView actionBarContextView = c3646h.f32985g;
        if (actionBarContextView.k == null) {
            actionBarContextView.e();
        }
        c3646h.f32982d.setHideOnContentScrollEnabled(c3646h.f32998v);
        c3646h.j = null;
    }

    @Override // l.AbstractC3833b
    public final View b() {
        WeakReference weakReference = this.f32975f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // l.AbstractC3833b
    public final MenuC3888m c() {
        return this.f32973d;
    }

    @Override // l.AbstractC3833b
    public final MenuInflater d() {
        return new l.j(this.f32972c);
    }

    @Override // m.InterfaceC3886k
    public final void e(MenuC3888m menuC3888m) {
        if (this.f32974e == null) {
            return;
        }
        h();
        C3968i c3968i = this.f32976g.f32985g.f9245d;
        if (c3968i != null) {
            c3968i.l();
        }
    }

    @Override // l.AbstractC3833b
    public final CharSequence f() {
        return this.f32976g.f32985g.getSubtitle();
    }

    @Override // l.AbstractC3833b
    public final CharSequence g() {
        return this.f32976g.f32985g.getTitle();
    }

    @Override // l.AbstractC3833b
    public final void h() {
        if (this.f32976g.j != this) {
            return;
        }
        MenuC3888m menuC3888m = this.f32973d;
        menuC3888m.w();
        try {
            this.f32974e.h(this, menuC3888m);
        } finally {
            menuC3888m.v();
        }
    }

    @Override // l.AbstractC3833b
    public final boolean i() {
        return this.f32976g.f32985g.f9258s;
    }

    @Override // l.AbstractC3833b
    public final void j(View view) {
        this.f32976g.f32985g.setCustomView(view);
        this.f32975f = new WeakReference(view);
    }

    @Override // l.AbstractC3833b
    public final void k(int i7) {
        l(this.f32976g.f32979a.getResources().getString(i7));
    }

    @Override // l.AbstractC3833b
    public final void l(CharSequence charSequence) {
        this.f32976g.f32985g.setSubtitle(charSequence);
    }

    @Override // l.AbstractC3833b
    public final void m(int i7) {
        n(this.f32976g.f32979a.getResources().getString(i7));
    }

    @Override // l.AbstractC3833b
    public final void n(CharSequence charSequence) {
        this.f32976g.f32985g.setTitle(charSequence);
    }

    @Override // l.AbstractC3833b
    public final void o(boolean z3) {
        this.f34043b = z3;
        this.f32976g.f32985g.setTitleOptional(z3);
    }

    @Override // m.InterfaceC3886k
    public final boolean x(MenuC3888m menuC3888m, MenuItem menuItem) {
        J j = this.f32974e;
        if (j != null) {
            return ((InterfaceC3832a) j.f8936b).g(this, menuItem);
        }
        return false;
    }
}
