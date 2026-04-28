package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjy {
    private final Context zza;
    private final Executor zzb;
    private final zzgdz zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzfjq zze;
    private final zzfhx zzf;

    public zzfjy(Context context, Executor executor, zzgdz zzgdzVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzfjq zzfjqVar, zzfhx zzfhxVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzgdzVar;
        this.zzd = zzuVar;
        this.zze = zzfjqVar;
        this.zzf = zzfhxVar;
    }

    public final void zzd(final String str, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar, @Nullable zzfhu zzfhuVar, @Nullable zzcyi zzcyiVar) {
        j6.c cVarZzb;
        zzfhj zzfhjVarZza = null;
        if (zzfhx.zza() && ((Boolean) zzbex.zzd.zze()).booleanValue()) {
            zzfhjVarZza = zzfhi.zza(this.zza, 14);
            zzfhjVarZza.zzi();
        }
        if (zzvVar != null) {
            cVarZzb = new zzfjp(zzvVar.zzb(), this.zzd, this.zzc, this.zze).zzd(str);
        } else {
            cVarZzb = this.zzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzfjw
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzd.zza(str);
                }
            });
        }
        zzgdn.zzr(cVarZzb, new zzfjx(this, zzfhjVarZza, zzfhuVar, zzcyiVar), this.zzb);
    }

    public final void zze(List list, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzd((String) it.next(), zzvVar, null, null);
        }
    }
}
