package com.facebook.ads.redexgen.core;

import android.graphics.Paint;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2288dz extends Paint {
    public final /* synthetic */ C2289e0 A00;
    public final /* synthetic */ boolean A01;

    public C2288dz(C2289e0 c2289e0, boolean z3) {
        this.A00 = c2289e0;
        this.A01 = z3;
        setStyle(Paint.Style.FILL_AND_STROKE);
        setStrokeCap(Paint.Cap.ROUND);
        setStrokeWidth(3.0f);
        setAntiAlias(true);
        setColor(this.A01 ? -1 : -10066330);
    }
}
