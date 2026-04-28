package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2581iz implements InterfaceC12574t {
    public InterfaceC1676Ln A02;
    public long A01 = 5242880;
    public int A00 = CacheDataSink.DEFAULT_BUFFER_SIZE;

    public final C2581iz A00(InterfaceC1676Ln interfaceC1676Ln) {
        this.A02 = interfaceC1676Ln;
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12574t
    public final C2580iy A59() {
        return new C2580iy((InterfaceC1676Ln) C3M.A01(this.A02), this.A01, this.A00);
    }
}
