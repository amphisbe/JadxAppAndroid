package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import m.InterfaceC3871B;
import m.MenuC3888m;

/* JADX INFO: loaded from: classes3.dex */
public class NavigationMenuView extends RecyclerView implements InterfaceC3871B {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
    }

    @Override // m.InterfaceC3871B
    public final void d(MenuC3888m menuC3888m) {
    }

    public int getWindowAnimations() {
        return 0;
    }
}
