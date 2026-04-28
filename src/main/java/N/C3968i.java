package n;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.formal.shortsky.R;
import java.util.ArrayList;
import m.AbstractC3896u;
import m.ActionProviderVisibilityListenerC3891p;
import m.C3890o;
import m.InterfaceC3870A;
import m.InterfaceC3871B;
import m.InterfaceC3900y;
import m.InterfaceC3901z;
import m.MenuC3888m;
import m.SubMenuC3875F;

/* JADX INFO: renamed from: n.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3968i implements InterfaceC3901z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f34721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MenuC3888m f34722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f34723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC3900y f34724e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC3871B f34727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3966h f34728i;
    public Drawable j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f34731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f34732o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f34733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34734q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C3960e f34736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3960e f34737t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public RunnableC3964g f34738u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C3962f f34739v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34725f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34726g = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SparseBooleanArray f34735r = new SparseBooleanArray();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Z6.a f34740w = new Z6.a(this, 24);

    public C3968i(Context context) {
        this.f34720a = context;
        this.f34723d = LayoutInflater.from(context);
    }

    @Override // m.InterfaceC3901z
    public final void a(MenuC3888m menuC3888m, boolean z3) {
        j();
        C3960e c3960e = this.f34737t;
        if (c3960e != null && c3960e.b()) {
            c3960e.f34440i.dismiss();
        }
        InterfaceC3900y interfaceC3900y = this.f34724e;
        if (interfaceC3900y != null) {
            interfaceC3900y.a(menuC3888m, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(C3890o c3890o, View view, ViewGroup viewGroup) {
        View actionView = c3890o.getActionView();
        if (actionView == null || c3890o.e()) {
            InterfaceC3870A interfaceC3870A = view instanceof InterfaceC3870A ? (InterfaceC3870A) view : (InterfaceC3870A) this.f34723d.inflate(this.f34726g, viewGroup, false);
            interfaceC3870A.c(c3890o);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC3870A;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f34727h);
            if (this.f34739v == null) {
                this.f34739v = new C3962f(this);
            }
            actionMenuItemView.setPopupCallback(this.f34739v);
            actionView = (View) interfaceC3870A;
        }
        actionView.setVisibility(c3890o.f34394C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C3972k)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    @Override // m.InterfaceC3901z
    public final void c(Context context, MenuC3888m menuC3888m) {
        this.f34721b = context;
        LayoutInflater.from(context);
        this.f34722c = menuC3888m;
        Resources resources = context.getResources();
        if (!this.f34730m) {
            this.f34729l = true;
        }
        int i7 = 2;
        this.f34731n = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i9 > 600 || ((i9 > 960 && i10 > 720) || (i9 > 720 && i10 > 960))) {
            i7 = 5;
        } else if (i9 >= 500 || ((i9 > 640 && i10 > 480) || (i9 > 480 && i10 > 640))) {
            i7 = 4;
        } else if (i9 >= 360) {
            i7 = 3;
        }
        this.f34733p = i7;
        int measuredWidth = this.f34731n;
        if (this.f34729l) {
            if (this.f34728i == null) {
                C3966h c3966h = new C3966h(this, this.f34720a);
                this.f34728i = c3966h;
                if (this.k) {
                    c3966h.setImageDrawable(this.j);
                    this.j = null;
                    this.k = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f34728i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f34728i.getMeasuredWidth();
        } else {
            this.f34728i = null;
        }
        this.f34732o = measuredWidth;
        float f5 = resources.getDisplayMetrics().density;
    }

    @Override // m.InterfaceC3901z
    public final void d(InterfaceC3900y interfaceC3900y) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m.InterfaceC3901z
    public final void e() {
        int i7;
        ViewGroup viewGroup = (ViewGroup) this.f34727h;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (viewGroup != null) {
            MenuC3888m menuC3888m = this.f34722c;
            if (menuC3888m != null) {
                menuC3888m.i();
                ArrayList arrayListL = this.f34722c.l();
                int size = arrayListL.size();
                i7 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    C3890o c3890o = (C3890o) arrayListL.get(i9);
                    if (c3890o.f()) {
                        View childAt = viewGroup.getChildAt(i7);
                        C3890o itemData = childAt instanceof InterfaceC3870A ? ((InterfaceC3870A) childAt).getItemData() : null;
                        View viewB = b(c3890o, childAt, viewGroup);
                        if (c3890o != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.f34727h).addView(viewB, i7);
                        }
                        i7++;
                    }
                }
            } else {
                i7 = 0;
            }
            while (i7 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i7) == this.f34728i) {
                    i7++;
                } else {
                    viewGroup.removeViewAt(i7);
                }
            }
        }
        ((View) this.f34727h).requestLayout();
        MenuC3888m menuC3888m2 = this.f34722c;
        if (menuC3888m2 != null) {
            menuC3888m2.i();
            ArrayList arrayList2 = menuC3888m2.f34375i;
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p = ((C3890o) arrayList2.get(i10)).f34392A;
            }
        }
        MenuC3888m menuC3888m3 = this.f34722c;
        if (menuC3888m3 != null) {
            menuC3888m3.i();
            arrayList = menuC3888m3.j;
        }
        if (this.f34729l && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((C3890o) arrayList.get(0)).f34394C;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f34728i == null) {
                this.f34728i = new C3966h(this, this.f34720a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f34728i.getParent();
            if (viewGroup3 != this.f34727h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f34728i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f34727h;
                C3966h c3966h = this.f34728i;
                actionMenuView.getClass();
                C3972k c3972kL = ActionMenuView.l();
                c3972kL.f34746a = true;
                actionMenuView.addView(c3966h, c3972kL);
            }
        } else {
            C3966h c3966h2 = this.f34728i;
            if (c3966h2 != null) {
                Object parent = c3966h2.getParent();
                Object obj = this.f34727h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f34728i);
                }
            }
        }
        ((ActionMenuView) this.f34727h).setOverflowReserved(this.f34729l);
    }

    @Override // m.InterfaceC3901z
    public final boolean f(C3890o c3890o) {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean g(C3890o c3890o) {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean h() {
        int size;
        ArrayList arrayListL;
        int i7;
        boolean z3;
        MenuC3888m menuC3888m = this.f34722c;
        if (menuC3888m != null) {
            arrayListL = menuC3888m.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i9 = this.f34733p;
        int i10 = this.f34732o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f34727h;
        int i11 = 0;
        boolean z7 = false;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i7 = 2;
            z3 = true;
            if (i11 >= size) {
                break;
            }
            C3890o c3890o = (C3890o) arrayListL.get(i11);
            int i14 = c3890o.f34417y;
            if ((i14 & 2) == 2) {
                i12++;
            } else if ((i14 & 1) == 1) {
                i13++;
            } else {
                z7 = true;
            }
            if (this.f34734q && c3890o.f34394C) {
                i9 = 0;
            }
            i11++;
        }
        if (this.f34729l && (z7 || i13 + i12 > i9)) {
            i9--;
        }
        int i15 = i9 - i12;
        SparseBooleanArray sparseBooleanArray = this.f34735r;
        sparseBooleanArray.clear();
        int i16 = 0;
        int i17 = 0;
        while (i16 < size) {
            C3890o c3890o2 = (C3890o) arrayListL.get(i16);
            int i18 = c3890o2.f34417y;
            boolean z10 = (i18 & 2) == i7 ? z3 : false;
            int i19 = c3890o2.f34396b;
            if (z10) {
                View viewB = b(c3890o2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i10 -= measuredWidth;
                if (i17 == 0) {
                    i17 = measuredWidth;
                }
                if (i19 != 0) {
                    sparseBooleanArray.put(i19, z3);
                }
                c3890o2.g(z3);
            } else if ((i18 & 1) == z3) {
                boolean z11 = sparseBooleanArray.get(i19);
                boolean z12 = ((i15 > 0 || z11) && i10 > 0) ? z3 : false;
                if (z12) {
                    View viewB2 = b(c3890o2, null, viewGroup);
                    viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewB2.getMeasuredWidth();
                    i10 -= measuredWidth2;
                    if (i17 == 0) {
                        i17 = measuredWidth2;
                    }
                    z12 &= i10 + i17 > 0;
                }
                if (z12 && i19 != 0) {
                    sparseBooleanArray.put(i19, true);
                } else if (z11) {
                    sparseBooleanArray.put(i19, false);
                    for (int i20 = 0; i20 < i16; i20++) {
                        C3890o c3890o3 = (C3890o) arrayListL.get(i20);
                        if (c3890o3.f34396b == i19) {
                            if (c3890o3.f()) {
                                i15++;
                            }
                            c3890o3.g(false);
                        }
                    }
                }
                if (z12) {
                    i15--;
                }
                c3890o2.g(z12);
            } else {
                c3890o2.g(false);
                i16++;
                i7 = 2;
                z3 = true;
            }
            i16++;
            i7 = 2;
            z3 = true;
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m.InterfaceC3901z
    public final boolean i(SubMenuC3875F subMenuC3875F) {
        boolean z3;
        if (!subMenuC3875F.hasVisibleItems()) {
            return false;
        }
        SubMenuC3875F subMenuC3875F2 = subMenuC3875F;
        while (true) {
            MenuC3888m menuC3888m = subMenuC3875F2.f34309z;
            if (menuC3888m == this.f34722c) {
                break;
            }
            subMenuC3875F2 = (SubMenuC3875F) menuC3888m;
        }
        ViewGroup viewGroup = (ViewGroup) this.f34727h;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i7);
                if ((childAt instanceof InterfaceC3870A) && ((InterfaceC3870A) childAt).getItemData() == subMenuC3875F2.f34308A) {
                    view = childAt;
                    break;
                }
                i7++;
            }
        }
        if (view == null) {
            return false;
        }
        subMenuC3875F.f34308A.getClass();
        int size = subMenuC3875F.f34372f.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                z3 = false;
                break;
            }
            MenuItem item = subMenuC3875F.getItem(i9);
            if (item.isVisible() && item.getIcon() != null) {
                z3 = true;
                break;
            }
            i9++;
        }
        C3960e c3960e = new C3960e(this, this.f34721b, subMenuC3875F, view);
        this.f34737t = c3960e;
        c3960e.f34438g = z3;
        AbstractC3896u abstractC3896u = c3960e.f34440i;
        if (abstractC3896u != null) {
            abstractC3896u.n(z3);
        }
        C3960e c3960e2 = this.f34737t;
        if (!c3960e2.b()) {
            if (c3960e2.f34436e == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c3960e2.d(0, 0, false, false);
        }
        InterfaceC3900y interfaceC3900y = this.f34724e;
        if (interfaceC3900y != null) {
            interfaceC3900y.g(subMenuC3875F);
        }
        return true;
    }

    public final boolean j() {
        Object obj;
        RunnableC3964g runnableC3964g = this.f34738u;
        if (runnableC3964g != null && (obj = this.f34727h) != null) {
            ((View) obj).removeCallbacks(runnableC3964g);
            this.f34738u = null;
            return true;
        }
        C3960e c3960e = this.f34736s;
        if (c3960e == null) {
            return false;
        }
        if (c3960e.b()) {
            c3960e.f34440i.dismiss();
        }
        return true;
    }

    public final boolean k() {
        C3960e c3960e = this.f34736s;
        return c3960e != null && c3960e.b();
    }

    public final boolean l() {
        MenuC3888m menuC3888m;
        if (!this.f34729l || k() || (menuC3888m = this.f34722c) == null || this.f34727h == null || this.f34738u != null) {
            return false;
        }
        menuC3888m.i();
        if (menuC3888m.j.isEmpty()) {
            return false;
        }
        RunnableC3964g runnableC3964g = new RunnableC3964g(this, new C3960e(this, this.f34721b, this.f34722c, this.f34728i));
        this.f34738u = runnableC3964g;
        ((View) this.f34727h).post(runnableC3964g);
        return true;
    }
}
