package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class W extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        return new AtomicBoolean(c3517a.G());
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        c3519c.R(((AtomicBoolean) obj).get());
    }
}
