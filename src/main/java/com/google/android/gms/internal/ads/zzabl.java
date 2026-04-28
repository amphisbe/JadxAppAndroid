package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzabl implements zzca {
    private final zzby zza = new zzabk(false);

    public zzabl(boolean z3) {
    }

    @Override // com.google.android.gms.internal.ads.zzca
    public final zzcc zza(Context context, zzk zzkVar, zzn zznVar, zzcb zzcbVar, Executor executor, zzbv zzbvVar, List list, long j, boolean z3) {
        try {
            try {
                return ((zzca) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(zzby.class).newInstance(this.zza)).zza(context, zzkVar, zznVar, zzcbVar, executor, zzbvVar, list, 0L, false);
            } catch (Exception e2) {
                e = e2;
                throw new IllegalStateException(e);
            }
        } catch (Exception e10) {
            e = e10;
        }
    }
}
