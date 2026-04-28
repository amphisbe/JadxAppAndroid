package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC1414Bi implements InterfaceC2370fK {
    public final By A00;
    public final EnumC2375fP A01;

    public AbstractC1414Bi(By by, EnumC2375fP enumC2375fP) {
        this.A00 = by;
        this.A01 = enumC2375fP;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2370fK
    public void A45(Map<InterfaceC2353f2, EnumC2375fP> map, Map<SyncModifiableBundle, EnumC2362fC> map2) {
        map.put(this.A00, this.A01);
    }
}
