package com.facebook.ads.redexgen.core;

import android.media.AudioAttributes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1N {
    public final AudioAttributes A00;

    public C1N(C2932oy c2932oy) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c2932oy.A02).setFlags(c2932oy.A03).setUsage(c2932oy.A05);
        if (AbstractC12384a.A02 >= 29) {
            C1L.A00(usage, c2932oy.A01);
        }
        if (AbstractC12384a.A02 >= 32) {
            C1M.A00(usage, c2932oy.A04);
        }
        this.A00 = usage.build();
    }
}
