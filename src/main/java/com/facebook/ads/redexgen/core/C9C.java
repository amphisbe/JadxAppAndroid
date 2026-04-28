package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C9C extends Timeline {
    public final Timeline A00;

    public C9C(Timeline timeline) {
        this.A00 = timeline;
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A06() {
        return this.A00.A06();
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A07() {
        return this.A00.A07();
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public int A08(int i7, int i9, boolean z3) {
        return this.A00.A08(i7, i9, z3);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public int A0A(Object obj) {
        return this.A00.A0A(obj);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A0B(boolean z3) {
        return this.A00.A0B(z3);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public final int A0C(boolean z3) {
        return this.A00.A0C(z3);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public C2897oN A0I(int i7, C2897oN c2897oN, boolean z3) {
        return this.A00.A0I(i7, c2897oN, z3);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public C2895oL A0L(int i7, C2895oL c2895oL, long j) {
        return this.A00.A0L(i7, c2895oL, j);
    }

    @Override // com.facebook.ads.androidx.media3.common.Timeline
    public Object A0M(int i7) {
        return this.A00.A0M(i7);
    }
}
