package com.google.android.gms.internal.ads;

import java.io.IOException;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzy extends IOException {
    public zzzy(Throwable th) {
        super(AbstractC4549a.g("Unexpected ", th.getClass().getSimpleName(), th.getMessage() != null ? ": ".concat(String.valueOf(th.getMessage())) : ""), th);
    }
}
