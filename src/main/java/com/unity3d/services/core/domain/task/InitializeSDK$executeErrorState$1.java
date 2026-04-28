package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeSDK", f = "InitializeSDK.kt", l = {120}, m = "executeErrorState-BWLJW6A")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class InitializeSDK$executeErrorState$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitializeSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeSDK$executeErrorState$1(InitializeSDK initializeSDK, d dVar) {
        super(dVar);
        this.this$0 = initializeSDK;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM104executeErrorStateBWLJW6A = this.this$0.m104executeErrorStateBWLJW6A(null, null, null, this);
        return objM104executeErrorStateBWLJW6A == a.f6161a ? objM104executeErrorStateBWLJW6A : new l(objM104executeErrorStateBWLJW6A);
    }
}
