package com.facebook.ads.redexgen.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F4 extends QC<C1503Ev> {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC1979Xm A04;
    public InterfaceC1980Xn A05;
    public String A06;
    public List<C2216cn> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC2524hy A0A;
    public final SF A0B;
    public final C2249dL A0C;
    public final US A0D;
    public final XH A0E;
    public final FH A0F;
    public final C2322eX A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public F4(C2249dL c2249dL, List<C2216cn> list, AbstractC2524hy abstractC2524hy, US us, SF sf, C2322eX c2322eX, XH xh, InterfaceC1980Xn interfaceC1980Xn, String str, int i7, int i9, int i10, int i11, FH fh, AbstractC1979Xm abstractC1979Xm) {
        this.A0C = c2249dL;
        this.A0D = us;
        this.A0B = sf;
        this.A0G = c2322eX;
        this.A0E = xh;
        this.A05 = interfaceC1980Xn;
        this.A0A = abstractC2524hy;
        this.A07 = list;
        this.A00 = i7;
        this.A03 = i11;
        this.A06 = str;
        this.A01 = i10;
        this.A02 = i9;
        this.A0F = fh;
        this.A04 = abstractC1979Xm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C1503Ev A0F(ViewGroup viewGroup, int i7) {
        return new C1503Ev(AbstractC2146bf.A00(new C2086ah(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0R(this.A04).A0W(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A21());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.QC
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0K(C1503Ev c1503Ev, int i7) {
        c1503Ev.A0q(this.A07.get(i7), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i7 == 0) {
            c1503Ev.AIV();
            this.A08 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.core.QC
    public final int A0B() {
        return this.A07.size();
    }
}
