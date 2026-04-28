package i;

import M.AbstractC0561e0;
import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import d4.C3303a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m.C3890o;
import n.C3968i;
import n.i1;
import n.n1;

/* JADX INFO: renamed from: i.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3641C extends AbstractC3647a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f32956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f32957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R0.G f32958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f32962g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1.p f32963h = new C1.p(this, 24);

    public C3641C(Toolbar toolbar, CharSequence charSequence, r rVar) {
        C3303a c3303a = new C3303a(this, 8);
        toolbar.getClass();
        n1 n1Var = new n1(toolbar, false);
        this.f32956a = n1Var;
        rVar.getClass();
        this.f32957b = rVar;
        n1Var.k = rVar;
        toolbar.setOnMenuItemClickListener(c3303a);
        if (!n1Var.f34786g) {
            n1Var.f34787h = charSequence;
            if ((n1Var.f34781b & 8) != 0) {
                Toolbar toolbar2 = n1Var.f34780a;
                toolbar2.setTitle(charSequence);
                if (n1Var.f34786g) {
                    AbstractC0561e0.q(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.f32958c = new R0.G(this, 19);
    }

    @Override // i.AbstractC3647a
    public final boolean a() {
        C3968i c3968i;
        ActionMenuView actionMenuView = this.f32956a.f34780a.f9388a;
        return (actionMenuView == null || (c3968i = actionMenuView.f9291t) == null || !c3968i.j()) ? false : true;
    }

    @Override // i.AbstractC3647a
    public final boolean b() {
        C3890o c3890o;
        i1 i1Var = this.f32956a.f34780a.f9380M;
        if (i1Var == null || (c3890o = i1Var.f34742b) == null) {
            return false;
        }
        if (i1Var == null) {
            c3890o = null;
        }
        if (c3890o == null) {
            return true;
        }
        c3890o.collapseActionView();
        return true;
    }

    @Override // i.AbstractC3647a
    public final void c(boolean z3) {
        if (z3 == this.f32961f) {
            return;
        }
        this.f32961f = z3;
        ArrayList arrayList = this.f32962g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // i.AbstractC3647a
    public final int d() {
        return this.f32956a.f34781b;
    }

    @Override // i.AbstractC3647a
    public final Context e() {
        return this.f32956a.f34780a.getContext();
    }

    @Override // i.AbstractC3647a
    public final boolean f() {
        n1 n1Var = this.f32956a;
        Toolbar toolbar = n1Var.f34780a;
        C1.p pVar = this.f32963h;
        toolbar.removeCallbacks(pVar);
        Toolbar toolbar2 = n1Var.f34780a;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        toolbar2.postOnAnimation(pVar);
        return true;
    }

    @Override // i.AbstractC3647a
    public final void g() {
    }

    @Override // i.AbstractC3647a
    public final void h() {
        this.f32956a.f34780a.removeCallbacks(this.f32963h);
    }

    @Override // i.AbstractC3647a
    public final boolean i(int i7, KeyEvent keyEvent) {
        Menu menuQ = q();
        if (menuQ == null) {
            return false;
        }
        menuQ.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuQ.performShortcut(i7, keyEvent, 0);
    }

    @Override // i.AbstractC3647a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // i.AbstractC3647a
    public final boolean k() {
        return this.f32956a.f34780a.w();
    }

    @Override // i.AbstractC3647a
    public final void l(boolean z3) {
    }

    @Override // i.AbstractC3647a
    public final void m(boolean z3) {
        n1 n1Var = this.f32956a;
        n1Var.a((n1Var.f34781b & (-5)) | 4);
    }

    @Override // i.AbstractC3647a
    public final void n(boolean z3) {
    }

    @Override // i.AbstractC3647a
    public final void o(CharSequence charSequence) {
        n1 n1Var = this.f32956a;
        if (n1Var.f34786g) {
            return;
        }
        n1Var.f34787h = charSequence;
        if ((n1Var.f34781b & 8) != 0) {
            Toolbar toolbar = n1Var.f34780a;
            toolbar.setTitle(charSequence);
            if (n1Var.f34786g) {
                AbstractC0561e0.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu q() {
        boolean z3 = this.f32960e;
        n1 n1Var = this.f32956a;
        if (!z3) {
            D2.F f5 = new D2.F(this, 5);
            Z6.a aVar = new Z6.a(this, 17);
            Toolbar toolbar = n1Var.f34780a;
            toolbar.f9381N = f5;
            toolbar.f9382O = aVar;
            ActionMenuView actionMenuView = toolbar.f9388a;
            if (actionMenuView != null) {
                actionMenuView.f9292u = f5;
                actionMenuView.f9293v = aVar;
            }
            this.f32960e = true;
        }
        return n1Var.f34780a.getMenu();
    }
}
