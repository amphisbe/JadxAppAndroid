package com.google.android.gms.internal.play_billing;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv {
    @NonNull
    public static zzeu zza(@NonNull com.android.billingclient.api.zzbs zzbsVar) {
        zzr zzrVar = new zzr();
        zzu zzuVar = new zzu(zzrVar);
        zzrVar.zzb = zzuVar;
        zzrVar.zza = zzbsVar.getClass();
        try {
            zzrVar.zza = zzbsVar.zza(zzrVar);
        } catch (Exception e2) {
            zzuVar.zzc(e2);
        }
        return zzuVar;
    }
}
