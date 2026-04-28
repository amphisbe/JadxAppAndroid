package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzafo implements zzafj {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzafo(int i7, int i9, int i10, int i11) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = i10;
    }

    public static zzafo zzb(zzen zzenVar) {
        int iZzi = zzenVar.zzi();
        zzenVar.zzM(8);
        int iZzi2 = zzenVar.zzi();
        int iZzi3 = zzenVar.zzi();
        zzenVar.zzM(4);
        int iZzi4 = zzenVar.zzi();
        zzenVar.zzM(12);
        return new zzafo(iZzi, iZzi2, iZzi3, iZzi4);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return 1751742049;
    }
}
