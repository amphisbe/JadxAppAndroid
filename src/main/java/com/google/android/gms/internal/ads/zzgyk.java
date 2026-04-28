package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyk extends zzgyh {
    private final OutputStream zzg;

    public zzgyk(OutputStream outputStream, int i7) {
        super(i7);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.zzg = outputStream;
    }

    private final void zzI() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzJ(int i7) throws IOException {
        if (this.zzb - this.zzc < i7) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzK() throws IOException {
        if (this.zzc > 0) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzL(byte b8) throws IOException {
        if (this.zzc == this.zzb) {
            zzI();
        }
        zzc(b8);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzM(int i7, boolean z3) throws IOException {
        zzJ(11);
        zzf(i7 << 3);
        zzc(z3 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzN(int i7, zzgxz zzgxzVar) throws IOException {
        zzu((i7 << 3) | 2);
        zzu(zzgxzVar.zzd());
        zzgxzVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgym, com.google.android.gms.internal.ads.zzgxq
    public final void zza(byte[] bArr, int i7, int i9) throws IOException {
        zzr(bArr, i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzh(int i7, int i9) throws IOException {
        zzJ(14);
        zzf((i7 << 3) | 5);
        zzd(i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzi(int i7) throws IOException {
        zzJ(4);
        zzd(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzj(int i7, long j) throws IOException {
        zzJ(18);
        zzf((i7 << 3) | 1);
        zze(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzk(long j) throws IOException {
        zzJ(8);
        zze(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzl(int i7, int i9) throws IOException {
        zzJ(20);
        zzf(i7 << 3);
        if (i9 >= 0) {
            zzf(i9);
        } else {
            zzg(i9);
        }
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
        zzx(str);
    }

    public final void zzr(byte[] bArr, int i7, int i9) throws IOException {
        int i10 = this.zzb;
        int i11 = this.zzc;
        int i12 = i10 - i11;
        if (i12 >= i9) {
            System.arraycopy(bArr, i7, this.zza, i11, i9);
            this.zzc += i9;
            this.zzd += i9;
            return;
        }
        byte[] bArr2 = this.zza;
        System.arraycopy(bArr, i7, bArr2, i11, i12);
        int i13 = i7 + i12;
        this.zzc = i10;
        this.zzd += i12;
        zzI();
        int i14 = i9 - i12;
        if (i14 <= i10) {
            System.arraycopy(bArr, i13, bArr2, 0, i14);
            this.zzc = i14;
        } else {
            this.zzg.write(bArr, i13, i14);
        }
        this.zzd += i14;
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzs(int i7, int i9) throws IOException {
        zzu((i7 << 3) | i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzt(int i7, int i9) throws IOException {
        zzJ(20);
        zzf(i7 << 3);
        zzf(i9);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzu(int i7) throws IOException {
        zzJ(5);
        zzf(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzv(int i7, long j) throws IOException {
        zzJ(20);
        zzf(i7 << 3);
        zzg(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final void zzw(long j) throws IOException {
        zzJ(10);
        zzg(j);
    }

    public final void zzx(String str) throws IOException {
        int iZze;
        try {
            int length = str.length() * 3;
            int iZzD = zzgym.zzD(length);
            int i7 = iZzD + length;
            int i9 = this.zzb;
            if (i7 > i9) {
                byte[] bArr = new byte[length];
                int iZzd = zzhcj.zzd(str, bArr, 0, length);
                zzu(iZzd);
                zzr(bArr, 0, iZzd);
                return;
            }
            if (i7 > i9 - this.zzc) {
                zzI();
            }
            int iZzD2 = zzgym.zzD(str.length());
            int i10 = this.zzc;
            try {
                if (iZzD2 == iZzD) {
                    int i11 = i10 + iZzD2;
                    this.zzc = i11;
                    int iZzd2 = zzhcj.zzd(str, this.zza, i11, i9 - i11);
                    this.zzc = i10;
                    iZze = (iZzd2 - i10) - iZzD2;
                    zzf(iZze);
                    this.zzc = iZzd2;
                } else {
                    iZze = zzhcj.zze(str);
                    zzf(iZze);
                    this.zzc = zzhcj.zzd(str, this.zza, this.zzc, iZze);
                }
                this.zzd += iZze;
            } catch (zzhci e2) {
                this.zzd -= this.zzc - i10;
                this.zzc = i10;
                throw e2;
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new zzgyj(e10);
            }
        } catch (zzhci e11) {
            zzG(str, e11);
        }
    }
}
