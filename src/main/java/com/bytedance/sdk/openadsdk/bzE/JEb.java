package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends cMH {
    public JEb(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ JXf(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQJXf = super.JXf(context);
        cjQJXf.setGravity(16);
        cjQJXf.setMaxWidth(DZJ.ed(context, 153.0f));
        cjQJXf.setTextColor(-1);
        cjQJXf.setTextSize(2, 13.0f);
        return cjQJXf;
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public void ZAy(Context context) {
        int iEd = DZJ.ed(context, 10.0f);
        int iEd2 = DZJ.ed(context, 6.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, DZJ.ed(context, 48.0f));
        layoutParams2.addRule(12);
        qQVar2.setLayoutParams(layoutParams2);
        qQVar2.setBackgroundColor(Color.parseColor("#26000000"));
        qQVar2.setGravity(16);
        qQVar2.setPadding(iEd4, 0, 0, 0);
        qQVar.addView(qQVar2);
        uLe uleQQ = qQ(context);
        this.JXf = uleQQ;
        int i9 = NJ.bhT;
        uleQQ.setId(i9);
        int iEd5 = DZJ.ed(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iEd5, iEd5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = iEd;
        layoutParams3.setMarginStart(iEd);
        this.JXf.setLayoutParams(layoutParams3);
        qQVar2.addView(this.JXf);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i9);
        layoutParams4.addRule(1, i9);
        ysVar.setLayoutParams(layoutParams4);
        ysVar.setGravity(16);
        ysVar.setOrientation(1);
        qQVar2.addView(ysVar);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQEd = ed(context);
        this.f18383pc = cjQEd;
        cjQEd.setId(NJ.JJJ);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(DZJ.ed(context, 130.0f), DZJ.ed(context, 20.0f));
        layoutParams5.leftMargin = iEd2;
        layoutParams5.setMarginStart(iEd2);
        this.f18383pc.setLayoutParams(layoutParams5);
        ysVar.addView(this.f18383pc);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQJXf = JXf(context);
        this.ys = cjQJXf;
        cjQJXf.setId(NJ.DE);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = iEd2;
        layoutParams6.setMarginStart(iEd2);
        this.ys.setLayoutParams(layoutParams6);
        ysVar.addView(this.ys);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQPc = pc(context);
        this.HFI = cjQPc;
        cjQPc.setId(NJ.RUe);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(DZJ.ed(context, 80.0f), DZJ.ed(context, 30.0f));
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = iEd;
        layoutParams7.setMarginEnd(iEd);
        this.HFI.setLayoutParams(layoutParams7);
        qQVar2.addView(this.HFI);
        View viewCjQ = CjQ(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i7);
        layoutParams8.leftMargin = iEd3;
        layoutParams8.bottomMargin = iEd;
        viewCjQ.setLayoutParams(layoutParams8);
        qQVar.addView(viewCjQ);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ ed(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setEllipsize(TextUtils.TruncateAt.END);
        cjQ.setGravity(16);
        cjQ.setMaxWidth(DZJ.ed(context, 153.0f));
        cjQ.setSingleLine();
        cjQ.setText("Pangle");
        cjQ.setTextColor(-1);
        cjQ.setTextSize(2, 14.0f);
        return cjQ;
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public com.bytedance.sdk.openadsdk.core.ys.CjQ pc(Context context) {
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQPc = super.pc(context);
        cjQPc.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_download_corner_bg"));
        cjQPc.setTextSize(2, 14.0f);
        return cjQPc;
    }

    public JEb(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public JEb(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
