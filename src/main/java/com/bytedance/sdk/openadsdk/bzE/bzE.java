package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends com.bytedance.sdk.openadsdk.core.ys.qQ {
    public bzE(Context context) {
        this(context, null);
    }

    private void ZAy(Context context) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int iEd = DZJ.ed(context, 60.0f);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(context);
        jXf.setId(NJ.EQP);
        jXf.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        jXf.setBackgroundColor(0);
        addView(jXf);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setId(NJ.Mr);
        pcVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        pcVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        jXf.addView(pcVar);
        com.bytedance.sdk.openadsdk.core.ys.HFI hfi = new com.bytedance.sdk.openadsdk.core.ys.HFI(context);
        hfi.setId(NJ.Jve);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iEd, iEd);
        layoutParams.gravity = 17;
        hfi.setLayoutParams(layoutParams);
        hfi.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_video_loading_progress_bar"));
        jXf.addView(hfi);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar2.setId(NJ.NNl);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        pcVar2.setLayoutParams(layoutParams2);
        pcVar2.setScaleType(ImageView.ScaleType.CENTER);
        pcVar2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_play_movebar_textpage"));
        pcVar2.setVisibility(8);
        addView(pcVar2);
        View qgL = new QgL(context);
        qgL.setId(NJ.Zj);
        qgL.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(qgL);
    }

    public bzE(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public bzE(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ZAy(context);
    }
}
