package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1638Kb {
    public final int A00;
    public final String A01;
    public final List<C1637Ka> A02;
    public final byte[] A03;

    public C1638Kb(int i7, String str, List<C1637Ka> list, byte[] bArr) {
        List<C1637Ka> listUnmodifiableList;
        this.A00 = i7;
        this.A01 = str;
        if (list == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        this.A02 = listUnmodifiableList;
        this.A03 = bArr;
    }
}
