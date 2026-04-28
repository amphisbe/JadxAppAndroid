package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaro extends zzhgc implements Closeable {
    static {
        zzhgj.zzb(zzaro.class);
    }

    public zzaro(zzhgd zzhgdVar, zzarn zzarnVar) throws IOException {
        zze(zzhgdVar, zzhgdVar.zzc(), zzarnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhgc, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final String toString() {
        String string = this.zzc.toString();
        return AbstractC3879d.l(AbstractC3879d.g(7, string), "model(", string, ")");
    }
}
