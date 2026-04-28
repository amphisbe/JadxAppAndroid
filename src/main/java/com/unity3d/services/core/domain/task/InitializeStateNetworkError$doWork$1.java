package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import com.unity3d.services.core.domain.task.InitializeStateNetworkError;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeStateNetworkError", f = "InitializeStateNetworkError.kt", l = {33}, m = "doWork-gIAlu-s")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class InitializeStateNetworkError$doWork$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitializeStateNetworkError this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateNetworkError$doWork$1(InitializeStateNetworkError initializeStateNetworkError, d dVar) {
        super(dVar);
        this.this$0 = initializeStateNetworkError;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo99doWorkgIAlus = this.this$0.mo99doWorkgIAlus((InitializeStateNetworkError.Params) null, (d) this);
        return objMo99doWorkgIAlus == a.f6161a ? objMo99doWorkgIAlus : new l(objMo99doWorkgIAlus);
    }
}
