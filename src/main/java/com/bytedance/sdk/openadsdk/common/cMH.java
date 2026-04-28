package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class cMH extends RelativeLayout {
    public cMH(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        Context context = getContext();
        int iEd = DZJ.ed(context, 12.0f);
        setLayoutParams(new ViewGroup.LayoutParams(-1, DZJ.ed(context, 44.0f)));
        setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setId(520093720);
        pcVar.setClickable(true);
        pcVar.setFocusable(true);
        pcVar.setImageDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_leftbackicon_selector"));
        int iEd2 = DZJ.ed(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iEd2, iEd2);
        layoutParams.leftMargin = iEd;
        layoutParams.addRule(15);
        addView(pcVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar2.setId(520093716);
        pcVar2.setClickable(true);
        pcVar2.setFocusable(true);
        pcVar2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_titlebar_close_seletor"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iEd2, iEd2);
        layoutParams2.leftMargin = iEd;
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 520093720);
        addView(pcVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar3 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        int i7 = com.bytedance.sdk.openadsdk.utils.NJ.qzz;
        pcVar3.setId(i7);
        pcVar3.setImageDrawable(hjQ.JXf(context, "tt_ad_feedback_new"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iEd2, iEd2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = iEd;
        addView(pcVar3, layoutParams3);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setId(com.bytedance.sdk.openadsdk.utils.NJ.pNG);
        cjQ.setSingleLine(true);
        cjQ.setEllipsize(TextUtils.TruncateAt.END);
        cjQ.setGravity(17);
        cjQ.setTextColor(-16777216);
        cjQ.setTextSize(1, 16.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(DZJ.ed(context, 240.0f), -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, 520093716);
        layoutParams4.addRule(0, i7);
        int iEd3 = DZJ.ed(context, 25.0f);
        layoutParams4.rightMargin = iEd3;
        layoutParams4.leftMargin = iEd3;
        addView(cjQ, layoutParams4);
    }
}
