package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdul implements zzgdj {
    final /* synthetic */ zzdun zza;

    public zzdul(zzdun zzdunVar) {
        Objects.requireNonNull(zzdunVar);
        this.zza = zzdunVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zza(Throwable th) {
        synchronized (this) {
            zzdun zzdunVar = this.zza;
            zzdunVar.zzc = true;
            zzdunVar.zzv("com.google.android.gms.ads.MobileAds", false, "Internal Error.", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzdunVar.zzd));
            zzdunVar.zze.zzd(new Exception());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final String str = (String) obj;
        synchronized (this) {
            zzdun zzdunVar = this.zza;
            zzdunVar.zzc = true;
            zzdunVar.zzv("com.google.android.gms.ads.MobileAds", true, "", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzdunVar.zzd));
            zzdunVar.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduk
                @Override // java.lang.Runnable
                public final void run() {
                    zzdun.zzo(this.zza.zza, str);
                }
            });
        }
    }
}
