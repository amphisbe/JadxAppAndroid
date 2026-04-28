package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzqz {
    public static void zza(AudioTrack audioTrack, @Nullable zzpp zzppVar) {
        audioTrack.setPreferredDevice(zzppVar == null ? null : zzppVar.zza);
    }
}
