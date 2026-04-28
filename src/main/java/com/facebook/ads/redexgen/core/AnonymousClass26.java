package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.26, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass26 extends AbstractC1755Or<C2322eX> implements SM {
    public C2249dL A00;
    public boolean A01;

    public AnonymousClass26(C2322eX c2322eX, C2249dL c2249dL) {
        super(c2322eX);
        this.A00 = c2249dL;
        this.A01 = false;
    }

    private void A00(int i7) {
        if (!this.A01) {
            this.A00.A0F().A3n(i7);
        }
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC1936Vt
    public final void A07() {
        C2322eX c2322eXA08 = A08();
        int iIntValue = 0;
        if (c2322eXA08 == null) {
            A00(0);
            return;
        }
        View view = c2322eXA08.A0C;
        AbstractC2321eW abstractC2321eW = (AbstractC2321eW) c2322eXA08.A0E.get();
        int i7 = 1;
        boolean z3 = view == null;
        if (!z3 && abstractC2321eW != null) {
            C2323eY c2323eYA0E = C2322eX.A0E(view, c2322eXA08.A0A, this.A00);
            if (c2323eYA0E.A04()) {
                C2322eX.A05(c2322eXA08);
            } else {
                c2322eXA08.A00 = 0;
            }
            boolean z7 = c2322eXA08.A00 > c2322eXA08.A09;
            boolean wasViewable = c2322eXA08.A05 != null && c2322eXA08.A05.A04();
            if (z7 || !c2323eYA0E.A04()) {
                c2322eXA08.A05 = c2323eYA0E;
            }
            String strValueOf = String.valueOf(c2323eYA0E.A01());
            synchronized (c2322eXA08) {
                if (c2322eXA08.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) c2322eXA08.A06.get(strValueOf)).intValue();
                }
                c2322eXA08.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z7 && !wasViewable) {
                this.A01 = true;
                c2322eXA08.A03 = System.currentTimeMillis();
                if (c2322eXA08.A07) {
                    this.A00.A0F().A3o();
                }
                abstractC2321eW.A03();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!c2322eXA08.A0F) {
                    return;
                }
            } else if (!z7 && wasViewable) {
                this.A01 = true;
                if (c2322eXA08.A07) {
                    this.A00.A0F().A3K(c2323eYA0E.A02());
                }
                abstractC2321eW.A00();
            } else {
                abstractC2321eW.A02();
                if (!this.A01 && c2322eXA08.A07) {
                    this.A00.A0F().A3m(c2323eYA0E.A02());
                }
                this.A01 = true;
            }
            if (!c2322eXA08.A08 && c2322eXA08.A04 != null) {
                c2322eXA08.A0B.postDelayed(c2322eXA08.A04, c2322eXA08.A02);
                return;
            }
            return;
        }
        if (c2322eXA08.A07) {
            if (!z3) {
                i7 = 2;
            }
            A00(i7);
        }
    }

    @Override // com.facebook.ads.redexgen.core.SM
    public final C2249dL A6e() {
        return this.A00;
    }
}
