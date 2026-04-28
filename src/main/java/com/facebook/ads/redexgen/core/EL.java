package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EL {
    public static String[] A05 = {"LpJTwMN2G", "VgMO4aUKUhad1vQS8qeWccWG6TZwybQB", "ACcLkDhyx", "Vz4L8Yk2qa8xi00BpA99exXw347yn2OW", "M93qmyVYUpuFuHp", "Ixo", "WCFkueysi57ip8GEP7BFiSRGMX4T5ofH", "LFY6A3GYQmBEHARGrOHSwwc2jPi1aXj0"};
    public final int A00;
    public final C2881o6 A01;
    public final Object A02;
    public final C7G[] A03;
    public final InterfaceC2736lj[] A04;

    public EL(C7G[] c7gArr, InterfaceC2736lj[] interfaceC2736ljArr, C2881o6 c2881o6, Object obj) {
        this.A03 = c7gArr;
        this.A04 = (InterfaceC2736lj[]) interfaceC2736ljArr.clone();
        this.A01 = c2881o6;
        this.A02 = obj;
        this.A00 = c7gArr.length;
    }

    public final boolean A00(int i7) {
        return this.A03[i7] != null;
    }

    public final boolean A01(EL el, int i7) {
        if (el == null) {
            return false;
        }
        C7G[] c7gArr = this.A03;
        if (A05[5].length() == 3) {
            A05[1] = "2a41zxf8OUQisEdMYeAN8aC4JNcLEgEy";
            if (!AbstractC12384a.A1E(c7gArr[i7], el.A03[i7])) {
                return false;
            }
            InterfaceC2736lj interfaceC2736lj = this.A04[i7];
            InterfaceC2736lj interfaceC2736lj2 = el.A04[i7];
            String[] strArr = A05;
            if (strArr[2].length() == strArr[0].length()) {
                A05[4] = "ShAZgc6gkhlm9OR";
                return AbstractC12384a.A1E(interfaceC2736lj, interfaceC2736lj2);
            }
        }
        throw new RuntimeException();
    }
}
