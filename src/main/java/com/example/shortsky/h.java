package com.example.shortsky;

import com.example.shortsky.model.LanguageModel;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LanguageModel f19245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Config f19247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Config config, N9.d dVar) {
        super(dVar);
        this.f19247c = config;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f19246b = obj;
        this.f19248d |= Integer.MIN_VALUE;
        return this.f19247c.switchLanguage(null, this);
    }
}
