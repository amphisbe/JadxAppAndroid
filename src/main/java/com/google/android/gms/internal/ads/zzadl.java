package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadl implements zzadw {
    private final zzl zzb;
    private final long zzc;
    private long zzd;
    private int zzf;
    private int zzg;
    private byte[] zze = new byte[65536];
    private final byte[] zza = new byte[4096];

    static {
        zzaq.zzb("media3.extractor");
    }

    public zzadl(zzl zzlVar, long j, long j9) {
        this.zzb = zzlVar;
        this.zzd = j;
        this.zzc = j9;
    }

    private final int zzp(byte[] bArr, int i7, int i9) {
        int i10 = this.zzg;
        if (i10 == 0) {
            return 0;
        }
        int iMin = Math.min(i10, i9);
        System.arraycopy(this.zze, 0, bArr, i7, iMin);
        zzu(iMin);
        return iMin;
    }

    private final int zzq(byte[] bArr, int i7, int i9, int i10, boolean z3) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iZza = this.zzb.zza(bArr, i7 + i10, i9 - i10);
        if (iZza != -1) {
            return i10 + iZza;
        }
        if (i10 == 0 && z3) {
            return -1;
        }
        throw new EOFException();
    }

    private final int zzr(int i7) {
        int iMin = Math.min(this.zzg, i7);
        zzu(iMin);
        return iMin;
    }

    private final void zzs(int i7) {
        if (i7 != -1) {
            this.zzd += (long) i7;
        }
    }

    private final void zzt(int i7) {
        int i9 = this.zzf + i7;
        int length = this.zze.length;
        if (i9 > length) {
            String str = zzex.zza;
            this.zze = Arrays.copyOf(this.zze, Math.max(65536 + i9, Math.min(length + length, i9 + 524288)));
        }
    }

    private final void zzu(int i7) {
        int i9 = this.zzg - i7;
        this.zzg = i9;
        this.zzf = 0;
        byte[] bArr = this.zze;
        byte[] bArr2 = i9 < bArr.length + (-524288) ? new byte[65536 + i9] : bArr;
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        this.zze = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzadw, com.google.android.gms.internal.ads.zzl
    public final int zza(byte[] bArr, int i7, int i9) throws IOException {
        int iZzp = zzp(bArr, i7, i9);
        if (iZzp == 0) {
            iZzp = zzq(bArr, i7, i9, 0, true);
        }
        zzs(iZzp);
        return iZzp;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final int zzb(byte[] bArr, int i7, int i9) throws IOException {
        int iMin;
        zzt(i9);
        int i10 = this.zzg;
        int i11 = this.zzf;
        int i12 = i10 - i11;
        if (i12 == 0) {
            iMin = zzq(this.zze, i11, i9, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.zzg += iMin;
        } else {
            iMin = Math.min(i9, i12);
        }
        System.arraycopy(this.zze, this.zzf, bArr, i7, iMin);
        this.zzf += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final int zzc(int i7) throws IOException {
        int iZzr = zzr(1);
        if (iZzr == 0) {
            iZzr = zzq(this.zza, 0, Math.min(1, 4096), 0, true);
        }
        zzs(iZzr);
        return iZzr;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final long zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final long zze() {
        return this.zzd + ((long) this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final long zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzg(int i7) throws IOException {
        zzl(i7, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzh(byte[] bArr, int i7, int i9) throws IOException {
        zzm(bArr, i7, i9, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzi(byte[] bArr, int i7, int i9) throws IOException {
        zzn(bArr, i7, i9, false);
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzj() {
        this.zzf = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final void zzk(int i7) throws IOException {
        zzo(i7, false);
    }

    public final boolean zzl(int i7, boolean z3) throws IOException {
        zzt(i7);
        int iZzq = this.zzg - this.zzf;
        while (iZzq < i7) {
            iZzq = zzq(this.zze, this.zzf, i7, iZzq, z3);
            if (iZzq == -1) {
                return false;
            }
            this.zzg = this.zzf + iZzq;
        }
        this.zzf += i7;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final boolean zzm(byte[] bArr, int i7, int i9, boolean z3) throws IOException {
        if (!zzl(i9, z3)) {
            return false;
        }
        System.arraycopy(this.zze, this.zzf - i9, bArr, i7, i9);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final boolean zzn(byte[] bArr, int i7, int i9, boolean z3) throws IOException {
        int iZzp = zzp(bArr, i7, i9);
        while (iZzp < i9 && iZzp != -1) {
            iZzp = zzq(bArr, i7, i9, iZzp, z3);
        }
        zzs(iZzp);
        return iZzp != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzadw
    public final boolean zzo(int i7, boolean z3) throws IOException {
        int iZzr = zzr(i7);
        while (iZzr < i7 && iZzr != -1) {
            iZzr = zzq(this.zza, -iZzr, Math.min(i7, iZzr + 4096), iZzr, z3);
        }
        zzs(iZzr);
        return iZzr != -1;
    }
}
