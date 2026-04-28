package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes2.dex */
public final class zzab {
    private boolean zza = false;
    private float zzb = 1.0f;

    public static float zzb(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return 0.0f;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        if (streamMaxVolume != 0) {
            return streamVolume / streamMaxVolume;
        }
        return 0.0f;
    }

    private final synchronized boolean zzf() {
        return this.zzb >= 0.0f;
    }

    public final synchronized float zza() {
        if (!zzf()) {
            return 1.0f;
        }
        return this.zzb;
    }

    public final synchronized void zzc(boolean z3) {
        this.zza = z3;
    }

    public final synchronized void zzd(float f5) {
        this.zzb = f5;
    }

    public final synchronized boolean zze() {
        return this.zza;
    }
}
