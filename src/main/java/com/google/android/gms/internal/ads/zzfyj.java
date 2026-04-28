package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class zzfyj extends zzfyk {
    Object[] zza;
    int zzb;
    boolean zzc;

    public zzfyj(int i7) {
        zzfxn.zza(i7, "initialCapacity");
        this.zza = new Object[i7];
        this.zzb = 0;
    }

    private final void zzf(int i7) {
        int length = this.zza.length;
        int iZze = zzfyk.zze(length, this.zzb + i7);
        if (iZze > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, iZze);
            this.zzc = false;
        }
    }

    public final zzfyj zza(Object obj) {
        obj.getClass();
        zzf(1);
        Object[] objArr = this.zza;
        int i7 = this.zzb;
        this.zzb = i7 + 1;
        objArr[i7] = obj;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfyk
    public /* bridge */ /* synthetic */ zzfyk zzb(Object obj) {
        throw null;
    }

    public final zzfyk zzc(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            zzf(collection.size());
            if (collection instanceof zzfyl) {
                this.zzb = ((zzfyl) collection).zza(this.zza, this.zzb);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzb(it.next());
        }
        return this;
    }

    public final void zzd(Object[] objArr, int i7) {
        zzgaa.zzb(objArr, 2);
        zzf(2);
        System.arraycopy(objArr, 0, this.zza, this.zzb, 2);
        this.zzb += 2;
    }
}
