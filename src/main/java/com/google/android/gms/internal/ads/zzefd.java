package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzefd extends zzbpv implements zzcxi {
    private zzbpw zza;
    private zzcxh zzb;

    @Override // com.google.android.gms.internal.ads.zzcxi
    public final synchronized void zza(zzcxh zzcxhVar) {
        this.zzb = zzcxhVar;
    }

    public final synchronized void zzc(zzbpw zzbpwVar) {
        this.zza = zzbpwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zze() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzf() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzg(int i7) throws RemoteException {
        zzcxh zzcxhVar = this.zzb;
        if (zzcxhVar != null) {
            zzcxhVar.zza(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzh(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzcxh zzcxhVar = this.zzb;
        if (zzcxhVar != null) {
            zzcxhVar.zzb(zzeVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzi(int i7, String str) throws RemoteException {
        zzcxh zzcxhVar = this.zzb;
        if (zzcxhVar != null) {
            zzcxhVar.zzc(i7, str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzj(int i7) throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzj(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzk(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzk(zzeVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzl(String str) throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzl(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzm() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzn() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzn();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzo() throws RemoteException {
        try {
            zzbpw zzbpwVar = this.zza;
            if (zzbpwVar != null) {
                zzbpwVar.zzo();
            }
            zzcxh zzcxhVar = this.zzb;
            if (zzcxhVar != null) {
                zzcxhVar.zzd();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzp() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzp();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzq(String str, String str2) throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzq(str, str2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzr(zzbhj zzbhjVar, String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzs(zzbwo zzbwoVar) throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzs(zzbwoVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzt(zzbws zzbwsVar) throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzt(zzbwsVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzu() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzu();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzv() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzv();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzw() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzw();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzx() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzx();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzy() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpw
    public final synchronized void zzz() throws RemoteException {
        zzbpw zzbpwVar = this.zza;
        if (zzbpwVar != null) {
            zzbpwVar.zzz();
        }
    }
}
