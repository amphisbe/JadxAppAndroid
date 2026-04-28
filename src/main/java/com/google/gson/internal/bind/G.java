package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: loaded from: classes3.dex */
public final class G extends com.google.gson.H {
    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        if (c3517a.Z() == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        try {
            String strX = c3517a.X();
            if (strX.equals("null")) {
                return null;
            }
            return new URI(strX);
        } catch (URISyntaxException e2) {
            throw new com.google.gson.t(e2);
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        URI uri = (URI) obj;
        c3519c.Q(uri == null ? null : uri.toASCIIString());
    }
}
