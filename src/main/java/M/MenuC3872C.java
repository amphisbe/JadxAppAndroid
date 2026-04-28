package m;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: renamed from: m.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MenuC3872C extends I2.b implements Menu {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuC3888m f34290c;

    public MenuC3872C(Context context, MenuC3888m menuC3888m) {
        super(context);
        if (menuC3888m == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f34290c = menuC3888m;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return g(this.f34290c.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i7, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f34290c.addIntentOptions(i7, i9, i10, componentName, intentArr, intent, i11, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i12 = 0; i12 < length; i12++) {
                menuItemArr[i12] = g(menuItemArr2[i12]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f34290c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        r.k kVar = (r.k) this.f3897b;
        if (kVar != null) {
            kVar.clear();
        }
        this.f34290c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f34290c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i7) {
        return g(this.f34290c.findItem(i7));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i7) {
        return g(this.f34290c.getItem(i7));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f34290c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i7, KeyEvent keyEvent) {
        return this.f34290c.isShortcutKey(i7, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i7, int i9) {
        return this.f34290c.performIdentifierAction(i7, i9);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i7, KeyEvent keyEvent, int i9) {
        return this.f34290c.performShortcut(i7, keyEvent, i9);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i7) {
        if (((r.k) this.f3897b) != null) {
            int i9 = 0;
            while (true) {
                r.k kVar = (r.k) this.f3897b;
                if (i9 >= kVar.f36573c) {
                    break;
                }
                if (((G.a) kVar.i(i9)).getGroupId() == i7) {
                    ((r.k) this.f3897b).k(i9);
                    i9--;
                }
                i9++;
            }
        }
        this.f34290c.removeGroup(i7);
    }

    @Override // android.view.Menu
    public final void removeItem(int i7) {
        if (((r.k) this.f3897b) != null) {
            int i9 = 0;
            while (true) {
                r.k kVar = (r.k) this.f3897b;
                if (i9 >= kVar.f36573c) {
                    break;
                }
                if (((G.a) kVar.i(i9)).getItemId() == i7) {
                    ((r.k) this.f3897b).k(i9);
                    break;
                }
                i9++;
            }
        }
        this.f34290c.removeItem(i7);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i7, boolean z3, boolean z7) {
        this.f34290c.setGroupCheckable(i7, z3, z7);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i7, boolean z3) {
        this.f34290c.setGroupEnabled(i7, z3);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i7, boolean z3) {
        this.f34290c.setGroupVisible(i7, z3);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f34290c.setQwertyMode(z3);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f34290c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7) {
        return this.f34290c.addSubMenu(i7);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7) {
        return g(this.f34290c.add(i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i9, int i10, CharSequence charSequence) {
        return this.f34290c.addSubMenu(i7, i9, i10, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i9, int i10, CharSequence charSequence) {
        return g(this.f34290c.a(i7, i9, i10, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i9, int i10, int i11) {
        return this.f34290c.addSubMenu(i7, i9, i10, i11);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i9, int i10, int i11) {
        return g(this.f34290c.add(i7, i9, i10, i11));
    }
}
