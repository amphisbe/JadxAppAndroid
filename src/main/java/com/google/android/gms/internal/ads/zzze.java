package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzze {
    public final int zza;
    public final zzme[] zzb;
    public final zzyw[] zzc;
    public final zzbt zzd;

    @Nullable
    public final Object zze;

    public zzze(zzme[] zzmeVarArr, zzyw[] zzywVarArr, zzbt zzbtVar, @Nullable Object obj) {
        int length = zzmeVarArr.length;
        zzdd.zzd(length == zzywVarArr.length);
        this.zzb = zzmeVarArr;
        this.zzc = (zzyw[]) zzywVarArr.clone();
        this.zzd = zzbtVar;
        this.zze = obj;
        this.zza = length;
    }

    public final boolean zza(@Nullable zzze zzzeVar, int i7) {
        return zzzeVar != null && Objects.equals(this.zzb[i7], zzzeVar.zzb[i7]) && Objects.equals(this.zzc[i7], zzzeVar.zzc[i7]);
    }

    public final boolean zzb(int i7) {
        return this.zzb[i7] != null;
    }
}
