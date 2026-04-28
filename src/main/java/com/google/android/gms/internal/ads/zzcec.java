package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzcec implements zzgj {
    private final zzgj zza;
    private final long zzb;
    private final zzgj zzc;
    private long zzd;
    private Uri zze;

    public zzcec(zzgj zzgjVar, int i7, zzgj zzgjVar2) {
        this.zza = zzgjVar;
        this.zzb = i7;
        this.zzc = zzgjVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzl
    public final int zza(byte[] bArr, int i7, int i9) throws IOException {
        int i10;
        long j = this.zzd;
        long j9 = this.zzb;
        if (j < j9) {
            int iZza = this.zza.zza(bArr, i7, (int) Math.min(i9, j9 - j));
            long j10 = this.zzd + ((long) iZza);
            this.zzd = j10;
            i10 = iZza;
            j = j10;
        } else {
            i10 = 0;
        }
        if (j < j9) {
            return i10;
        }
        int iZza2 = this.zzc.zza(bArr, i7 + i10, i9 - i10);
        int i11 = i10 + iZza2;
        this.zzd += (long) iZza2;
        return i11;
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final long zzb(zzgo zzgoVar) throws IOException {
        zzgo zzgoVar2;
        Uri uri = zzgoVar.zza;
        this.zze = uri;
        long j = zzgoVar.zze;
        long j9 = this.zzb;
        zzgo zzgoVar3 = null;
        if (j >= j9) {
            zzgoVar2 = null;
        } else {
            long j10 = zzgoVar.zzf;
            long j11 = j9 - j;
            zzgoVar2 = new zzgo(uri, j, j10 != -1 ? Math.min(j10, j11) : j11, null);
        }
        long j12 = zzgoVar.zzf;
        if (j12 == -1 || j + j12 > j9) {
            zzgoVar3 = new zzgo(uri, Math.max(j9, j), j12 != -1 ? Math.min(j12, (j + j12) - j9) : -1L, null);
        }
        long jZzb = zzgoVar2 != null ? this.zza.zzb(zzgoVar2) : 0L;
        long jZzb2 = zzgoVar3 != null ? this.zzc.zzb(zzgoVar3) : 0L;
        this.zzd = j;
        if (jZzb == -1 || jZzb2 == -1) {
            return -1L;
        }
        return jZzb + jZzb2;
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final Uri zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzd() throws IOException {
        this.zza.zzd();
        this.zzc.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final Map zze() {
        return zzfyt.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzgj
    public final void zzf(zzhj zzhjVar) {
    }
}
