package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfys {
    Object[] zza;
    int zzb;
    zzfyr zzc;

    public zzfys() {
        this(4);
    }

    private final void zzd(int i7) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i9 = i7 + i7;
        if (i9 > length) {
            this.zza = Arrays.copyOf(objArr, zzfyk.zze(length, i9));
        }
    }

    public final zzfys zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zzfxn.zzb(obj, obj2);
        Object[] objArr = this.zza;
        int i7 = this.zzb;
        int i9 = i7 + i7;
        objArr[i9] = obj;
        objArr[i9 + 1] = obj2;
        this.zzb = i7 + 1;
        return this;
    }

    public final zzfys zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zzd(((Collection) iterable).size() + this.zzb);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzfyt zzc() {
        zzfyr zzfyrVar = this.zzc;
        if (zzfyrVar != null) {
            throw zzfyrVar.zza();
        }
        zzgah zzgahVarZzj = zzgah.zzj(this.zzb, this.zza, this);
        zzfyr zzfyrVar2 = this.zzc;
        if (zzfyrVar2 == null) {
            return zzgahVarZzj;
        }
        throw zzfyrVar2.zza();
    }

    public zzfys(int i7) {
        this.zza = new Object[i7 + i7];
        this.zzb = 0;
    }
}
