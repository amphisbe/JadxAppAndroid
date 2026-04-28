package com.google.android.gms.internal.play_billing;

import Z1.a;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class zzgo extends zzgr {
    private final byte[] zzb;
    private final int zzc;
    private int zzd;

    public zzgo(byte[] bArr, int i7, int i9) {
        super(null);
        int length = bArr.length;
        if (((length - i9) | i9) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(a.e(length, i9, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.zzb = bArr;
        this.zzd = 0;
        this.zzc = i9;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final int zza() {
        return this.zzc - this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzb(byte b8) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i7;
        int i9 = this.zzd;
        try {
            i7 = i9 + 1;
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
        try {
            this.zzb[i9] = b8;
            this.zzd = i7;
        } catch (IndexOutOfBoundsException e10) {
            indexOutOfBoundsException = e10;
            i9 = i7;
            throw new zzgp(i9, this.zzc, 1, indexOutOfBoundsException);
        }
    }

    public final void zzc(byte[] bArr, int i7, int i9) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zzb, this.zzd, i9);
            this.zzd += i9;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgp(this.zzd, this.zzc, i9, e2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzd(int i7, boolean z3) throws IOException {
        zzt(i7 << 3);
        zzb(z3 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zze(int i7, zzgk zzgkVar) throws IOException {
        zzt((i7 << 3) | 2);
        zzt(zzgkVar.zzd());
        zzgkVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzf(int i7, int i9) throws IOException {
        zzt((i7 << 3) | 5);
        zzg(i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzg(int i7) throws IOException {
        int i9 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i9] = (byte) (i7 & 255);
            bArr[i9 + 1] = (byte) ((i7 >> 8) & 255);
            bArr[i9 + 2] = (byte) ((i7 >> 16) & 255);
            bArr[i9 + 3] = (byte) ((i7 >> 24) & 255);
            this.zzd = i9 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgp(i9, this.zzc, 4, e2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzh(int i7, long j) throws IOException {
        zzt((i7 << 3) | 1);
        zzi(j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzi(long j) throws IOException {
        int i7 = this.zzd;
        try {
            byte[] bArr = this.zzb;
            bArr[i7] = (byte) (((int) j) & 255);
            bArr[i7 + 1] = (byte) (((int) (j >> 8)) & 255);
            bArr[i7 + 2] = (byte) (((int) (j >> 16)) & 255);
            bArr[i7 + 3] = (byte) (((int) (j >> 24)) & 255);
            bArr[i7 + 4] = (byte) (((int) (j >> 32)) & 255);
            bArr[i7 + 5] = (byte) (((int) (j >> 40)) & 255);
            bArr[i7 + 6] = (byte) (((int) (j >> 48)) & 255);
            bArr[i7 + 7] = (byte) (((int) (j >> 56)) & 255);
            this.zzd = i7 + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgp(i7, this.zzc, 8, e2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzj(int i7, int i9) throws IOException {
        zzt(i7 << 3);
        zzk(i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzk(int i7) throws IOException {
        if (i7 >= 0) {
            zzt(i7);
        } else {
            zzv(i7);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzl(byte[] bArr, int i7, int i9) throws IOException {
        zzc(bArr, 0, i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzm(int i7, zzim zzimVar, zzix zzixVar) throws IOException {
        zzt((i7 << 3) | 2);
        zzt(((zzfv) zzimVar).zze(zzixVar));
        zzixVar.zzi(zzimVar, this.zza);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzn(int i7, zzim zzimVar) throws IOException {
        zzt(11);
        zzs(2, i7);
        zzt(26);
        zzt(zzimVar.zzk());
        zzimVar.zzJ(this);
        zzt(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzo(int i7, zzgk zzgkVar) throws IOException {
        zzt(11);
        zzs(2, i7);
        zze(3, zzgkVar);
        zzt(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzp(int i7, String str) throws IOException {
        zzt((i7 << 3) | 2);
        zzq(str);
    }

    public final void zzq(String str) throws IOException {
        int i7 = this.zzd;
        try {
            int iZzz = zzgr.zzz(str.length() * 3);
            int iZzz2 = zzgr.zzz(str.length());
            if (iZzz2 != iZzz) {
                zzt(zzjt.zzc(str));
                byte[] bArr = this.zzb;
                int i9 = this.zzd;
                this.zzd = zzjt.zzb(str, bArr, i9, this.zzc - i9);
                return;
            }
            int i10 = i7 + iZzz2;
            this.zzd = i10;
            int iZzb = zzjt.zzb(str, this.zzb, i10, this.zzc - i10);
            this.zzd = i7;
            zzt((iZzb - i7) - iZzz2);
            this.zzd = iZzb;
        } catch (zzjs e2) {
            this.zzd = i7;
            zzC(str, e2);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzgp(e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzr(int i7, int i9) throws IOException {
        zzt((i7 << 3) | i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzs(int i7, int i9) throws IOException {
        zzt(i7 << 3);
        zzt(i9);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzt(int i7) throws IOException {
        while ((i7 & (-128)) != 0) {
            try {
                byte[] bArr = this.zzb;
                int i9 = this.zzd;
                this.zzd = i9 + 1;
                bArr[i9] = (byte) ((i7 | 128) & 255);
                i7 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzgp(this.zzd, this.zzc, 1, e2);
            }
        }
        byte[] bArr2 = this.zzb;
        int i10 = this.zzd;
        this.zzd = i10 + 1;
        bArr2[i10] = (byte) i7;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzu(int i7, long j) throws IOException {
        zzt(i7 << 3);
        zzv(j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgr
    public final void zzv(long j) throws IOException {
        if (!zzgr.zzc || this.zzc - this.zzd < 10) {
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr = this.zzb;
                    int i7 = this.zzd;
                    this.zzd = i7 + 1;
                    bArr[i7] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzgp(this.zzd, this.zzc, 1, e2);
                }
            }
            byte[] bArr2 = this.zzb;
            int i9 = this.zzd;
            this.zzd = i9 + 1;
            bArr2[i9] = (byte) j;
            return;
        }
        while (true) {
            int i10 = (int) j;
            if ((j & (-128)) == 0) {
                byte[] bArr3 = this.zzb;
                int i11 = this.zzd;
                this.zzd = i11 + 1;
                zzjq.zzn(bArr3, i11, (byte) i10);
                return;
            }
            byte[] bArr4 = this.zzb;
            int i12 = this.zzd;
            this.zzd = i12 + 1;
            zzjq.zzn(bArr4, i12, (byte) ((i10 | 128) & 255));
            j >>>= 7;
        }
    }
}
