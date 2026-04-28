package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import com.unity3d.services.core.domain.task.InitializeStateError;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeStateError", f = "InitializeStateError.kt", l = {27}, m = "doWork-gIAlu-s")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class InitializeStateError$doWork$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitializeStateError this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateError$doWork$1(InitializeStateError initializeStateError, d dVar) {
        super(dVar);
        this.this$0 = initializeStateError;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM111doWorkgIAlus = this.this$0.mo99doWorkgIAlus((InitializeStateError.Params) null, (d) this);
        return objM111doWorkgIAlus == a.f6161a ? objM111doWorkgIAlus : new l(objM111doWorkgIAlus);
    }
}
