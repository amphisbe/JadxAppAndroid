package com.kwai.network.a;

import j8.C3711b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class wp implements p8.b {
    @Override // p8.b
    public p8.c createKwaiAdLoaderInstance(Object obj) {
        C3711b kwaiRequestConfig = (C3711b) obj;
        Intrinsics.checkNotNullParameter(kwaiRequestConfig, "kwaiRequestConfig");
        return new f4(kwaiRequestConfig);
    }
}
