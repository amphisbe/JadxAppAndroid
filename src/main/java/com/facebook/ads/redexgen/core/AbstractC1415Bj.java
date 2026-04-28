package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1415Bj implements InterfaceC2370fK {
    public final EnumC2362fC A00;
    public final AbstractC11871z A01;

    public AbstractC1415Bj(AbstractC11871z abstractC11871z, EnumC2362fC enumC2362fC) {
        this.A01 = abstractC11871z;
        this.A00 = enumC2362fC;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2370fK
    public void A45(Map<InterfaceC2353f2, EnumC2375fP> map, Map<SyncModifiableBundle, EnumC2362fC> map2) {
        map2.put(null, this.A00);
    }
}
