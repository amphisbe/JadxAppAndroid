package m;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: m.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3890o implements G.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ActionProviderVisibilityListenerC3891p f34392A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f34393B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f34399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f34400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f34401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f34402h;
    public char j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f34404l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MenuC3888m f34406n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SubMenuC3875F f34407o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f34408p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f34409q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f34410r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f34417y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f34418z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34403i = 4096;
    public int k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34405m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f34411s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f34412t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f34413u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f34414v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f34415w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f34416x = 16;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f34394C = false;

    public C3890o(MenuC3888m menuC3888m, int i7, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        this.f34406n = menuC3888m;
        this.f34395a = i9;
        this.f34396b = i7;
        this.f34397c = i10;
        this.f34398d = i11;
        this.f34399e = charSequence;
        this.f34417y = i12;
    }

    public static void c(int i7, int i9, String str, StringBuilder sb2) {
        if ((i7 & i9) == i9) {
            sb2.append(str);
        }
    }

    @Override // G.a
    public final ActionProviderVisibilityListenerC3891p a() {
        return this.f34392A;
    }

    @Override // G.a
    public final G.a b(ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p) {
        this.f34418z = null;
        this.f34392A = actionProviderVisibilityListenerC3891p;
        this.f34406n.p(true);
        ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p2 = this.f34392A;
        if (actionProviderVisibilityListenerC3891p2 != null) {
            actionProviderVisibilityListenerC3891p2.f34422d = new Z6.a(this, 23);
            actionProviderVisibilityListenerC3891p2.f34420b.setVisibilityListener(actionProviderVisibilityListenerC3891p2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f34417y & 8) == 0) {
            return false;
        }
        if (this.f34418z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f34393B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f34406n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f34415w && (this.f34413u || this.f34414v)) {
            drawable = drawable.mutate();
            if (this.f34413u) {
                F.a.h(drawable, this.f34411s);
            }
            if (this.f34414v) {
                F.a.i(drawable, this.f34412t);
            }
            this.f34415w = false;
        }
        return drawable;
    }

    public final boolean e() {
        ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p;
        if ((this.f34417y & 8) == 0) {
            return false;
        }
        if (this.f34418z == null && (actionProviderVisibilityListenerC3891p = this.f34392A) != null) {
            this.f34418z = actionProviderVisibilityListenerC3891p.a(this);
        }
        return this.f34418z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f34393B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f34406n.f(this);
        }
        return false;
    }

    public final boolean f() {
        return (this.f34416x & 32) == 32;
    }

    public final void g(boolean z3) {
        if (z3) {
            this.f34416x |= 32;
        } else {
            this.f34416x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f34418z;
        if (view != null) {
            return view;
        }
        ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p = this.f34392A;
        if (actionProviderVisibilityListenerC3891p == null) {
            return null;
        }
        View viewA = actionProviderVisibilityListenerC3891p.a(this);
        this.f34418z = viewA;
        return viewA;
    }

    @Override // G.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // G.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f34409q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f34396b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f34404l;
        if (drawable != null) {
            return d(drawable);
        }
        int i7 = this.f34405m;
        if (i7 == 0) {
            return null;
        }
        Drawable drawableO = AbstractC4550a.o(this.f34406n.f34367a, i7);
        this.f34405m = 0;
        this.f34404l = drawableO;
        return d(drawableO);
    }

    @Override // G.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f34411s;
    }

    @Override // G.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f34412t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f34401g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f34395a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // G.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f34403i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f34402h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f34397c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f34407o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f34399e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f34400f;
        return charSequence != null ? charSequence : this.f34399e;
    }

    @Override // G.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f34410r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f34407o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f34394C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f34416x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f34416x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f34416x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p = this.f34392A;
        return (actionProviderVisibilityListenerC3891p == null || !actionProviderVisibilityListenerC3891p.f34420b.overridesItemVisibility()) ? (this.f34416x & 8) == 0 : (this.f34416x & 8) == 0 && this.f34392A.f34420b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i7;
        this.f34418z = view;
        this.f34392A = null;
        if (view != null && view.getId() == -1 && (i7 = this.f34395a) > 0) {
            view.setId(i7);
        }
        MenuC3888m menuC3888m = this.f34406n;
        menuC3888m.k = true;
        menuC3888m.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c5) {
        if (this.j == c5) {
            return this;
        }
        this.j = Character.toLowerCase(c5);
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i7 = this.f34416x;
        int i9 = (z3 ? 1 : 0) | (i7 & (-2));
        this.f34416x = i9;
        if (i7 != i9) {
            this.f34406n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        int i7 = this.f34416x;
        if ((i7 & 4) != 0) {
            MenuC3888m menuC3888m = this.f34406n;
            menuC3888m.getClass();
            ArrayList arrayList = menuC3888m.f34372f;
            int size = arrayList.size();
            menuC3888m.w();
            for (int i9 = 0; i9 < size; i9++) {
                C3890o c3890o = (C3890o) arrayList.get(i9);
                if (c3890o.f34396b == this.f34396b && (c3890o.f34416x & 4) != 0 && c3890o.isCheckable()) {
                    boolean z7 = c3890o == this;
                    int i10 = c3890o.f34416x;
                    int i11 = (z7 ? 2 : 0) | (i10 & (-3));
                    c3890o.f34416x = i11;
                    if (i10 != i11) {
                        c3890o.f34406n.p(false);
                    }
                }
            }
            menuC3888m.v();
        } else {
            int i12 = (i7 & (-3)) | (z3 ? 2 : 0);
            this.f34416x = i12;
            if (i7 != i12) {
                this.f34406n.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f34416x |= 16;
        } else {
            this.f34416x &= -17;
        }
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f34405m = 0;
        this.f34404l = drawable;
        this.f34415w = true;
        this.f34406n.p(false);
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f34411s = colorStateList;
        this.f34413u = true;
        this.f34415w = true;
        this.f34406n.p(false);
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f34412t = mode;
        this.f34414v = true;
        this.f34415w = true;
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f34401g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c5) {
        if (this.f34402h == c5) {
            return this;
        }
        this.f34402h = c5;
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f34393B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f34408p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c5, char c8) {
        this.f34402h = c5;
        this.j = Character.toLowerCase(c8);
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i7) {
        int i9 = i7 & 3;
        if (i9 != 0 && i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f34417y = i7;
        MenuC3888m menuC3888m = this.f34406n;
        menuC3888m.k = true;
        menuC3888m.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i7) {
        setShowAsAction(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f34399e = charSequence;
        this.f34406n.p(false);
        SubMenuC3875F subMenuC3875F = this.f34407o;
        if (subMenuC3875F != null) {
            subMenuC3875F.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f34400f = charSequence;
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i7 = this.f34416x;
        int i9 = (z3 ? 0 : 8) | (i7 & (-9));
        this.f34416x = i9;
        if (i7 != i9) {
            MenuC3888m menuC3888m = this.f34406n;
            menuC3888m.f34374h = true;
            menuC3888m.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f34399e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // G.a, android.view.MenuItem
    public final G.a setContentDescription(CharSequence charSequence) {
        this.f34409q = charSequence;
        this.f34406n.p(false);
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final G.a setTooltipText(CharSequence charSequence) {
        this.f34410r = charSequence;
        this.f34406n.p(false);
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c5, int i7) {
        if (this.j == c5 && this.k == i7) {
            return this;
        }
        this.j = Character.toLowerCase(c5);
        this.k = KeyEvent.normalizeMetaState(i7);
        this.f34406n.p(false);
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c5, int i7) {
        if (this.f34402h == c5 && this.f34403i == i7) {
            return this;
        }
        this.f34402h = c5;
        this.f34403i = KeyEvent.normalizeMetaState(i7);
        this.f34406n.p(false);
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setShortcut(char c5, char c8, int i7, int i9) {
        this.f34402h = c5;
        this.f34403i = KeyEvent.normalizeMetaState(i7);
        this.j = Character.toLowerCase(c8);
        this.k = KeyEvent.normalizeMetaState(i9);
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i7) {
        this.f34404l = null;
        this.f34405m = i7;
        this.f34415w = true;
        this.f34406n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i7) {
        setTitle(this.f34406n.f34367a.getString(i7));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i7) {
        int i9;
        Context context = this.f34406n.f34367a;
        View viewInflate = LayoutInflater.from(context).inflate(i7, (ViewGroup) new LinearLayout(context), false);
        this.f34418z = viewInflate;
        this.f34392A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i9 = this.f34395a) > 0) {
            viewInflate.setId(i9);
        }
        MenuC3888m menuC3888m = this.f34406n;
        menuC3888m.k = true;
        menuC3888m.p(true);
        return this;
    }
}
