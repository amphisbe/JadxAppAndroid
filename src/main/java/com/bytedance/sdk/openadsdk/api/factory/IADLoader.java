package com.bytedance.sdk.openadsdk.api.factory;

import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.common.HFI;

/* JADX INFO: loaded from: classes.dex */
public interface IADLoader<R extends PAGRequest, L extends HFI> {
    void loadAd(String str, R r7, L l9);
}
