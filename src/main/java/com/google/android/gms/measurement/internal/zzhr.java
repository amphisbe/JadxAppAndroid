package com.google.android.gms.measurement.internal;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhr implements com.google.android.gms.internal.measurement.zzv {
    private final /* synthetic */ zzhl zza;

    public zzhr(zzhl zzhlVar) {
        this.zza = zzhlVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void zza(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List<String> list, boolean z3, boolean z7) {
        int i7 = zzht.zza[zzsVar.ordinal()];
        zzgq zzgqVarZzo = i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? this.zza.zzj().zzo() : this.zza.zzj().zzp() : z3 ? this.zza.zzj().zzw() : !z7 ? this.zza.zzj().zzv() : this.zza.zzj().zzu() : z3 ? this.zza.zzj().zzn() : !z7 ? this.zza.zzj().zzm() : this.zza.zzj().zzg() : this.zza.zzj().zzc();
        int size = list.size();
        if (size == 1) {
            zzgqVarZzo.zza(str, list.get(0));
            return;
        }
        if (size == 2) {
            zzgqVarZzo.zza(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzgqVarZzo.zza(str);
        } else {
            zzgqVarZzo.zza(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
