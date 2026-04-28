package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyb extends zzgyf {
    private final Iterable zza;
    private final Iterator zzf;
    private ByteBuffer zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;

    public /* synthetic */ zzgyb(Iterable iterable, int i7, boolean z3, zzgye zzgyeVar) {
        super(null);
        this.zzj = Integer.MAX_VALUE;
        this.zzh = i7;
        this.zza = iterable;
        this.zzf = iterable.iterator();
        this.zzl = 0;
        if (i7 != 0) {
            zzM();
            return;
        }
        this.zzg = zzgzu.zzc;
        this.zzm = 0L;
        this.zzn = 0L;
        this.zzo = 0L;
    }

    private final int zzI() {
        return (int) ((((long) (this.zzh - this.zzl)) - this.zzm) + this.zzn);
    }

    private final void zzJ() throws zzgzw {
        if (!this.zzf.hasNext()) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzM();
    }

    private final void zzK(byte[] bArr, int i7, int i9) throws IOException {
        if (i9 > zzI()) {
            if (i9 > 0) {
                throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            return;
        }
        int i10 = i9;
        while (i10 > 0) {
            if (this.zzo - this.zzm == 0) {
                zzJ();
            }
            int iMin = Math.min(i10, (int) (this.zzo - this.zzm));
            long j = iMin;
            zzhce.zzo(this.zzm, bArr, i9 - i10, j);
            i10 -= iMin;
            this.zzm += j;
        }
    }

    private final void zzL() {
        int i7 = this.zzh + this.zzi;
        this.zzh = i7;
        int i9 = this.zzj;
        if (i7 <= i9) {
            this.zzi = 0;
            return;
        }
        int i10 = i7 - i9;
        this.zzi = i10;
        this.zzh = i7 - i10;
    }

    private final void zzM() {
        ByteBuffer byteBuffer = (ByteBuffer) this.zzf.next();
        this.zzg = byteBuffer;
        this.zzl += (int) (this.zzm - this.zzn);
        long jPosition = byteBuffer.position();
        this.zzm = jPosition;
        this.zzn = jPosition;
        this.zzo = this.zzg.limit();
        long jZze = zzhce.zze(this.zzg);
        this.zzm += jZze;
        this.zzn += jZze;
        this.zzo += jZze;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final boolean zzA() throws IOException {
        return (((long) this.zzl) + this.zzm) - this.zzn == ((long) this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final boolean zzB() throws IOException {
        return zzr() != 0;
    }

    public final long zzC() throws IOException {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte bZzh = zzh();
            j |= ((long) (bZzh & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((bZzh & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new zzgzw("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzc() {
        return (int) ((((long) this.zzl) + this.zzm) - this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzd(int i7) throws zzgzw {
        if (i7 < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iZzc = i7 + zzc();
        int i9 = this.zzj;
        if (iZzc > i9) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzj = iZzc;
        zzL();
        return i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zze() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzf() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzg() throws IOException {
        return zzp();
    }

    public final byte zzh() throws IOException {
        if (this.zzo - this.zzm == 0) {
            zzJ();
        }
        long j = this.zzm;
        this.zzm = 1 + j;
        return zzhce.zza(j);
    }

    public final int zzi() throws IOException {
        long j = this.zzo;
        long j9 = this.zzm;
        if (j - j9 < 4) {
            int iZzh = zzh() & 255;
            int iZzh2 = (zzh() & 255) << 8;
            return iZzh | iZzh2 | ((zzh() & 255) << 16) | ((zzh() & 255) << 24);
        }
        this.zzm = 4 + j9;
        int iZza = zzhce.zza(j9) & 255;
        int iZza2 = (zzhce.zza(1 + j9) & 255) << 8;
        return iZza | iZza2 | ((zzhce.zza(2 + j9) & 255) << 16) | ((zzhce.zza(j9 + 3) & 255) << 24);
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzj() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzk() throws IOException {
        return zzgyf.zzD(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzp = zzp();
        this.zzk = iZzp;
        if ((iZzp >>> 3) != 0) {
            return iZzp;
        }
        throw new zzgzw("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzm() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzn() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzo() throws IOException {
        return zzr();
    }

    public final int zzp() throws IOException {
        int i7;
        long j = this.zzm;
        if (this.zzo != j) {
            long j9 = j + 1;
            byte bZza = zzhce.zza(j);
            if (bZza >= 0) {
                this.zzm++;
                return bZza;
            }
            if (this.zzo - this.zzm >= 10) {
                long j10 = 2 + j;
                int iZza = (zzhce.zza(j9) << 7) ^ bZza;
                if (iZza < 0) {
                    i7 = iZza ^ (-128);
                } else {
                    long j11 = 3 + j;
                    int iZza2 = (zzhce.zza(j10) << 14) ^ iZza;
                    if (iZza2 >= 0) {
                        i7 = iZza2 ^ 16256;
                    } else {
                        long j12 = 4 + j;
                        int iZza3 = iZza2 ^ (zzhce.zza(j11) << 21);
                        if (iZza3 < 0) {
                            i7 = (-2080896) ^ iZza3;
                        } else {
                            j11 = 5 + j;
                            byte bZza2 = zzhce.zza(j12);
                            int i9 = (iZza3 ^ (bZza2 << 28)) ^ 266354560;
                            if (bZza2 < 0) {
                                j12 = 6 + j;
                                if (zzhce.zza(j11) < 0) {
                                    j11 = 7 + j;
                                    if (zzhce.zza(j12) < 0) {
                                        j12 = 8 + j;
                                        if (zzhce.zza(j11) < 0) {
                                            j11 = 9 + j;
                                            if (zzhce.zza(j12) < 0) {
                                                long j13 = j + 10;
                                                if (zzhce.zza(j11) >= 0) {
                                                    i7 = i9;
                                                    j10 = j13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i9;
                            }
                            i7 = i9;
                        }
                        j10 = j12;
                    }
                    j10 = j11;
                }
                this.zzm = j10;
                return i7;
            }
        }
        return (int) zzC();
    }

    public final long zzq() throws IOException {
        long j = this.zzo;
        long j9 = this.zzm;
        if (j - j9 < 8) {
            long jZzh = ((long) zzh()) & 255;
            long jZzh2 = (((long) zzh()) & 255) << 8;
            long jZzh3 = (((long) zzh()) & 255) << 16;
            long jZzh4 = (((long) zzh()) & 255) << 24;
            long jZzh5 = (((long) zzh()) & 255) << 32;
            long jZzh6 = (((long) zzh()) & 255) << 40;
            return jZzh | jZzh2 | jZzh3 | jZzh4 | jZzh5 | jZzh6 | ((((long) zzh()) & 255) << 48) | ((((long) zzh()) & 255) << 56);
        }
        this.zzm = 8 + j9;
        long jZza = ((long) zzhce.zza(j9)) & 255;
        long jZza2 = (((long) zzhce.zza(1 + j9)) & 255) << 8;
        long jZza3 = (((long) zzhce.zza(j9 + 2)) & 255) << 16;
        long jZza4 = (((long) zzhce.zza(3 + j9)) & 255) << 24;
        long jZza5 = (((long) zzhce.zza(j9 + 4)) & 255) << 32;
        long jZza6 = (((long) zzhce.zza(j9 + 5)) & 255) << 40;
        return jZza5 | jZza | jZza2 | jZza3 | jZza4 | jZza6 | ((((long) zzhce.zza(j9 + 6)) & 255) << 48) | ((((long) zzhce.zza(j9 + 7)) & 255) << 56);
    }

    public final long zzr() throws IOException {
        long j;
        long j9;
        long j10 = this.zzm;
        if (this.zzo != j10) {
            long j11 = j10 + 1;
            byte bZza = zzhce.zza(j10);
            if (bZza >= 0) {
                this.zzm++;
                return bZza;
            }
            if (this.zzo - this.zzm >= 10) {
                long j12 = 2 + j10;
                int iZza = (zzhce.zza(j11) << 7) ^ bZza;
                if (iZza < 0) {
                    j = iZza ^ (-128);
                } else {
                    long j13 = 3 + j10;
                    int iZza2 = (zzhce.zza(j12) << 14) ^ iZza;
                    if (iZza2 >= 0) {
                        j = iZza2 ^ 16256;
                    } else {
                        long j14 = 4 + j10;
                        int iZza3 = iZza2 ^ (zzhce.zza(j13) << 21);
                        if (iZza3 < 0) {
                            j = (-2080896) ^ iZza3;
                            j12 = j14;
                        } else {
                            j13 = 5 + j10;
                            long jZza = (((long) zzhce.zza(j14)) << 28) ^ ((long) iZza3);
                            if (jZza >= 0) {
                                j = 266354560 ^ jZza;
                            } else {
                                long j15 = 6 + j10;
                                long jZza2 = jZza ^ (((long) zzhce.zza(j13)) << 35);
                                if (jZza2 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    long j16 = 7 + j10;
                                    long jZza3 = jZza2 ^ (((long) zzhce.zza(j15)) << 42);
                                    if (jZza3 >= 0) {
                                        j = 4363953127296L ^ jZza3;
                                    } else {
                                        j15 = 8 + j10;
                                        jZza2 = jZza3 ^ (((long) zzhce.zza(j16)) << 49);
                                        if (jZza2 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            j16 = 9 + j10;
                                            long jZza4 = (jZza2 ^ (((long) zzhce.zza(j15)) << 56)) ^ 71499008037633920L;
                                            if (jZza4 < 0) {
                                                long j17 = j10 + 10;
                                                if (zzhce.zza(j16) >= 0) {
                                                    j = jZza4;
                                                    j12 = j17;
                                                }
                                            } else {
                                                j = jZza4;
                                            }
                                        }
                                    }
                                    j12 = j16;
                                }
                                j = j9 ^ jZza2;
                                j12 = j15;
                            }
                        }
                    }
                    j12 = j13;
                }
                this.zzm = j12;
                return j;
            }
        }
        return zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzs() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzt() throws IOException {
        return zzgyf.zzF(zzr());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzu() throws IOException {
        return zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final zzgxz zzv() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j = this.zzo;
            long j9 = this.zzm;
            long j10 = iZzp;
            if (j10 <= j - j9) {
                byte[] bArr = new byte[iZzp];
                zzhce.zzo(j9, bArr, 0L, j10);
                this.zzm += j10;
                zzgxz zzgxzVar = zzgxz.zzb;
                return new zzgxw(bArr);
            }
        }
        if (iZzp > 0 && iZzp <= zzI()) {
            byte[] bArr2 = new byte[iZzp];
            zzK(bArr2, 0, iZzp);
            zzgxz zzgxzVar2 = zzgxz.zzb;
            return new zzgxw(bArr2);
        }
        if (iZzp == 0) {
            return zzgxz.zzb;
        }
        if (iZzp < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final String zzw() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j = this.zzo;
            long j9 = this.zzm;
            long j10 = iZzp;
            if (j10 <= j - j9) {
                byte[] bArr = new byte[iZzp];
                zzhce.zzo(j9, bArr, 0L, j10);
                String str = new String(bArr, zzgzu.zza);
                this.zzm += j10;
                return str;
            }
        }
        if (iZzp > 0 && iZzp <= zzI()) {
            byte[] bArr2 = new byte[iZzp];
            zzK(bArr2, 0, iZzp);
            return new String(bArr2, zzgzu.zza);
        }
        if (iZzp == 0) {
            return "";
        }
        if (iZzp < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final String zzx() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j = this.zzo;
            long j9 = this.zzm;
            long j10 = iZzp;
            if (j10 <= j - j9) {
                String strZzg = zzhcj.zzg(this.zzg, (int) (j9 - this.zzn), iZzp);
                this.zzm += j10;
                return strZzg;
            }
        }
        if (iZzp >= 0 && iZzp <= zzI()) {
            byte[] bArr = new byte[iZzp];
            zzK(bArr, 0, iZzp);
            return zzhcj.zzh(bArr, 0, iZzp);
        }
        if (iZzp == 0) {
            return "";
        }
        if (iZzp <= 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final void zzy(int i7) throws zzgzw {
        if (this.zzk != i7) {
            throw new zzgzw("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final void zzz(int i7) {
        this.zzj = i7;
        zzL();
    }
}
