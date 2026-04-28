package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.sdk.api.SdkConfig;
import g8.EnumC3521a;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class vs extends rs {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23541c = false;

    @Override // com.kwai.network.a.t
    @NonNull
    public String a() {
        return "InitRecoverProcess";
    }

    @Override // com.kwai.network.a.rs
    public int b() {
        return 1001004;
    }

    @Override // com.kwai.network.a.rs
    public void a(List<ys> list) {
        gc.a("InitRecoverProcess", "start");
        list.add(new lt());
    }

    @Override // com.kwai.network.a.rs
    public void b(ps psVar, r rVar) {
        if (!this.f23541c) {
            n6.a(psVar.f23053a.f22963a);
        }
        rVar.a();
    }

    @Override // com.kwai.network.a.rs
    public Boolean a(ps psVar) {
        return Boolean.valueOf(psVar.f23053a.f22965c == EnumC3521a.f32384b);
    }

    @Override // com.kwai.network.a.rs
    public void a(ys ysVar, int i7, String str) {
        ps psVar = this.f23223b;
        if (psVar != null) {
            os osVar = psVar.f23053a;
            osVar.f22966d = false;
            SdkConfig sdkConfig = osVar.f22964b;
            if (sdkConfig != null) {
                sdkConfig.ksInitCallback.onFail(i7, str);
            }
        }
        this.f23541c = true;
    }
}
