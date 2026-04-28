package com.example.shortsky;

import com.bytedance.sdk.shortplay.api.PSSDK;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements PSSDK.PSSDKInitListener {
    @Override // com.bytedance.sdk.shortplay.api.PSSDK.PSSDKInitListener
    public final void onInitFinished(boolean z3, PSSDK.ErrorInfo errorInfo) {
        boolean z7 = App.f19202a;
        y2.g.a("onInitFinished() called with: success = [" + z3 + "], errorInfo = [" + errorInfo + "]");
    }
}
