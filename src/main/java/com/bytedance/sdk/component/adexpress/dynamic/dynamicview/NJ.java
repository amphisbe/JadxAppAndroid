package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class NJ extends HFI implements com.bytedance.sdk.component.adexpress.dynamic.ed {
    public NJ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        super(context, dynamicRootView, cjQ);
        ImageView imageView = new ImageView(context);
        this.GEA = imageView;
        imageView.setTag(5);
        addView(this.GEA, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().Vgq()) {
            return;
        }
        this.GEA.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uBq
    public boolean JEb() {
        super.JEb();
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.GEA).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.bzE.mIsMute);
        if (!com.bytedance.sdk.component.adexpress.pc.ed()) {
            ((ImageView) this.GEA).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.pc.CjQ.ZAy(0, Integer.valueOf(this.QgL.Ztl()), new int[]{this.CjQ / 2}, null, null, null));
            return true;
        }
        Drawable drawableZAy = com.bytedance.sdk.component.adexpress.pc.JXf.ZAy(getContext(), this.QgL);
        if (drawableZAy == null) {
            return true;
        }
        ((ImageView) this.GEA).setBackground(drawableZAy);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ed
    public void setSoundMute(boolean z3) {
        ((ImageView) this.GEA).setImageResource(z3 ? com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_reward_full_mute") : com.bytedance.sdk.component.utils.hjQ.pc(getContext(), "tt_reward_full_unmute"));
        if (((ImageView) this.GEA).getDrawable() != null) {
            ((ImageView) this.GEA).getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys
    public boolean ys() {
        return true;
    }
}
