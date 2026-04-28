package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.kuaishou.weapon.p0.t;

/* JADX INFO: loaded from: classes2.dex */
public final class zzenk implements zzeub {
    private final com.google.android.gms.ads.internal.client.zzx zza;
    private final boolean zzb;

    public zzenk(com.google.android.gms.ads.internal.client.zzx zzxVar, boolean z3) {
        this.zza = zzxVar;
        this.zzb = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* synthetic */ void zza(Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzeub
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Bundle bundle = ((zzcva) obj).zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzfJ)).booleanValue()) {
            bundle.putBoolean("app_switched", this.zzb);
        }
        com.google.android.gms.ads.internal.client.zzx zzxVar = this.zza;
        if (zzxVar != null) {
            int i7 = zzxVar.zza;
            if (i7 == 1) {
                bundle.putString("avo", "p");
            } else if (i7 == 2) {
                bundle.putString("avo", t.f21487d);
            }
        }
    }
}
