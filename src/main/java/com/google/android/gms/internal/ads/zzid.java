package com.google.android.gms.internal.ads;

import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzid {
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    public int zzj;
    public long zzk;
    public int zzl;

    public final String toString() {
        int i7 = this.zza;
        int i9 = this.zzb;
        int i10 = this.zzc;
        int i11 = this.zzd;
        int i12 = this.zze;
        int i13 = this.zzf;
        int i14 = this.zzg;
        int i15 = this.zzh;
        int i16 = this.zzi;
        int i17 = this.zzj;
        long j = this.zzk;
        int i18 = this.zzl;
        String str = zzex.zza;
        Locale locale = Locale.US;
        StringBuilder sbS = AbstractC3879d.s("DecoderCounters {\n decoderInits=", i7, ",\n decoderReleases=", i9, "\n queuedInputBuffers=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i10, "\n skippedInputBuffers=", i11, "\n renderedOutputBuffers=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i12, "\n skippedOutputBuffers=", i13, "\n droppedBuffers=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i14, "\n droppedInputBuffers=", i15, "\n maxConsecutiveDroppedBuffers=");
        com.mbridge.msdk.video.bt.component.e.v(sbS, i16, "\n droppedToKeyframeEvents=", i17, "\n totalVideoFrameProcessingOffsetUs=");
        sbS.append(j);
        sbS.append("\n videoFrameProcessingOffsetCount=");
        sbS.append(i18);
        sbS.append("\n}");
        return sbS.toString();
    }

    public final synchronized void zza() {
    }
}
