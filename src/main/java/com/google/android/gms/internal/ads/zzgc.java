package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgc implements zzgj {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;

    @Nullable
    private zzgo zzd;

    public zzgc(boolean z3) {
        this.zza = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzf(zzhj zzhjVar) {
        zzhjVar.getClass();
        ArrayList arrayList = this.zzb;
        if (arrayList.contains(zzhjVar)) {
            return;
        }
        arrayList.add(zzhjVar);
        this.zzc++;
    }

    public final void zzg(int i7) {
        zzgo zzgoVar = this.zzd;
        String str = zzex.zza;
        for (int i9 = 0; i9 < this.zzc; i9++) {
            ((zzhj) this.zzb.get(i9)).zza(this, zzgoVar, this.zza, i7);
        }
    }

    public final void zzh() {
        zzgo zzgoVar = this.zzd;
        String str = zzex.zza;
        for (int i7 = 0; i7 < this.zzc; i7++) {
            ((zzhj) this.zzb.get(i7)).zzb(this, zzgoVar, this.zza);
        }
        this.zzd = null;
    }

    public final void zzi(zzgo zzgoVar) {
        for (int i7 = 0; i7 < this.zzc; i7++) {
            ((zzhj) this.zzb.get(i7)).zzc(this, zzgoVar, this.zza);
        }
    }

    public final void zzj(zzgo zzgoVar) {
        this.zzd = zzgoVar;
        for (int i7 = 0; i7 < this.zzc; i7++) {
            ((zzhj) this.zzb.get(i7)).zzd(this, zzgoVar, this.zza);
        }
    }
}
