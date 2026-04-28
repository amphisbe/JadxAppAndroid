package m;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.formal.shortsky.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: m.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3883h extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34352a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3884i f34353b;

    public C3883h(C3884i c3884i) {
        this.f34353b = c3884i;
        a();
    }

    public final void a() {
        MenuC3888m menuC3888m = this.f34353b.f34356c;
        C3890o c3890o = menuC3888m.f34386v;
        if (c3890o != null) {
            menuC3888m.i();
            ArrayList arrayList = menuC3888m.j;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (((C3890o) arrayList.get(i7)) == c3890o) {
                    this.f34352a = i7;
                    return;
                }
            }
        }
        this.f34352a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C3890o getItem(int i7) {
        C3884i c3884i = this.f34353b;
        MenuC3888m menuC3888m = c3884i.f34356c;
        menuC3888m.i();
        ArrayList arrayList = menuC3888m.j;
        c3884i.getClass();
        int i9 = this.f34352a;
        if (i9 >= 0 && i7 >= i9) {
            i7++;
        }
        return (C3890o) arrayList.get(i7);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C3884i c3884i = this.f34353b;
        MenuC3888m menuC3888m = c3884i.f34356c;
        menuC3888m.i();
        int size = menuC3888m.j.size();
        c3884i.getClass();
        return this.f34352a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f34353b.f34355b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC3870A) view).c(getItem(i7));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
