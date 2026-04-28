package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ms extends HFI implements com.bytedance.sdk.component.adexpress.dynamic.ys {
    boolean VN;
    TextView ZAy;
    FrameLayout ed;

    public ms(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        this.VN = false;
        View view = new View(context);
        this.GEA = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.ZAy = new TextView(context);
        this.ed = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.ZAy.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.ZAy.setBackground(gradientDrawable);
        this.ZAy.setTextSize(10.0f);
        this.ZAy.setGravity(17);
        this.ZAy.setTextColor(-1);
        this.ZAy.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            addView(this.ed, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.ZAy);
        addView(this.GEA, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
            addView(this.ed, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.ed;
        dynamicRootView.setVideoListener(this);
    }

    private void JXf(View view) {
        if (view == this.ZAy || view == ((HFI) this).blP) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.ZAy.HFI)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i7 = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i7 >= viewGroup.getChildCount()) {
                return;
            }
            JXf(viewGroup.getChildAt(i7));
            i7++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        double dYs = 0.0d;
        double dPc = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQQgL = this.TH; cjQQgL != null; cjQQgL = cjQQgL.QgL()) {
            double dHFI = dPc + ((double) cjQQgL.HFI());
            double dQQ = dYs + ((double) cjQQgL.qQ());
            dPc = dHFI - ((double) cjQQgL.pc());
            dYs = dQQ - ((double) cjQQgL.ys());
        }
        try {
            float f5 = (float) dPc;
            int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), f5);
            int iZAy2 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), f5 + this.ys);
            if (com.bytedance.sdk.component.adexpress.pc.ed.ZAy(getContext())) {
                int dynamicWidth = ((YF) this.bzE.getChildAt(0)).getDynamicWidth();
                int i7 = dynamicWidth - iZAy2;
                iZAy2 = dynamicWidth - iZAy;
                iZAy = i7;
            }
            if ("open_ad".equals(this.bzE.getRenderRequest().pc())) {
                this.bzE.videoView = this.ed;
            } else {
                float f10 = (float) dYs;
                ((YF) this.bzE.getChildAt(0)).ZAy.ZAy(iZAy, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), f10), iZAy2, (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), f10 + this.HFI));
            }
        } catch (Exception unused) {
        }
        this.bzE.updateRenderInfoForVideo(dPc, dYs, this.ys, this.HFI, this.QgL.GEA());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ys
    public void ZAy() {
        this.ZAy.setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ys
    public void setTimeUpdate(int i7) {
        if (!this.TH.cMH().ys().Mr() || i7 <= 0 || this.VN) {
            this.VN = true;
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                JXf(getChildAt(i9));
            }
            this.ZAy.setVisibility(8);
            return;
        }
        String strM = AbstractC3879d.m(i7 >= 60 ? "0" + (i7 / 60) : "00", ":");
        int i10 = i7 % 60;
        this.ZAy.setText(i10 > 9 ? strM + i10 : strM + "0" + i10);
        this.ZAy.setVisibility(0);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public boolean ys() {
        return true;
    }
}
