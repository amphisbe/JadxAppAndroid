package com.google.android.gms.internal.play_billing;

import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes3.dex */
final class zzcn extends zzco {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzco zzc;

    public zzcn(zzco zzcoVar, int i7, int i9) {
        this.zzc = zzcoVar;
        this.zza = i7;
        this.zzb = i9;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        zzbe.zza(i7, this.zzb, TextureRenderKeys.KEY_IS_INDEX);
        return this.zzc.get(i7 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcj
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcj
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcj
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcj
    public final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.play_billing.zzco, java.util.List
    /* JADX INFO: renamed from: zzi */
    public final zzco subList(int i7, int i9) {
        zzbe.zze(i7, i9, this.zzb);
        int i10 = this.zza;
        return this.zzc.subList(i7 + i10, i9 + i10);
    }
}
