package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes2.dex */
final class zzaji {
    public final zzajp zza;
    public final zzajs zzb;
    public final zzafb zzc;

    @Nullable
    public final zzafc zzd;
    public int zze;

    public zzaji(zzajp zzajpVar, zzajs zzajsVar, zzafb zzafbVar) {
        this.zza = zzajpVar;
        this.zzb = zzajsVar;
        this.zzc = zzafbVar;
        this.zzd = MimeTypes.AUDIO_TRUEHD.equals(zzajpVar.zzg.zzo) ? new zzafc() : null;
    }
}
