package com.bytedance.sdk.component.adexpress.dynamic.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.Ztl;
import com.bytedance.sdk.component.utils.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class par implements qQ<ViewGroup> {
    private final com.bytedance.sdk.component.adexpress.HFI.cMH ZAy;
    private final FrameLayout ed;

    public par(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys ysVar, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar, String str, String str2) {
        com.bytedance.sdk.component.adexpress.HFI.cMH cmh = new com.bytedance.sdk.component.adexpress.HFI.cMH(context);
        this.ZAy = cmh;
        cmh.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.ed = frameLayout;
        frameLayout.addView(cmh, new FrameLayout.LayoutParams(-2, -2));
        double dKa = qQVar.Ka();
        dKa = dKa == 0.0d ? 1.0d : dKa;
        double dNEt = qQVar.nEt();
        double d9 = dNEt != 0.0d ? dNEt : 1.0d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        if (!"20".equals(str2)) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) ysVar.getDynamicWidth()) * 0.32d * dKa), (int) (((double) ysVar.getDynamicWidth()) * 0.32d * d9));
            layoutParams2.gravity = 17;
            frameLayout.setLayoutParams(layoutParams2);
        } else {
            ZAy(context, frameLayout, qQVar);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 81;
            layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, qQVar.yZ() > 0 ? qQVar.yZ() : com.bytedance.sdk.component.adexpress.pc.ed() ? 0 : 120);
            frameLayout.setLayoutParams(layoutParams3);
            frameLayout.setClipChildren(false);
        }
    }

    private void ZAy(Context context, FrameLayout frameLayout, com.bytedance.sdk.component.adexpress.dynamic.pc.qQ qQVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -Ztl.ZAy(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(hjQ.ed(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, Ztl.ZAy(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(hjQ.ed(context, "tt_splash_brush_mask_hint")));
        if (qQVar != null && !TextUtils.isEmpty(qQVar.Al())) {
            textView2.setText(qQVar.Al());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public ViewGroup JXf() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ed() {
        this.ZAy.HFI();
        ViewParent parent = this.ed.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.ed);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf.qQ
    public void ZAy() {
        this.ZAy.CjQ();
    }
}
