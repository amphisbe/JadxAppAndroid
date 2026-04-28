package com.google.android.gms.internal.fido;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes2.dex */
final class zzcb extends zzcc {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzcc zzc;

    public zzcb(zzcc zzccVar, int i7, int i9) {
        this.zzc = zzccVar;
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

    @Override // com.google.android.gms.internal.fido.zzby
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.fido.zzby
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.fido.zzby
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.fido.zzcc, java.util.List
    /* JADX INFO: renamed from: zzg */
    public final zzcc subList(int i7, int i9) {
        zzbm.zze(i7, i9, this.zzb);
        int i10 = this.zza;
        return this.zzc.subList(i7 + i10, i9 + i10);
    }
}
