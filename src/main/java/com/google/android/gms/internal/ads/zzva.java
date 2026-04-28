package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzva extends zzuv {
    public static final Object zzc = new Object();

    @Nullable
    private final Object zzd;

    @Nullable
    private final Object zze;

    private zzva(zzbl zzblVar, @Nullable Object obj, @Nullable Object obj2) {
        super(zzblVar);
        this.zzd = obj;
        this.zze = obj2;
    }

    public static zzva zzq(zzap zzapVar) {
        return new zzva(new zzvb(zzapVar), zzbk.zza, zzc);
    }

    public static zzva zzr(zzbl zzblVar, @Nullable Object obj, @Nullable Object obj2) {
        return new zzva(zzblVar, obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzuv, com.google.android.gms.internal.ads.zzbl
    public final int zza(Object obj) {
        Object obj2;
        if (zzc.equals(obj) && (obj2 = this.zze) != null) {
            obj = obj2;
        }
        return this.zzb.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzuv, com.google.android.gms.internal.ads.zzbl
    public final zzbj zzd(int i7, zzbj zzbjVar, boolean z3) {
        this.zzb.zzd(i7, zzbjVar, z3);
        if (Objects.equals(zzbjVar.zzb, this.zze) && z3) {
            zzbjVar.zzb = zzc;
        }
        return zzbjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzuv, com.google.android.gms.internal.ads.zzbl
    public final zzbk zze(int i7, zzbk zzbkVar, long j) {
        this.zzb.zze(i7, zzbkVar, j);
        if (Objects.equals(zzbkVar.zzb, this.zzd)) {
            zzbkVar.zzb = zzbk.zza;
        }
        return zzbkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzuv, com.google.android.gms.internal.ads.zzbl
    public final Object zzf(int i7) {
        Object objZzf = this.zzb.zzf(i7);
        return Objects.equals(objZzf, this.zze) ? zzc : objZzf;
    }

    public final zzva zzp(zzbl zzblVar) {
        return new zzva(zzblVar, this.zzd, this.zze);
    }
}
