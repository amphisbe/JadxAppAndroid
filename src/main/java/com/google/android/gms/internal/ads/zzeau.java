package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeau implements zzcxm, zzcwb {
    private static final Object zza = new Object();
    private static int zzb;
    private final com.google.android.gms.ads.internal.util.zzg zzc;
    private final zzebe zzd;

    public zzeau(zzebe zzebeVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zzd = zzebeVar;
        this.zzc = zzgVar;
    }

    private final void zzb(boolean z3) {
        int i7;
        int iIntValue;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgv)).booleanValue() && !this.zzc.zzN()) {
            Object obj = zza;
            synchronized (obj) {
                i7 = zzb;
                iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgw)).intValue();
            }
            if (i7 < iIntValue) {
                this.zzd.zzd(z3);
                synchronized (obj) {
                    zzb++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcwb
    public final void zzdD(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzb(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcxm
    public final void zzu() {
        zzb(true);
    }
}
