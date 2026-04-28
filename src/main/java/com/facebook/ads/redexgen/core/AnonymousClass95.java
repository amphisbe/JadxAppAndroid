package com.facebook.ads.redexgen.core;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.95, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass95 implements InterfaceC2665kN {
    public static String[] A05 = {"09FvAMDbH0ybjBvy7etGUlmvLnEax64M", "9UhXzLA65KAjnLS2nIkoWygikqgIUMi6", "7x5jjcV5dGluzAi4xLXm7mPjpISGuC5w", "OMb242EU3cjCZF5lkBhqnraDuTpVEe8I", "YkwDHYmprJhwUHAQbO7ClYxi5co4mZVB", "F0wri1MO2ggHk2Yd2fKtZmsEqFQ1SY6P", "VahsyjeijnOod8dsGLMZVGg77qfAqG3R", "hv5jyUmHRXfPhpozztfXRSgwdurH1xzL"};
    public int A00;
    public boolean A01;
    public final J5 A02 = new J5();
    public final C13257j A03 = new C13257j();
    public final Deque<AbstractC13247i> A04 = new ArrayDeque();

    public AnonymousClass95() {
        for (int i7 = 0; i7 < 2; i7++) {
            this.A04.addFirst(new AbstractC13247i() { // from class: com.facebook.ads.redexgen.X.10
                @Override // com.facebook.ads.redexgen.core.AbstractC13247i, com.facebook.ads.redexgen.core.AbstractC2847nX
                public final void A0B() {
                    this.A00.A04(this);
                }
            });
        }
        this.A00 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.C5O
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C13257j A5j() throws C2664kM {
        C3M.A08(!this.A01);
        if (this.A00 != 0) {
            return null;
        }
        this.A00 = 1;
        return this.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.C5O
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final AbstractC13247i A5l() throws C2664kM {
        C3M.A08(!this.A01);
        if (this.A00 != 2 || this.A04.isEmpty()) {
            return null;
        }
        AbstractC13247i abstractC13247iRemoveFirst = this.A04.removeFirst();
        if (this.A03.A05()) {
            String[] strArr = A05;
            if (strArr[5].charAt(13) == strArr[0].charAt(13)) {
                throw new RuntimeException();
            }
            A05[4] = "JYyYZLdoMjCFjS6FBvPaG66m4kKjUjXi";
            abstractC13247iRemoveFirst.A00(4);
        } else {
            abstractC13247iRemoveFirst.A0C(this.A03.A01, new C2760m7(this.A03.A01, this.A02.A02(((ByteBuffer) C3M.A01(this.A03.A02)).array())), 0L);
        }
        this.A03.A0A();
        this.A00 = 0;
        return abstractC13247iRemoveFirst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.C5O
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final void AGZ(C13257j c13257j) throws C2664kM {
        C3M.A08(!this.A01);
        C3M.A08(this.A00 == 1);
        C3M.A07(this.A03 == c13257j);
        this.A00 = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(AbstractC13247i abstractC13247i) {
        C3M.A08(this.A04.size() < 2);
        C3M.A07(!this.A04.contains(abstractC13247i));
        abstractC13247i.A0A();
        this.A04.addFirst(abstractC13247i);
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    public final void AGr() {
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2665kN
    public final void AIx(long j) {
    }

    @Override // com.facebook.ads.redexgen.core.C5O
    public final void flush() {
        C3M.A08(!this.A01);
        this.A03.A0A();
        this.A00 = 0;
    }
}
