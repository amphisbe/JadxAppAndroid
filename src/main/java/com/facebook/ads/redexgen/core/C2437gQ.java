package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2437gQ implements PZ {
    public final /* synthetic */ C13006k A00;
    public final /* synthetic */ PU A01;

    public C2437gQ(C13006k c13006k, PU pu) {
        this.A00 = c13006k;
        this.A01 = pu;
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final Object A58(int i7) {
        PS compatInfo = this.A01.A00(i7);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final List<Object> A6Q(String str, int i7) {
        List<PS> listA03 = this.A01.A03(str, i7);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i9 = 0; i9 < infoCount; i9++) {
            arrayList.add(listA03.get(i9).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final Object A6R(int i7) {
        PS compatInfo = this.A01.A01(i7);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.core.PZ
    public final boolean AGB(int i7, int i9, Bundle bundle) {
        return this.A01.A04(i7, i9, bundle);
    }
}
