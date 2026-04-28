package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class U extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        try {
            return Integer.valueOf(c3517a.K());
        } catch (NumberFormatException e2) {
            throw new com.google.gson.y(e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (((Number) obj) == null) {
            c3519c.q();
        } else {
            c3519c.I(r4.intValue());
        }
    }
}
