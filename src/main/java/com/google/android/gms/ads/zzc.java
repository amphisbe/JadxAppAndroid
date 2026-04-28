package com.google.android.gms.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc {
    public static int zza(AdSize adSize) {
        return adSize.zzb();
    }

    public static int zzb(AdSize adSize) {
        return adSize.zza();
    }

    public static AdSize zzc(int i7, int i9, String str) {
        return new AdSize(i7, i9, str);
    }

    public static AdSize zzd(int i7, int i9) {
        AdSize adSize = new AdSize(i7, i9);
        adSize.zze(true);
        adSize.zzc(i9);
        return adSize;
    }

    public static AdSize zze(int i7, int i9) {
        AdSize adSize = new AdSize(i7, i9);
        adSize.zzf(true);
        adSize.zzd(i9);
        return adSize;
    }

    public static boolean zzf(AdSize adSize) {
        return adSize.zzg();
    }

    public static boolean zzg(AdSize adSize) {
        return adSize.zzh();
    }

    public static boolean zzh(AdSize adSize) {
        return adSize.zzi();
    }
}
