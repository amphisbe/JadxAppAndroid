package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjp {
    private final com.google.android.gms.ads.internal.util.client.zzx zza;
    private final com.google.android.gms.ads.internal.util.client.zzu zzb;
    private final zzgdz zzc;

    @Nullable
    private final zzfjq zzd;

    public zzfjp(com.google.android.gms.ads.internal.util.client.zzx zzxVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzgdz zzgdzVar, @Nullable zzfjq zzfjqVar) {
        this.zza = zzxVar;
        this.zzb = zzuVar;
        this.zzc = zzgdzVar;
        this.zzd = zzfjqVar;
    }

    public static /* synthetic */ j6.c zzc(zzfjp zzfjpVar, int i7, long j, String str, com.google.android.gms.ads.internal.util.client.zzt zztVar) {
        if (zztVar != com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE) {
            return zzgdn.zzh(zztVar);
        }
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = zzfjpVar.zza;
        long jZzb = zzxVar.zzb();
        if (i7 != 1) {
            jZzb = (long) (zzxVar.zza() * j);
        }
        return zzfjpVar.zze(str, jZzb, i7 + 1);
    }

    private final j6.c zze(final String str, final long j, final int i7) {
        final String strN;
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.zza;
        if (i7 > zzxVar.zzc()) {
            zzfjq zzfjqVar = this.zzd;
            if (zzfjqVar == null || !zzxVar.zzd()) {
                return zzgdn.zzh(com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE);
            }
            zzfjqVar.zza(str, "", 2);
            return zzgdn.zzh(com.google.android.gms.ads.internal.util.client.zzt.BUFFERED);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zziW)).booleanValue()) {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            builderClearQuery.appendQueryParameter("pa", Integer.toString(i7));
            strN = AbstractC3879d.n(String.valueOf(builderClearQuery.build()), "&", encodedQuery);
        } else {
            strN = str;
        }
        zzgcu zzgcuVar = new zzgcu() { // from class: com.google.android.gms.internal.ads.zzfjo
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj) {
                return zzfjp.zzc(this.zza, i7, j, str, (com.google.android.gms.ads.internal.util.client.zzt) obj);
            }
        };
        if (j == 0) {
            zzgdz zzgdzVar = this.zzc;
            return zzgdn.zzn(zzgdzVar.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzfjn
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzb.zza(strN);
                }
            }), zzgcuVar, zzgdzVar);
        }
        zzgdz zzgdzVar2 = this.zzc;
        return zzgdn.zzn(zzgdzVar2.schedule(new Callable() { // from class: com.google.android.gms.internal.ads.zzfjm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzb.zza(strN);
            }
        }, j, TimeUnit.MILLISECONDS), zzgcuVar, zzgdzVar2);
    }

    public final j6.c zzd(String str) {
        try {
            return zze(str, 0L, 1);
        } catch (NullPointerException | RejectedExecutionException unused) {
            return zzgdn.zzh(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
        }
    }
}
