package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes.dex */
class GEA implements TTClientBidding {
    private final CjQ ZAy;

    public GEA(Context context, com.bytedance.sdk.openadsdk.core.model.ZAy zAy, AdSlot adSlot) {
        this.ZAy = new CjQ(context, zAy, adSlot);
    }

    public CjQ ZAy() {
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
}
