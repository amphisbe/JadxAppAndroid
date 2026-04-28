package m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: m.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC3875F extends MenuC3888m implements SubMenu {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C3890o f34308A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final MenuC3888m f34309z;

    public SubMenuC3875F(Context context, MenuC3888m menuC3888m, C3890o c3890o) {
        super(context);
        this.f34309z = menuC3888m;
        this.f34308A = c3890o;
    }

    @Override // m.MenuC3888m
    public final boolean d(C3890o c3890o) {
        return this.f34309z.d(c3890o);
    }

    @Override // m.MenuC3888m
    public final boolean e(MenuC3888m menuC3888m, MenuItem menuItem) {
        return super.e(menuC3888m, menuItem) || this.f34309z.e(menuC3888m, menuItem);
    }

    @Override // m.MenuC3888m
    public final boolean f(C3890o c3890o) {
        return this.f34309z.f(c3890o);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f34308A;
    }

    @Override // m.MenuC3888m
    public final String j() {
        C3890o c3890o = this.f34308A;
        int i7 = c3890o != null ? c3890o.f34395a : 0;
        if (i7 == 0) {
            return null;
        }
        return AbstractC3879d.k(i7, "android:menu:actionviewstates:");
    }

    @Override // m.MenuC3888m
    public final MenuC3888m k() {
        return this.f34309z.k();
    }

    @Override // m.MenuC3888m
    public final boolean m() {
        return this.f34309z.m();
    }

    @Override // m.MenuC3888m
    public final boolean n() {
        return this.f34309z.n();
    }

    @Override // m.MenuC3888m
    public final boolean o() {
        return this.f34309z.o();
    }

    @Override // m.MenuC3888m, android.view.Menu
    public final void setGroupDividerEnabled(boolean z3) {
        this.f34309z.setGroupDividerEnabled(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f34308A.setIcon(drawable);
        return this;
    }

    @Override // m.MenuC3888m, android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f34309z.setQwertyMode(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i7) {
        u(0, null, i7, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i7) {
        u(i7, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i7) {
        this.f34308A.setIcon(i7);
        return this;
    }
}
