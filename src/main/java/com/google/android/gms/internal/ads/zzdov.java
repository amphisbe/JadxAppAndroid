package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbcj;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdov implements zzhgr {
    private final zzhha zza;

    private zzdov(zzhha zzhhaVar) {
        this.zza = zzhhaVar;
    }

    public static zzdov zza(zzhha zzhhaVar) {
        return new zzdov(zzhhaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbcj.zza.EnumC0170zza enumC0170zza = ((zzcvp) this.zza).zzc().zzo.zza == 3 ? zzbcj.zza.EnumC0170zza.REWARDED_INTERSTITIAL : zzbcj.zza.EnumC0170zza.REWARD_BASED_VIDEO_AD;
        zzhgz.zzb(enumC0170zza);
        return enumC0170zza;
    }
}
