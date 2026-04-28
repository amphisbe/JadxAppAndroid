package com.google.android.gms.internal.ads;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqm extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzqm(long j, long j9) {
        StringBuilder sbR = AbstractC3879d.r(j9, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
        sbR.append(j);
        super(sbR.toString());
    }
}
