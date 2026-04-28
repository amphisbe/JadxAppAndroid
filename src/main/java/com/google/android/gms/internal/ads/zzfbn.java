package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbn implements zzelo {
    private final Context zza;
    private final Executor zzb;
    private final zzche zzc;
    private final zzfbd zzd;
    private final zzezr zze;
    private final zzfco zzf;
    private final zzfhx zzg;
    private final zzfcu zzh;
    private j6.c zzi;

    public zzfbn(Context context, Executor executor, zzche zzcheVar, zzezr zzezrVar, zzfbd zzfbdVar, zzfcu zzfcuVar, zzfco zzfcoVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzcheVar;
        this.zze = zzezrVar;
        this.zzd = zzfbdVar;
        this.zzh = zzfcuVar;
        this.zzf = zzfcoVar;
        this.zzg = zzcheVar.zzy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzdor zzk(zzezp zzezpVar) {
        zzdor zzdorVarZzh = this.zzc.zzh();
        zzcvf zzcvfVar = new zzcvf();
        zzcvfVar.zzf(this.zza);
        zzcvfVar.zzk(((zzfbl) zzezpVar).zza);
        zzcvfVar.zzj(this.zzf);
        zzdorVarZzh.zzd(zzcvfVar.zzl());
        zzdorVarZzh.zzc(new zzdbu().zzn());
        return zzdorVarZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzelo
    public final boolean zza() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    @Override // com.google.android.gms.internal.ads.zzelo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzb(com.google.android.gms.ads.internal.client.zzm r11, java.lang.String r12, com.google.android.gms.internal.ads.zzelm r13, com.google.android.gms.internal.ads.zzeln r14) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfbn.zzb(com.google.android.gms.ads.internal.client.zzm, java.lang.String, com.google.android.gms.internal.ads.zzelm, com.google.android.gms.internal.ads.zzeln):boolean");
    }

    public final void zzj(int i7) {
        this.zzh.zzq().zza(i7);
    }
}
