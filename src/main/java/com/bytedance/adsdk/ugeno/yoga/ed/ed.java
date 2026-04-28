package com.bytedance.adsdk.ugeno.yoga.ed;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.cMH;
import com.bytedance.adsdk.ugeno.yoga.ed.JXf;
import com.bytedance.adsdk.ugeno.yoga.par;
import com.bytedance.adsdk.ugeno.yoga.qQ;

/* JADX INFO: loaded from: classes.dex */
public class ed extends ViewGroup {
    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof ed) {
            throw null;
        }
        cMH cmhZAy = par.ZAy();
        JXf.ZAy(new JXf.ZAy(layoutParams), cmhZAy, view);
        cmhZAy.ZAy(view);
        cmhZAy.ZAy((qQ) new JXf.ed());
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof JXf.ZAy;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new JXf.ZAy(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new JXf.ZAy(layoutParams);
    }

    public cMH getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
