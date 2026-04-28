package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfoo extends zzfok {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private final long zze;

    public /* synthetic */ zzfoo(String str, boolean z3, boolean z7, boolean z10, long j, boolean z11, long j9, zzfon zzfonVar) {
        this.zza = str;
        this.zzb = z3;
        this.zzc = z7;
        this.zzd = j;
        this.zze = j9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfok) {
            zzfok zzfokVar = (zzfok) obj;
            if (this.zza.equals(zzfokVar.zzd()) && this.zzb == zzfokVar.zzh() && this.zzc == zzfokVar.zzg()) {
                zzfokVar.zzf();
                if (this.zzd == zzfokVar.zzb()) {
                    zzfokVar.zze();
                    if (this.zze == zzfokVar.zza()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003) ^ (true != this.zzc ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.zzd)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.zze);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdShield2Options{clientVersion=");
        sb2.append(this.zza);
        sb2.append(", shouldGetAdvertisingId=");
        sb2.append(this.zzb);
        sb2.append(", isGooglePlayServicesAvailable=");
        sb2.append(this.zzc);
        sb2.append(", enableQuerySignalsTimeout=false, querySignalsTimeoutMs=");
        sb2.append(this.zzd);
        sb2.append(", enableQuerySignalsCache=false, querySignalsCacheTtlSeconds=");
        return Z1.a.g(this.zze, "}", sb2);
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final long zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final String zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final boolean zzg() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final boolean zzh() {
        return this.zzb;
    }
}
