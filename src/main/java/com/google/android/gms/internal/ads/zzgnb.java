package com.google.android.gms.internal.ads;

import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzgnb extends zzgfm {
    private final String zza;
    private final zzgvf zzb;

    public /* synthetic */ zzgnb(String str, zzgvf zzgvfVar, zzgnc zzgncVar) {
        this.zza = str;
        this.zzb = zzgvfVar;
    }

    public final String toString() {
        String str = this.zza;
        int iOrdinal = this.zzb.ordinal();
        return AbstractC4549a.i("(typeUrl=", str, ", outputPrefixType=", iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgfm
    public final boolean zza() {
        return this.zzb != zzgvf.RAW;
    }
}
