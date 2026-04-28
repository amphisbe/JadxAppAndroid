package com.bytedance.sdk.openadsdk.bzE;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends com.bytedance.sdk.openadsdk.core.ys.qQ {
    public QgL(Context context) {
        this(context, null);
    }

    private void ZAy(Context context) {
        setId(NJ.Zj);
        setVisibility(8);
        setBackgroundColor(Color.parseColor("#7f000000"));
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(getContext());
        pcVar.setId(NJ.Ey);
        pcVar.setScaleType(ImageView.ScaleType.CENTER_CROP);
        pcVar.setImageTintMode(PorterDuff.Mode.SRC_OVER);
        pcVar.setImageTintList(ColorStateList.valueOf(Color.parseColor("#7f000000")));
        pcVar.setBackgroundColor(Color.parseColor("#7f000000"));
        pcVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(pcVar);
        com.bytedance.sdk.openadsdk.core.ys.qQ qQVar = new com.bytedance.sdk.openadsdk.core.ys.qQ(context);
        qQVar.setId(NJ.Ds);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        qQVar.setLayoutParams(layoutParams);
        addView(qQVar);
        int iEd = DZJ.ed(context, 44.0f);
        com.bytedance.sdk.openadsdk.core.widget.ZAy zAy = new com.bytedance.sdk.openadsdk.core.widget.ZAy(context);
        int i7 = NJ.NK;
        zAy.setId(i7);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iEd, iEd);
        layoutParams2.addRule(14);
        zAy.setLayoutParams(layoutParams2);
        zAy.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        qQVar.addView(zAy);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setId(NJ.bE);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iEd, iEd);
        layoutParams3.addRule(8, i7);
        layoutParams3.addRule(19, i7);
        layoutParams3.addRule(5, i7);
        layoutParams3.addRule(7, i7);
        layoutParams3.addRule(18, i7);
        layoutParams3.addRule(6, i7);
        layoutParams3.addRule(14);
        cjQ.setLayoutParams(layoutParams3);
        cjQ.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_circle_solid_mian"));
        cjQ.setGravity(17);
        cjQ.setTextColor(-1);
        cjQ.setTextSize(2, 19.0f);
        cjQ.setTypeface(Typeface.defaultFromStyle(1));
        cjQ.setVisibility(8);
        qQVar.addView(cjQ);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ2 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        int i9 = NJ.Bc;
        cjQ2.setId(i9);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, i7);
        layoutParams4.addRule(14);
        layoutParams4.topMargin = DZJ.ed(context, 6.0f);
        cjQ2.setLayoutParams(layoutParams4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        cjQ2.setEllipsize(truncateAt);
        cjQ2.setMaxLines(1);
        cjQ2.setTextColor(-1);
        cjQ2.setTextSize(2, 12.0f);
        qQVar.addView(cjQ2);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ3 = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ3.setId(NJ.XC);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(DZJ.ed(context, 100.0f), DZJ.ed(context, 28.0f));
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, i9);
        layoutParams5.topMargin = DZJ.ed(context, 20.0f);
        cjQ3.setLayoutParams(layoutParams5);
        cjQ3.setMinWidth(DZJ.ed(context, 72.0f));
        cjQ3.setMaxLines(1);
        cjQ3.setEllipsize(truncateAt);
        cjQ3.setTextColor(-1);
        cjQ3.setTextSize(2, 14.0f);
        cjQ3.setBackground(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_ad_cover_btn_begin_bg"));
        cjQ3.setGravity(17);
        int iEd2 = DZJ.ed(context, 10.0f);
        int iEd3 = DZJ.ed(context, 2.0f);
        cjQ3.setPadding(iEd2, iEd3, iEd2, iEd3);
        cjQ3.setVisibility(8);
        qQVar.addView(cjQ3);
    }

    public QgL(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QgL(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        ZAy(context);
    }
}
