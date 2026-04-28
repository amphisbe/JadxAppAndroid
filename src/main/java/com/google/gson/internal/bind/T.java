package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class T extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        try {
            int iK = c3517a.K();
            if (iK <= 65535 && iK >= -32768) {
                return Short.valueOf((short) iK);
            }
            StringBuilder sbQ = AbstractC3879d.q(iK, "Lossy conversion from ", " to short; at path ");
            sbQ.append(c3517a.s());
            throw new com.google.gson.y(sbQ.toString());
        } catch (NumberFormatException e2) {
            throw new com.google.gson.y(e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        if (((Number) obj) == null) {
            c3519c.q();
        } else {
            c3519c.I(r4.shortValue());
        }
    }
}
