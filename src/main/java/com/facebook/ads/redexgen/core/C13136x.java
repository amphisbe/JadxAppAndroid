package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C13136x {
    public static final C2773mL A0E = new C2773mL(new Object());
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final C2773mL A04;
    public final C2773mL A05;
    public final C2763mA A06;
    public final EL A07;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Start Stall Logging")
    public final EnumC2502hX A08;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"}, value = "Determine if stall is from Audio for logging")
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    public C13136x(Timeline timeline, long j, C2763mA c2763mA, EL el) {
        this(timeline, A0E, j, -9223372036854775807L, 1, false, c2763mA, el, A0E, j, j, j, EnumC2502hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to call base constructor")
    public C13136x(Timeline timeline, C2773mL c2773mL, long j, long j9, int i7, boolean z3, C2763mA c2763mA, EL el, C2773mL c2773mL2, long j10, long j11, long j12) {
        this(timeline, c2773mL, j, j9, i7, z3, c2763mA, el, c2773mL2, j10, j11, j12, EnumC2502hX.A09, false);
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Customized to add new parameters")
    public C13136x(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) Timeline timeline, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) C2773mL c2773mL, long j, long j9, int i7, boolean z3, C2763mA c2763mA, EL el, C2773mL c2773mL2, long j10, long j11, long j12, EnumC2502hX enumC2502hX, boolean z7) {
        this.A03 = timeline;
        this.A05 = c2773mL;
        this.A02 = j;
        this.A01 = j9;
        this.A0C = j;
        this.A00 = i7;
        this.A0A = z3;
        this.A06 = c2763mA;
        this.A07 = el;
        this.A04 = c2773mL2;
        this.A0B = j10;
        this.A0D = j11;
        this.A0C = j12;
        this.A08 = enumC2502hX;
        this.A09 = z7;
    }

    public static void A00(C13136x c13136x, C13136x c13136x2) {
        c13136x2.A0C = c13136x.A0C;
        c13136x2.A0B = c13136x.A0B;
        c13136x2.A0D = c13136x.A0D;
    }

    public final C13136x A01(int i7) {
        C13136x c13136x = new C13136x(this.A03, this.A05, this.A02, this.A01, i7, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c13136x);
        return c13136x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "Stall Reason Logging in Hero")
    public final C13136x A02(int i7, EnumC2502hX enumC2502hX, boolean z3) {
        C13136x c13136x = new C13136x(this.A03, this.A05, this.A02, this.A01, i7, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, enumC2502hX, z3);
        A00(this, c13136x);
        return c13136x;
    }

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "To track Audio Stalls for Logging")
    public final C13136x A03(int i7, boolean z3) {
        C13136x c13136x = new C13136x(this.A03, this.A05, this.A02, this.A01, i7, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, z3);
        A00(this, c13136x);
        return c13136x;
    }

    public final C13136x A04(Timeline timeline) {
        C13136x c13136x = new C13136x(timeline, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c13136x);
        return c13136x;
    }

    public final C13136x A05(C2773mL c2773mL) {
        return new C13136x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, c2773mL, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
    }

    public final C13136x A06(C2773mL c2773mL, long j, long j9, long j10) {
        long j11 = j9;
        Timeline timeline = this.A03;
        if (!c2773mL.A00()) {
            j11 = -9223372036854775807L;
        }
        return new C13136x(timeline, c2773mL, j, j11, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, j10, j);
    }

    public final C13136x A07(C2763mA c2763mA, EL el) {
        C13136x c13136x = new C13136x(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, c2763mA, el, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c13136x);
        return c13136x;
    }

    public final C13136x A08(boolean z3) {
        C13136x c13136x = new C13136x(this.A03, this.A05, this.A02, this.A01, this.A00, z3, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, c13136x);
        return c13136x;
    }
}
