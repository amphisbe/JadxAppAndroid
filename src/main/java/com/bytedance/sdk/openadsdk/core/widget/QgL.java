package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends com.bytedance.sdk.openadsdk.core.ys.JXf {
    public float ZAy;

    public QgL(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ys.JXf, android.widget.FrameLayout, android.view.View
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public void setRatio(float f5) {
        this.ZAy = f5;
    }

    public QgL(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QgL(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.ZAy = 0.0f;
    }
}
