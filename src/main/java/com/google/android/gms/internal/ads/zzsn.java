package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsn implements zztd {
    private final zzfwh zza;
    private final zzfwh zzb;

    public zzsn(int i7) {
        zzsl zzslVar = new zzsl(i7);
        zzsm zzsmVar = new zzsm(i7);
        this.zza = zzslVar;
        this.zzb = zzsmVar;
    }

    public static /* synthetic */ HandlerThread zza(int i7) {
        return new HandlerThread(zzsp.zzt(i7, "ExoPlayer:MediaCodecAsyncAdapter:"));
    }

    public static /* synthetic */ HandlerThread zzb(int i7) {
        return new HandlerThread(zzsp.zzt(i7, "ExoPlayer:MediaCodecQueueingThread:"));
    }

    public final zzsp zzc(zztc zztcVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        zzti zztiVar = zztcVar.zza;
        String str = zztiVar.zza;
        zzsp zzspVar = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                zzsp zzspVar2 = new zzsp(mediaCodecCreateByCodecName, zza(((zzsl) this.zza).zza), new zzst(mediaCodecCreateByCodecName, zzb(((zzsm) this.zzb).zza)), zztcVar.zzf, null);
                try {
                    Trace.endSection();
                    Surface surface = zztcVar.zzd;
                    int i7 = 0;
                    if (surface == null && zztiVar.zzh && Build.VERSION.SDK_INT >= 35) {
                        i7 = 8;
                    }
                    zzsp.zzh(zzspVar2, zztcVar.zzb, surface, null, i7);
                    return zzspVar2;
                } catch (Exception e2) {
                    e = e2;
                    zzspVar = zzspVar2;
                    if (zzspVar != null) {
                        zzspVar.zzm();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
            mediaCodecCreateByCodecName = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztd
    public final /* bridge */ /* synthetic */ zztf zzd(zztc zztcVar) throws IOException {
        throw null;
    }
}
