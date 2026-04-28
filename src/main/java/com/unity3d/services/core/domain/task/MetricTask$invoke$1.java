package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.MetricTask", f = "MetricTask.kt", l = {24}, m = "invoke-gIAlu-s$suspendImpl")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class MetricTask$invoke$1 extends c {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MetricTask<P, R> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MetricTask$invoke$1(MetricTask<? super P, R> metricTask, d dVar) {
        super(dVar);
        this.this$0 = metricTask;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM117invokegIAlus$suspendImpl = MetricTask.m117invokegIAlus$suspendImpl(this.this$0, null, this);
        return objM117invokegIAlus$suspendImpl == a.f6161a ? objM117invokegIAlus$suspendImpl : new l(objM117invokegIAlus$suspendImpl);
    }
}
