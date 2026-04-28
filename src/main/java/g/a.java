package G;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import m.ActionProviderVisibilityListenerC3891p;

/* JADX INFO: loaded from: classes.dex */
public interface a extends MenuItem {
    ActionProviderVisibilityListenerC3891p a();

    a b(ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p);

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    MenuItem setAlphabeticShortcut(char c5, int i7);

    @Override // android.view.MenuItem
    a setContentDescription(CharSequence charSequence);

    @Override // android.view.MenuItem
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    MenuItem setNumericShortcut(char c5, int i7);

    @Override // android.view.MenuItem
    MenuItem setShortcut(char c5, char c8, int i7, int i9);

    @Override // android.view.MenuItem
    a setTooltipText(CharSequence charSequence);
}
