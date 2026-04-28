package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends com.bytedance.sdk.openadsdk.core.ys.qQ {
    public GEA(Context context) {
        this(context, null);
    }

    private void ZAy(Context context) {
        setId(NJ.UK);
        setBackgroundColor(Color.parseColor("#00000000"));
        setGravity(16);
        setVisibility(8);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        int i7 = NJ.ae;
        cjQ.setId(i7);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        cjQ.setLayoutParams(layoutParams);
        cjQ.setIncludeFontPadding(false);
        cjQ.setText(hjQ.ZAy(context, "tt_video_without_wifi_tips"));
        cjQ.setTextColor(Color.parseColor("#cacaca"));
        cjQ.setTextSize(2, 14.0f);
        addView(cjQ);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setId(NJ.GZ);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, i7);
        layoutParams2.addRule(13);
        qQVar.setLayoutParams(layoutParams2);
        addView(qQVar);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setId(NJ.bZe);
        int iEd = DZJ.ed(context, 44.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iEd, iEd);
        layoutParams3.addRule(15);
        pcVar.setLayoutParams(layoutParams3);
        pcVar.setImageDrawable(hjQ.JXf(context, "tt_new_play_video"));
        pcVar.setScaleType(ImageView.ScaleType.FIT_XY);
        qQVar.addView(pcVar);
    }

    public GEA(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GEA(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ZAy(context);
    }
}
