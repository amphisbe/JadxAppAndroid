package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public interface zztf {
    int zza();

    int zzb(MediaCodec.BufferInfo bufferInfo);

    MediaFormat zzc();

    @Nullable
    ByteBuffer zzf(int i7);

    @Nullable
    ByteBuffer zzg(int i7);

    void zzi();

    void zzj();

    void zzk(int i7, int i9, int i10, long j, int i11);

    void zzl(int i7, int i9, zzhp zzhpVar, long j, int i10);

    void zzm();

    void zzn(int i7, long j);

    void zzo(int i7, boolean z3);

    void zzp(Surface surface);

    void zzq(Bundle bundle);

    void zzr(int i7);

    boolean zzs(zzte zzteVar);
}
