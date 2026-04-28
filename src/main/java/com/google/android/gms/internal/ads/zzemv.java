package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzemv implements zzeuc {
    private final Set zza;

    public zzemv(Set set) {
        this.zza = set;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final j6.c zzb() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return zzgdn.zzh(new zzemt(arrayList, null));
    }
}
