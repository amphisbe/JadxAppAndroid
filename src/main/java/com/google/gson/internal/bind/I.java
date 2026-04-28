package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class I extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        String strX = c3517a.X();
        try {
            return UUID.fromString(strX);
        } catch (IllegalArgumentException e2) {
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Failed parsing '", strX, "' as UUID; at path ");
            sbK.append(c3517a.s());
            throw new com.google.gson.y(sbK.toString(), e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        UUID uuid = (UUID) obj;
        c3519c.Q(uuid == null ? null : uuid.toString());
    }
}
