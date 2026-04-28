package com.bytedance.sdk.openadsdk.JXf;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class par extends View {
    private final int ZAy;

    public par(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        setMeasuredDimension(getMeasuredWidth(), this.ZAy);
    }

    public par(Context context, int i7) {
        super(context);
        setBackgroundColor(i7);
        this.ZAy = DZJ.ed(getContext(), 0.66f);
    }
}
