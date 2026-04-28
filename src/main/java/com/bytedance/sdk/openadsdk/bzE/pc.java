package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class pc extends cMH {
    public pc(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public void ZAy(Context context) {
        int iEd = DZJ.ed(context, 10.0f);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ysVar.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        ysVar.setOrientation(1);
        ysVar.setPadding(iEd, iEd, iEd, iEd);
        addView(ysVar);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        jXf.setLayoutParams(layoutParams2);
        ysVar.addView(jXf);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXfYs = ys(context);
        this.ZAy = jXfYs;
        jXfYs.setId(NJ.tnr);
        this.ZAy.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        jXf.addView(this.ZAy);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVarHFI = HFI(context);
        this.ed = pcVarHFI;
        pcVarHFI.setId(NJ.NfI);
        this.ed.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        jXf.addView(this.ed);
        PAGLogoView pAGLogoViewCjQ = CjQ(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = iEd;
        layoutParams3.topMargin = iEd;
        layoutParams3.bottomMargin = iEd;
        pAGLogoViewCjQ.setLayoutParams(layoutParams3);
        jXf.addView(pAGLogoViewCjQ);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        qQVar.setLayoutParams(layoutParams4);
        ysVar.addView(qQVar);
        uLe uleQQ = qQ(context);
        this.JXf = uleQQ;
        int i7 = NJ.bhT;
        uleQQ.setId(i7);
        int iEd2 = DZJ.ed(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iEd2, iEd2);
        layoutParams5.addRule(15);
        this.JXf.setLayoutParams(layoutParams5);
        qQVar.addView(this.JXf);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = ed(context);
        this.f18383pc = cjQEd;
        cjQEd.setId(NJ.JJJ);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = iEd;
        layoutParams6.setMarginStart(iEd);
        layoutParams6.addRule(1, i7);
        layoutParams6.addRule(17, i7);
        this.f18383pc.setLayoutParams(layoutParams6);
        qQVar.addView(this.f18383pc);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQPc = pc(context);
        this.HFI = cjQPc;
        cjQPc.setId(NJ.RUe);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(DZJ.ed(context, 100.0f), DZJ.ed(context, 32.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(21);
        layoutParams7.addRule(15);
        this.HFI.setLayoutParams(layoutParams7);
        qQVar.addView(this.HFI);
    }

    public pc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public pc(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
