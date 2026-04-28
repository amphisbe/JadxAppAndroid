package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.gson.internal.bind.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3051u extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        try {
            return Long.valueOf(c3517a.P());
        } catch (NumberFormatException e2) {
            throw new com.google.gson.y(e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            c3519c.q();
        } else {
            c3519c.I(number.longValue());
        }
    }
}
