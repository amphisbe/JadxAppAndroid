package com.bytedance.adsdk.ugeno.HFI.ed;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.CjQ.JXf;

/* JADX INFO: loaded from: classes.dex */
public class pc implements JXf.ys {
    private String ZAy;

    public void ZAy(String str) {
        this.ZAy = str;
    }

    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.ys
    public void ZAy(View view, float f5) {
        if (f5 < -1.0f || f5 > 1.0f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
            view.setTranslationX(view.getWidth() * (-f5));
            view.setTranslationY(view.getHeight() * f5);
        }
        if (TextUtils.equals(this.ZAy, "cube")) {
            float height = f5 < 0.0f ? view.getHeight() : 0.0f;
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(height);
            view.setRotationX(f5 * (-90.0f));
        }
    }
}
