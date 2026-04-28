package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuy implements zzeub {
    final String zza;
    final int zzb;

    public /* synthetic */ zzeuy(String str, int i7, zzeux zzeuxVar) {
        this.zza = str;
        this.zzb = i7;
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* synthetic */ void zza(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcva zzcvaVar = (zzcva) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzkQ)).booleanValue()) {
            String str = this.zza;
            if (!TextUtils.isEmpty(str)) {
                zzcvaVar.zza.putString("topics", str);
            }
            int i7 = this.zzb;
            if (i7 != -1) {
                zzcvaVar.zza.putInt("atps", i7);
            }
        }
    }
}
