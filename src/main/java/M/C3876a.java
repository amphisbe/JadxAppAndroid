package m;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: m.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3876a implements G.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f34310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f34311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f34312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f34313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f34315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f34317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f34318i;
    public CharSequence j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f34319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f34320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f34322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f34323p;

    @Override // G.a
    public final ActionProviderVisibilityListenerC3891p a() {
        return null;
    }

    @Override // G.a
    public final G.a b(ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f34317h;
        if (drawable != null) {
            if (this.f34321n || this.f34322o) {
                this.f34317h = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f34317h = drawableMutate;
                if (this.f34321n) {
                    F.a.h(drawableMutate, this.f34319l);
                }
                if (this.f34322o) {
                    F.a.i(this.f34317h, this.f34320m);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // G.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f34316g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f34315f;
    }

    @Override // G.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f34317h;
    }

    @Override // G.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f34319l;
    }

    @Override // G.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f34320m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f34312c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // G.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f34314e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f34313d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f34310a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f34311b;
        return charSequence != null ? charSequence : this.f34310a;
    }

    @Override // G.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f34323p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f34323p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f34323p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f34323p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c5) {
        this.f34315f = Character.toLowerCase(c5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        this.f34323p = (z3 ? 1 : 0) | (this.f34323p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        this.f34323p = (z3 ? 2 : 0) | (this.f34323p & (-3));
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final G.a setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        this.f34323p = (z3 ? 16 : 0) | (this.f34323p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f34317h = drawable;
        c();
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f34319l = colorStateList;
        this.f34321n = true;
        c();
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f34320m = mode;
        this.f34322o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f34312c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c5) {
        this.f34313d = c5;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c5, char c8) {
        this.f34313d = c5;
        this.f34315f = Character.toLowerCase(c8);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i7) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i7) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f34310a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f34311b = charSequence;
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final G.a setTooltipText(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        this.f34323p = (this.f34323p & 8) | (z3 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c5, int i7) {
        this.f34315f = Character.toLowerCase(c5);
        this.f34316g = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.j = charSequence;
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c5, int i7) {
        this.f34313d = c5;
        this.f34314e = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i7) {
        this.f34310a = this.f34318i.getResources().getString(i7);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i7) {
        this.f34317h = C.h.getDrawable(this.f34318i, i7);
        c();
        return this;
    }

    @Override // G.a, android.view.MenuItem
    public final MenuItem setShortcut(char c5, char c8, int i7, int i9) {
        this.f34313d = c5;
        this.f34314e = KeyEvent.normalizeMetaState(i7);
        this.f34315f = Character.toLowerCase(c8);
        this.f34316g = KeyEvent.normalizeMetaState(i9);
        return this;
    }
}
