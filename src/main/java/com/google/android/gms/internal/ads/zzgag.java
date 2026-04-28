package com.google.android.gms.internal.ads;

import com.ss.texturerender.TextureRenderKeys;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgag extends zzfyq {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    public zzgag(Object[] objArr, int i7, int i9) {
        this.zza = objArr;
        this.zzb = i7;
        this.zzc = i9;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        zzfvp.zza(i7, this.zzc, TextureRenderKeys.KEY_IS_INDEX);
        Object obj = this.zza[i7 + i7 + this.zzb];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final boolean zzf() {
        return true;
    }
}
