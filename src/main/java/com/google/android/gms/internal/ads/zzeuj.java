package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuj implements zzeub {
    private final int zza;
    private final int zzb;

    public zzeuj(int i7, int i9) {
        this.zza = i7;
        this.zzb = i9;
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* synthetic */ void zza(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        int i7;
        Bundle bundle = ((zzcva) obj).zza;
        int i9 = this.zza;
        if (i9 == -1 || (i7 = this.zzb) == -1) {
            return;
        }
        bundle.putInt("sessions_without_flags", i9);
        bundle.putInt("crashes_without_flags", i7);
        int i10 = com.google.android.gms.ads.internal.client.zzbb.zza;
        if (com.google.android.gms.ads.internal.client.zzbd.zzc().zze()) {
            bundle.putBoolean("did_reset", true);
        }
    }
}
