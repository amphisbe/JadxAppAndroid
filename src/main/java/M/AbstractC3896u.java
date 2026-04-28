package m;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: m.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3896u implements InterfaceC3873D, InterfaceC3901z, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rect f34430a;

    public static int k(ListAdapter listAdapter, Context context, int i7) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i9 = 0;
        int i10 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = listAdapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i11, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i7) {
                return i7;
            }
            if (measuredWidth > i9) {
                i9 = measuredWidth;
            }
        }
        return i9;
    }

    public static boolean t(MenuC3888m menuC3888m) {
        int size = menuC3888m.f34372f.size();
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = menuC3888m.getItem(i7);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // m.InterfaceC3901z
    public final void c(Context context, MenuC3888m menuC3888m) {
    }

    @Override // m.InterfaceC3901z
    public final boolean f(C3890o c3890o) {
        return false;
    }

    @Override // m.InterfaceC3901z
    public final boolean g(C3890o c3890o) {
        return false;
    }

    public abstract void j(MenuC3888m menuC3888m);

    public abstract void l(View view);

    public abstract void n(boolean z3);

    public abstract void o(int i7);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C3885j) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C3885j) listAdapter).f34360a.q((MenuItem) listAdapter.getItem(i7), this, !(this instanceof ViewOnKeyListenerC3882g) ? 0 : 4);
    }

    public abstract void p(int i7);

    public abstract void q(PopupWindow.OnDismissListener onDismissListener);

    public abstract void r(boolean z3);

    public abstract void s(int i7);
}
