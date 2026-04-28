package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2218cp extends FrameLayout {
    public static final int A08 = (int) (AbstractC1952Wl.A02 * 16.0f);
    public C12885y A00;
    public EG A01;
    public C12203i A02;
    public D1 A03;
    public C12012p A04;
    public C2R A05;
    public final C2249dL A06;
    public final C1892Ua A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(US us, String str, Map<String, String> map) {
        A02();
        this.A02 = new C12203i(this.A06, us, this.A00, str, null, map);
        if (U7.A1v(this.A06)) {
            this.A01 = new EG(this.A06, us, this.A00, str, false, this.A02, map);
        } else {
            this.A01 = null;
        }
    }

    public C2218cp(C2249dL c2249dL, C1892Ua c1892Ua) {
        super(c2249dL);
        this.A07 = c1892Ua;
        this.A06 = c2249dL;
        setUpView(c2249dL);
    }

    public final void A01() {
        A0l(true, 10);
    }

    public final void A02() {
        if (this.A01 != null) {
            this.A01.A07();
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A02.A0p();
            this.A02 = null;
        }
    }

    public final void A03(AbstractC1872Tf abstractC1872Tf) {
        getEventBus().A05(abstractC1872Tf);
    }

    public final void A05(EnumC2265db enumC2265db) {
        A0h(enumC2265db, 13);
    }

    public final boolean A06() {
        return A0s();
    }

    public E1 getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C2249dL c2249dL) {
        A0b();
        this.A04 = new C12012p(c2249dL);
        A0i(this.A04);
        this.A03 = new D1(c2249dL, this.A07);
        A0i(new C3D(c2249dL));
        A0i(this.A03);
        this.A05 = new C2R(c2249dL, true, this.A07);
        A0i(this.A05);
        A0i(new D4(this.A05, EnumC2280dr.A02, true, true));
        if (!A0n()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(A08, A08, A08, A08);
        this.A03.setLayoutParams(layoutParams);
        addView(this.A03);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.5y] */
    private void setUpVideo(final C2249dL c2249dL) {
        this.A00 = new E1(c2249dL) { // from class: com.facebook.ads.redexgen.X.5y
            @Override // android.widget.RelativeLayout, android.view.View
            public final void onMeasure(int i7, int i9) {
                int newWidthSpec = View.MeasureSpec.getMode(i7);
                if (newWidthSpec == 1073741824) {
                    i9 = i7;
                } else {
                    int newWidthSpec2 = View.MeasureSpec.getMode(i9);
                    if (newWidthSpec2 == 1073741824) {
                        i7 = i9;
                    }
                }
                super.onMeasure(i7, i9);
            }
        };
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        XP.A0I(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC2217co(this));
    }

    private void setUpView(C2249dL c2249dL) {
        setUpVideo(c2249dL);
        setUpPlugins(c2249dL);
    }

    public void setVideoURI(String str) {
        setVideoURI(str);
    }

    public void setVolume(float f5) {
        setVolume(f5);
        this.A03.A09();
    }
}
