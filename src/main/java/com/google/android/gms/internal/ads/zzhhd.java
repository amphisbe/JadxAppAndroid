package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhhd implements zzhgr {
    private final List zza;
    private final List zzb;

    static {
        zzhgs.zza(Collections.emptySet());
    }

    public /* synthetic */ zzhhd(List list, List list2, zzhhb zzhhbVar) {
        this.zza = list;
        this.zzb = list2;
    }

    public static zzhhc zza(int i7, int i9) {
        return new zzhhc(i7, i9, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhhg, com.google.android.gms.internal.ads.zzhhf
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Set zzb() {
        List list = this.zza;
        int size = list.size();
        List list2 = this.zzb;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            Collection collection = (Collection) ((zzhha) list2.get(i7)).zzb();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetZza = zzhgo.zza(size);
        int size3 = list.size();
        for (int i9 = 0; i9 < size3; i9++) {
            Object objZzb = ((zzhha) list.get(i9)).zzb();
            objZzb.getClass();
            hashSetZza.add(objZzb);
        }
        int size4 = arrayList.size();
        for (int i10 = 0; i10 < size4; i10++) {
            for (Object obj : (Collection) arrayList.get(i10)) {
                obj.getClass();
                hashSetZza.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSetZza);
    }
}
