package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzfyc extends zzfyf {
    public zzfyc() {
        super(null);
    }

    public static final zzfyf zzf(int i7) {
        return i7 < 0 ? zzfyf.zzb : i7 > 0 ? zzfyf.zzc : zzfyf.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfyf
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfyf
    public final zzfyf zzb(int i7, int i9) {
        return zzf(Integer.compare(i7, i9));
    }

    @Override // com.google.android.gms.internal.ads.zzfyf
    public final zzfyf zzc(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzfyf
    public final zzfyf zzd(boolean z3, boolean z7) {
        return zzf(Boolean.compare(z3, z7));
    }

    @Override // com.google.android.gms.internal.ads.zzfyf
    public final zzfyf zze(boolean z3, boolean z7) {
        return zzf(Boolean.compare(z7, z3));
    }
}
