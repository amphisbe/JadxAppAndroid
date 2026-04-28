package com.google.android.gms.internal.play_billing;

import com.ss.texturerender.TextureRenderKeys;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzdl extends zzco {
    final /* synthetic */ zzdm zza;

    public zzdl(zzdm zzdmVar) {
        this.zza = zzdmVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        zzbe.zza(i7, this.zza.zzc, TextureRenderKeys.KEY_IS_INDEX);
        int i9 = i7 + i7;
        Object obj = this.zza.zzb[i9];
        Objects.requireNonNull(obj);
        Object obj2 = this.zza.zzb[i9 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcj
    public final boolean zzf() {
        return true;
    }
}
