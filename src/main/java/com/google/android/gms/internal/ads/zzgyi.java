package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyi extends zzgym {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    public zzgyi(byte[] bArr, int i7, int i9) {
        super(null);
        int length = bArr.length;
        if (((length - i9) | i9) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(Z1.a.e(length, i9, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.zza = bArr;
        this.zzc = 0;
        this.zzb = i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzK() {
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzL(byte b8) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i7;
        int i9 = this.zzc;
        try {
            i7 = i9 + 1;
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
        try {
            this.zza[i9] = b8;
            this.zzc = i7;
        } catch (IndexOutOfBoundsException e10) {
            indexOutOfBoundsException = e10;
            i9 = i7;
            throw new zzgyj(i9, this.zzb, 1, indexOutOfBoundsException);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzM(int i7, boolean z3) throws IOException {
        zzu(i7 << 3);
        zzL(z3 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzN(int i7, zzgxz zzgxzVar) throws IOException {
        zzu((i7 << 3) | 2);
        zzu(zzgxzVar.zzd());
        zzgxzVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgym, com.google.android.gms.internal.ads.zzgxq
    public final void zza(byte[] bArr, int i7, int i9) throws IOException {
        zze(bArr, i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] bArr, int i7, int i9) throws IOException {
        try {
            System.arraycopy(bArr, i7, this.zza, this.zzc, i9);
            this.zzc += i9;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgyj(this.zzc, this.zzb, i9, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzh(int i7, int i9) throws IOException {
        zzu((i7 << 3) | 5);
        zzi(i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzi(int i7) throws IOException {
        int i9 = this.zzc;
        try {
            byte[] bArr = this.zza;
            bArr[i9] = (byte) i7;
            bArr[i9 + 1] = (byte) (i7 >> 8);
            bArr[i9 + 2] = (byte) (i7 >> 16);
            bArr[i9 + 3] = (byte) (i7 >> 24);
            this.zzc = i9 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgyj(i9, this.zzb, 4, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzj(int i7, long j) throws IOException {
        zzu((i7 << 3) | 1);
        zzk(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzk(long j) throws IOException {
        int i7 = this.zzc;
        try {
            byte[] bArr = this.zza;
            bArr[i7] = (byte) j;
            bArr[i7 + 1] = (byte) (j >> 8);
            bArr[i7 + 2] = (byte) (j >> 16);
            bArr[i7 + 3] = (byte) (j >> 24);
            bArr[i7 + 4] = (byte) (j >> 32);
            bArr[i7 + 5] = (byte) (j >> 40);
            bArr[i7 + 6] = (byte) (j >> 48);
            bArr[i7 + 7] = (byte) (j >> 56);
            this.zzc = i7 + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgyj(i7, this.zzb, 8, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzl(int i7, int i9) throws IOException {
        zzu(i7 << 3);
        zzm(i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzm(int i7) throws IOException {
        if (i7 >= 0) {
            zzu(i7);
        } else {
            zzw(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzn(int i7, zzhas zzhasVar, zzhbl zzhblVar) throws IOException {
        zzu((i7 << 3) | 2);
        zzu(((zzgxi) zzhasVar).zzaM(zzhblVar));
        zzhblVar.zzj(zzhasVar, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzo(int i7, zzhas zzhasVar) throws IOException {
        zzu(11);
        zzt(2, i7);
        zzu(26);
        zzu(zzhasVar.zzaY());
        zzhasVar.zzcZ(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzp(int i7, zzgxz zzgxzVar) throws IOException {
        zzu(11);
        zzt(2, i7);
        zzN(3, zzgxzVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzq(int i7, String str) throws IOException {
        zzu((i7 << 3) | 2);
        zzr(str);
    }

    public final void zzr(String str) throws IOException {
        int i7 = this.zzc;
        try {
            int iZzD = zzgym.zzD(str.length() * 3);
            int iZzD2 = zzgym.zzD(str.length());
            if (iZzD2 != iZzD) {
                zzu(zzhcj.zze(str));
                byte[] bArr = this.zza;
                int i9 = this.zzc;
                this.zzc = zzhcj.zzd(str, bArr, i9, this.zzb - i9);
                return;
            }
            int i10 = i7 + iZzD2;
            this.zzc = i10;
            int iZzd = zzhcj.zzd(str, this.zza, i10, this.zzb - i10);
            this.zzc = i7;
            zzu((iZzd - i7) - iZzD2);
            this.zzc = iZzd;
        } catch (zzhci e2) {
            this.zzc = i7;
            zzG(str, e2);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgyj(e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzs(int i7, int i9) throws IOException {
        zzu((i7 << 3) | i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzt(int i7, int i9) throws IOException {
        zzu(i7 << 3);
        zzu(i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzu(int i7) throws IOException {
        int i9;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.zzc;
        while ((i7 & (-128)) != 0) {
            try {
                i9 = i10 + 1;
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzgyj(i10, this.zzb, 1, indexOutOfBoundsException);
            }
            try {
                this.zza[i10] = (byte) (i7 | 128);
                i7 >>>= 7;
                i10 = i9;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i9;
                throw new zzgyj(i10, this.zzb, 1, indexOutOfBoundsException);
            }
        }
        i9 = i10 + 1;
        this.zza[i10] = (byte) i7;
        this.zzc = i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzv(int i7, long j) throws IOException {
        zzu(i7 << 3);
        zzw(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzw(long j) throws IOException {
        int i7;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i9 = this.zzc;
        if (!zzgym.zzb || this.zzb - i9 < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i10 = i9 + 1;
                    try {
                        this.zza[i9] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i9 = i10;
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        i9 = i10;
                        indexOutOfBoundsException = e;
                        throw new zzgyj(i9, this.zzb, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                }
            }
            i7 = i9 + 1;
            try {
                this.zza[i9] = (byte) j;
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                i9 = i7;
                throw new zzgyj(i9, this.zzb, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzhce.zzq(this.zza, i9, (byte) (((int) j) | 128));
                j >>>= 7;
                i9++;
            }
            i7 = i9 + 1;
            zzhce.zzq(this.zza, i9, (byte) j);
        }
        this.zzc = i7;
    }
}
