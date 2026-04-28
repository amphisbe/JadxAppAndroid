package com.google.gson;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() != EnumC3518b.f32370i) {
            return Long.valueOf(c3517a.P());
        }
        c3517a.U();
        return null;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            c3519c.q();
        } else {
            c3519c.Q(number.toString());
        }
    }
}
