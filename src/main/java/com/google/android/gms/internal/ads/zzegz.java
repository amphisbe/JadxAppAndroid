package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzegz implements zzgdj {
    final /* synthetic */ long zza;
    final /* synthetic */ zzfcd zzb;
    final /* synthetic */ zzfca zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzfju zze;
    final /* synthetic */ zzfcn zzf;
    final /* synthetic */ zzehb zzg;

    public zzegz(zzehb zzehbVar, long j, zzfcd zzfcdVar, zzfca zzfcaVar, String str, zzfju zzfjuVar, zzfcn zzfcnVar) {
        this.zza = j;
        this.zzb = zzfcdVar;
        this.zzc = zzfcaVar;
        this.zzd = str;
        this.zze = zzfjuVar;
        this.zzf = zzfcnVar;
        Objects.requireNonNull(zzehbVar);
        this.zzg = zzehbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062 A[PHI: r8
  0x0062: PHI (r8v1 int) = (r8v0 int), (r8v3 int), (r8v3 int), (r8v3 int) binds: [B:16:0x002f, B:21:0x004a, B:23:0x004e, B:25:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgdj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(java.lang.Throwable r17) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzegz.zza(java.lang.Throwable):void");
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    public final void zzb(Object obj) {
        zzehb zzehbVar = this.zzg;
        long jElapsedRealtime = zzehbVar.zza.elapsedRealtime() - this.zza;
        synchronized (zzehbVar) {
            try {
                if (zzehbVar.zze) {
                    zzehbVar.zzb.zza(this.zzb, this.zzc, 0, null, jElapsedRealtime);
                }
                if (zzehbVar.zzg) {
                    return;
                }
                zzfca zzfcaVar = this.zzc;
                if (zzehbVar.zzq(zzfcaVar)) {
                    ((zzeha) zzehbVar.zzd.get(zzfcaVar)).zzd = jElapsedRealtime;
                } else {
                    zzehbVar.zzd.put(zzfcaVar, new zzeha(this.zzd, zzfcaVar.zzaf, 0, jElapsedRealtime, null));
                }
                zzehbVar.zzf.zzg(zzfcaVar, jElapsedRealtime, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
