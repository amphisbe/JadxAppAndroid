package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zztl extends Exception {

    @Nullable
    public final String zza;
    public final boolean zzb;

    @Nullable
    public final zzti zzc;

    @Nullable
    public final String zzd;

    public zztl(zzz zzzVar, @Nullable Throwable th, boolean z3, int i7) {
        this(N.j(i7, "Decoder init failed: [", "], ", zzzVar.toString()), th, zzzVar.zzo, false, null, AbstractC3879d.k(Math.abs(i7), "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_"), null);
    }

    public static /* bridge */ /* synthetic */ zztl zza(zztl zztlVar, zztl zztlVar2) {
        return new zztl(zztlVar.getMessage(), zztlVar.getCause(), zztlVar.zza, false, zztlVar.zzc, zztlVar.zzd, zztlVar2);
    }

    public zztl(zzz zzzVar, @Nullable Throwable th, boolean z3, zzti zztiVar) {
        this(AbstractC4549a.h("Decoder init failed: ", zztiVar.zza, ", ", zzzVar.toString()), th, zzzVar.zzo, false, zztiVar, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
    }

    private zztl(@Nullable String str, @Nullable Throwable th, @Nullable String str2, boolean z3, @Nullable zzti zztiVar, @Nullable String str3, @Nullable zztl zztlVar) {
        super(str, th);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zztiVar;
        this.zzd = str3;
    }
}
