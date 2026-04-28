package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.HFI;

/* JADX INFO: loaded from: classes.dex */
public interface PAGLoadListener<Ad> extends HFI {
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.HFI
    void onError(int i7, String str);
}
