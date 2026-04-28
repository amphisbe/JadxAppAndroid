package com.google.android.gms.internal.ads;

import java.io.Serializable;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzfwi implements Serializable, zzfwh {
    final zzfwh zza;
    volatile transient boolean zzb;
    transient Object zzc;
    private final transient zzfwo zzd = new zzfwo();

    public zzfwi(zzfwh zzfwhVar) {
        this.zza = zzfwhVar;
    }

    public final String toString() {
        return AbstractC4549a.g("Suppliers.memoize(", (this.zzb ? AbstractC4549a.g("<supplier that returned ", String.valueOf(this.zzc), ">") : this.zza).toString(), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzfwh
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this.zzd) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
