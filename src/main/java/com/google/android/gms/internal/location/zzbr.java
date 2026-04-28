package com.google.android.gms.internal.location;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
final class zzbr extends zzbs {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzbs zzc;

    public zzbr(zzbs zzbsVar, int i7, int i9) {
        this.zzc = zzbsVar;
        this.zza = i7;
        this.zzb = i9;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        zzbm.zza(i7, this.zzb, TextureRenderKeys.KEY_IS_INDEX);
        return this.zzc.get(i7 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.location.zzbs, java.util.List
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzbs subList(int i7, int i9) {
        zzbm.zzc(i7, i9, this.zzb);
        zzbs zzbsVar = this.zzc;
        int i10 = this.zza;
        return zzbsVar.subList(i7 + i10, i9 + i10);
    }
}
