package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxr extends zzgxs {
    final /* synthetic */ zzgxz zza;
    private int zzb;
    private final int zzc;

    public zzgxr(zzgxz zzgxzVar) {
        Objects.requireNonNull(zzgxzVar);
        this.zza = zzgxzVar;
        this.zzb = 0;
        this.zzc = zzgxzVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    public final byte zza() {
        int i7 = this.zzb;
        if (i7 >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i7 + 1;
        return this.zza.zzb(i7);
    }
}
