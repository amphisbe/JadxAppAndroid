package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbaf implements Comparator {
    public zzbaf(zzbah zzbahVar) {
        Objects.requireNonNull(zzbahVar);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbal zzbalVar = (zzbal) obj;
        zzbal zzbalVar2 = (zzbal) obj2;
        int i7 = zzbalVar.zzc - zzbalVar2.zzc;
        return i7 != 0 ? i7 : Long.compare(zzbalVar.zza, zzbalVar2.zza);
    }
}
