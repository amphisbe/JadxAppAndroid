package l;

import M.r;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import m.ActionProviderVisibilityListenerC3891p;
import m.C3890o;
import m.MenuItemC3895t;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f34061A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f34062B;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final /* synthetic */ j f34065E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f34066a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34074i;
    public int j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f34075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f34077n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f34078o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f34079p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f34081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f34082s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f34083t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f34084u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f34085v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f34086w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f34087x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f34088y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ActionProviderVisibilityListenerC3891p f34089z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f34063C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f34064D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34067b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34068c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34069d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34070e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34071f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34072g = true;

    public i(j jVar, Menu menu) {
        this.f34065E = jVar;
        this.f34066a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f34065E.f34094c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z3 = false;
        menuItem.setChecked(this.f34082s).setVisible(this.f34083t).setEnabled(this.f34084u).setCheckable(this.f34081r >= 1).setTitleCondensed(this.f34075l).setIcon(this.f34076m);
        int i7 = this.f34085v;
        if (i7 >= 0) {
            menuItem.setShowAsAction(i7);
        }
        String str = this.f34088y;
        j jVar = this.f34065E;
        if (str != null) {
            if (jVar.f34094c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (jVar.f34095d == null) {
                jVar.f34095d = j.a(jVar.f34094c);
            }
            Object obj = jVar.f34095d;
            String str2 = this.f34088y;
            h hVar = new h();
            hVar.f34059a = obj;
            Class<?> cls = obj.getClass();
            try {
                hVar.f34060b = cls.getMethod(str2, h.f34058c);
                menuItem.setOnMenuItemClickListener(hVar);
            } catch (Exception e2) {
                StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbK.append(cls.getName());
                InflateException inflateException = new InflateException(sbK.toString());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }
        if (this.f34081r >= 2) {
            if (menuItem instanceof C3890o) {
                C3890o c3890o = (C3890o) menuItem;
                c3890o.f34416x = (c3890o.f34416x & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC3895t) {
                MenuItemC3895t menuItemC3895t = (MenuItemC3895t) menuItem;
                try {
                    Method method = menuItemC3895t.f34429d;
                    G.a aVar = menuItemC3895t.f34428c;
                    if (method == null) {
                        menuItemC3895t.f34429d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC3895t.f34429d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e10) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
                }
            }
        }
        String str3 = this.f34087x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, j.f34090e, jVar.f34092a));
            z3 = true;
        }
        int i9 = this.f34086w;
        if (i9 > 0) {
            if (z3) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i9);
            }
        }
        ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p = this.f34089z;
        if (actionProviderVisibilityListenerC3891p != null) {
            if (menuItem instanceof G.a) {
                ((G.a) menuItem).b(actionProviderVisibilityListenerC3891p);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f34061A;
        boolean z7 = menuItem instanceof G.a;
        if (z7) {
            ((G.a) menuItem).setContentDescription(charSequence);
        } else {
            r.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f34062B;
        if (z7) {
            ((G.a) menuItem).setTooltipText(charSequence2);
        } else {
            r.m(menuItem, charSequence2);
        }
        char c5 = this.f34077n;
        int i10 = this.f34078o;
        if (z7) {
            ((G.a) menuItem).setAlphabeticShortcut(c5, i10);
        } else {
            r.g(menuItem, c5, i10);
        }
        char c8 = this.f34079p;
        int i11 = this.f34080q;
        if (z7) {
            ((G.a) menuItem).setNumericShortcut(c8, i11);
        } else {
            r.k(menuItem, c8, i11);
        }
        PorterDuff.Mode mode = this.f34064D;
        if (mode != null) {
            if (z7) {
                ((G.a) menuItem).setIconTintMode(mode);
            } else {
                r.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f34063C;
        if (colorStateList != null) {
            if (z7) {
                ((G.a) menuItem).setIconTintList(colorStateList);
            } else {
                r.i(menuItem, colorStateList);
            }
        }
    }
}
