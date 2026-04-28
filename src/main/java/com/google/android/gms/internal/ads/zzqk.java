package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqk extends Exception {
    public final int zza;
    public final boolean zzb;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzqk(int i7, int i9, int i10, int i11, int i12, zzz zzzVar, boolean z3, @Nullable Exception exc) {
        String strValueOf = String.valueOf(zzzVar);
        StringBuilder sbS = AbstractC3879d.s("AudioTrack init failed ", i7, " Config(", i9, ", ");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i10, ", ", i11, ", ");
        sbS.append(i12);
        sbS.append(") ");
        sbS.append(strValueOf);
        sbS.append(true != z3 ? "" : " (recoverable)");
        super(sbS.toString(), exc);
        this.zza = i7;
        this.zzb = z3;
    }
}
