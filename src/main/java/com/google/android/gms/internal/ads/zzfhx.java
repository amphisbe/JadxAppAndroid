package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfhx implements Runnable {
    public static Boolean zzb;
    private final Context zze;
    private final VersionInfoParcel zzf;
    private int zzi;
    private final zzdpw zzj;
    private final List zzk;
    private final zzcgz zzl;
    private final zzbvy zzn;
    public static final Object zza = new Object();
    private static final Object zzc = new Object();
    private static final Object zzd = new Object();
    private final zzfic zzg = zzfig.zzb();
    private String zzh = "";
    private boolean zzm = false;

    public zzfhx(Context context, VersionInfoParcel versionInfoParcel, zzdpw zzdpwVar, zzeag zzeagVar, zzbvy zzbvyVar, zzcgz zzcgzVar) {
        this.zze = context;
        this.zzf = versionInfoParcel;
        this.zzj = zzdpwVar;
        this.zzn = zzbvyVar;
        this.zzl = zzcgzVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjk)).booleanValue()) {
            this.zzk = com.google.android.gms.ads.internal.util.zzs.zzd();
        } else {
            this.zzk = zzfyq.zzn();
        }
    }

    public static boolean zza() {
        boolean zBooleanValue;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    if (((Boolean) zzbex.zzb.zze()).booleanValue()) {
                        zzb = Boolean.valueOf(Math.random() < ((Double) zzbex.zza.zze()).doubleValue());
                    } else {
                        zzb = Boolean.FALSE;
                    }
                }
                zBooleanValue = zzb.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static /* synthetic */ void zzb(zzfhx zzfhxVar, zzfhn zzfhnVar) {
        synchronized (zzd) {
            try {
                if (!zzfhxVar.zzm) {
                    zzfhxVar.zzm = true;
                    if (zza()) {
                        try {
                            com.google.android.gms.ads.internal.zzv.zzr();
                            zzfhxVar.zzh = com.google.android.gms.ads.internal.util.zzs.zzq(zzfhxVar.zze);
                        } catch (RemoteException | RuntimeException e2) {
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "CuiMonitor.gettingAppIdFromManifest");
                        }
                        zzfhxVar.zzi = GoogleApiAvailabilityLight.getInstance().getApkVersion(zzfhxVar.zze);
                        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjf)).intValue();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzmo)).booleanValue()) {
                            long j = iIntValue;
                            zzcaf.zzd.scheduleWithFixedDelay(zzfhxVar, j, j, TimeUnit.MILLISECONDS);
                        } else {
                            long j9 = iIntValue;
                            zzcaf.zzd.scheduleAtFixedRate(zzfhxVar, j9, j9, TimeUnit.MILLISECONDS);
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjl)).booleanValue()) {
                            zzfhxVar.zzl.zzc();
                        }
                    }
                }
            } finally {
            }
        }
        if (zza() && zzfhnVar != null) {
            synchronized (zzc) {
                try {
                    zzfic zzficVar = zzfhxVar.zzg;
                    if (zzficVar.zza() >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjg)).intValue()) {
                        return;
                    }
                    zzfhy zzfhyVarZza = zzfib.zza();
                    zzfhyVarZza.zzw(zzfhnVar.zzm());
                    zzfhyVarZza.zzs(zzfhnVar.zzl());
                    zzfhyVarZza.zzh(zzfhnVar.zzb());
                    zzfhyVarZza.zzy(3);
                    zzfhyVarZza.zzp(zzfhxVar.zzf.afmaVersion);
                    zzfhyVarZza.zzb(zzfhxVar.zzh);
                    zzfhyVarZza.zzl(Build.VERSION.RELEASE);
                    zzfhyVarZza.zzt(Build.VERSION.SDK_INT);
                    zzfhyVarZza.zzx(zzfhnVar.zzo());
                    zzfhyVarZza.zzk(zzfhnVar.zza());
                    zzfhyVarZza.zzf(zzfhxVar.zzi);
                    zzfhyVarZza.zzv(zzfhnVar.zzn());
                    zzfhyVarZza.zzc(zzfhnVar.zze());
                    zzfhyVarZza.zzg(zzfhnVar.zzg());
                    zzfhyVarZza.zzi(zzfhnVar.zzh());
                    zzfhyVarZza.zzj(zzfhxVar.zzj.zzb(zzfhnVar.zzh()));
                    zzfhyVarZza.zzm(zzfhnVar.zzi());
                    zzfhyVarZza.zzo(zzfhnVar.zzd());
                    zzfhyVarZza.zzd(zzfhnVar.zzf());
                    zzfhyVarZza.zzu(zzfhnVar.zzk());
                    zzfhyVarZza.zzq(zzfhnVar.zzj());
                    zzfhyVarZza.zzr(zzfhnVar.zzc());
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjk)).booleanValue()) {
                        zzfhyVarZza.zza(zzfhxVar.zzk);
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjl)).booleanValue()) {
                        zzcgz zzcgzVar = zzfhxVar.zzl;
                        zzhcs zzhcsVarZza = zzcgzVar.zza();
                        String strZzb = zzcgzVar.zzb();
                        if (zzhcsVarZza != null) {
                            zzfhyVarZza.zze(zzhcsVarZza);
                        }
                        if (strZzb != null) {
                            zzfhyVarZza.zzn(strZzb);
                        }
                    }
                    zzfid zzfidVarZza = zzfie.zza();
                    zzfidVarZza.zza(zzfhyVarZza);
                    zzficVar.zzb(zzfidVarZza);
                } finally {
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrZzaV;
        if (zza()) {
            Object obj = zzc;
            synchronized (obj) {
                try {
                    if (this.zzg.zza() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            zzfic zzficVar = this.zzg;
                            bArrZzaV = ((zzfig) zzficVar.zzbr()).zzaV();
                            zzficVar.zzc();
                        }
                        new zzeaf(this.zze, this.zzf.afmaVersion, this.zzn, Binder.getCallingUid()).zza(new zzead((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzje), 60000, new HashMap(), bArrZzaV, CommonGatewayClient.HEADER_PROTOBUF, false));
                    } catch (Exception e2) {
                        if ((e2 instanceof zzdwm) && ((zzdwm) e2).zza() == 3) {
                            return;
                        }
                        com.google.android.gms.ads.internal.zzv.zzp().zzv(e2, "CuiMonitor.sendCuiPing");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void zzc(@Nullable final zzfhn zzfhnVar) {
        zzcaf.zza.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfhw
            @Override // java.lang.Runnable
            public final void run() {
                zzfhx.zzb(this.zza, zzfhnVar);
            }
        });
    }
}
