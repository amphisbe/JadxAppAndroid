package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdm {
    private boolean zza;

    public zzdm() {
        throw null;
    }

    public final synchronized void zza() throws InterruptedException {
        while (!this.zza) {
            wait();
        }
    }

    public final synchronized void zzb() {
        boolean z3 = false;
        while (!this.zza) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z3 = true;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized boolean zzc(long j) {
        if (j > 0) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j9 = j + jElapsedRealtime;
                if (j9 < jElapsedRealtime) {
                    zzb();
                } else {
                    boolean z3 = false;
                    while (!this.zza && jElapsedRealtime < j9) {
                        try {
                            wait(j9 - jElapsedRealtime);
                        } catch (InterruptedException unused) {
                            z3 = true;
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    if (z3) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.zza;
    }

    public final synchronized boolean zzd() {
        boolean z3;
        z3 = this.zza;
        this.zza = false;
        return z3;
    }

    public final synchronized boolean zze() {
        return this.zza;
    }

    public final synchronized boolean zzf() {
        if (this.zza) {
            return false;
        }
        this.zza = true;
        notifyAll();
        return true;
    }

    public zzdm(zzdj zzdjVar) {
    }
}
