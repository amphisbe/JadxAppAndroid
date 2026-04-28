package com.bytedance.sdk.openadsdk.core.cMH.ed;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: loaded from: classes.dex */
public class ys extends com.bytedance.adsdk.ugeno.ed.JXf<FrameLayout> {
    public ys(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public FrameLayout ZAy() {
        FrameLayout frameLayout = new FrameLayout(this.ed);
        com.bytedance.sdk.openadsdk.core.model.ed edVar = new com.bytedance.sdk.openadsdk.core.model.ed();
        edVar.ZAy(true);
        PAGLogoView pAGLogoView = new PAGLogoView(this.ed);
        pAGLogoView.initData(edVar);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
    }
}
