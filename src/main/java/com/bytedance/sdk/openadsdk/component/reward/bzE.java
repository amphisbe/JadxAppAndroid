package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes.dex */
class bzE implements TTClientBidding {
    private final HFI ZAy;

    public bzE(Context context, com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        this.ZAy = new HFI(context, zAy);
    }

    public HFI ZAy() {
        return this.ZAy;
    }

    public void ed() {
        this.ZAy.ZAy();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d9, String str, String str2) {
        this.ZAy.loss(d9, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d9) {
        this.ZAy.win(d9);
    }

    public void ZAy(boolean z3) {
        this.ZAy.ZAy(z3);
    }
}
