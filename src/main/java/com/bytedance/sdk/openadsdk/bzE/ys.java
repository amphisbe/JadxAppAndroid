package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class ys extends cMH {
    private com.bytedance.sdk.openadsdk.core.ys.CjQ CjQ;
    private com.bytedance.sdk.openadsdk.core.ys.pc qQ;

    public ys(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.bzE.cMH
    public void ZAy(Context context) {
        int iEd = DZJ.ed(context, 6.0f);
        setPadding(iEd, iEd, iEd, iEd);
        com.bytedance.sdk.openadsdk.core.ys.JXf jXfYs = ys(context);
        this.ZAy = jXfYs;
        jXfYs.setId(NJ.tnr);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int iEd2 = DZJ.ed(context, 26.0f);
        layoutParams.topMargin = iEd2;
        this.ZAy.setLayoutParams(layoutParams);
        addView(this.ZAy);
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        this.qQ = pcVar;
        pcVar.setId(NJ.JA);
        this.qQ.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = iEd2;
        this.qQ.setLayoutParams(layoutParams2);
        addView(this.qQ);
        PAGLogoView pAGLogoViewCjQ = CjQ(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        int iEd3 = DZJ.ed(context, 10.0f);
        layoutParams3.leftMargin = iEd3;
        layoutParams3.topMargin = iEd3;
        layoutParams3.bottomMargin = iEd3;
        pAGLogoViewCjQ.setLayoutParams(layoutParams3);
        addView(pAGLogoViewCjQ);
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        ysVar.setOrientation(0);
        ysVar.setGravity(17);
        addView(ysVar);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        this.CjQ = cjQ;
        cjQ.setId(NJ.gK);
        this.CjQ.setEllipsize(TextUtils.TruncateAt.END);
        this.CjQ.setMaxLines(1);
        this.CjQ.setTextColor(-1);
        this.CjQ.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.CjQ.setLayoutParams(layoutParams4);
        ysVar.addView(this.CjQ);
    }

    public com.bytedance.sdk.openadsdk.core.ys.CjQ getTtBuDescTV() {
        return this.CjQ;
    }

    public com.bytedance.sdk.openadsdk.core.ys.pc getTtBuImg() {
        return this.qQ;
    }

    public ys(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ys(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
