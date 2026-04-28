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
public class ed extends cMH {
    public ed(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ JXf(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQJXf = super.JXf(context);
        cjQJXf.setTextColor(-1);
        return cjQJXf;
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public void ZAy(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ysVar.setOrientation(1);
        addView(ysVar);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        jXf.setLayoutParams(layoutParams);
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
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int iEd = DZJ.ed(context, 10.0f);
        layoutParams2.leftMargin = iEd;
        layoutParams2.topMargin = iEd;
        layoutParams2.bottomMargin = iEd;
        pAGLogoViewCjQ.setLayoutParams(layoutParams2);
        jXf.addView(pAGLogoViewCjQ);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar2 = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        ysVar2.setLayoutParams(layoutParams3);
        ysVar2.setOrientation(1);
        ysVar2.setGravity(81);
        int iEd2 = DZJ.ed(context, 16.0f);
        ysVar2.setPadding(iEd2, iEd2, iEd2, iEd2);
        ysVar.addView(ysVar2);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setId(NJ.Tw);
        qQVar.setLayoutParams(new LinearLayout.LayoutParams(-2, DZJ.ed(context, 40.0f)));
        qQVar.setGravity(17);
        ysVar2.addView(qQVar);
        uLe uleQQ = qQ(context);
        this.JXf = uleQQ;
        uleQQ.setId(NJ.bhT);
        int iEd3 = DZJ.ed(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iEd3, iEd3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.JXf.setLayoutParams(layoutParams4);
        qQVar.addView(this.JXf);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = ed(context);
        this.f18383pc = cjQEd;
        cjQEd.setId(NJ.JJJ);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, iEd * 2);
        int iEd4 = DZJ.ed(context, 6.0f);
        layoutParams5.leftMargin = iEd4;
        layoutParams5.setMarginStart(iEd4);
        layoutParams5.addRule(1, this.JXf.getId());
        layoutParams5.addRule(17, this.JXf.getId());
        this.f18383pc.setLayoutParams(layoutParams5);
        qQVar.addView(this.f18383pc);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQJXf = JXf(context);
        this.ys = cjQJXf;
        cjQJXf.setId(NJ.DE);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, DZJ.ed(context, 20.0f));
        layoutParams6.addRule(3, this.f18383pc.getId());
        layoutParams6.addRule(8, this.JXf.getId());
        layoutParams6.addRule(17, this.JXf.getId());
        layoutParams6.addRule(1, this.JXf.getId());
        layoutParams6.leftMargin = iEd4;
        layoutParams6.setMarginStart(iEd4);
        this.ys.setLayoutParams(layoutParams6);
        qQVar.addView(this.ys);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQPc = pc(context);
        this.HFI = cjQPc;
        cjQPc.setId(NJ.RUe);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, DZJ.ed(context, 22.0f));
        layoutParams7.topMargin = iEd2;
        this.HFI.setLayoutParams(layoutParams7);
        ysVar2.addView(this.HFI);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = super.ed(context);
        cjQEd.setTextColor(-1);
        cjQEd.setTextSize(2, 13.0f);
        cjQEd.setText("Pangle");
        return cjQEd;
    }

    public ed(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ed(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
