package com.google.android.gms.internal.ads;

import java.util.AbstractList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgzr extends AbstractList {
    private final zzgzp zza;
    private final zzgzq zzb;

    public zzgzr(zzgzp zzgzpVar, zzgzq zzgzqVar) {
        this.zza = zzgzpVar;
        this.zzb = zzgzqVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return this.zzb.zzb(this.zza.zzd(i7));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
