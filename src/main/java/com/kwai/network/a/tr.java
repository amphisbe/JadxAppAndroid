package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;
import l8.C3852b;

/* JADX INFO: loaded from: classes3.dex */
public final class tr implements p8.b {
    @Override // p8.b
    public p8.c createKwaiAdLoaderInstance(Object obj) {
        C3852b kwaiRequestConfig = (C3852b) obj;
        Intrinsics.checkNotNullParameter(kwaiRequestConfig, "kwaiRequestConfig");
        return new z4(kwaiRequestConfig);
    }
}
