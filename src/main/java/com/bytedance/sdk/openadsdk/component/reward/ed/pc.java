package com.bytedance.sdk.openadsdk.component.reward.ed;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.component.reward.view.QgL;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.widget.cMH;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.bzE;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ed {
    public pc(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        super(zAy);
    }

    private static ImageView JXf(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setScaleType(ImageView.ScaleType.FIT_XY);
        pcVar.setImageResource(hjQ.pc(context, "tt_up_slide"));
        pcVar.setId(NJ.hjQ);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DZJ.ed(context, 18.0f), DZJ.ed(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = DZJ.ed(context, 45.0f);
        pcVar.setLayoutParams(layoutParams);
        return pcVar;
    }

    public static boolean ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        return VN.ed(hjq) || VN.pc(hjq) || VN.ys(hjq);
    }

    private static LinearLayout ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setId(NJ.lw);
        ysVar.setOrientation(1);
        ysVar.setVisibility(8);
        ysVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return ysVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public RFEndCardBackUpLayout CjQ() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean HFI() {
        if (VN.ed(this.ZAy.ed)) {
            return true;
        }
        return (VN.pc(this.ZAy.ed) || VN.ys(this.ZAy.ed)) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void TH() {
        QgL qgL;
        VN vn;
        if (VN.ed(this.ZAy.ed) && (qgL = this.ZAy.OB) != null && (vn = qgL.GEA) != null) {
            if (vn.pc()) {
                this.ZAy.OB.ed(0);
                this.ZAy.NJ.set(true);
            } else {
                this.ZAy.uLe.set(true);
                ZAy(true, false, true, 80);
            }
        }
        if (VN.pc(this.ZAy.ed) || VN.ys(this.ZAy.ed)) {
            ZAy(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void qQ() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public boolean ys() {
        return true;
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        if (VN.ed(hjq)) {
            ZAy(frameLayout, hjq);
        } else if (VN.pc(hjq) || VN.ys(hjq)) {
            ed(frameLayout, hjq);
        } else {
            ed.ZAy(frameLayout, zAy);
        }
    }

    public static void ed(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf.setId(NJ.VN);
        frameLayout.addView(jXf, new FrameLayout.LayoutParams(-1, -1));
        jXf.addView(ZAy(context, hjq));
        LinearLayout linearLayoutEd = ed(context);
        linearLayoutEd.setBackgroundColor(Color.parseColor("#99161823"));
        jXf.addView(linearLayoutEd);
        linearLayoutEd.addView(JXf(context));
        com.bytedance.sdk.openadsdk.component.reward.view.HFI.ZAy(jXf, hjq);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf2.setId(NJ.uBq);
        frameLayout.addView(jXf2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf3 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf3.setId(NJ.cMH);
        jXf2.addView(jXf3, new FrameLayout.LayoutParams(-1, -1));
        jXf3.addView(ed.ZAy(context));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf4 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf4.setId(NJ.YF);
        jXf4.setVisibility(8);
        jXf4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        jXf3.addView(jXf4, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setId(NJ.blP);
        pcVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jXf4.addView(pcVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.HFI.ZAy(jXf2);
        View cmh = new cMH(context);
        cmh.setId(NJ.SEt);
        cmh.setClickable(true);
        cmh.setFocusable(true);
        frameLayout.addView(cmh, new FrameLayout.LayoutParams(-1, -1));
    }

    public static void ZAy(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(1);
        frameLayout.addView(ysVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf.setId(NJ.uBq);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        ysVar.addView(jXf, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf2.setId(NJ.cMH);
        jXf.addView(jXf2, new FrameLayout.LayoutParams(-1, -1));
        jXf2.addView(ed.ZAy(context));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf3 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf3.setId(NJ.YF);
        jXf3.setVisibility(8);
        jXf3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        jXf2.addView(jXf3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setId(NJ.blP);
        pcVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jXf3.addView(pcVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.HFI.ZAy(jXf);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf4 = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf4.setId(NJ.VN);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        ysVar.addView(jXf4, layoutParams3);
        jXf4.addView(ZAy(context, hjq));
        LinearLayout linearLayoutEd = ed(context);
        linearLayoutEd.setBackgroundColor(Color.parseColor("#70161823"));
        jXf4.addView(linearLayoutEd);
        linearLayoutEd.addView(JXf(context));
        com.bytedance.sdk.openadsdk.component.reward.view.HFI.ZAy(jXf4, hjq);
    }

    public static com.bytedance.sdk.component.JEb.HFI ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq) {
        com.bytedance.sdk.component.JEb.HFI hfiEd = com.bytedance.sdk.openadsdk.TH.ZAy.ZAy().ed(hjq);
        if (hfiEd != null) {
            hfiEd.setLpPreRender(true);
            ViewGroup viewGroup = (ViewGroup) hfiEd.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(hfiEd);
            }
        } else {
            hfiEd = new com.bytedance.sdk.component.JEb.HFI(context, true);
            hfiEd.setLayerType(2, null);
        }
        DZJ.ZAy((View) hfiEd, 0);
        hfiEd.setId(NJ.nZD);
        hfiEd.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return hfiEd;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.view.JEb jEb) {
        ZAy(this.ed, jEb, this.ZAy);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ed.ed
    public void ZAy(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy;
        bzE bze;
        if (!VN.pc(this.ZAy.ed) || (bze = (zAy = this.ZAy).th) == null) {
            return;
        }
        bze.ZAy(zAy.ed.blP().ed() * 1000);
    }
}
