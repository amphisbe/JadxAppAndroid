package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class zzapd implements zzapc {
    private final FileChannel zza;
    private final long zzb;
    private final long zzc;

    public zzapd(FileChannel fileChannel, long j, long j9) {
        this.zza = fileChannel;
        this.zzb = j;
        this.zzc = j9;
    }

    @Override // com.google.android.gms.internal.ads.zzapc
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzapc
    public final void zzb(MessageDigest[] messageDigestArr, long j, int i7) throws IOException {
        MappedByteBuffer map = this.zza.map(FileChannel.MapMode.READ_ONLY, this.zzb + j, i7);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }
}
