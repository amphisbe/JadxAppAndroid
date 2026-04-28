package com.bytedance.sdk.openadsdk.core.ZAy;

import com.applovin.impl.N;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.uLe.JXf;
import com.bytedance.sdk.openadsdk.uLe.pc;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.vungle.ads.internal.Constants;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements lw.ZAy {
    private final boolean JXf;
    private final lw.ZAy ZAy;
    private final AdSlot ed;

    public ZAy(lw.ZAy zAy, AdSlot adSlot, boolean z3) {
        this.ZAy = zAy;
        this.ed = adSlot;
        this.JXf = z3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
    public void ZAy(final int i7, final String str) {
        AdSlot adSlot;
        if (this.ZAy != null) {
            if (Dvk.HFI() || !((adSlot = this.ed) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("getads_callback_async", 0) != 1)) {
                this.ZAy.ZAy(i7, str);
            } else {
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ZAy.ZAy.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ZAy.this.ZAy.ZAy(i7, str);
                    }
                });
            }
            if (!this.JXf || this.ed == null) {
                return;
            }
            JXf.JXf(new pc() { // from class: com.bytedance.sdk.openadsdk.core.ZAy.ZAy.2
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e(Constants.LOAD_AD);
                    zAyE.JXf(ZAy.this.ed.getCodeId());
                    zAyE.pc(pOH.JXf(ZAy.this.ed.getDurationSlotType()));
                    zAyE.ZAy(BuildConfig.VERSION_NAME);
                    zAyE.qQ(pOH.ZAy(ZAy.this.ed).toString());
                    return zAyE;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
    public void ZAy(final com.bytedance.sdk.openadsdk.core.model.ZAy zAy, final com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
        AdSlot adSlot;
        if (this.ZAy != null) {
            if (!Dvk.HFI() && ((adSlot = this.ed) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("getads_callback_async", 0) != 1)) {
                Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ZAy.ZAy.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ZAy.this.ZAy.ZAy(zAy, jXf);
                    }
                });
            } else {
                this.ZAy.ZAy(zAy, jXf);
            }
            if (!this.JXf || this.ed == null) {
                return;
            }
            JXf.ed(new pc() { // from class: com.bytedance.sdk.openadsdk.core.ZAy.ZAy.4
                @Override // com.bytedance.sdk.openadsdk.uLe.pc
                public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                    com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e(Constants.LOAD_AD);
                    zAyE.JXf(ZAy.this.ed.getCodeId());
                    zAyE.pc(pOH.JXf(ZAy.this.ed.getDurationSlotType()));
                    zAyE.ZAy(BuildConfig.VERSION_NAME);
                    zAyE.qQ(pOH.ZAy(ZAy.this.ed).toString());
                    return zAyE;
                }
            });
        }
    }
}
