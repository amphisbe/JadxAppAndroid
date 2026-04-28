package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends cMH {
    public qQ(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public void ZAy(Context context) {
        int iEd = DZJ.ed(context, 10.0f);
        int iEd2 = DZJ.ed(context, 5.0f);
        int iEd3 = DZJ.ed(context, 16.0f);
        int iEd4 = DZJ.ed(context, 15.0f);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        qQVar.setLayoutParams(layoutParams);
        addView(qQVar);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXfYs = ys(context);
        this.ZAy = jXfYs;
        jXfYs.setId(NJ.tnr);
        this.ZAy.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        qQVar.addView(this.ZAy);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVarHFI = HFI(context);
        this.ed = pcVarHFI;
        pcVarHFI.setId(NJ.NfI);
        this.ed.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        qQVar.addView(this.ed);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar2 = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        int i7 = NJ.tbb;
        qQVar2.setId(i7);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, DZJ.ed(context, 60.0f));
        layoutParams2.addRule(12);
        qQVar2.setBackgroundColor(Color.parseColor("#26000000"));
        qQVar2.setLayoutParams(layoutParams2);
        qQVar.addView(qQVar2);
        uLe uleQQ = qQ(context);
        this.JXf = uleQQ;
        int i9 = NJ.bhT;
        uleQQ.setId(i9);
        int iEd5 = DZJ.ed(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iEd5, iEd5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = iEd4;
        layoutParams3.setMarginStart(iEd4);
        this.JXf.setLayoutParams(layoutParams3);
        qQVar2.addView(this.JXf);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = ed(context);
        this.f18383pc = cjQEd;
        cjQEd.setId(NJ.JJJ);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = iEd2;
        layoutParams4.setMarginStart(iEd2);
        layoutParams4.addRule(1, i9);
        layoutParams4.addRule(17, i9);
        this.f18383pc.setLayoutParams(layoutParams4);
        qQVar2.addView(this.f18383pc);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQPc = pc(context);
        this.HFI = cjQPc;
        cjQPc.setId(NJ.RUe);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(DZJ.ed(context, 70.0f), DZJ.ed(context, 36.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = iEd4;
        layoutParams5.setMarginEnd(iEd4);
        this.HFI.setLayoutParams(layoutParams5);
        qQVar2.addView(this.HFI);
        View viewCjQ = CjQ(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i7);
        layoutParams6.leftMargin = iEd3;
        layoutParams6.bottomMargin = iEd;
        viewCjQ.setLayoutParams(layoutParams6);
        qQVar.addView(viewCjQ);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = super.ed(context);
        cjQEd.setGravity(16);
        cjQEd.setMaxWidth(DZJ.ed(context, 150.0f));
        cjQEd.setTextColor(Color.parseColor("#B7B7B7"));
        cjQEd.setTextSize(2, 15.0f);
        cjQEd.setText("APP NAME");
        return cjQEd;
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ pc(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQPc = super.pc(context);
        cjQPc.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_download_corner_bg"));
        cjQPc.setTextSize(2, 14.0f);
        return cjQPc;
    }

    public qQ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public qQ(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
