package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.KwaiInitCallback;

/* JADX INFO: loaded from: classes3.dex */
public class ns implements p<os, u<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KwaiInitCallback f22874a;

    public ns(@NonNull KwaiInitCallback kwaiInitCallback) {
        this.f22874a = kwaiInitCallback;
    }

    @Override // com.kwai.network.a.p
    public void a() {
    }

    @Override // com.kwai.network.a.p
    public void a(@Nullable u<Object> uVar) {
    }

    @Override // com.kwai.network.a.p
    public void a(@Nullable os osVar, @Nullable u<Object> uVar) {
        os osVar2 = osVar;
        KwaiInitCallback kwaiInitCallback = this.f22874a;
        if (kwaiInitCallback != null && osVar2 != null && osVar2.f22966d) {
            kwaiInitCallback.onSuccess();
        }
        y yVar = (y) ServiceManager.get(y.class);
        if (yVar == null) {
            gc.c("Alliance-SdkInitCallback", "exceptionGatherer is null.");
        } else {
            yVar.a();
        }
    }
}
