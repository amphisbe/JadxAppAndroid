package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzawv implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzawx zzb;

    public zzawv(zzawx zzawxVar, int i7, boolean z3) {
        this.zza = i7;
        this.zzb = zzawxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzatq zzatqVarZza;
        int i7 = this.zza;
        zzawx zzawxVar = this.zzb;
        if (i7 > 0) {
            try {
                Thread.sleep(i7 * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            Context context = zzawxVar.zza;
            zzatqVarZza = zzfoq.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused2) {
            zzatqVarZza = null;
        }
        zzawx zzawxVar2 = this.zzb;
        zzawxVar2.zzk = zzatqVarZza;
        int i9 = this.zza;
        if (i9 < 4) {
            if (zzatqVarZza != null && zzatqVarZza.zzaf() && !zzatqVarZza.zzg().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzatqVarZza.zzag() && zzatqVarZza.zzf().zzg() && zzatqVarZza.zzf().zza() != -2) {
                return;
            }
            zzawxVar2.zzn(i9 + 1, true);
        }
    }
}
