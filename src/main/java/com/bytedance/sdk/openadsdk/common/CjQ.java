package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends LinearLayout {
    public CjQ(Context context) {
        super(context);
        ZAy();
    }

    private static ImageView ZAy(Context context, float f5, float f10, float f11, float f12) {
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        pcVar.setClickable(true);
        pcVar.setFocusable(true);
        pcVar.setPadding(DZJ.ed(context, f11), DZJ.ed(context, f12), DZJ.ed(context, f11), DZJ.ed(context, f12));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DZJ.ed(context, 40.0f), DZJ.ed(context, 44.0f));
        if (f5 > 0.0f) {
            layoutParams.leftMargin = DZJ.ed(context, f5);
        }
        if (f10 > 0.0f) {
            layoutParams.rightMargin = DZJ.ed(context, f10);
        }
        pcVar.setLayoutParams(layoutParams);
        return pcVar;
    }

    private void ZAy() {
        Context context = getContext();
        setId(com.bytedance.sdk.openadsdk.utils.NJ.jPh);
        setLayoutParams(new ViewGroup.LayoutParams(-1, DZJ.ed(context, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(view, new LinearLayout.LayoutParams(-1, DZJ.ed(context, 0.5f)));
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        ysVar.setOrientation(0);
        addView(ysVar, new LinearLayout.LayoutParams(-1, DZJ.ed(context, 44.0f)));
        ImageView imageViewZAy = ZAy(context, 16.0f, 0.0f, 14.75f, 12.5f);
        imageViewZAy.setId(com.bytedance.sdk.openadsdk.utils.NJ.aM);
        imageViewZAy.setImageResource(hjQ.pc(context, "tt_ad_arrow_backward"));
        ysVar.addView(imageViewZAy);
        View view2 = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        ysVar.addView(view2, layoutParams);
        ImageView imageViewZAy2 = ZAy(context, 8.0f, 0.0f, 14.75f, 12.5f);
        imageViewZAy2.setId(com.bytedance.sdk.openadsdk.utils.NJ.Gse);
        imageViewZAy2.setImageResource(hjQ.pc(context, "tt_ad_arrow_forward"));
        ysVar.addView(imageViewZAy2);
        View view3 = new View(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, 0);
        layoutParams2.weight = 1.0f;
        ysVar.addView(view3, layoutParams2);
        ImageView imageViewZAy3 = ZAy(context, 8.0f, 0.0f, 10.0f, 12.0f);
        imageViewZAy3.setId(com.bytedance.sdk.openadsdk.utils.NJ.Yh);
        imageViewZAy3.setImageResource(hjQ.pc(context, "tt_ad_refresh"));
        ysVar.addView(imageViewZAy3);
        View view4 = new View(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        ysVar.addView(view4, layoutParams3);
        ImageView imageViewZAy4 = ZAy(context, 0.0f, 16.0f, 9.0f, 11.0f);
        imageViewZAy4.setId(com.bytedance.sdk.openadsdk.utils.NJ.TGa);
        imageViewZAy4.setImageResource(hjQ.pc(context, "tt_ad_link"));
        ysVar.addView(imageViewZAy4);
    }
}
