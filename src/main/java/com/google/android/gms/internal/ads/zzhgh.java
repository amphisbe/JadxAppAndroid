package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzhgh implements Iterator {
    int zza = 0;
    final /* synthetic */ zzhgi zzb;

    public zzhgh(zzhgi zzhgiVar) {
        this.zzb = zzhgiVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7 = this.zza;
        zzhgi zzhgiVar = this.zzb;
        return i7 < zzhgiVar.zza.size() || zzhgiVar.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.zza;
        zzhgi zzhgiVar = this.zzb;
        List list = zzhgiVar.zza;
        if (i7 >= list.size()) {
            list.add(zzhgiVar.zzb.next());
            return next();
        }
        int i9 = this.zza;
        this.zza = i9 + 1;
        return list.get(i9);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
