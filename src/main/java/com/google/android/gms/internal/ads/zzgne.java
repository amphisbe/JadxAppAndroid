package com.google.android.gms.internal.ads;

import java.util.Objects;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgne extends zzgfm {
    private final zzgoy zza;

    public zzgne(zzgoy zzgoyVar) {
        this.zza = zzgoyVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgne)) {
            return false;
        }
        zzgoy zzgoyVar = ((zzgne) obj).zza;
        zzgoy zzgoyVar2 = this.zza;
        return zzgoyVar2.zzc().zzg().equals(zzgoyVar.zzc().zzg()) && zzgoyVar2.zzc().zzi().equals(zzgoyVar.zzc().zzi()) && zzgoyVar2.zzc().zzh().equals(zzgoyVar.zzc().zzh());
    }

    public final int hashCode() {
        zzgoy zzgoyVar = this.zza;
        return Objects.hash(zzgoyVar.zzc(), zzgoyVar.zzd());
    }

    public final String toString() {
        zzgoy zzgoyVar = this.zza;
        String strZzi = zzgoyVar.zzc().zzi();
        int iOrdinal = zzgoyVar.zzc().zzg().ordinal();
        return AbstractC4549a.i("(typeUrl=", strZzi, ", outputPrefixType=", iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final boolean zza() {
        return this.zza.zzc().zzg() != zzgvf.RAW;
    }

    public final zzgoy zzb() {
        return this.zza;
    }
}
