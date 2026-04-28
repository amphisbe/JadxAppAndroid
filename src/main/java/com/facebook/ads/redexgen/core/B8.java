package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B8 {
    public final BU A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final DownloadRequest A07;

    public B8(DownloadRequest downloadRequest, int i7, long j, long j9, long j10, int i9, int i10) {
        this(downloadRequest, i7, j, j9, j10, i9, i10, new BU());
    }

    public B8(DownloadRequest downloadRequest, int i7, long j, long j9, long j10, int i9, int i10, BU bu) {
        C3M.A01(bu);
        C3M.A07((i10 == 0) == (i7 != 4));
        if (i9 != 0) {
            C3M.A07((i7 == 2 || i7 == 0) ? false : true);
        }
        this.A07 = downloadRequest;
        this.A02 = i7;
        this.A05 = j;
        this.A06 = j9;
        this.A04 = j10;
        this.A03 = i9;
        this.A01 = i10;
        this.A00 = bu;
    }

    public final float A00() {
        return this.A00.A00;
    }

    public final long A01() {
        return this.A00.A01;
    }

    public final boolean A02() {
        return this.A02 == 3 || this.A02 == 4;
    }
}
