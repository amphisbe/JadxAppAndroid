package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeStateReset", f = "InitializeStateReset.kt", l = {33}, m = "doWork-gIAlu-s$suspendImpl")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class InitializeStateReset$doWork$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitializeStateReset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateReset$doWork$1(InitializeStateReset initializeStateReset, d dVar) {
        super(dVar);
        this.this$0 = initializeStateReset;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM115doWorkgIAlus$suspendImpl = InitializeStateReset.m115doWorkgIAlus$suspendImpl(this.this$0, null, this);
        return objM115doWorkgIAlus$suspendImpl == a.f6161a ? objM115doWorkgIAlus$suspendImpl : new l(objM115doWorkgIAlus$suspendImpl);
    }
}
