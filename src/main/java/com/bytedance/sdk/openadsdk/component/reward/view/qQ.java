package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends com.bytedance.sdk.openadsdk.core.ys.pc {
    private float ZAy;

    public qQ(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.pc, android.widget.ImageView, android.view.View
    public void onMeasure(int i7, int i9) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        int i10 = getLayoutParams().width;
        int i11 = getLayoutParams().height;
        float f5 = this.ZAy;
        if (f5 > 0.0f) {
            if (i10 == -2) {
                size = (int) (size2 * f5);
                mode = 1073741824;
            } else if (i11 == -2) {
                size2 = (int) (size / f5);
                mode2 = 1073741824;
            }
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public void setRatio(float f5) {
        this.ZAy = f5;
    }

    public qQ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
