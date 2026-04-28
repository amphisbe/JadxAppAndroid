package com.unity3d.ads.core.domain;

import N9.d;
import P9.c;
import P9.e;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$4", f = "LegacyShowUseCase.kt", l = {207, 212}, m = "emit")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class LegacyShowUseCase$invoke$4$emit$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LegacyShowUseCase.AnonymousClass4<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LegacyShowUseCase$invoke$4$emit$1(LegacyShowUseCase.AnonymousClass4<? super T> anonymousClass4, d dVar) {
        super(dVar);
        this.this$0 = anonymousClass4;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((ShowEvent) null, (d) this);
    }
}
