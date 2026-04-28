package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzgya extends zzgyf {
    private final byte[] zza;
    private int zzf;
    private int zzg;
    private int zzh;
    private final int zzi;
    private int zzj;
    private int zzk;

    public /* synthetic */ zzgya(byte[] bArr, int i7, int i9, boolean z3, zzgye zzgyeVar) {
        super(null);
        this.zzk = Integer.MAX_VALUE;
        this.zza = bArr;
        this.zzf = i9 + i7;
        this.zzh = i7;
        this.zzi = i7;
    }

    private final void zzC() {
        int i7 = this.zzf + this.zzg;
        this.zzf = i7;
        int i9 = i7 - this.zzi;
        int i10 = this.zzk;
        if (i9 <= i10) {
            this.zzg = 0;
            return;
        }
        int i11 = i9 - i10;
        this.zzg = i11;
        this.zzf = i7 - i11;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final boolean zzA() throws IOException {
        return this.zzh == this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final boolean zzB() throws IOException {
        return zzq() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzc() {
        return this.zzh - this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzd(int i7) throws zzgzw {
        if (i7 < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i9 = (this.zzh - this.zzi) + i7;
        if (i9 < 0) {
            throw new zzgzw("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i10 = this.zzk;
        if (i9 > i10) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzk = i9;
        zzC();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zze() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzf() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzg() throws IOException {
        return zzi();
    }

    public final int zzh() throws IOException {
        int i7 = this.zzh;
        if (this.zzf - i7 < 4) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zza;
        this.zzh = i7 + 4;
        int i9 = bArr[i7] & 255;
        int i10 = bArr[i7 + 1] & 255;
        int i11 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i10 << 8) | i9 | (i11 << 16);
    }

    public final int zzi() throws IOException {
        int i7;
        int i9 = this.zzh;
        int i10 = this.zzf;
        if (i10 != i9) {
            byte[] bArr = this.zza;
            int i11 = i9 + 1;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.zzh = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                if (i13 < 0) {
                    i7 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        i7 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i7 = (-2080896) ^ i17;
                        } else {
                            i14 = i9 + 5;
                            byte b10 = bArr[i16];
                            int i18 = (i17 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i7 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i18;
                            }
                            i7 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.zzh = i12;
                return i7;
            }
        }
        return (int) zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzj() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzk() throws IOException {
        return zzgyf.zzD(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzj = 0;
            return 0;
        }
        int iZzi = zzi();
        this.zzj = iZzi;
        if ((iZzi >>> 3) != 0) {
            return iZzi;
        }
        throw new zzgzw("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzn() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzo() throws IOException {
        return zzq();
    }

    public final long zzp() throws IOException {
        int i7 = this.zzh;
        if (this.zzf - i7 < 8) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zza;
        this.zzh = i7 + 8;
        long j = bArr[i7];
        long j9 = (((long) bArr[i7 + 1]) & 255) << 8;
        long j10 = bArr[i7 + 2];
        long j11 = bArr[i7 + 3];
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (j & 255) | j9 | ((j10 & 255) << 16) | ((j11 & 255) << 24) | ((bArr[i7 + 4] & 255) << 32) | ((bArr[i7 + 5] & 255) << 40) | ((bArr[i7 + 6] & 255) << 48);
    }

    public final long zzq() throws IOException {
        long j;
        long j9;
        int i7 = this.zzh;
        int i9 = this.zzf;
        if (i9 != i7) {
            byte[] bArr = this.zza;
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 >= 0) {
                this.zzh = i10;
                return b8;
            }
            if (i9 - i10 >= 9) {
                int i11 = i7 + 2;
                int i12 = (bArr[i10] << 7) ^ b8;
                if (i12 < 0) {
                    j = i12 ^ (-128);
                } else {
                    int i13 = i7 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        j = i14 ^ 16256;
                    } else {
                        int i15 = i7 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            long j10 = (-2080896) ^ i16;
                            i11 = i15;
                            j = j10;
                        } else {
                            i13 = i7 + 5;
                            long j11 = (((long) bArr[i15]) << 28) ^ ((long) i16);
                            if (j11 >= 0) {
                                j = j11 ^ 266354560;
                            } else {
                                i11 = i7 + 6;
                                long j12 = (((long) bArr[i13]) << 35) ^ j11;
                                if (j12 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    int i17 = i7 + 7;
                                    long j13 = j12 ^ (((long) bArr[i11]) << 42);
                                    if (j13 >= 0) {
                                        j = j13 ^ 4363953127296L;
                                    } else {
                                        i11 = i7 + 8;
                                        j12 = j13 ^ (((long) bArr[i17]) << 49);
                                        if (j12 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i17 = i7 + 9;
                                            long j14 = (j12 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j14 < 0) {
                                                i11 = i7 + 10;
                                                if (bArr[i17] >= 0) {
                                                    j = j14;
                                                }
                                            } else {
                                                j = j14;
                                            }
                                        }
                                    }
                                    i11 = i17;
                                }
                                j = j12 ^ j9;
                            }
                        }
                    }
                    i11 = i13;
                }
                this.zzh = i11;
                return j;
            }
        }
        return zzr();
    }

    public final long zzr() throws IOException {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            int i9 = this.zzh;
            if (i9 == this.zzf) {
                throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr = this.zza;
            this.zzh = i9 + 1;
            byte b8 = bArr[i9];
            j |= ((long) (b8 & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((b8 & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new zzgzw("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzs() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzt() throws IOException {
        return zzgyf.zzF(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final long zzu() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final zzgxz zzv() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0) {
            int i7 = this.zzf;
            int i9 = this.zzh;
            if (iZzi <= i7 - i9) {
                zzgxz zzgxzVarZzv = zzgxz.zzv(this.zza, i9, iZzi);
                this.zzh += iZzi;
                return zzgxzVarZzv;
            }
        }
        if (iZzi == 0) {
            return zzgxz.zzb;
        }
        if (iZzi > 0) {
            int i10 = this.zzf;
            int i11 = this.zzh;
            if (iZzi <= i10 - i11) {
                int i12 = iZzi + i11;
                this.zzh = i12;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(this.zza, i11, i12);
                zzgxz zzgxzVar = zzgxz.zzb;
                return new zzgxw(bArrCopyOfRange);
            }
        }
        if (iZzi <= 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final String zzw() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0) {
            int i7 = this.zzf;
            int i9 = this.zzh;
            if (iZzi <= i7 - i9) {
                String str = new String(this.zza, i9, iZzi, zzgzu.zza);
                this.zzh += iZzi;
                return str;
            }
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final String zzx() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0) {
            int i7 = this.zzf;
            int i9 = this.zzh;
            if (iZzi <= i7 - i9) {
                String strZzh = zzhcj.zzh(this.zza, i9, iZzi);
                this.zzh += iZzi;
                return strZzh;
            }
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi <= 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final void zzy(int i7) throws zzgzw {
        if (this.zzj != i7) {
            throw new zzgzw("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final void zzz(int i7) {
        this.zzk = i7;
        zzC();
    }
}
