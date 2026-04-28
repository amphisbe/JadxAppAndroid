package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.98, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass98 extends AbstractC2780mS implements InterfaceC1436Cg {
    public long A00;
    public C5H A01;
    public InterfaceC2602jM<InterfaceExecutorC1507Ez> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C2Q A07;
    public final C2917oi A08;
    public final InterfaceC12604w A09;
    public final C9U A0A;
    public final InterfaceC1430Ca A0B;
    public final InterfaceC1485Ed A0C;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jM != com.google.common.base.Supplier<com.facebook.ads.androidx.media3.exoplayer.util.ReleasableExecutor> */
    @MetaExoPlayerCustomization("Allow for passing a new drmSessionManager")
    public AnonymousClass98(C2917oi c2917oi, InterfaceC12604w interfaceC12604w, InterfaceC1430Ca interfaceC1430Ca, C9U c9u, InterfaceC1485Ed interfaceC1485Ed, int i7, InterfaceC2602jM<InterfaceExecutorC1507Ez> interfaceC2602jM) {
        this.A07 = (C2Q) C3M.A01(c2917oi.A03);
        this.A08 = c2917oi;
        this.A09 = interfaceC12604w;
        this.A0B = interfaceC1430Ca;
        this.A0A = c9u == null ? C9U.A00 : c9u;
        this.A0C = interfaceC1485Ed;
        this.A06 = i7;
        this.A04 = true;
        this.A00 = -9223372036854775807L;
        this.A02 = interfaceC2602jM;
    }

    private void A00() {
        final Timeline anonymousClass97 = new AnonymousClass97(this.A00, this.A05, false, this.A03, null, this.A08);
        if (this.A04) {
            Timeline timeline = new C9C(anonymousClass97) { // from class: com.facebook.ads.redexgen.X.12
                @Override // com.facebook.ads.redexgen.core.C9C, com.facebook.ads.androidx.media3.common.Timeline
                public final C2897oN A0I(int i7, C2897oN c2897oN, boolean z3) {
                    super.A0I(i7, c2897oN, z3);
                    c2897oN.A05 = true;
                    return c2897oN;
                }

                @Override // com.facebook.ads.redexgen.core.C9C, com.facebook.ads.androidx.media3.common.Timeline
                public final C2895oL A0L(int i7, C2895oL c2895oL, long j) {
                    super.A0L(i7, c2895oL, j);
                    c2895oL.A0F = true;
                    return c2895oL;
                }
            };
            anonymousClass97 = timeline;
        }
        A05(anonymousClass97);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2780mS
    public final void A09() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC2780mS
    public final void A0A(C5H c5h) {
        this.A01 = c5h;
        this.A0A.AGK();
        this.A0A.AIu((Looper) C3M.A01(Looper.myLooper()), A00());
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.CL
    @MetaExoPlayerCustomization("PlayerId needs to be set")
    public final InterfaceC2774mM A5O(C2773mL c2773mL, EO eo, long j) {
        InterfaceExecutorC1507Ez interfaceExecutorC1507Ez;
        InterfaceC2861nl interfaceC2861nlA5A = this.A09.A5A();
        if (this.A01 != null) {
            interfaceC2861nlA5A.A3v(this.A01);
        }
        Uri uri = this.A07.A00;
        InterfaceC1431Cb interfaceC1431CbA5P = this.A0B.A5P(C13287m.A03);
        C9U c9u = this.A0A;
        C9P c9pA01 = A01(c2773mL);
        InterfaceC1485Ed interfaceC1485Ed = this.A0C;
        CW cwA02 = A02(c2773mL);
        String str = this.A07.A04;
        int i7 = this.A06;
        if (this.A02 != null) {
            interfaceExecutorC1507Ez = this.A02.get();
        } else {
            interfaceExecutorC1507Ez = null;
        }
        return new C9A(uri, interfaceC2861nlA5A, interfaceC1431CbA5P, c9u, c9pA01, interfaceC1485Ed, cwA02, this, eo, str, i7, interfaceExecutorC1507Ez);
    }

    @Override // com.facebook.ads.redexgen.core.CL
    public final void ABu() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1436Cg
    public final void AFH(long j, boolean z3, boolean z7) {
        if (j == -9223372036854775807L) {
            j = this.A00;
        }
        if (!this.A04 && this.A00 == j && this.A05 == z3 && this.A03 == z7) {
            return;
        }
        this.A00 = j;
        this.A05 = z3;
        this.A03 = z7;
        this.A04 = false;
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.CL
    public final void AH0(InterfaceC2774mM interfaceC2774mM) {
        ((C9A) interfaceC2774mM).A0a();
    }
}
