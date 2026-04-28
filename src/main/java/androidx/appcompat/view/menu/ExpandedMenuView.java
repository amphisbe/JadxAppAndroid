package androidx.appcompat.view.menu;

import a2.f;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import m.C3890o;
import m.InterfaceC3871B;
import m.InterfaceC3887l;
import m.MenuC3888m;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC3887l, InterfaceC3871B, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f9216b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MenuC3888m f9217a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        f fVarZ = f.z(context, attributeSet, f9216b, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) fVarZ.f9077c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(fVarZ.s(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(fVarZ.s(1));
        }
        fVarZ.B();
    }

    @Override // m.InterfaceC3887l
    public final boolean a(C3890o c3890o) {
        return this.f9217a.q(c3890o, null, 0);
    }

    @Override // m.InterfaceC3871B
    public final void d(MenuC3888m menuC3888m) {
        this.f9217a = menuC3888m;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j) {
        a((C3890o) getAdapter().getItem(i7));
    }
}
