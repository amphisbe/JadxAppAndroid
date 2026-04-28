package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcnx implements zzazd {
    private zzcfg zza;
    private final Executor zzb;
    private final zzcnj zzc;
    private final Clock zzd;
    private boolean zze = false;
    private boolean zzf = false;
    private final zzcnm zzg = new zzcnm();

    public zzcnx(Executor executor, zzcnj zzcnjVar, Clock clock) {
        this.zzb = executor;
        this.zzc = zzcnjVar;
        this.zzd = clock;
    }

    public static /* synthetic */ void zza(zzcnx zzcnxVar, JSONObject jSONObject) {
        String strG = AbstractC4549a.g("Calling AFMA_updateActiveView(", jSONObject.toString(), ")");
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze(strG);
        zzcnxVar.zza.zzp("AFMA_updateActiveView", jSONObject);
    }

    private final void zzg() {
        try {
            final JSONObject jSONObjectZza = this.zzc.zzb(this.zzg);
            if (this.zza != null) {
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcnw
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzcnx.zza(this.zza, jSONObjectZza);
                    }
                });
            }
        } catch (JSONException e2) {
            com.google.android.gms.ads.internal.util.zze.zzb("Failed to call video active view js", e2);
        }
    }

    public final void zzb() {
        this.zze = false;
    }

    public final void zzd() {
        this.zze = true;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzazd
    public final void zzdr(zzazc zzazcVar) {
        boolean z3 = this.zzf ? false : zzazcVar.zzj;
        zzcnm zzcnmVar = this.zzg;
        zzcnmVar.zza = z3;
        zzcnmVar.zzd = this.zzd.elapsedRealtime();
        zzcnmVar.zzf = zzazcVar;
        if (this.zze) {
            zzg();
        }
    }

    public final void zze(boolean z3) {
        this.zzf = z3;
    }

    public final void zzf(zzcfg zzcfgVar) {
        this.zza = zzcfgVar;
    }
}
