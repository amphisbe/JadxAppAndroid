package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzen {
    private static final char[] zza = {'\r', '\n'};
    private static final char[] zzb = {'\n'};
    private static final zzfyv zzc = zzfyv.zzr(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    private byte[] zzd;
    private int zze;
    private int zzf;

    public zzen(byte[] bArr, int i7) {
        this.zzd = bArr;
        this.zzf = i7;
    }

    private final char zzO(ByteOrder byteOrder, int i7) {
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.zzd;
            int i9 = this.zze + i7;
            return zzgbq.zza(bArr[i9], bArr[i9 + 1]);
        }
        byte[] bArr2 = this.zzd;
        int i10 = this.zze + i7;
        return zzgbq.zza(bArr2[i10 + 1], bArr2[i10]);
    }

    private final char zzP(Charset charset, char[] cArr) {
        int iZzS;
        if (zza() >= zzR(charset) && (iZzS = zzS(charset)) != 0) {
            if (!Character.isSupplementaryCodePoint(i)) {
                long j = i;
                char c5 = (char) j;
                zzfvp.zzh(((long) c5) == j, "Out of range: %s", j);
                for (char c8 : cArr) {
                    if (c8 == c5) {
                        this.zze = zzgbt.zzb(iZzS & 255) + this.zze;
                        return c5;
                    }
                }
            }
        }
        return (char) 0;
    }

    private static int zzQ(int i7, int i9, int i10, int i11) {
        return zzgbt.zze((byte) 0, zzgbx.zza(((i7 & 7) << 2) | ((i9 & 48) >> 4)), zzgbx.zza(((i10 & 60) >> 2) | ((i9 & 15) << 4)), zzgbx.zza((i11 & 63) | ((i10 & 3) << 6)));
    }

    private static int zzR(Charset charset) {
        zzdd.zze(zzc.contains(charset), "Unsupported charset: ".concat(String.valueOf(charset)));
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    private final int zzS(Charset charset) {
        int codePoint;
        int i7;
        int iZzQ;
        zzdd.zze(zzc.contains(charset), "Unsupported charset: ".concat(String.valueOf(charset)));
        if (zza() < zzR(charset)) {
            throw new IndexOutOfBoundsException(Z1.a.e(this.zze, this.zzf, "position=", ", limit="));
        }
        int i9 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b8 = this.zzd[this.zze];
            if ((b8 & ByteCompanionObject.MIN_VALUE) == 0) {
                codePoint = b8 & 255;
                return (codePoint << 8) | i9;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b10 = this.zzd[this.zze];
            if ((b10 & ByteCompanionObject.MIN_VALUE) == 0) {
                i7 = 1;
            } else if ((b10 & 224) == 192 && zza() >= 2 && zzT(this.zzd[this.zze + 1])) {
                i7 = 2;
            } else {
                if ((this.zzd[this.zze] & 240) == 224 && zza() >= 3) {
                    byte[] bArr = this.zzd;
                    int i10 = this.zze;
                    if (zzT(bArr[i10 + 1]) && zzT(bArr[i10 + 2])) {
                        i7 = 3;
                    }
                }
                if ((this.zzd[this.zze] & 248) == 240 && zza() >= 4) {
                    byte[] bArr2 = this.zzd;
                    int i11 = this.zze;
                    if (zzT(bArr2[i11 + 1]) && zzT(bArr2[i11 + 2]) && zzT(bArr2[i11 + 3])) {
                        i7 = 4;
                    }
                }
                i7 = 0;
            }
            if (i7 == 1) {
                iZzQ = this.zzd[this.zze] & 255;
            } else if (i7 == 2) {
                byte[] bArr3 = this.zzd;
                int i12 = this.zze;
                iZzQ = zzQ(0, 0, bArr3[i12], bArr3[i12 + 1]);
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        byte[] bArr4 = this.zzd;
                        int i13 = this.zze;
                        iZzQ = zzQ(bArr4[i13], bArr4[i13 + 1], bArr4[i13 + 2], bArr4[i13 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.zzd;
                int i14 = this.zze;
                iZzQ = zzQ(0, bArr5[i14] & 15, bArr5[i14 + 1], bArr5[i14 + 2]);
            }
            i9 = i7;
            codePoint = iZzQ;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cZzO = zzO(byteOrder, 0);
            if (!Character.isHighSurrogate(cZzO) || zza() < 4) {
                codePoint = cZzO;
                i9 = 2;
            } else {
                codePoint = Character.toCodePoint(cZzO, zzO(byteOrder, 2));
                i9 = 4;
            }
        }
        return (codePoint << 8) | i9;
    }

    private static boolean zzT(byte b8) {
        return (b8 & 192) == 128;
    }

    public final String zzA(int i7) {
        if (i7 == 0) {
            return "";
        }
        int i9 = this.zze;
        int i10 = (i9 + i7) - 1;
        String strZzC = zzex.zzC(this.zzd, i9, (i10 >= this.zzf || this.zzd[i10] != 0) ? i7 : i7 - 1);
        this.zze += i7;
        return strZzC;
    }

    public final String zzB(int i7, Charset charset) {
        byte[] bArr = this.zzd;
        int i9 = this.zze;
        String str = new String(bArr, i9, i7, charset);
        this.zze = i9 + i7;
        return str;
    }

    @Nullable
    public final Charset zzC() {
        if (zza() >= 3) {
            byte[] bArr = this.zzd;
            int i7 = this.zze;
            if (bArr[i7] == -17 && bArr[i7 + 1] == -69 && bArr[i7 + 2] == -65) {
                this.zze = i7 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (zza() < 2) {
            return null;
        }
        byte[] bArr2 = this.zzd;
        int i9 = this.zze;
        byte b8 = bArr2[i9];
        if (b8 == -2) {
            if (bArr2[i9 + 1] != -1) {
                return null;
            }
            this.zze = i9 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b8 != -1 || bArr2[i9 + 1] != -2) {
            return null;
        }
        this.zze = i9 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final short zzD() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        this.zze = i7 + 2;
        return (short) (((bArr[i9] & 255) << 8) | i10);
    }

    public final short zzE() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        this.zze = i7 + 2;
        return (short) ((bArr[i9] & 255) | (i10 << 8));
    }

    public final void zzF(int i7) {
        byte[] bArr = this.zzd;
        if (i7 > bArr.length) {
            this.zzd = Arrays.copyOf(bArr, i7);
        }
    }

    public final void zzG(zzem zzemVar, int i7) {
        zzH(zzemVar.zza, 0, i7);
        zzemVar.zzl(0);
    }

    public final void zzH(byte[] bArr, int i7, int i9) {
        System.arraycopy(this.zzd, this.zze, bArr, i7, i9);
        this.zze += i9;
    }

    public final void zzI(int i7) {
        byte[] bArr = this.zzd;
        if (bArr.length < i7) {
            bArr = new byte[i7];
        }
        zzJ(bArr, i7);
    }

    public final void zzJ(byte[] bArr, int i7) {
        this.zzd = bArr;
        this.zzf = i7;
        this.zze = 0;
    }

    public final void zzK(int i7) {
        boolean z3 = false;
        if (i7 >= 0 && i7 <= this.zzd.length) {
            z3 = true;
        }
        zzdd.zzd(z3);
        this.zzf = i7;
    }

    public final void zzL(int i7) {
        boolean z3 = false;
        if (i7 >= 0 && i7 <= this.zzf) {
            z3 = true;
        }
        zzdd.zzd(z3);
        this.zze = i7;
    }

    public final void zzM(int i7) {
        zzL(this.zze + i7);
    }

    public final byte[] zzN() {
        return this.zzd;
    }

    public final int zza() {
        return Math.max(this.zzf - this.zze, 0);
    }

    public final int zzb() {
        return this.zzd.length;
    }

    public final int zzc() {
        return this.zze;
    }

    public final int zzd() {
        return this.zzf;
    }

    public final int zze(Charset charset) {
        if (zzS(charset) != 0) {
            return zzgbt.zzb(r3 >>> 8);
        }
        return 1114112;
    }

    public final int zzf() {
        return this.zzd[this.zze] & 255;
    }

    public final int zzg() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i7 + 2;
        this.zze = i11;
        int i12 = bArr[i9] & 255;
        int i13 = i7 + 3;
        this.zze = i13;
        int i14 = bArr[i11] & 255;
        this.zze = i7 + 4;
        return (bArr[i13] & 255) | (i10 << 24) | (i12 << 16) | (i14 << 8);
    }

    public final int zzh() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i7 + 2;
        this.zze = i11;
        int i12 = bArr[i9] & 255;
        this.zze = i7 + 3;
        return (bArr[i11] & 255) | ((i10 << 24) >> 8) | (i12 << 8);
    }

    public final int zzi() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i7 + 2;
        this.zze = i11;
        int i12 = bArr[i9] & 255;
        int i13 = i7 + 3;
        this.zze = i13;
        int i14 = bArr[i11] & 255;
        this.zze = i7 + 4;
        return ((bArr[i13] & 255) << 24) | (i12 << 8) | i10 | (i14 << 16);
    }

    public final int zzj() {
        int iZzi = zzi();
        if (iZzi >= 0) {
            return iZzi;
        }
        throw new IllegalStateException(AbstractC3879d.k(iZzi, "Top bit not zero: "));
    }

    public final int zzk() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        this.zze = i7 + 2;
        return ((bArr[i9] & 255) << 8) | i10;
    }

    public final int zzl() {
        return (zzm() << 21) | (zzm() << 14) | (zzm() << 7) | zzm();
    }

    public final int zzm() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        this.zze = i7 + 1;
        return bArr[i7] & 255;
    }

    public final int zzn() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        this.zze = i7 + 2;
        int i11 = bArr[i9] & 255;
        this.zze = i7 + 4;
        return i11 | (i10 << 8);
    }

    public final int zzo() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        int i11 = i7 + 2;
        this.zze = i11;
        int i12 = bArr[i9] & 255;
        this.zze = i7 + 3;
        return (bArr[i11] & 255) | (i10 << 16) | (i12 << 8);
    }

    public final int zzp() {
        int iZzg = zzg();
        if (iZzg >= 0) {
            return iZzg;
        }
        throw new IllegalStateException(AbstractC3879d.k(iZzg, "Top bit not zero: "));
    }

    public final int zzq() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        int i10 = bArr[i7] & 255;
        this.zze = i7 + 2;
        return (bArr[i9] & 255) | (i10 << 8);
    }

    public final long zzr() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        long j = bArr[i7];
        int i10 = i7 + 2;
        this.zze = i10;
        long j9 = bArr[i9];
        int i11 = i7 + 3;
        this.zze = i11;
        long j10 = bArr[i10];
        int i12 = i7 + 4;
        this.zze = i12;
        long j11 = bArr[i11];
        int i13 = i7 + 5;
        this.zze = i13;
        long j12 = bArr[i12];
        int i14 = i7 + 6;
        this.zze = i14;
        long j13 = bArr[i13];
        int i15 = i7 + 7;
        this.zze = i15;
        long j14 = bArr[i14];
        this.zze = i7 + 8;
        long j15 = j13 & 255;
        return ((((long) bArr[i15]) & 255) << 56) | ((j14 & 255) << 48) | ((j9 & 255) << 8) | (j & 255) | ((j10 & 255) << 16) | ((j11 & 255) << 24) | ((j12 & 255) << 32) | (j15 << 40);
    }

    public final long zzs() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        long j = bArr[i7];
        int i10 = i7 + 2;
        this.zze = i10;
        long j9 = bArr[i9];
        int i11 = i7 + 3;
        this.zze = i11;
        long j10 = bArr[i10];
        this.zze = i7 + 4;
        return ((((long) bArr[i11]) & 255) << 24) | (j & 255) | ((j9 & 255) << 8) | ((j10 & 255) << 16);
    }

    public final long zzt() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        long j = bArr[i7];
        int i10 = i7 + 2;
        this.zze = i10;
        long j9 = bArr[i9];
        int i11 = i7 + 3;
        this.zze = i11;
        long j10 = bArr[i10];
        int i12 = i7 + 4;
        this.zze = i12;
        long j11 = bArr[i11];
        int i13 = i7 + 5;
        this.zze = i13;
        long j12 = bArr[i12];
        int i14 = i7 + 6;
        this.zze = i14;
        long j13 = bArr[i13];
        int i15 = i7 + 7;
        this.zze = i15;
        long j14 = bArr[i14];
        this.zze = i7 + 8;
        return (((long) bArr[i15]) & 255) | ((j & 255) << 56) | ((j9 & 255) << 48) | ((j10 & 255) << 40) | ((j11 & 255) << 32) | ((j12 & 255) << 24) | ((j13 & 255) << 16) | ((j14 & 255) << 8);
    }

    public final long zzu() {
        byte[] bArr = this.zzd;
        int i7 = this.zze;
        int i9 = i7 + 1;
        this.zze = i9;
        long j = bArr[i7];
        int i10 = i7 + 2;
        this.zze = i10;
        long j9 = bArr[i9];
        int i11 = i7 + 3;
        this.zze = i11;
        long j10 = bArr[i10];
        this.zze = i7 + 4;
        return (((long) bArr[i11]) & 255) | ((j & 255) << 24) | ((j9 & 255) << 16) | ((j10 & 255) << 8);
    }

    public final long zzv() {
        long j = 0;
        for (int i7 = 0; i7 < 9; i7++) {
            if (this.zze == this.zzf) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jZzm = zzm();
            j |= (127 & jZzm) << (i7 * 7);
            if ((jZzm & 128) == 0) {
                break;
            }
        }
        return j;
    }

    public final long zzw() {
        long jZzt = zzt();
        if (jZzt >= 0) {
            return jZzt;
        }
        throw new IllegalStateException(Z1.a.f(jZzt, "Top bit not zero: "));
    }

    public final long zzx() {
        int i7;
        int i9;
        long j = this.zzd[this.zze];
        int i10 = 7;
        while (true) {
            i7 = 0;
            if (i10 < 0) {
                break;
            }
            int i11 = 1 << i10;
            if ((((long) i11) & j) != 0) {
                i10--;
            } else if (i10 < 6) {
                j &= (long) (i11 - 1);
                i7 = 7 - i10;
            } else if (i10 == 7) {
                i7 = 1;
            }
        }
        if (i7 == 0) {
            throw new NumberFormatException(Z1.a.f(j, "Invalid UTF-8 sequence first byte: "));
        }
        for (i9 = 1; i9 < i7; i9++) {
            byte b8 = this.zzd[this.zze + i9];
            if ((b8 & 192) != 128) {
                throw new NumberFormatException(Z1.a.f(j, "Invalid UTF-8 sequence continuation byte: "));
            }
            j = (j << 6) | ((long) (b8 & 63));
        }
        this.zze += i7;
        return j;
    }

    @Nullable
    public final String zzy(char c5) {
        if (zza() == 0) {
            return null;
        }
        int i7 = this.zze;
        while (i7 < this.zzf && this.zzd[i7] != 0) {
            i7++;
        }
        byte[] bArr = this.zzd;
        int i9 = this.zze;
        String strZzC = zzex.zzC(bArr, i9, i7 - i9);
        this.zze = i7;
        if (i7 < this.zzf) {
            this.zze = i7 + 1;
        }
        return strZzC;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zzz(java.nio.charset.Charset r5) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzen.zzz(java.nio.charset.Charset):java.lang.String");
    }

    public zzen() {
        this.zzd = zzex.zzb;
    }

    public zzen(int i7) {
        this.zzd = new byte[i7];
        this.zzf = i7;
    }

    public zzen(byte[] bArr) {
        this.zzd = bArr;
        this.zzf = bArr.length;
    }
}
