package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.KwaiInitCallback;
import com.kwai.network.sdk.api.SdkConfig;
import com.kwai.network.sdk.core.IKwaiAdSDK;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
public class ts extends s<os, Object, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ps f23355b;

    @Override // com.kwai.network.a.t
    @NonNull
    public String a() {
        return "InitCoreProcess";
    }

    public static /* synthetic */ void a(ps psVar) {
        ((d9) c9.f21864d).b("alliance_sdk_enter_safemode", "");
        psVar.f23053a.f22965c = EnumC3521a.f32384b;
    }

    @Override // com.kwai.network.a.s
    public void a(@Nullable Throwable th) {
        SdkConfig sdkConfig;
        ps psVar = this.f23355b;
        if (psVar == null || (sdkConfig = psVar.f23053a.f22964b) == null) {
            return;
        }
        KwaiInitCallback kwaiInitCallback = sdkConfig.ksInitCallback;
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(th != null ? th.toString() : null);
        kwaiInitCallback.onFail(1001001, sb2.toString());
    }

    @Override // com.kwai.network.a.s
    public void a(@NonNull ps psVar, @NonNull r rVar) {
        this.f23355b = psVar;
        n6.a(psVar.f23053a.f22963a, new F0.r(psVar, 27));
        ServiceManager.init(psVar.f23053a.f22963a);
        C3139f.f22037b = psVar.f23053a.f22964b;
        ServiceManager.register(IKwaiAdSDK.class, new ks());
        ServiceManager.register(f0.class, new ls());
        rVar.a();
        this.f23355b = null;
    }
}
