package com.bytedance.sdk.openadsdk.api;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface PAGExpressAdWrapperListener extends PAGAdWrapperListener {
    void onAdDismissed();

    void onAdShow(View view, int i7);

    void onRenderFail(View view, String str, int i7);

    void onRenderSuccess(View view, float f5, float f10);
}
