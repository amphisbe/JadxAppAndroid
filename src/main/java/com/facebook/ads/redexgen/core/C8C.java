package com.facebook.ads.redexgen.core;

import android.os.Handler;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8C {
    public final Handler A00;
    public final C8D A01;

    public C8C(Handler handler, C8D c8d) {
        this.A00 = c8d != null ? (Handler) C3M.A01(handler) : null;
        this.A01 = c8d;
    }

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "New API")
    public final void A00(final int i7) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.7y
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A01(final int i7, final long j, final long j9) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.82
                @Override // java.lang.Runnable
                public final void run() {
                    this.A03.A02(i7, j, j9);
                }
            });
        }
    }

    public final /* synthetic */ void A02(int i7, long j, long j9) {
        ((C8D) AbstractC12384a.A0f(this.A01)).ACY(i7, j, j9);
    }

    public final void A03(final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.83
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A04(j);
                }
            });
        }
    }

    public final /* synthetic */ void A04(long j) {
        ((C8D) AbstractC12384a.A0f(this.A01)).ACU(j);
    }

    public final void A05(final C2926or c2926or, final C12735j c12735j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.87
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A06(c2926or, c12735j);
                }
            });
        }
    }

    public final /* synthetic */ void A06(C2926or c2926or, C12735j c12735j) {
        ((C8D) AbstractC12384a.A0f(this.A01)).ACS(c2926or);
        ((C8D) AbstractC12384a.A0f(this.A01)).ACT(c2926or, c12735j);
    }

    public final void A07(final C12705g c12705g) {
        c12705g.A02();
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.85
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A09(c12705g);
                }
            });
        }
    }

    public final void A08(final C12705g c12705g) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.8B
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0A(c12705g);
                }
            });
        }
    }

    public final /* synthetic */ void A09(C12705g c12705g) {
        c12705g.A02();
        ((C8D) AbstractC12384a.A0f(this.A01)).ACQ(c12705g);
    }

    public final /* synthetic */ void A0A(C12705g c12705g) {
        ((C8D) AbstractC12384a.A0f(this.A01)).ACR(c12705g);
    }

    public final void A0B(final C8F c8f) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.81
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0C(final C8F c8f) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.7x
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0D(final Exception exc) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.84
                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A0E(exc);
                }
            });
        }
    }

    public final /* synthetic */ void A0E(Exception exc) {
        ((C8D) AbstractC12384a.A0f(this.A01)).ACV(exc);
    }

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "New API")
    public final void A0F(final String str) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.88
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0G(final String str, final long j, final long j9) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.7w
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0H(str, j, j9);
                }
            });
        }
    }

    public final /* synthetic */ void A0H(String str, long j, long j9) {
        ((C8D) AbstractC12384a.A0f(this.A01)).ACP(str, j, j9);
    }

    public final void A0I(final boolean z3) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.80
                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A0J(z3);
                }
            });
        }
    }

    public final /* synthetic */ void A0J(boolean z3) {
        ((C8D) AbstractC12384a.A0f(this.A01)).AFF(z3);
    }

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "New API")
    public final void A0K(final byte[] bArr, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.89
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }
}
