package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdr extends zzcdn {
    public zzcdr(zzccb zzccbVar) {
        super(zzccbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzcdn
    public final boolean zzt(String str) {
        String strZzk = com.google.android.gms.ads.internal.util.client.zzf.zzk(str);
        zzccb zzccbVar = (zzccb) this.zzc.get();
        if (zzccbVar != null && strZzk != null) {
            zzccbVar.zzt(strZzk, this);
        }
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("VideoStreamNoopCache is doing nothing.");
        zzg(str, strZzk, "noop", "Noop cache is a noop.");
        return false;
    }
}
