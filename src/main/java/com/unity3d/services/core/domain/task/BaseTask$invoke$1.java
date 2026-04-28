package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import com.unity3d.services.core.domain.task.BaseParams;
import com.unity3d.services.core.domain.task.BaseTask;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.BaseTask$DefaultImpls", f = "BaseTask.kt", l = {11}, m = "invoke-gIAlu-s")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class BaseTask$invoke$1<P extends BaseParams, R> extends c {
    int label;
    /* synthetic */ Object result;

    public BaseTask$invoke$1(d dVar) {
        super(dVar);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM101invokegIAlus = BaseTask.DefaultImpls.m101invokegIAlus(null, null, this);
        return objM101invokegIAlus == a.f6161a ? objM101invokegIAlus : new l(objM101invokegIAlus);
    }
}
