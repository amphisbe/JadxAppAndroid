package com.bytedance.adsdk.ugeno.HFI.ed;

import android.view.View;
import com.bytedance.adsdk.ugeno.CjQ.JXf;

/* JADX INFO: loaded from: classes.dex */
public class ed implements JXf.ys {
    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.ys
    public void ZAy(View view, float f5) {
        int width = view.getWidth();
        if (f5 < -1.0f || f5 > 1.0f) {
            view.setAlpha(0.0f);
            return;
        }
        if (f5 < 0.0f) {
            view.setTranslationX((-width) * f5);
        } else {
            view.setTranslationX(width);
            view.setTranslationX((-width) * f5);
        }
        view.setAlpha(Math.max(0.0f, 1.0f - Math.abs(f5)));
    }
}
