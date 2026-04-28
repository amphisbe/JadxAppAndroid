package com.google.android.gms.internal.ads;

import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
final class zzabt {
    public static void zza(Surface surface, float f5) {
        try {
            surface.setFrameRate(f5, f5 == 0.0f ? 0 : 1);
        } catch (IllegalStateException e2) {
            zzea.zzd("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e2);
        }
    }
}
