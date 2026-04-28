package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.vungle.ads.internal.Constants;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdtp {
    private final zzble zza;

    public zzdtp(zzble zzbleVar) {
        this.zza = zzbleVar;
    }

    private final void zzs(zzdtn zzdtnVar) throws RemoteException {
        String strZza = zzdtn.zza(zzdtnVar);
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strZza);
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
        this.zza.zzb(strZza);
    }

    public final void zza() throws RemoteException {
        zzs(new zzdtn(MobileAdsBridgeBase.initializeMethodName, null));
    }

    public final void zzb(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdClicked";
        this.zza.zzb(zzdtn.zza(zzdtnVar));
    }

    public final void zzc(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdClosed";
        zzs(zzdtnVar);
    }

    public final void zzd(long j, int i7) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdFailedToLoad";
        zzdtnVar.zzd = Integer.valueOf(i7);
        zzs(zzdtnVar);
    }

    public final void zze(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdLoaded";
        zzs(zzdtnVar);
    }

    public final void zzf(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdtnVar);
    }

    public final void zzg(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdOpened";
        zzs(zzdtnVar);
    }

    public final void zzh(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn("creation", null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "nativeObjectCreated";
        zzs(zzdtnVar);
    }

    public final void zzi(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn("creation", null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "nativeObjectNotCreated";
        zzs(zzdtnVar);
    }

    public final void zzj(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdClicked";
        zzs(zzdtnVar);
    }

    public final void zzk(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onRewardedAdClosed";
        zzs(zzdtnVar);
    }

    public final void zzl(long j, zzbws zzbwsVar) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onUserEarnedReward";
        zzdtnVar.zze = zzbwsVar.zzf();
        zzdtnVar.zzf = Integer.valueOf(zzbwsVar.zze());
        zzs(zzdtnVar);
    }

    public final void zzm(long j, int i7) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onRewardedAdFailedToLoad";
        zzdtnVar.zzd = Integer.valueOf(i7);
        zzs(zzdtnVar);
    }

    public final void zzn(long j, int i7) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onRewardedAdFailedToShow";
        zzdtnVar.zzd = Integer.valueOf(i7);
        zzs(zzdtnVar);
    }

    public final void zzo(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onAdImpression";
        zzs(zzdtnVar);
    }

    public final void zzp(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onRewardedAdLoaded";
        zzs(zzdtnVar);
    }

    public final void zzq(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdtnVar);
    }

    public final void zzr(long j) throws RemoteException {
        zzdtn zzdtnVar = new zzdtn(Constants.PLACEMENT_TYPE_REWARDED, null);
        zzdtnVar.zza = Long.valueOf(j);
        zzdtnVar.zzc = "onRewardedAdOpened";
        zzs(zzdtnVar);
    }
}
