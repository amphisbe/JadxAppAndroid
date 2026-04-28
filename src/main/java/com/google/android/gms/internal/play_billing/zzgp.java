package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgp extends IOException {
    public zzgp() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgp(long j, long j9, int i7, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbR = AbstractC3879d.r(j, "Pos: ", ", limit: ");
        sbR.append(j9);
        sbR.append(", len: ");
        sbR.append(i7);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbR.toString()), th);
    }

    public zzgp(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
