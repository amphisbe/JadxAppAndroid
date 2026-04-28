package com.google.android.gms.measurement.internal;

import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes3.dex */
final class zzgn implements Runnable {
    private final /* synthetic */ int zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ Object zzc;
    private final /* synthetic */ Object zzd;
    private final /* synthetic */ Object zze;
    private final /* synthetic */ zzgo zzf;

    public zzgn(zzgo zzgoVar, int i7, String str, Object obj, Object obj2, Object obj3) {
        this.zza = i7;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
        this.zzf = zzgoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzha zzhaVarZzn = this.zzf.zzu.zzn();
        if (!zzhaVarZzn.zzaf()) {
            this.zzf.zza(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (this.zzf.zza == 0) {
            if (this.zzf.zze().zzz()) {
                this.zzf.zza = 'C';
            } else {
                this.zzf.zza = 'c';
            }
        }
        if (this.zzf.zzb < 0) {
            this.zzf.zzb = 106000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.zza);
        char c5 = this.zzf.zza;
        long j = this.zzf.zzb;
        String strZza = zzgo.zza(true, this.zzb, this.zzc, this.zzd, this.zze);
        StringBuilder sb2 = new StringBuilder("2");
        sb2.append(cCharAt);
        sb2.append(c5);
        sb2.append(j);
        String strI = e.i(sb2, ":", strZza);
        if (strI.length() > 1024) {
            strI = this.zzb.substring(0, 1024);
        }
        zzhe zzheVar = zzhaVarZzn.zzb;
        if (zzheVar != null) {
            zzheVar.zza(strI, 1L);
        }
    }
}
