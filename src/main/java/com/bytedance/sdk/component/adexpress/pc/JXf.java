package com.bytedance.sdk.component.adexpress.pc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    public static Drawable ZAy(Context context, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        if (context == null || qQVar == null) {
            return null;
        }
        return ZAy(context, (int) qQ.ZAy(context, qQVar.uLe()), qQVar.NJ(), qQVar.Ztl());
    }

    public static Drawable ZAy(Context context, int i7, int i9, int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i7, i9);
        }
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }
}
