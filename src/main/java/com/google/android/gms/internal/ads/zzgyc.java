package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyc extends zzgyf {
    private final InputStream zza;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzgyc(InputStream inputStream, int i7, zzgye zzgyeVar) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        byte[] bArr = zzgzu.zzb;
        this.zza = inputStream;
        this.zzf = new byte[4096];
        this.zzg = 0;
        this.zzi = 0;
        this.zzk = 0;
    }

    private final List zzI(int i7) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i7 > 0) {
            int iMin = Math.min(i7, 4096);
            byte[] bArr = new byte[iMin];
            int i9 = 0;
            while (i9 < iMin) {
                int i10 = this.zza.read(bArr, i9, iMin - i9);
                if (i10 == -1) {
                    throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzk += i10;
                i9 += i10;
            }
            i7 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzJ() {
        int i7 = this.zzg + this.zzh;
        this.zzg = i7;
        int i9 = this.zzk + i7;
        int i10 = this.zzl;
        if (i9 <= i10) {
            this.zzh = 0;
            return;
        }
        int i11 = i9 - i10;
        this.zzh = i11;
        this.zzg = i7 - i11;
    }

    private final void zzK(int i7) throws IOException {
        if (zzL(i7)) {
            return;
        }
        if (i7 <= (Integer.MAX_VALUE - this.zzk) - this.zzi) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzgzw("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    private final boolean zzL(int i7) throws IOException {
        int i9 = this.zzi;
        int i10 = i9 + i7;
        int i11 = this.zzg;
        if (i10 <= i11) {
            throw new IllegalStateException(AbstractC4549a.e(i7, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i12 = this.zzk;
        if (i7 > (Integer.MAX_VALUE - i12) - i9 || i12 + i9 + i7 > this.zzl) {
            return false;
        }
        if (i9 > 0) {
            if (i11 > i9) {
                byte[] bArr = this.zzf;
                System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
            }
            i12 = this.zzk + i9;
            this.zzk = i12;
            i11 = this.zzg - i9;
            this.zzg = i11;
            this.zzi = 0;
        }
        try {
            int i13 = this.zza.read(this.zzf, i11, Math.min(4096 - i11, (Integer.MAX_VALUE - i12) - i11));
            if (i13 != 0 && i13 >= -1 && i13 <= 4096) {
                if (i13 <= 0) {
                    return false;
                }
                this.zzg += i13;
                zzJ();
                return this.zzg >= i7 || zzL(i7);
            }
            throw new IllegalStateException(String.valueOf(this.zza.getClass()) + "#read(byte[]) returned invalid result: " + i13 + "\nThe InputStream implementation is buggy.");
        } catch (zzgzw e2) {
            e2.zza();
            throw e2;
        }
    }

    private final byte[] zzM(int i7, boolean z3) throws IOException {
        byte[] bArrZzN = zzN(i7);
        if (bArrZzN != null) {
            return bArrZzN;
        }
        int i9 = this.zzi;
        int i10 = this.zzg;
        int i11 = i10 - i9;
        this.zzk += i10;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> listZzI = zzI(i7 - i11);
        byte[] bArr = new byte[i7];
        System.arraycopy(this.zzf, i9, bArr, 0, i11);
        for (byte[] bArr2 : listZzI) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        return bArr;
    }

    private final byte[] zzN(int i7) throws IOException {
        if (i7 == 0) {
            return zzgzu.zzb;
        }
        int i9 = this.zzk;
        int i10 = this.zzi;
        int i11 = i9 + i10 + i7;
        if ((-2147483647) + i11 > 0) {
            throw new zzgzw("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i12 = this.zzl;
        if (i11 > i12) {
            zzC((i12 - i9) - i10);
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i13 = this.zzg - i10;
        int i14 = i7 - i13;
        if (i14 >= 4096) {
            try {
                if (i14 > this.zza.available()) {
                    return null;
                }
            } catch (zzgzw e2) {
                e2.zza();
                throw e2;
            }
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.zzf, this.zzi, bArr, 0, i13);
        this.zzk += this.zzg;
        this.zzi = 0;
        this.zzg = 0;
        while (i13 < i7) {
            try {
                int i15 = this.zza.read(bArr, i13, i7 - i13);
                if (i15 == -1) {
                    throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzk += i15;
                i13 += i15;
            } catch (zzgzw e10) {
                e10.zza();
                throw e10;
            }
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final boolean zzA() throws IOException {
        return this.zzi == this.zzg && !zzL(1);
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final boolean zzB() throws IOException {
        return zzq() != 0;
    }

    public final void zzC(int i7) throws IOException {
        int i9 = this.zzg;
        int i10 = this.zzi;
        int i11 = i9 - i10;
        if (i7 <= i11 && i7 >= 0) {
            this.zzi = i10 + i7;
            return;
        }
        if (i7 < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i12 = this.zzk;
        int i13 = i12 + i10;
        int i14 = this.zzl;
        if (i13 + i7 > i14) {
            zzC((i14 - i12) - i10);
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzk = i13;
        this.zzg = 0;
        this.zzi = 0;
        while (i11 < i7) {
            try {
                long j = i7 - i11;
                try {
                    long jSkip = this.zza.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(String.valueOf(this.zza.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i11 += (int) jSkip;
                    }
                } catch (zzgzw e2) {
                    e2.zza();
                    throw e2;
                }
            } catch (Throwable th) {
                this.zzk += i11;
                zzJ();
                throw th;
            }
        }
        this.zzk += i11;
        zzJ();
        if (i11 >= i7) {
            return;
        }
        int i15 = this.zzg;
        int i16 = i15 - this.zzi;
        this.zzi = i15;
        zzK(1);
        while (true) {
            int i17 = i7 - i16;
            int i18 = this.zzg;
            if (i17 <= i18) {
                this.zzi = i17;
                return;
            } else {
                i16 += i18;
                this.zzi = i18;
                zzK(1);
            }
        }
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
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final int zzd(int i7) throws zzgzw {
        if (i7 < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i9 = this.zzk + this.zzi + i7;
        if (i9 < 0) {
            throw new zzgzw("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i10 = this.zzl;
        if (i9 > i10) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i9;
        zzJ();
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
        int i7 = this.zzi;
        if (this.zzg - i7 < 4) {
            zzK(4);
            i7 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i7 + 4;
        int i9 = bArr[i7] & 255;
        int i10 = bArr[i7 + 1] & 255;
        int i11 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i10 << 8) | i9 | (i11 << 16);
    }

    public final int zzi() throws IOException {
        int i7;
        int i9 = this.zzi;
        int i10 = this.zzg;
        if (i10 != i9) {
            byte[] bArr = this.zzf;
            int i11 = i9 + 1;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.zzi = i11;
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
                this.zzi = i12;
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
        int i7 = this.zzi;
        if (this.zzg - i7 < 8) {
            zzK(8);
            i7 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i7 + 8;
        long j = bArr[i7];
        long j9 = (((long) bArr[i7 + 1]) & 255) << 8;
        long j10 = bArr[i7 + 2];
        long j11 = bArr[i7 + 3];
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (j & 255) | j9 | ((j10 & 255) << 16) | ((j11 & 255) << 24) | ((bArr[i7 + 4] & 255) << 32) | ((bArr[i7 + 5] & 255) << 40) | ((bArr[i7 + 6] & 255) << 48);
    }

    public final long zzq() throws IOException {
        long j;
        long j9;
        int i7 = this.zzi;
        int i9 = this.zzg;
        if (i9 != i7) {
            byte[] bArr = this.zzf;
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 >= 0) {
                this.zzi = i10;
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
                this.zzi = i11;
                return j;
            }
        }
        return zzr();
    }

    public final long zzr() throws IOException {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            if (this.zzi == this.zzg) {
                zzK(1);
            }
            byte[] bArr = this.zzf;
            int i9 = this.zzi;
            this.zzi = i9 + 1;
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
        int i7 = this.zzg;
        int i9 = this.zzi;
        if (iZzi <= i7 - i9 && iZzi > 0) {
            zzgxz zzgxzVarZzv = zzgxz.zzv(this.zzf, i9, iZzi);
            this.zzi += iZzi;
            return zzgxzVarZzv;
        }
        if (iZzi == 0) {
            return zzgxz.zzb;
        }
        if (iZzi < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrZzN = zzN(iZzi);
        if (bArrZzN != null) {
            return zzgxz.zzv(bArrZzN, 0, bArrZzN.length);
        }
        int i10 = this.zzi;
        int i11 = this.zzg;
        int i12 = i11 - i10;
        this.zzk += i11;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> listZzI = zzI(iZzi - i12);
        byte[] bArr = new byte[iZzi];
        System.arraycopy(this.zzf, i10, bArr, 0, i12);
        for (byte[] bArr2 : listZzI) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i12, length);
            i12 += length;
        }
        zzgxz zzgxzVar = zzgxz.zzb;
        return new zzgxw(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final String zzw() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0) {
            int i7 = this.zzg;
            int i9 = this.zzi;
            if (iZzi <= i7 - i9) {
                String str = new String(this.zzf, i9, iZzi, zzgzu.zza);
                this.zzi += iZzi;
                return str;
            }
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi < 0) {
            throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iZzi > this.zzg) {
            return new String(zzM(iZzi, false), zzgzu.zza);
        }
        zzK(iZzi);
        String str2 = new String(this.zzf, this.zzi, iZzi, zzgzu.zza);
        this.zzi += iZzi;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final String zzx() throws IOException {
        byte[] bArrZzM;
        int iZzi = zzi();
        int i7 = this.zzi;
        int i9 = this.zzg;
        if (iZzi <= i9 - i7 && iZzi > 0) {
            bArrZzM = this.zzf;
            this.zzi = i7 + iZzi;
        } else {
            if (iZzi == 0) {
                return "";
            }
            if (iZzi < 0) {
                throw new zzgzw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i7 = 0;
            if (iZzi <= i9) {
                zzK(iZzi);
                bArrZzM = this.zzf;
                this.zzi = iZzi;
            } else {
                bArrZzM = zzM(iZzi, false);
            }
        }
        return zzhcj.zzh(bArrZzM, i7, iZzi);
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final void zzy(int i7) throws zzgzw {
        if (this.zzj != i7) {
            throw new zzgzw("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyf
    public final void zzz(int i7) {
        this.zzl = i7;
        zzJ();
    }
}
