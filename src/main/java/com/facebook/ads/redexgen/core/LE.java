package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LE extends QC<FD> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC1980Xn A03;
    public C2322eX A04;
    public String A05;
    public List<C2216cn> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC2524hy A08;
    public final SF A09;
    public final C2249dL A0A;
    public final US A0B;
    public final C1792Qc A0C;
    public final XH A0D;
    public final C12825s A0E;
    public final C1452Cw A0F;

    public LE(C2249dL c2249dL, List<C2216cn> list, AbstractC2524hy abstractC2524hy, US us, C1792Qc c1792Qc, InterfaceC1980Xn interfaceC1980Xn, String str, C12825s c12825s, C1452Cw c1452Cw) {
        this.A0A = c2249dL;
        this.A0B = us;
        this.A0C = c1792Qc;
        this.A09 = c1792Qc.A11();
        this.A04 = c1792Qc.A1B();
        this.A0D = c1792Qc.A1A();
        this.A03 = interfaceC1980Xn;
        this.A08 = abstractC2524hy;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c12825s;
        this.A0F = c1452Cw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final FD A0F(ViewGroup viewGroup, int i7) {
        return new FD(AbstractC2050a6.A00(new C2086ah(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0T(this.A0F).A0O(this.A0C).A0W(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A21());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0K(FD fd, int i7) {
        C2216cn c2216cn = this.A06.get(i7);
        fd.A0q(this.A04);
        fd.A0p(c2216cn, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A06.size();
    }

    public final void A0O(int i7, int i9, int i10) {
        boolean needsUpdate = i7 != this.A00;
        this.A00 = i7;
        this.A02 = i9;
        this.A01 = i10;
        if (needsUpdate) {
            A0G();
        }
    }

    public final void A0P(C2322eX c2322eX) {
        this.A04 = c2322eX;
    }
}
