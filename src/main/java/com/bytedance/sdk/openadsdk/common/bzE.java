package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends View {
    private final ZAy ZAy;
    private View ed;

    public interface ZAy {
        View ZAy(Context context);
    }

    public bzE(Context context, ZAy zAy) {
        super(context);
        this.ZAy = zAy;
        ZAy();
    }

    private void ZAy() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private View ed() {
        ZAy zAy;
        if (this.ed == null && (zAy = this.ZAy) != null) {
            this.ed = zAy.ZAy(getContext());
            ZAy(this.ed, (ViewGroup) getParent());
        }
        return this.ed;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        View view = this.ed;
        if (view != null) {
            view.setVisibility(i7);
            return;
        }
        super.setVisibility(i7);
        if (i7 == 0 || i7 == 4) {
            ed();
        }
    }

    private void ZAy(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }
}
