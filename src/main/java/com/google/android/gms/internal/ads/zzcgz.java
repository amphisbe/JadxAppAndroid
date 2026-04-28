package com.google.android.gms.internal.ads;

import Q1.i;
import Yb.l;
import android.util.Base64;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcgz {

    @Nullable
    private String zza = null;

    @Nullable
    private zzhcs zzb = null;
    private final AtomicBoolean zzc = new AtomicBoolean(false);

    @Nullable
    public final zzhcs zza() {
        return this.zzb;
    }

    @Nullable
    public final String zzb() {
        return this.zza;
    }

    public final void zzc() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjl)).booleanValue() && !this.zzc.getAndSet(true) && l.W("GET_VARIATIONS_HEADER")) {
            try {
                String strC = i.c();
                if (strC.isEmpty()) {
                    return;
                }
                this.zza = strC;
                this.zzb = zzhcs.zzd(Base64.decode(strC, 0), zzgyr.zzb());
            } catch (zzgzw | IllegalArgumentException e2) {
                com.google.android.gms.ads.internal.zzv.zzp().zzv(e2, "ChromeVariations");
            }
        }
    }
}
