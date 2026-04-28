package com.google.android.gms.internal.ads;

import java.util.Arrays;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadi implements zzaeu {
    public final int zza;
    public final int[] zzb;
    public final long[] zzc;
    public final long[] zzd;
    public final long[] zze;
    private final long zzf;

    public zzadi(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.zzb = iArr;
        this.zzc = jArr;
        this.zzd = jArr2;
        this.zze = jArr3;
        int length = iArr.length;
        this.zza = length;
        if (length <= 0) {
            this.zzf = 0L;
        } else {
            int i7 = length - 1;
            this.zzf = jArr2[i7] + jArr3[i7];
        }
    }

    public final String toString() {
        long[] jArr = this.zzd;
        long[] jArr2 = this.zze;
        long[] jArr3 = this.zzc;
        String string = Arrays.toString(this.zzb);
        String string2 = Arrays.toString(jArr3);
        String string3 = Arrays.toString(jArr2);
        String string4 = Arrays.toString(jArr);
        StringBuilder sb2 = new StringBuilder("ChunkIndex(length=");
        AbstractC4653o.c(this.zza, ", sizes=", string, ", offsets=", sb2);
        AbstractC3879d.w(sb2, string2, ", timeUs=", string3, ", durationsUs=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, string4, ")");
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final zzaes zzg(long j) {
        long[] jArr = this.zze;
        int iZzd = zzex.zzd(jArr, j, true, true);
        long j9 = jArr[iZzd];
        long[] jArr2 = this.zzc;
        zzaev zzaevVar = new zzaev(j9, jArr2[iZzd]);
        if (zzaevVar.zzb >= j || iZzd == this.zza - 1) {
            return new zzaes(zzaevVar, zzaevVar);
        }
        int i7 = iZzd + 1;
        return new zzaes(zzaevVar, new zzaev(jArr[i7], jArr2[i7]));
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zzh() {
        return true;
    }
}
