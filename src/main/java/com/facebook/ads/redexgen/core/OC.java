package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class OC extends QT {
    public static String[] A01 = {"LeWmJ2AEMrGR8tgfwsG9m8UwM76zwmUz", "6Bm", "ck2sw", "Oj1Ntvfg6dck0NxJmQASjzaKZXVqT4Sf", "CtYf7ZmPdO", "plI1JnuA", "RZR4g54lk6KTwqItkRA6ECctcTUw", "cGd5igXf7vOVCpmuGQi5cRxrBgQCM2pW"};
    public final /* synthetic */ C11430h A00;

    public OC(C11430h c11430h) {
        this.A00 = c11430h;
    }

    @Override // com.facebook.ads.redexgen.core.QT
    public final void A0L(C12966g c12966g, int i7) {
        int iA25;
        InterfaceC1987Xu interfaceC1987Xu;
        super.A0L(c12966g, i7);
        C2429gI linearLayoutManager = this.A00.getLayoutManager();
        if (linearLayoutManager != null && (iA25 = linearLayoutManager.A25()) >= 0) {
            C11430h c11430h = this.A00;
            int scrollPosition = A01[3].charAt(13);
            if (scrollPosition == 48) {
                throw new RuntimeException();
            }
            A01[5] = "JmqJ93Os7fwoNBdh";
            if (c11430h.getAdapter() == null || iA25 >= this.A00.getAdapter().A0B() || (interfaceC1987Xu = (InterfaceC1987Xu) c12966g.A1F(iA25)) == null) {
                return;
            }
            interfaceC1987Xu.AIV();
        }
    }
}
