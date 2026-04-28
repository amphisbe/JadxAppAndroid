package com.google.android.gms.ads.internal.util;

import Z1.a;
import com.google.android.gms.internal.ads.zzaqh;
import com.google.android.gms.internal.ads.zzaqm;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbi implements zzaqh {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbk zzb;

    public zzbi(zzbo zzboVar, String str, zzbk zzbkVar) {
        this.zza = str;
        this.zzb = zzbkVar;
        Objects.requireNonNull(zzboVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqh
    public final void zza(zzaqm zzaqmVar) {
        String strM = a.m(new StringBuilder("Failed to load URL: "), this.zza, "\n", zzaqmVar.toString());
        int i7 = zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj(strM);
        this.zzb.zza((Object) null);
    }
}
