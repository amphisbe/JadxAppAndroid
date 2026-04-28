package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ed {
    public JXf(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
    }

    private void ed(com.bytedance.sdk.openadsdk.component.reward.view.JEb jEb) {
        if (jEb == null) {
            return;
        }
        Context context = jEb.getContext();
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(1);
        jEb.addView(ysVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf.setId(NJ.uBq);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 100.0f;
        ysVar.addView(jXf, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf2.setId(NJ.cMH);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        jXf.addView(jXf2, layoutParams2);
        jXf2.addView(ed.ZAy(context));
        if (this.ed.GZ() != 3 && this.ed.GZ() != 5) {
            com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
            pcVar.setId(NJ.nk);
            pcVar.setVisibility(8);
            pcVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(DZJ.ed(context, 28.0f), DZJ.ed(context, 28.0f));
            layoutParams3.gravity = 8388693;
            layoutParams3.rightMargin = DZJ.ed(context, 20.0f);
            layoutParams3.bottomMargin = DZJ.ed(context, 10.0f);
            jXf.addView(pcVar, layoutParams3);
        }
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf3 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf3.setId(NJ.VN);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 0.0f;
        ysVar.addView(jXf3, layoutParams4);
        jXf3.addView(pc.ZAy(context, this.ZAy.ed));
        com.bytedance.sdk.openadsdk.component.reward.view.HFI.ZAy(jXf3, this.ed);
        com.bytedance.sdk.openadsdk.component.reward.view.HFI.ZAy(jXf);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean HFI() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void qQ() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean ys() {
        return false;
    }

    public static boolean ZAy(hjQ hjq) {
        VN.JXf(hjq);
        return VN.JXf(hjq);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.view.JEb jEb) {
        ed(jEb);
    }
}
