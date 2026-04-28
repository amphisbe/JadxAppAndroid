package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxw extends zzfxj {
    final /* synthetic */ zzfxz zza;
    private final Object zzb;
    private int zzc;

    public zzfxw(zzfxz zzfxzVar, int i7) {
        Objects.requireNonNull(zzfxzVar);
        this.zza = zzfxzVar;
        this.zzb = zzfxz.zzg(zzfxzVar, i7);
        this.zzc = i7;
    }

    private final void zza() {
        int i7 = this.zzc;
        if (i7 != -1) {
            zzfxz zzfxzVar = this.zza;
            if (i7 < zzfxzVar.size() && zzfvm.zza(this.zzb, zzfxz.zzg(zzfxzVar, this.zzc))) {
                return;
            }
        }
        this.zzc = this.zza.zzw(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfxj, java.util.Map.Entry
    public final Object getValue() {
        zzfxz zzfxzVar = this.zza;
        Map mapZzl = zzfxzVar.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.zzb);
        }
        zza();
        int i7 = this.zzc;
        if (i7 == -1) {
            return null;
        }
        return zzfxz.zzj(zzfxzVar, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzfxj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zzfxz zzfxzVar = this.zza;
        Map mapZzl = zzfxzVar.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.zzb, obj);
        }
        zza();
        int i7 = this.zzc;
        if (i7 == -1) {
            zzfxzVar.put(this.zzb, obj);
            return null;
        }
        Object objZzj = zzfxz.zzj(zzfxzVar, i7);
        zzfxz.zzn(zzfxzVar, this.zzc, obj);
        return objZzj;
    }
}
