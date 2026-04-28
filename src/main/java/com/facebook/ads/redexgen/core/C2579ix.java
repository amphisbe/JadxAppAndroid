package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2579ix implements InterfaceC12604w {
    public static String[] A08 = {"FmqEYLEjOBovlIuvu7xTusZ6GIuR3pge", "QeU0DUuOAkxor0HSqOzEAO6P6r4bp110", "WNDsEfwHyCZVTn6rYNycLV5FNYvDeUGR", "", "9kl6sBOZXnbWpCxdvxnR8wYz13jzyZGc", "QdIGCZBZzwjOBdbigrYBFiKU6cV", "ZYM92CzuhlmQLmzBChoRToTytAMTrYW0", "W1yocJmlBB3ILJesLtmFt5l7ilHzoTT3"};
    public int A00;
    public int A01;
    public InterfaceC12574t A02;
    public InterfaceC12604w A04;
    public InterfaceC1676Ln A05;
    public boolean A07;
    public InterfaceC12604w A03 = new C2857nh();
    public InterfaceC1685Lw A06 = InterfaceC1685Lw.A00;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC12604w
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C7S A5A() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00, this.A01);
    }

    private C7S A01(InterfaceC2861nl interfaceC2861nl, int i7, int i9) {
        C2580iy c2580iyA59;
        InterfaceC1676Ln interfaceC1676Ln = (InterfaceC1676Ln) C3M.A01(this.A05);
        if (this.A07 || interfaceC2861nl == null) {
            c2580iyA59 = null;
        } else if (this.A02 != null) {
            InterfaceC12574t interfaceC12574t = this.A02;
            String[] strArr = A08;
            if (strArr[6].charAt(29) == strArr[7].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "BsDku37cs2h0edzjFuAGMntAOCTwp5qB";
            strArr2[1] = "0s0KxP1bBIf3QxkhX8XEl0TpXhOFUtvY";
            c2580iyA59 = interfaceC12574t.A59();
        } else {
            c2580iyA59 = new C2581iz().A00(interfaceC1676Ln).A59();
        }
        return new C7S(interfaceC1676Ln, interfaceC2861nl, this.A03.A5A(), c2580iyA59, this.A06, i7, null, i9, null);
    }

    public final AnonymousClass31 A02() {
        return null;
    }

    public final C2579ix A03(int i7) {
        this.A00 = i7;
        return this;
    }

    public final C2579ix A04(InterfaceC12604w interfaceC12604w) {
        this.A03 = interfaceC12604w;
        return this;
    }

    public final C2579ix A05(InterfaceC12604w interfaceC12604w) {
        this.A04 = interfaceC12604w;
        return this;
    }

    public final C2579ix A06(InterfaceC1676Ln interfaceC1676Ln) {
        this.A05 = interfaceC1676Ln;
        return this;
    }

    public final C7S A07() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00 | 1, -1000);
    }
}
