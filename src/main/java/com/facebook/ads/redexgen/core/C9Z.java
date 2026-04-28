package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C9Z implements InterfaceC2836nM, C7D {
    public int A00;
    public int A01;
    public long A02;
    public long A04;
    public C7G A05;
    public C13287m A06;
    public InterfaceC1447Cr A07;
    public boolean A08;
    public boolean A09;
    public C2926or[] A0A;
    public final int A0C;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "D18870411: Adding start stall debug reason")
    public EnumC2502hX A0B = EnumC2502hX.A09;
    public final C6N A0D = new C6N();
    public long A03 = Long.MIN_VALUE;

    public abstract void A1Z();

    public abstract void A1a(long j, boolean z3) throws C9Y;

    public abstract void A1c(C2926or[] c2926orArr, long j, long j9) throws C9Y;

    public C9Z(int i7) {
        this.A0C = i7;
    }

    private final int A1O() {
        return this.A00;
    }

    private void A1P(long j, boolean z3) throws C9Y {
        this.A08 = false;
        this.A02 = j;
        this.A03 = j;
        A1a(j, z3);
    }

    public final int A1Q(long j) {
        return ((InterfaceC1447Cr) C3M.A01(this.A07)).AJI(j - this.A04);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Keep track of the non-adjusted timestamp")
    public final int A1R(C6N c6n, C2848nY c2848nY, int i7) {
        int iAGf = ((InterfaceC1447Cr) C3M.A01(this.A07)).AGf(c6n, c2848nY, i7);
        if (iAGf == -4) {
            if (c2848nY.A05()) {
                this.A03 = Long.MIN_VALUE;
                return this.A08 ? -4 : -3;
            }
            c2848nY.A00 = c2848nY.A01;
            c2848nY.A01 += this.A04;
            this.A03 = Math.max(this.A03, c2848nY.A01);
        } else if (iAGf == -5) {
            C2926or c2926or = (C2926or) C3M.A01(c6n.A00);
            if (c2926or.A0M != Long.MAX_VALUE) {
                c6n.A00 = c2926or.A07().A0s(c2926or.A0M + this.A04).A14();
            }
        }
        return iAGf;
    }

    public final C9Y A1S(Throwable th, C2926or c2926or, int i7) {
        return A1T(th, c2926or, false, i7);
    }

    public final C9Y A1T(Throwable th, C2926or c2926or, boolean z3, int i7) {
        int iA03 = 4;
        if (c2926or != null && !this.A09) {
            this.A09 = true;
            try {
                int formatSupport = AJb(c2926or);
                iA03 = AnonymousClass76.A03(formatSupport);
            } catch (C9Y unused) {
            } catch (Throwable th2) {
                this.A09 = false;
                throw th2;
            }
            this.A09 = false;
        }
        return C9Y.A04(th, getName(), A1O(), c2926or, iA03, z3, i7);
    }

    public final C6N A1U() {
        this.A0D.A00();
        return this.A0D;
    }

    public final C7G A1V() {
        return (C7G) C3M.A01(this.A05);
    }

    public final C13287m A1W() {
        return (C13287m) C3M.A01(this.A06);
    }

    public void A1X() throws C9Y {
    }

    public void A1Y() {
    }

    public void A1b(boolean z3, boolean z7) throws C9Y {
    }

    public final boolean A1d() {
        return A9h() ? this.A08 : ((InterfaceC1447Cr) C3M.A01(this.A07)).AAV();
    }

    public final C2926or[] A1e() {
        return (C2926or[]) C3M.A01(this.A0A);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void A5p() {
        C3M.A08(this.A01 == 1);
        this.A0D.A00();
        this.A01 = 0;
        this.A07 = null;
        this.A0A = null;
        this.A08 = false;
        A1Z();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void A6D(C7G c7g, C2926or[] c2926orArr, InterfaceC1447Cr interfaceC1447Cr, long j, boolean z3, boolean z7, long j9, long j10) throws C9Y {
        C3M.A08(this.A01 == 0);
        this.A05 = c7g;
        this.A01 = 1;
        A1b(z3, z7);
        AHq(c2926orArr, interfaceC1447Cr, j9, j10);
        A1P(j, z3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final C7D A75() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public C6W A8L() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "D18870411: Adding start stall debug reason")
    public final EnumC2502hX A91() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final int A92() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final InterfaceC1447Cr A95() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM, com.facebook.ads.redexgen.core.C7D
    public final int A9F() {
        return this.A0C;
    }

    @Override // com.facebook.ads.redexgen.core.AnonymousClass70
    public void A9a(int i7, Object obj) throws C9Y {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final boolean A9h() {
        return this.A03 == Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void AA1(int i7, C13287m c13287m) {
        this.A00 = i7;
        this.A06 = c13287m;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final boolean AAE() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void ABv() throws IOException {
        ((InterfaceC1447Cr) C3M.A01(this.A07)).ABs();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void AHq(C2926or[] c2926orArr, InterfaceC1447Cr interfaceC1447Cr, long j, long j9) throws C9Y {
        C3M.A08(!this.A08);
        this.A07 = interfaceC1447Cr;
        if (this.A03 == Long.MIN_VALUE) {
            this.A03 = j;
        }
        this.A0A = c2926orArr;
        this.A04 = j9;
        A1c(c2926orArr, j, j9);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void AI2(long j) throws C9Y {
        A1P(j, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void AId() {
        this.A08 = true;
    }

    public int AJd() throws C9Y {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void start() throws C9Y {
        C3M.A08(this.A01 == 1);
        this.A01 = 2;
        A1X();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2836nM
    public final void stop() {
        C3M.A08(this.A01 == 2);
        this.A01 = 1;
        A1Y();
    }
}
