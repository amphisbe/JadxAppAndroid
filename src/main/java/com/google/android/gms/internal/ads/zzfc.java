package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfc extends zzff {
    public final long zza;
    public final List zzb;
    public final List zzc;

    public zzfc(int i7, long j) {
        super(i7, null);
        this.zza = j;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzff
    public final String toString() {
        List list = this.zzb;
        return zzff.zze(this.zzd) + " leaves: " + Arrays.toString(list.toArray()) + " containers: " + Arrays.toString(this.zzc.toArray());
    }

    @Nullable
    public final zzfc zza(int i7) {
        List list = this.zzc;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            zzfc zzfcVar = (zzfc) list.get(i9);
            if (zzfcVar.zzd == i7) {
                return zzfcVar;
            }
        }
        return null;
    }

    @Nullable
    public final zzfd zzb(int i7) {
        List list = this.zzb;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            zzfd zzfdVar = (zzfd) list.get(i9);
            if (zzfdVar.zzd == i7) {
                return zzfdVar;
            }
        }
        return null;
    }

    public final void zzc(zzfc zzfcVar) {
        this.zzc.add(zzfcVar);
    }

    public final void zzd(zzfd zzfdVar) {
        this.zzb.add(zzfdVar);
    }
}
