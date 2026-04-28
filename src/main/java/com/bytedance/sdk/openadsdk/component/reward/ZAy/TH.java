package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class TH {
    private boolean HFI;
    private final Activity JXf;
    com.bytedance.sdk.openadsdk.component.reward.top.JXf ZAy;
    com.bytedance.sdk.component.adexpress.dynamic.pc ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final ZAy f18433pc;
    private boolean ys = false;

    public TH(ZAy zAy) {
        this.JXf = zAy.DZJ;
        this.f18433pc = zAy;
    }

    public void JXf(boolean z3) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setShowSound(z3);
    }

    public void ZAy() {
        if (this.ys) {
            return;
        }
        this.ys = true;
        ZAy zAy = this.f18433pc;
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = zAy.Gse;
        if (jXf != null) {
            this.ZAy = jXf;
            this.HFI = true;
        } else {
            this.ZAy = (com.bytedance.sdk.openadsdk.component.reward.top.JXf) zAy.pOH.findViewById(com.bytedance.sdk.openadsdk.utils.NJ.OKb);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf2 = this.ZAy;
        if (jXf2 != null) {
            jXf2.ZAy(this.f18433pc.ed);
            if (this.f18433pc.ed.EuA()) {
                ZAy(false);
            } else {
                ZAy(this.f18433pc.ed.PSH());
            }
        }
    }

    public void ed(boolean z3) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.setSoundMute(z3);
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc pcVar = this.ed;
        if (pcVar != null) {
            pcVar.setSoundMute(z3);
        }
    }

    public void pc(boolean z3) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setShowSkip(z3);
    }

    public void ys(boolean z3) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setSkipEnable(z3);
    }

    public void JXf() {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.showSkipButton();
    }

    public void pc() {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.clickSkip();
        }
    }

    public void ys() {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setSkipInvisiable();
    }

    public void ed() {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.showCountDownText();
    }

    public void ZAy(boolean z3) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setShowDislike(z3);
    }

    public void ZAy(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setTime(String.valueOf(str), charSequence);
    }

    public void ZAy(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf;
        if (this.HFI || (jXf = this.ZAy) == null) {
            return;
        }
        jXf.setSkipText(charSequence);
    }

    public void ZAy(String str) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.clickSound(str);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.component.reward.top.ed edVar) {
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.ZAy;
        if (jXf != null) {
            jXf.setListener(edVar);
        }
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc pcVar) {
        this.ed = pcVar;
    }

    public void ZAy(int i7) {
        View viewFindViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.JXf jXf = this.ZAy;
        if (jXf == null || jXf.getITopLayout() == null || i7 == 0 || (viewFindViewById = this.ZAy.getITopLayout().findViewById(520093713)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || viewFindViewById.getWidth() <= 0 || viewFindViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        int width = i7 - (viewFindViewById.getWidth() + iArr[0]);
        if (width < DZJ.ed(this.JXf, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin = (DZJ.ed(this.JXf, 16.0f) - width) + ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin;
            viewFindViewById.requestLayout();
        }
    }
}
