package m;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: m.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3885j extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuC3888m f34360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34361b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f34364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34365f;

    public C3885j(MenuC3888m menuC3888m, LayoutInflater layoutInflater, boolean z3, int i7) {
        this.f34363d = z3;
        this.f34364e = layoutInflater;
        this.f34360a = menuC3888m;
        this.f34365f = i7;
        a();
    }

    public final void a() {
        MenuC3888m menuC3888m = this.f34360a;
        C3890o c3890o = menuC3888m.f34386v;
        if (c3890o != null) {
            menuC3888m.i();
            ArrayList arrayList = menuC3888m.j;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (((C3890o) arrayList.get(i7)) == c3890o) {
                    this.f34361b = i7;
                    return;
                }
            }
        }
        this.f34361b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C3890o getItem(int i7) {
        ArrayList arrayListL;
        MenuC3888m menuC3888m = this.f34360a;
        if (this.f34363d) {
            menuC3888m.i();
            arrayListL = menuC3888m.j;
        } else {
            arrayListL = menuC3888m.l();
        }
        int i9 = this.f34361b;
        if (i9 >= 0 && i7 >= i9) {
            i7++;
        }
        return (C3890o) arrayListL.get(i7);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        MenuC3888m menuC3888m = this.f34360a;
        if (this.f34363d) {
            menuC3888m.i();
            arrayListL = menuC3888m.j;
        } else {
            arrayListL = menuC3888m.l();
        }
        return this.f34361b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        boolean z3 = false;
        if (view == null) {
            view = this.f34364e.inflate(this.f34365f, viewGroup, false);
        }
        int i9 = getItem(i7).f34396b;
        int i10 = i7 - 1;
        int i11 = i10 >= 0 ? getItem(i10).f34396b : i9;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f34360a.m() && i9 != i11) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        InterfaceC3870A interfaceC3870A = (InterfaceC3870A) view;
        if (this.f34362c) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC3870A.c(getItem(i7));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
