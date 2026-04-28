package n;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import l.InterfaceC3834c;
import m.C3890o;
import m.InterfaceC3901z;
import m.MenuC3888m;
import m.SubMenuC3875F;

/* JADX INFO: loaded from: classes.dex */
public final class i1 implements InterfaceC3901z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MenuC3888m f34741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3890o f34742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f34743c;

    public i1(Toolbar toolbar) {
        this.f34743c = toolbar;
    }

    @Override // m.InterfaceC3901z
    public final void a(MenuC3888m menuC3888m, boolean z3) {
    }

    @Override // m.InterfaceC3901z
    public final void c(Context context, MenuC3888m menuC3888m) {
        C3890o c3890o;
        MenuC3888m menuC3888m2 = this.f34741a;
        if (menuC3888m2 != null && (c3890o = this.f34742b) != null) {
            menuC3888m2.d(c3890o);
        }
        this.f34741a = menuC3888m;
    }

    @Override // m.InterfaceC3901z
    public final void e() {
        if (this.f34742b != null) {
            MenuC3888m menuC3888m = this.f34741a;
            if (menuC3888m != null) {
                int size = menuC3888m.f34372f.size();
                for (int i7 = 0; i7 < size; i7++) {
                    if (this.f34741a.getItem(i7) == this.f34742b) {
                        return;
                    }
                }
            }
            g(this.f34742b);
        }
    }

    @Override // m.InterfaceC3901z
    public final boolean f(C3890o c3890o) {
        Toolbar toolbar = this.f34743c;
        toolbar.c();
        ViewParent parent = toolbar.f9395h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f9395h);
            }
            toolbar.addView(toolbar.f9395h);
        }
        View actionView = c3890o.getActionView();
        toolbar.f9396i = actionView;
        this.f34742b = c3890o;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f9396i);
            }
            j1 j1VarH = Toolbar.h();
            j1VarH.f34744a = (toolbar.f9399n & 112) | 8388611;
            j1VarH.f34745b = 2;
            toolbar.f9396i.setLayoutParams(j1VarH);
            toolbar.addView(toolbar.f9396i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((j1) childAt.getLayoutParams()).f34745b != 2 && childAt != toolbar.f9388a) {
                toolbar.removeViewAt(childCount);
                toolbar.f9373E.add(childAt);
            }
        }
        toolbar.requestLayout();
        c3890o.f34394C = true;
        c3890o.f34406n.p(false);
        KeyEvent.Callback callback = toolbar.f9396i;
        if (callback instanceof InterfaceC3834c) {
            ((InterfaceC3834c) callback).b();
        }
        toolbar.x();
        return true;
    }

    @Override // m.InterfaceC3901z
    public final boolean g(C3890o c3890o) {
        Toolbar toolbar = this.f34743c;
        KeyEvent.Callback callback = toolbar.f9396i;
        if (callback instanceof InterfaceC3834c) {
            ((InterfaceC3834c) callback).e();
        }
        toolbar.removeView(toolbar.f9396i);
        toolbar.removeView(toolbar.f9395h);
        toolbar.f9396i = null;
        ArrayList arrayList = toolbar.f9373E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f34742b = null;
        toolbar.requestLayout();
        c3890o.f34394C = false;
        c3890o.f34406n.p(false);
        toolbar.x();
        return true;
    }

    @Override // m.InterfaceC3901z
    public final boolean h() {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean i(SubMenuC3875F subMenuC3875F) {
        return false;
    }
}
