package com.kwai.network.a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u3 extends op {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(v3 view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract void a(int i7, String str);

    public abstract String g();
}
