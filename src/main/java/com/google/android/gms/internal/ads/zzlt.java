package com.google.android.gms.internal.ads;

import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzlt {
    private final Object zza;

    @Nullable
    private Looper zzb;

    @Nullable
    private HandlerThread zzc;
    private int zzd;

    public zzlt() {
        throw null;
    }

    public final Looper zza() {
        Looper looper;
        synchronized (this.zza) {
            try {
                if (this.zzb == null) {
                    boolean z3 = false;
                    if (this.zzd == 0 && this.zzc == null) {
                        z3 = true;
                    }
                    zzdd.zzf(z3);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.zzc = handlerThread;
                    handlerThread.start();
                    this.zzb = this.zzc.getLooper();
                }
                this.zzd++;
                looper = this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public final void zzb() {
        HandlerThread handlerThread;
        synchronized (this.zza) {
            try {
                zzdd.zzf(this.zzd > 0);
                int i7 = this.zzd - 1;
                this.zzd = i7;
                if (i7 == 0 && (handlerThread = this.zzc) != null) {
                    handlerThread.quit();
                    this.zzc = null;
                    this.zzb = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public zzlt(@Nullable Looper looper) {
        this.zza = new Object();
        this.zzb = null;
        this.zzc = null;
        this.zzd = 0;
    }
}
