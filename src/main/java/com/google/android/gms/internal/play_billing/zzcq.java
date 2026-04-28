package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcq {
    Object[] zza = new Object[8];
    int zzb = 0;
    zzcp zzc;

    public final zzcq zza(Object obj, Object obj2) {
        int i7 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i9 = i7 + i7;
        if (i9 > length) {
            this.zza = Arrays.copyOf(objArr, zzci.zzc(length, i9));
        }
        zzbw.zzb(obj, obj2);
        Object[] objArr2 = this.zza;
        int i10 = this.zzb;
        int i11 = i10 + i10;
        objArr2[i11] = obj;
        objArr2[i11 + 1] = obj2;
        this.zzb = i10 + 1;
        return this;
    }

    public final zzcr zzb() {
        zzcp zzcpVar = this.zzc;
        if (zzcpVar != null) {
            throw zzcpVar.zza();
        }
        zzdp zzdpVarZzg = zzdp.zzg(this.zzb, this.zza, this);
        zzcp zzcpVar2 = this.zzc;
        if (zzcpVar2 == null) {
            return zzdpVarZzg;
        }
        throw zzcpVar2.zza();
    }
}
