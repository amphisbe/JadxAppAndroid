package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.YF;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private boolean JXf;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ZAy;
    private RFEndCardBackUpLayout ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private YF f18445pc;
    private boolean ys;

    public CjQ(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.ZAy = zAy;
    }

    public void JXf() {
        YF yf = this.f18445pc;
        if (yf != null) {
            yf.ZAy();
        }
    }

    public void ZAy() {
        if (this.JXf) {
            return;
        }
        this.JXf = true;
        RFEndCardBackUpLayout rFEndCardBackUpLayout = (RFEndCardBackUpLayout) this.ZAy.pOH.findViewById(NJ.MG);
        this.ed = rFEndCardBackUpLayout;
        if (rFEndCardBackUpLayout != null) {
            rFEndCardBackUpLayout.init(this.ZAy);
        }
        if (this.ZAy.ed.EuA()) {
            this.f18445pc = new YF(this.ZAy);
        }
    }

    public void ed() {
        this.ys = true;
        DZJ.ZAy((View) this.ed, 0);
    }

    public void pc() {
        YF yf = this.f18445pc;
        if (yf != null) {
            yf.ed();
        }
    }

    public boolean ys() {
        return this.ys;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.ed;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        DZJ.ZAy(rFEndCardBackUpLayout, new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.CjQ.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mFLEndCardBackupContainer");
        YF yf = this.f18445pc;
        if (yf != null) {
            yf.ZAy(ysVar);
        }
    }

    public boolean ZAy(com.bytedance.sdk.openadsdk.component.reward.ZAy.NJ nj) {
        this.ys = true;
        YF yf = this.f18445pc;
        if (yf == null || !yf.ZAy(nj)) {
            return false;
        }
        DZJ.ZAy((View) this.ed, 0);
        return true;
    }

    public void ZAy(int i7) {
        RFEndCardBackUpLayout rFEndCardBackUpLayout = this.ed;
        if (rFEndCardBackUpLayout == null) {
            return;
        }
        rFEndCardBackUpLayout.setShownAdCount(i7);
    }
}
