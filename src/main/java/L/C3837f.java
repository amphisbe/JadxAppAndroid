package l;

import Za.J;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import m.InterfaceC3886k;
import m.MenuC3888m;
import n.C3968i;

/* JADX INFO: renamed from: l.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3837f extends AbstractC3833b implements InterfaceC3886k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f34050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContextView f34051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J f34052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f34053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MenuC3888m f34055h;

    @Override // l.AbstractC3833b
    public final void a() {
        if (this.f34054g) {
            return;
        }
        this.f34054g = true;
        this.f34052e.n(this);
    }

    @Override // l.AbstractC3833b
    public final View b() {
        WeakReference weakReference = this.f34053f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // l.AbstractC3833b
    public final MenuC3888m c() {
        return this.f34055h;
    }

    @Override // l.AbstractC3833b
    public final MenuInflater d() {
        return new j(this.f34051d.getContext());
    }

    @Override // m.InterfaceC3886k
    public final void e(MenuC3888m menuC3888m) {
        h();
        C3968i c3968i = this.f34051d.f9245d;
        if (c3968i != null) {
            c3968i.l();
        }
    }

    @Override // l.AbstractC3833b
    public final CharSequence f() {
        return this.f34051d.getSubtitle();
    }

    @Override // l.AbstractC3833b
    public final CharSequence g() {
        return this.f34051d.getTitle();
    }

    @Override // l.AbstractC3833b
    public final void h() {
        this.f34052e.h(this, this.f34055h);
    }

    @Override // l.AbstractC3833b
    public final boolean i() {
        return this.f34051d.f9258s;
    }

    @Override // l.AbstractC3833b
    public final void j(View view) {
        this.f34051d.setCustomView(view);
        this.f34053f = view != null ? new WeakReference(view) : null;
    }

    @Override // l.AbstractC3833b
    public final void k(int i7) {
        l(this.f34050c.getString(i7));
    }

    @Override // l.AbstractC3833b
    public final void l(CharSequence charSequence) {
        this.f34051d.setSubtitle(charSequence);
    }

    @Override // l.AbstractC3833b
    public final void m(int i7) {
        n(this.f34050c.getString(i7));
    }

    @Override // l.AbstractC3833b
    public final void n(CharSequence charSequence) {
        this.f34051d.setTitle(charSequence);
    }

    @Override // l.AbstractC3833b
    public final void o(boolean z3) {
        this.f34043b = z3;
        this.f34051d.setTitleOptional(z3);
    }

    @Override // m.InterfaceC3886k
    public final boolean x(MenuC3888m menuC3888m, MenuItem menuItem) {
        return ((InterfaceC3832a) this.f34052e.f8936b).g(this, menuItem);
    }
}
