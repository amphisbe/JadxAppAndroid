package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzgay {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;
    private final boolean zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgay(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i7 = 0; i7 < cArr.length; i7++) {
            char c5 = cArr[i7];
            boolean z3 = true;
            zzfvp.zzg(c5 < 128, "Non-ASCII character: %s", c5);
            if (bArr[c5] != -1) {
                z3 = false;
            }
            zzfvp.zzg(z3, "Duplicate character: %s", c5);
            bArr[c5] = (byte) i7;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgay) {
            zzgay zzgayVar = (zzgay) obj;
            if (this.zzi == zzgayVar.zzi && Arrays.equals(this.zzf, zzgayVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzi ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i7) {
        return this.zzf[i7];
    }

    public final int zzb(char c5) throws zzgbb {
        if (c5 > 127) {
            throw new zzgbb("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c5))));
        }
        byte b8 = this.zzg[c5];
        if (b8 != -1) {
            return b8;
        }
        if (c5 <= ' ' || c5 == 127) {
            throw new zzgbb("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c5))));
        }
        throw new zzgbb("Unrecognized character: " + c5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    public final zzgay zzc() {
        boolean z3;
        int i7 = 0;
        while (true) {
            char[] cArr = this.zzf;
            int length = cArr.length;
            if (i7 >= length) {
                return this;
            }
            if (zzfuv.zze(cArr[i7])) {
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        z3 = false;
                        break;
                    }
                    if (zzfuv.zzd(cArr[i9])) {
                        z3 = true;
                        break;
                    }
                    i9++;
                }
                zzfvp.zzm(!z3, "Cannot call lowerCase() on a mixed-case alphabet");
                char[] cArr2 = new char[cArr.length];
                for (int i10 = 0; i10 < cArr.length; i10++) {
                    char c5 = cArr[i10];
                    if (zzfuv.zze(c5)) {
                        c5 ^= 32;
                    }
                    cArr2[i10] = (char) c5;
                }
                zzgay zzgayVar = new zzgay(this.zze.concat(".lowerCase()"), cArr2);
                if (!this.zzi || zzgayVar.zzi) {
                    return zzgayVar;
                }
                byte[] bArr = zzgayVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (int i11 = 65; i11 <= 90; i11++) {
                    int i12 = i11 | 32;
                    byte b8 = bArr[i11];
                    byte b10 = bArr[i12];
                    if (b8 == -1) {
                        bArrCopyOf[i11] = b10;
                    } else {
                        char c8 = (char) i11;
                        char c10 = (char) i12;
                        if (b10 != -1) {
                            throw new IllegalStateException(zzfwg.zzb("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c8), Character.valueOf(c10)));
                        }
                        bArrCopyOf[i12] = b8;
                    }
                }
                return new zzgay(zzgayVar.zze.concat(".ignoreCase()"), zzgayVar.zzf, bArrCopyOf, true);
            }
            i7++;
        }
    }

    public final boolean zzd(int i7) {
        return this.zzh[i7 % this.zzc];
    }

    public final boolean zze(char c5) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    private zzgay(String str, char[] cArr, byte[] bArr, boolean z3) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZzc = zzgbm.zzc(length, RoundingMode.UNNECESSARY);
            this.zzb = iZzc;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZzc);
            int i7 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i7;
            this.zzd = iZzc >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i7];
            for (int i9 = 0; i9 < this.zzd; i9++) {
                zArr[zzgbm.zzb(i9 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = zArr;
            this.zzi = z3;
        } catch (ArithmeticException e2) {
            throw new IllegalArgumentException(AbstractC3879d.k(cArr.length, "Illegal alphabet length "), e2);
        }
    }
}
