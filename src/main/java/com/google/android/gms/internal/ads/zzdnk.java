package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdnk implements zzbkf {

    @Nullable
    private final zzbht zza;
    private final zzdny zzb;
    private final zzhgl zzc;

    public zzdnk(zzdje zzdjeVar, zzdit zzditVar, zzdny zzdnyVar, zzhgl zzhglVar) {
        this.zza = zzdjeVar.zzc(zzditVar.zzA());
        this.zzb = zzdnyVar;
        this.zzc = zzhglVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkf
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("asset");
        try {
            this.zza.zze((zzbhj) this.zzc.zzb(), str);
        } catch (RemoteException e2) {
            String strG = AbstractC4549a.g("Failed to call onCustomClick for asset ", str, ".");
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk(strG, e2);
        }
    }

    public final void zzb() {
        if (this.zza == null) {
            return;
        }
        this.zzb.zzl("/nativeAdCustomClick", this);
    }
}
