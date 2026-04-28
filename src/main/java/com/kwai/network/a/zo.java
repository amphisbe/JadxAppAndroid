package com.kwai.network.a;

import com.kwai.network.a.c0;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class zo extends c0.a<AllianceSwitchModel> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z6 f23936b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo(z6 z6Var, Class cls) {
        super(cls);
        this.f23936b = z6Var;
    }

    @Override // com.kwai.network.a.c0.b
    public void a(c0.c cVar, Exception exc, c0.b.a httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        gc.a("SwitchDataFetcher", "onFailure httpResponse:" + httpResponse);
    }

    @Override // com.kwai.network.a.c0.b
    public void a(c0.c cVar, Object obj, c0.b.a httpResponse) {
        AllianceSwitchModel allianceSwitchModel = (AllianceSwitchModel) obj;
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        if (allianceSwitchModel != null) {
            this.f23936b.a(allianceSwitchModel);
        }
        gc.a("SwitchDataFetcher", "onResponse response:" + allianceSwitchModel);
    }
}
