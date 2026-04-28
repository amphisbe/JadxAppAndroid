package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzgcq extends zzgco {
    private zzgcq() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgco
    public final int zza(zzgcs zzgcsVar) {
        int i7;
        synchronized (zzgcsVar) {
            i7 = zzgcsVar.remainingField - 1;
            zzgcsVar.remainingField = i7;
        }
        return i7;
    }

    @Override // com.google.android.gms.internal.ads.zzgco
    public final void zzb(zzgcs zzgcsVar, Set set, Set set2) {
        synchronized (zzgcsVar) {
            try {
                if (zzgcsVar.seenExceptionsField == null) {
                    zzgcsVar.seenExceptionsField = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ zzgcq(zzgcr zzgcrVar) {
        super(null);
    }
}
