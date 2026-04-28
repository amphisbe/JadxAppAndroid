package com.bytedance.sdk.openadsdk.component.JEb;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends com.bytedance.sdk.openadsdk.core.ys.qQ {
    private final com.bytedance.sdk.openadsdk.core.ys.CjQ JXf;
    private final com.bytedance.sdk.openadsdk.core.ys.pc ZAy;
    private final com.bytedance.sdk.openadsdk.core.ys.pc ed;

    public qQ(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int iEd = DZJ.ed(context, 12.0f);
        int iEd2 = DZJ.ed(context, 16.0f);
        int iEd3 = DZJ.ed(context, 20.0f);
        int iEd4 = DZJ.ed(context, 24.0f);
        int iEd5 = DZJ.ed(context, 28.0f);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        this.ZAy = pcVar;
        pcVar.setId(520093713);
        int iEd6 = DZJ.ed(getContext(), 5.0f);
        pcVar.setPadding(iEd6, iEd6, iEd6, iEd6);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        pcVar.setScaleType(scaleType);
        pcVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
        pcVar.setImageResource(hjQ.pc(uLe.ZAy(), "tt_reward_full_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iEd5, iEd5);
        layoutParams.topMargin = iEd3;
        layoutParams.leftMargin = iEd2;
        layoutParams.setMarginStart(iEd2);
        pcVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        this.ed = pcVar2;
        pcVar2.setId(520093714);
        pcVar2.setPadding(iEd6, iEd6, iEd6, iEd6);
        pcVar2.setScaleType(scaleType);
        pcVar2.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ZAy());
        pcVar2.setImageResource(hjQ.pc(uLe.ZAy(), "tt_close_btn"));
        if (pcVar2.getDrawable() != null) {
            pcVar2.getDrawable().setAutoMirrored(true);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iEd5, iEd5);
        layoutParams2.topMargin = iEd3;
        layoutParams2.rightMargin = iEd2;
        layoutParams2.setMarginEnd(iEd2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        pcVar2.setLayoutParams(layoutParams2);
        pcVar2.setVisibility(4);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.JXf = cjQ;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, iEd4);
        layoutParams3.topMargin = iEd3;
        layoutParams3.rightMargin = iEd2;
        layoutParams3.addRule(11);
        layoutParams3.setMarginEnd(iEd2);
        layoutParams3.addRule(21);
        cjQ.setLayoutParams(layoutParams3);
        cjQ.setBackground(com.bytedance.sdk.openadsdk.core.widget.pc.ed());
        cjQ.setGravity(17);
        cjQ.setPadding(iEd, 0, iEd, 0);
        cjQ.setTextColor(-1);
        cjQ.setTextSize(1, 14.0f);
        cjQ.setVisibility(4);
        addView(pcVar);
        addView(cjQ);
        addView(pcVar2);
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getTopCountDown() {
        return this.JXf;
    }

    public View getTopDislike() {
        return this.ZAy;
    }

    public com.bytedance.sdk.openadsdk.core.ys.pc getTopSkip() {
        return this.ed;
    }
}
