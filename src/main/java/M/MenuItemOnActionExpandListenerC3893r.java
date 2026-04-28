package m;

import android.view.MenuItem;

/* JADX INFO: renamed from: m.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOnActionExpandListenerC3893r implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f34424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItemC3895t f34425b;

    public MenuItemOnActionExpandListenerC3893r(MenuItemC3895t menuItemC3895t, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f34425b = menuItemC3895t;
        this.f34424a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f34424a.onMenuItemActionCollapse(this.f34425b.g(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f34424a.onMenuItemActionExpand(this.f34425b.g(menuItem));
    }
}
