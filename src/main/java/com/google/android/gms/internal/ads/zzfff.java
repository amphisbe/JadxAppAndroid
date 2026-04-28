package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfff {
    private final zzfej zza;
    private final zzffd zzb;
    private final zzfef zzc;
    private zzffl zze;
    private int zzf = 1;
    private final ArrayDeque zzd = new ArrayDeque();

    public zzfff(zzfej zzfejVar, zzfef zzfefVar, zzffd zzffdVar) {
        this.zza = zzfejVar;
        this.zzc = zzfefVar;
        this.zzb = zzffdVar;
        zzfefVar.zzb(new zzffa(this));
    }

    public static /* synthetic */ void zzc(zzfff zzfffVar) {
        synchronized (zzfffVar) {
            zzfffVar.zzf = 1;
            zzfffVar.zzh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzh() {
        zzffe zzffeVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzgy)).booleanValue() && !com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzh()) {
            this.zzd.clear();
            return;
        }
        if (zzi()) {
            while (true) {
                ArrayDeque arrayDeque = this.zzd;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                zzffeVar = (zzffe) arrayDeque.pollFirst();
                if (zzffeVar == null || (zzffeVar.zza() != null && this.zza.zze(zzffeVar.zza()))) {
                    break;
                }
            }
            zzffl zzfflVar = new zzffl(this.zza, this.zzb, zzffeVar);
            this.zze = zzfflVar;
            zzfflVar.zzd(new zzffb(this, zzffeVar));
        }
    }

    private final synchronized boolean zzi() {
        return this.zze == null;
    }

    @Nullable
    public final synchronized j6.c zza(zzffe zzffeVar) {
        this.zzf = 2;
        if (zzi()) {
            return null;
        }
        return this.zze.zzc(zzffeVar);
    }

    public final synchronized void zzf(zzffe zzffeVar) {
        this.zzd.add(zzffeVar);
    }
}
