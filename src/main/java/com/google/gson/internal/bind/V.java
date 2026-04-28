package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class V extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        try {
            return new AtomicInteger(c3517a.K());
        } catch (NumberFormatException e2) {
            throw new com.google.gson.y(e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        c3519c.I(((AtomicInteger) obj).get());
    }
}
