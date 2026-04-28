package com.bytedance.adsdk.ugeno.HFI.ed;

import android.view.View;
import com.bytedance.adsdk.ugeno.CjQ.JXf;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements JXf.ys {
    @Override // com.bytedance.adsdk.ugeno.CjQ.JXf.ys
    public void ZAy(View view, float f5) {
        view.setPivotX(f5 < 0.0f ? view.getWidth() : 0.0f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f5 * 90.0f);
    }
}
