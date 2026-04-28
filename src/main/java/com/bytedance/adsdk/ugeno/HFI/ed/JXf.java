package com.bytedance.adsdk.ugeno.HFI.ed;

import android.view.View;
import com.bytedance.adsdk.ugeno.CjQ.JXf;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements JXf.ys {
    final float ZAy = 0.8f;
    final float ed = 0.5f;

    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.ys
    public void ZAy(View view, float f5) {
        float f10 = ((f5 < 0.0f ? 0.19999999f : -0.19999999f) * f5) + 1.0f;
        float f11 = (f5 * (f5 < 0.0f ? 0.5f : -0.5f)) + 1.0f;
        if (f5 < 0.0f) {
            view.setPivotX(view.getWidth());
            view.setPivotY(view.getHeight() / 2);
        } else {
            view.setPivotX(0.0f);
            view.setPivotY(view.getHeight() / 2);
        }
        view.setScaleX(f10);
        view.setScaleY(f10);
        view.setAlpha(Math.abs(f11));
    }
}
