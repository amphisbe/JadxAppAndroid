package m;

import android.view.MenuItem;

/* JADX INFO: renamed from: m.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOnMenuItemClickListenerC3894s implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f34426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItemC3895t f34427b;

    public MenuItemOnMenuItemClickListenerC3894s(MenuItemC3895t menuItemC3895t, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f34427b = menuItemC3895t;
        this.f34426a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f34426a.onMenuItemClick(this.f34427b.g(menuItem));
    }
}
