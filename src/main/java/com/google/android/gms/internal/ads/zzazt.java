package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazt {
    int zza;
    private final Object zzb = new Object();
    private final List zzc = new LinkedList();

    public final void zza(zzazs zzazsVar) {
        synchronized (this.zzb) {
            try {
                List list = this.zzc;
                if (list.size() >= 10) {
                    String str = "Queue is full, current size = " + list.size();
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zze(str);
                    list.remove(0);
                }
                int i9 = this.zza;
                this.zza = i9 + 1;
                zzazsVar.zzg(i9);
                zzazsVar.zzk();
                list.add(zzazsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzb(zzazs zzazsVar) {
        synchronized (this.zzb) {
            try {
                Iterator it = this.zzc.iterator();
                while (it.hasNext()) {
                    zzazs zzazsVar2 = (zzazs) it.next();
                    if (com.google.android.gms.ads.internal.zzv.zzp().zzi().zzK()) {
                        if (!com.google.android.gms.ads.internal.zzv.zzp().zzi().zzL() && !zzazsVar.equals(zzazsVar2) && zzazsVar2.zzd().equals(zzazsVar.zzd())) {
                            it.remove();
                            return true;
                        }
                    } else if (!zzazsVar.equals(zzazsVar2) && zzazsVar2.zzc().equals(zzazsVar.zzc())) {
                        it.remove();
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzc(zzazs zzazsVar) {
        synchronized (this.zzb) {
            try {
                return this.zzc.contains(zzazsVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
