package com.kwai.network.a;

import com.kwai.network.sdk.api.KwaiInitCallback;
import h8.EnumC3630a;

/* JADX INFO: loaded from: classes3.dex */
public class ms implements KwaiInitCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KwaiInitCallback f22766a;

    public ms(KwaiInitCallback kwaiInitCallback) {
        this.f22766a = kwaiInitCallback;
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onFail(int i7, String str) {
        try {
            if (this.f22766a != null) {
                g7.f22145b.post(new D.m(i7, 6, this));
            }
            gc.d("KsInitCallbackDelegate", "onFail:code " + i7 + " ,msg:" + str);
            ((d9) c9.f21864d).b("alliance_sdk_init_error", "{\"errorCode\":\"" + i7 + "\"}");
        } catch (Exception e2) {
            gc.a(e2);
        }
    }

    @Override // com.kwai.network.sdk.api.KwaiInitCallback
    public void onSuccess() {
        try {
            KwaiInitCallback kwaiInitCallback = this.f22766a;
            if (kwaiInitCallback != null) {
                kwaiInitCallback.getClass();
                g7.f22145b.post(new B(kwaiInitCallback, 1));
            }
            gc.d("KsInitCallbackDelegate", "onSuccess");
            ((d9) c9.f21864d).a("alliance_sdk_init_success", "");
        } catch (Exception e2) {
            gc.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7) {
        EnumC3630a enumC3630aA = m5.a(i7, null);
        this.f22766a.onFail(enumC3630aA.f32819a, enumC3630aA.f32820b);
    }
}
