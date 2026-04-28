package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzyf extends zzyp implements Comparable {
    private final int zze;
    private final int zzf;

    public zzyf(int i7, zzbm zzbmVar, int i9, zzyi zzyiVar, int i10) {
        super(i7, zzbmVar, i9);
        this.zze = zzmb.zza(i10, zzyiVar.zzR) ? 1 : 0;
        this.zzf = this.zzd.zza();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzyf zzyfVar) {
        return Integer.compare(this.zzf, zzyfVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzyp
    public final /* bridge */ /* synthetic */ boolean zzc(zzyp zzypVar) {
        return false;
    }
}
