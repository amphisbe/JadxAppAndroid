package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AC implements InterfaceC2979q2 {
    public final List<InterfaceC2980q3> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.core.InterfaceC2979q2
    public final InterfaceC2980q3 A6a(int i7) {
        this.A00.get(i7);
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC2980q3> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2979q2
    public final int size() {
        return this.A00.size();
    }
}
