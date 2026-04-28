package com.zhpan.bannerview.provider;

import N.i;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import u9.C4508a;

/* JADX INFO: loaded from: classes4.dex */
public class ScrollDurationManger extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayoutManager f30893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30894b;

    public ScrollDurationManger(ViewPager2 viewPager2, int i7, LinearLayoutManager linearLayoutManager) {
        super(viewPager2.getContext(), linearLayoutManager.getOrientation(), false);
        this.f30894b = i7;
        this.f30893a = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        LinearLayoutManager linearLayoutManager = this.f30893a;
        try {
            Method declaredMethod = linearLayoutManager.getClass().getDeclaredMethod("calculateExtraLayoutSpace", state.getClass(), iArr.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(linearLayoutManager, state, iArr);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            e2.printStackTrace();
            e2.getMessage();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, i iVar) {
        this.f30893a.onInitializeAccessibilityNodeInfo(recycler, state, iVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean performAccessibilityAction(RecyclerView.Recycler recycler, RecyclerView.State state, int i7, Bundle bundle) {
        return this.f30893a.performAccessibilityAction(recycler, state, i7, bundle);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z7) {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i7) {
        C4508a c4508a = new C4508a(this, recyclerView.getContext());
        c4508a.setTargetPosition(i7);
        startSmoothScroll(c4508a);
    }
}
