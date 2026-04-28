package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzmq {
    private final zzv zza;
    private final SparseArray zzb;

    public zzmq(zzv zzvVar, SparseArray sparseArray) {
        this.zza = zzvVar;
        SparseArray sparseArray2 = new SparseArray(zzvVar.zzb());
        for (int i7 = 0; i7 < zzvVar.zzb(); i7++) {
            int iZza = zzvVar.zza(i7);
            zzmp zzmpVar = (zzmp) sparseArray.get(iZza);
            zzmpVar.getClass();
            sparseArray2.append(iZza, zzmpVar);
        }
        this.zzb = sparseArray2;
    }

    public final int zza(int i7) {
        return this.zza.zza(i7);
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final zzmp zzc(int i7) {
        zzmp zzmpVar = (zzmp) this.zzb.get(i7);
        zzmpVar.getClass();
        return zzmpVar;
    }

    public final boolean zzd(int i7) {
        return this.zza.zzc(i7);
    }
}
