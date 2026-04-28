package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgcx extends zzgcn {
    private List zza;

    public zzgcx(zzfyl zzfylVar, boolean z3) {
        super(zzfylVar, z3, true);
        List listEmptyList = zzfylVar.isEmpty() ? Collections.emptyList() : zzfzg.zzb(zzfylVar.size());
        for (int i7 = 0; i7 < zzfylVar.size(); i7++) {
            listEmptyList.add(null);
        }
        this.zza = listEmptyList;
    }

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final void zzA(int i7) {
        super.zzA(i7);
        this.zza = null;
    }

    public abstract Object zzD(List list);

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final void zzx(int i7, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i7, new zzgcw(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final void zzy() {
        List list = this.zza;
        if (list != null) {
            zzc(zzD(list));
        }
    }
}
