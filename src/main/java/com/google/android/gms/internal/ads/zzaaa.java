package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaaa {
    public static final zzzt zza = new zzzt(2, -9223372036854775807L, null);
    public static final zzzt zzb = new zzzt(3, -9223372036854775807L, null);
    private final zzaai zzc = zzaag.zza(zzex.zzF("ExoPlayer:Loader:ProgressiveMediaPeriod"), new zzdn() { // from class: com.google.android.gms.internal.ads.zzzr
        @Override // com.google.android.gms.internal.ads.zzdn
        public final void zza(Object obj) {
            ((ExecutorService) obj).shutdown();
        }
    });

    @Nullable
    private zzzu zzd;

    @Nullable
    private IOException zze;

    public zzaaa(String str) {
    }

    public static zzzt zzb(boolean z3, long j) {
        return new zzzt(z3 ? 1 : 0, j, null);
    }

    public final long zza(zzzv zzzvVar, zzzs zzzsVar, int i7) {
        Looper looperMyLooper = Looper.myLooper();
        zzdd.zzb(looperMyLooper);
        this.zze = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new zzzu(this, looperMyLooper, zzzvVar, zzzsVar, i7, jElapsedRealtime).zzc(0L);
        return jElapsedRealtime;
    }

    public final void zzg() {
        zzzu zzzuVar = this.zzd;
        zzdd.zzb(zzzuVar);
        zzzuVar.zza(false);
    }

    public final void zzh() {
        this.zze = null;
    }

    public final void zzi(int i7) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null) {
            throw iOException;
        }
        zzzu zzzuVar = this.zzd;
        if (zzzuVar != null) {
            zzzuVar.zzb(i7);
        }
    }

    public final void zzj(@Nullable zzzw zzzwVar) {
        zzzu zzzuVar = this.zzd;
        if (zzzuVar != null) {
            zzzuVar.zza(true);
        }
        zzaai zzaaiVar = this.zzc;
        zzaaiVar.execute(new zzzx(zzzwVar));
        zzaaiVar.zza();
    }

    public final boolean zzk() {
        return this.zze != null;
    }

    public final boolean zzl() {
        return this.zzd != null;
    }
}
