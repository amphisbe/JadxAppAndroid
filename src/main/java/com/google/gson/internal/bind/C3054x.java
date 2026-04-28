package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.gson.internal.bind.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3054x extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        String strX = c3517a.X();
        if (strX.length() == 1) {
            return Character.valueOf(strX.charAt(0));
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Expecting character, got: ", strX, "; at ");
        sbK.append(c3517a.s());
        throw new com.google.gson.y(sbK.toString());
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        Character ch = (Character) obj;
        c3519c.Q(ch == null ? null : String.valueOf(ch));
    }
}
