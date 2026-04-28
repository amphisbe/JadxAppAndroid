package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class KP {
    public static String[] A0G = {"4S0ZR9", "9atY4pLS3", "JCkQ", "0FGnuhRUJbXFjAeocMQA4", "Bc2FjzyWuEwoYoDKosvue", "DSb6itpNp95G1DjaOdl5F45O", "d2IfSwPvc8yd2jGVLBTV47FBT3G8Pl4J", "SXUDcryZ"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public C1549Gp A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public KP() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A00(KP kp) {
        if (!this.A0F) {
            return false;
        }
        if (!kp.A0F) {
            return true;
        }
        C1549Gp c1549Gp = (C1549Gp) C3M.A02(this.A09);
        C1549Gp spsData = kp.A09;
        C1549Gp otherSpsData = (C1549Gp) C3M.A02(spsData);
        if (this.A03 == kp.A03 && this.A07 == kp.A07 && this.A0C == kp.A0C && ((!this.A0B || !kp.A0B || this.A0A == kp.A0A) && ((this.A05 == kp.A05 || (this.A05 != 0 && kp.A05 != 0)) && ((c1549Gp.A07 != 0 || otherSpsData.A07 != 0 || (this.A06 == kp.A06 && this.A02 == kp.A02)) && ((c1549Gp.A07 != 1 || otherSpsData.A07 != 1 || (this.A00 == kp.A00 && this.A01 == kp.A01)) && this.A0E == kp.A0E))))) {
            boolean z3 = this.A0E;
            if (A0G[6].charAt(8) == '9') {
                throw new RuntimeException();
            }
            A0G[6] = "vYoSPXEMP2H1rloX7Zmdh99svIQCcR37";
            if (!z3 || this.A04 == kp.A04) {
                return false;
            }
        }
        return true;
    }

    public final void A02() {
        this.A0D = false;
        this.A0F = false;
    }

    public final void A03(int i7) {
        this.A08 = i7;
        this.A0D = true;
    }

    public final void A04(C1549Gp c1549Gp, int i7, int i9, int i10, int i11, boolean z3, boolean z7, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16) {
        this.A09 = c1549Gp;
        this.A05 = i7;
        this.A08 = i9;
        this.A03 = i10;
        this.A07 = i11;
        this.A0C = z3;
        this.A0B = z7;
        this.A0A = z10;
        this.A0E = z11;
        this.A04 = i12;
        this.A06 = i13;
        this.A02 = i14;
        this.A00 = i15;
        this.A01 = i16;
        this.A0F = true;
        this.A0D = true;
    }

    public final boolean A05() {
        return this.A0D && (this.A08 == 7 || this.A08 == 2);
    }
}
