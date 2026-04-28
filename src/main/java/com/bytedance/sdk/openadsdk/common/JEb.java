package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends RelativeLayout {
    public JEb(Context context) {
        super(context);
        ZAy();
    }

    private void ZAy() {
        setId(com.bytedance.sdk.openadsdk.utils.NJ.nEt);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, DZJ.ed(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        int i7 = com.bytedance.sdk.openadsdk.utils.NJ.cA;
        pcVar.setId(i7);
        pcVar.setClickable(true);
        pcVar.setFocusable(true);
        pcVar.setPadding(DZJ.ed(context, 12.0f), DZJ.ed(context, 14.0f), DZJ.ed(context, 12.0f), DZJ.ed(context, 14.0f));
        pcVar.setImageResource(hjQ.pc(context, "tt_ad_xmark"));
        addView(pcVar, new RelativeLayout.LayoutParams(DZJ.ed(context, 40.0f), DZJ.ed(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.ys.pc pcVar2 = new com.bytedance.sdk.openadsdk.core.ys.pc(context);
        int i9 = com.bytedance.sdk.openadsdk.utils.NJ.th;
        pcVar2.setId(i9);
        pcVar2.setPadding(DZJ.ed(context, 8.0f), DZJ.ed(context, 10.0f), DZJ.ed(context, 8.0f), DZJ.ed(context, 10.0f));
        pcVar2.setImageResource(hjQ.pc(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(DZJ.ed(context, 40.0f), DZJ.ed(context, 44.0f));
        layoutParams.addRule(11);
        addView(pcVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(context);
        cjQ.setId(com.bytedance.sdk.openadsdk.utils.NJ.Re);
        cjQ.setSingleLine(true);
        cjQ.setEllipsize(TextUtils.TruncateAt.END);
        cjQ.setGravity(17);
        cjQ.setTextColor(Color.parseColor("#222222"));
        cjQ.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(DZJ.ed(context, 191.0f), DZJ.ed(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i9);
        layoutParams2.addRule(1, i7);
        int iEd = DZJ.ed(context, 10.0f);
        layoutParams2.leftMargin = iEd;
        layoutParams2.rightMargin = iEd;
        addView(cjQ, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.HFI hfi = new com.bytedance.sdk.openadsdk.core.ys.HFI(context, null, R.style.Widget.ProgressBar.Horizontal);
        hfi.setId(com.bytedance.sdk.openadsdk.utils.NJ.ju);
        hfi.setProgress(1);
        hfi.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, DZJ.ed(context, 2.0f));
        layoutParams3.addRule(12);
        addView(hfi, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, DZJ.ed(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }
}
