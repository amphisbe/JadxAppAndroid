package com.google.android.gms.internal.ads;

import java.util.Iterator;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzgat extends zzfyv {
    final transient Object zza;

    public zzgat(Object obj) {
        obj.getClass();
        this.zza = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzfyl, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzfyv, com.google.android.gms.internal.ads.zzfyl, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzfyz(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC4549a.g("[", this.zza.toString(), "]");
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final int zza(Object[] objArr, int i7) {
        objArr[i7] = this.zza;
        return i7 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfyv, com.google.android.gms.internal.ads.zzfyl
    public final zzfyq zzd() {
        return zzfyq.zzo(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv, com.google.android.gms.internal.ads.zzfyl
    /* JADX INFO: renamed from: zze */
    public final zzgaw iterator() {
        return new zzfyz(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfyl
    public final boolean zzf() {
        return false;
    }
}
