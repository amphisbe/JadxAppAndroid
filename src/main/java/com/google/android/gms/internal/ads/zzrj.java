package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzrj implements zzqr {
    final /* synthetic */ zzro zza;

    public /* synthetic */ zzrj(zzro zzroVar, zzrn zzrnVar) {
        Objects.requireNonNull(zzroVar);
        this.zza = zzroVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqr
    public final void zza(long j) {
        zzea.zzf("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j);
    }

    @Override // com.google.android.gms.internal.ads.zzqr
    public final void zzb(long j) {
        zzro zzroVar = this.zza;
        if (zzroVar.zzq != null) {
            ((zzrs) zzroVar.zzq).zza.zzc.zzx(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqr
    public final void zzc(long j, long j9, long j10, long j11) {
        zzro zzroVar = this.zza;
        long jZzN = zzroVar.zzN();
        long jZzO = zzroVar.zzO();
        StringBuilder sbR = AbstractC3879d.r(j, "Spurious audio timestamp (frame position mismatch): ", ", ");
        sbR.append(j9);
        AbstractC4549a.p(sbR, ", ", j10, ", ");
        sbR.append(j11);
        AbstractC4549a.p(sbR, ", ", jZzN, ", ");
        sbR.append(jZzO);
        zzea.zzf("DefaultAudioSink", sbR.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzqr
    public final void zzd(long j, long j9, long j10, long j11) {
        zzro zzroVar = this.zza;
        long jZzN = zzroVar.zzN();
        long jZzO = zzroVar.zzO();
        StringBuilder sbR = AbstractC3879d.r(j, "Spurious audio timestamp (system clock mismatch): ", ", ");
        sbR.append(j9);
        AbstractC4549a.p(sbR, ", ", j10, ", ");
        sbR.append(j11);
        AbstractC4549a.p(sbR, ", ", jZzN, ", ");
        sbR.append(jZzO);
        zzea.zzf("DefaultAudioSink", sbR.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzqr
    public final void zze(int i7, long j) {
        zzro zzroVar = this.zza;
        if (zzroVar.zzq != null) {
            ((zzrs) zzroVar.zzq).zza.zzc.zzz(i7, j, SystemClock.elapsedRealtime() - zzroVar.zzW);
        }
    }
}
