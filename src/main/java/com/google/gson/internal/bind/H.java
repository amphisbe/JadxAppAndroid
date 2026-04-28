package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes3.dex */
public final class H extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() != EnumC3518b.f32370i) {
            return InetAddress.getByName(c3517a.X());
        }
        c3517a.U();
        return null;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        InetAddress inetAddress = (InetAddress) obj;
        c3519c.Q(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
