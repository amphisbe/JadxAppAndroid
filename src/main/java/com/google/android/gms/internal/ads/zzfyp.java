package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfyp extends zzfyq {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzfyq zzc;

    public zzfyp(zzfyq zzfyqVar, int i7, int i9) {
        Objects.requireNonNull(zzfyqVar);
        this.zzc = zzfyqVar;
        this.zza = i7;
        this.zzb = i9;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        zzfvp.zza(i7, this.zzb, TextureRenderKeys.KEY_IS_INDEX);
        return this.zzc.get(i7 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzfyq, java.util.List
    /* JADX INFO: renamed from: zzh */
    public final zzfyq subList(int i7, int i9) {
        zzfvp.zzk(i7, i9, this.zzb);
        int i10 = this.zza;
        return this.zzc.subList(i7 + i10, i9 + i10);
    }
}
