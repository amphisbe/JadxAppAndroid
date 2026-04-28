package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgac extends zzfyq {
    static final zzfyq zza = new zzgac(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzgac(Object[] objArr, int i7) {
        this.zzb = objArr;
        this.zzc = i7;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        zzfvp.zza(i7, this.zzc, TextureRenderKeys.KEY_IS_INDEX);
        Object obj = this.zzb[i7];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfyq, com.google.android.gms.internal.ads.zzfyl
    public final int zza(Object[] objArr, int i7) {
        Object[] objArr2 = this.zzb;
        int i9 = this.zzc;
        System.arraycopy(objArr2, 0, objArr, i7, i9);
        return i7 + i9;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final Object[] zzg() {
        return this.zzb;
    }
}
