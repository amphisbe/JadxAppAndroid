package com.facebook.ads.redexgen.core;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1580Hv {
    public final int A00;
    public final long A01;
    public final long A02;

    public C1580Hv(int i7, long j, long j9) {
        this.A00 = i7;
        this.A02 = j;
        this.A01 = j9;
    }

    public /* synthetic */ C1580Hv(int i7, long j, long j9, C1579Hu c1579Hu) {
        this(i7, j, j9);
    }

    public static C1580Hv A00(Parcel parcel) {
        return new C1580Hv(parcel.readInt(), parcel.readLong(), parcel.readLong());
    }

    public final void A01(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
