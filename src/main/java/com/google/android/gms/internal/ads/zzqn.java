package com.google.android.gms.internal.ads;

import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqn extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzz zzc;

    public zzqn(int i7, zzz zzzVar, boolean z3) {
        super(AbstractC3879d.k(i7, "AudioTrack write failed: "));
        this.zzb = z3;
        this.zza = i7;
        this.zzc = zzzVar;
    }
}
