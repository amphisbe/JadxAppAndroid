package m;

import M.AbstractC0561e0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.formal.shortsky.R;
import d4.C3303a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n.C3997w0;
import n.J0;
import n.N0;

/* JADX INFO: renamed from: m.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC3882g extends AbstractC3896u implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f34333f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f34339n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f34340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f34341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f34343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f34345t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f34347v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public InterfaceC3900y f34348w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ViewTreeObserver f34349x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C3897v f34350y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f34351z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f34334g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f34335h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC3880e f34336i = new ViewTreeObserverOnGlobalLayoutListenerC3880e(this, 0);
    public final d6.l j = new d6.l(this, 1);
    public final C3303a k = new C3303a(this, 13);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34337l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f34338m = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f34346u = false;

    public ViewOnKeyListenerC3882g(Context context, View view, int i7, boolean z3) {
        this.f34329b = context;
        this.f34339n = view;
        this.f34331d = i7;
        this.f34332e = z3;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        this.f34341p = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.f34330c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f34333f = new Handler();
    }

    @Override // m.InterfaceC3901z
    public final void a(MenuC3888m menuC3888m, boolean z3) {
        ArrayList arrayList = this.f34335h;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            } else if (menuC3888m == ((C3881f) arrayList.get(i7)).f34327b) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 < 0) {
            return;
        }
        int i9 = i7 + 1;
        if (i9 < arrayList.size()) {
            ((C3881f) arrayList.get(i9)).f34327b.c(false);
        }
        C3881f c3881f = (C3881f) arrayList.remove(i7);
        c3881f.f34327b.r(this);
        boolean z7 = this.f34351z;
        N0 n02 = c3881f.f34326a;
        if (z7) {
            J0.b(n02.f34606z, null);
            n02.f34606z.setAnimationStyle(0);
        }
        n02.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f34341p = ((C3881f) arrayList.get(size2 - 1)).f34328c;
        } else {
            View view = this.f34339n;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            this.f34341p = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z3) {
                ((C3881f) arrayList.get(0)).f34327b.c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC3900y interfaceC3900y = this.f34348w;
        if (interfaceC3900y != null) {
            interfaceC3900y.a(menuC3888m, true);
        }
        ViewTreeObserver viewTreeObserver = this.f34349x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f34349x.removeGlobalOnLayoutListener(this.f34336i);
            }
            this.f34349x = null;
        }
        this.f34340o.removeOnAttachStateChangeListener(this.j);
        this.f34350y.onDismiss();
    }

    @Override // m.InterfaceC3873D
    public final boolean b() {
        ArrayList arrayList = this.f34335h;
        return arrayList.size() > 0 && ((C3881f) arrayList.get(0)).f34326a.f34606z.isShowing();
    }

    @Override // m.InterfaceC3901z
    public final void d(InterfaceC3900y interfaceC3900y) {
        this.f34348w = interfaceC3900y;
    }

    @Override // m.InterfaceC3873D
    public final void dismiss() {
        ArrayList arrayList = this.f34335h;
        int size = arrayList.size();
        if (size > 0) {
            C3881f[] c3881fArr = (C3881f[]) arrayList.toArray(new C3881f[size]);
            for (int i7 = size - 1; i7 >= 0; i7--) {
                C3881f c3881f = c3881fArr[i7];
                if (c3881f.f34326a.f34606z.isShowing()) {
                    c3881f.f34326a.dismiss();
                }
            }
        }
    }

    @Override // m.InterfaceC3901z
    public final void e() {
        Iterator it = this.f34335h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C3881f) it.next()).f34326a.f34585c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C3885j) adapter).notifyDataSetChanged();
        }
    }

    @Override // m.InterfaceC3901z
    public final boolean h() {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean i(SubMenuC3875F subMenuC3875F) {
        for (C3881f c3881f : this.f34335h) {
            if (subMenuC3875F == c3881f.f34327b) {
                c3881f.f34326a.f34585c.requestFocus();
                return true;
            }
        }
        if (!subMenuC3875F.hasVisibleItems()) {
            return false;
        }
        j(subMenuC3875F);
        InterfaceC3900y interfaceC3900y = this.f34348w;
        if (interfaceC3900y != null) {
            interfaceC3900y.g(subMenuC3875F);
        }
        return true;
    }

    @Override // m.AbstractC3896u
    public final void j(MenuC3888m menuC3888m) {
        menuC3888m.b(this, this.f34329b);
        if (b()) {
            u(menuC3888m);
        } else {
            this.f34334g.add(menuC3888m);
        }
    }

    @Override // m.AbstractC3896u
    public final void l(View view) {
        if (this.f34339n != view) {
            this.f34339n = view;
            int i7 = this.f34337l;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            this.f34338m = Gravity.getAbsoluteGravity(i7, view.getLayoutDirection());
        }
    }

    @Override // m.InterfaceC3873D
    public final C3997w0 m() {
        ArrayList arrayList = this.f34335h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C3881f) AbstractC3879d.j(1, arrayList)).f34326a.f34585c;
    }

    @Override // m.AbstractC3896u
    public final void n(boolean z3) {
        this.f34346u = z3;
    }

    @Override // m.AbstractC3896u
    public final void o(int i7) {
        if (this.f34337l != i7) {
            this.f34337l = i7;
            View view = this.f34339n;
            WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
            this.f34338m = Gravity.getAbsoluteGravity(i7, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C3881f c3881f;
        ArrayList arrayList = this.f34335h;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                c3881f = null;
                break;
            }
            c3881f = (C3881f) arrayList.get(i7);
            if (!c3881f.f34326a.f34606z.isShowing()) {
                break;
            } else {
                i7++;
            }
        }
        if (c3881f != null) {
            c3881f.f34327b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i7 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // m.AbstractC3896u
    public final void p(int i7) {
        this.f34342q = true;
        this.f34344s = i7;
    }

    @Override // m.AbstractC3896u
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.f34350y = (C3897v) onDismissListener;
    }

    @Override // m.AbstractC3896u
    public final void r(boolean z3) {
        this.f34347v = z3;
    }

    @Override // m.AbstractC3896u
    public final void s(int i7) {
        this.f34343r = true;
        this.f34345t = i7;
    }

    @Override // m.InterfaceC3873D
    public final void show() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f34334g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((MenuC3888m) it.next());
        }
        arrayList.clear();
        View view = this.f34339n;
        this.f34340o = view;
        if (view != null) {
            boolean z3 = this.f34349x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f34349x = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f34336i);
            }
            this.f34340o.addOnAttachStateChangeListener(this.j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(m.MenuC3888m r17) {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m.ViewOnKeyListenerC3882g.u(m.m):void");
    }
}
