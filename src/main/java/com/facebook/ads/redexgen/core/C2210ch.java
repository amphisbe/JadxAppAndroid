package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2210ch {
    public final int[] A00(View view, int i7, int i9) {
        QP qp = (QP) view.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(i7, view.getPaddingLeft() + view.getPaddingRight(), qp.width);
        int childWidthSpec = view.getPaddingTop();
        view.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(i9, childWidthSpec + view.getPaddingBottom(), qp.height));
        int childWidthSpec2 = view.getMeasuredWidth();
        int childWidthSpec3 = view.getMeasuredHeight();
        return new int[]{childWidthSpec2 + qp.leftMargin + qp.rightMargin, childWidthSpec3 + qp.bottomMargin + qp.topMargin};
    }
}
