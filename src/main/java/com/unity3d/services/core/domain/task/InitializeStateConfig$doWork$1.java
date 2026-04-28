package com.unity3d.services.core.domain.task;

import J9.l;
import N9.d;
import O9.a;
import P9.c;
import P9.e;
import com.unity3d.services.core.domain.task.InitializeStateConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.services.core.domain.task.InitializeStateConfig", f = "InitializeStateConfig.kt", l = {24}, m = "doWork-gIAlu-s")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class InitializeStateConfig$doWork$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InitializeStateConfig this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateConfig$doWork$1(InitializeStateConfig initializeStateConfig, d dVar) {
        super(dVar);
        this.this$0 = initializeStateConfig;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM107doWorkgIAlus = this.this$0.mo99doWorkgIAlus((InitializeStateConfig.Params) null, (d) this);
        return objM107doWorkgIAlus == a.f6161a ? objM107doWorkgIAlus : new l(objM107doWorkgIAlus);
    }
}
