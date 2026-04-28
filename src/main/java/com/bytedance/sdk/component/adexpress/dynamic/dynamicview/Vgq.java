package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kuaishou.weapon.p0.t;

/* JADX INFO: loaded from: classes.dex */
public class Vgq extends qQ implements com.bytedance.sdk.component.adexpress.dynamic.JXf {
    private boolean VN;
    private boolean ZAy;
    private boolean ed;

    public Vgq(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(cjQ.cMH().ed())) {
            dynamicRootView.setTimedown(this.CjQ);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public void HFI() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.TH.cMH().ed()) && !TextUtils.equals("skip-with-time-countdown", this.TH.cMH().ed())) {
            super.HFI();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.qQ, this.CjQ);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            layoutParams.leftMargin = this.JEb;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qQ, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        if (com.bytedance.sdk.component.adexpress.pc.HFI.ed(this.bzE.getRenderRequest().pc())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.TH.cMH().ed())) {
            ((TextView) this.GEA).setText(String.valueOf((int) Double.parseDouble(this.QgL.cMH())));
            return true;
        }
        ((TextView) this.GEA).setText(((int) Double.parseDouble(this.QgL.cMH())) + t.f21490g);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.JXf
    public void ZAy(CharSequence charSequence, boolean z3, int i7, boolean z7) {
        if (z7 || this.VN) {
            ((TextView) this.GEA).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z3 && this.bzE.getRenderRequest().ZAy() && com.bytedance.sdk.component.adexpress.pc.HFI.ed(this.bzE.getRenderRequest().pc())) {
            if (com.bytedance.sdk.component.adexpress.pc.ed()) {
                ((TextView) this.GEA).setText(i7 + t.f21490g);
            } else {
                ((TextView) this.GEA).setText(String.format(com.bytedance.sdk.component.utils.hjQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), "tt_reward_full_skip"), Integer.valueOf(i7)));
            }
            this.ZAy = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.pc.ed() && !"open_ad".equals(this.bzE.getRenderRequest().pc()) && this.bzE.getRenderRequest().ZAy()) {
            this.VN = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.TH.cMH().ed())) {
            ((TextView) this.GEA).setText(charSequence);
            return;
        }
        ((TextView) this.GEA).setText(((Object) charSequence) + t.f21490g);
        this.ed = true;
        if (this.ZAy) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.QgL.pc() + this.QgL.JXf()) + com.bytedance.sdk.component.adexpress.dynamic.ys.par.ed(((TextView) this.GEA).getText() != null ? r5.toString() : "", this.QgL.ys(), true)[0]), this.CjQ);
            layoutParams.gravity = 8388629;
            this.GEA.setLayoutParams(layoutParams);
            this.ZAy = false;
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        if (TextUtils.isEmpty(((TextView) this.GEA).getText())) {
            setMeasuredDimension(0, this.CjQ);
        }
    }
}
