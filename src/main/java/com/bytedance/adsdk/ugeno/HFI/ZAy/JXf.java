package com.bytedance.adsdk.ugeno.HFI.ZAy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy {
    public JXf(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.HFI.ZAy.ZAy
    public Drawable ed(int i7) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i7);
        return gradientDrawable;
    }
}
