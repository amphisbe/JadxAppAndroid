package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzgb {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgb(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i7 = 0; i7 < cArr.length; i7++) {
            char c5 = cArr[i7];
            boolean z3 = true;
            zzbm.zzd(c5 < 128, "Non-ASCII character: %s", c5);
            if (bArr[c5] != -1) {
                z3 = false;
            }
            zzbm.zzd(z3, "Duplicate character: %s", c5);
            bArr[c5] = (byte) i7;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgb) {
            zzgb zzgbVar = (zzgb) obj;
            if (this.zzh == zzgbVar.zzh && Arrays.equals(this.zzf, zzgbVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzh ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i7) {
        return this.zzf[i7];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    public final zzgb zzb() {
        int i7;
        boolean z3;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            char[] cArr = this.zzf;
            if (i10 >= cArr.length) {
                return this;
            }
            if (zzba.zza(cArr[i10])) {
                int i11 = 0;
                while (true) {
                    if (i11 >= cArr.length) {
                        z3 = false;
                        break;
                    }
                    char c5 = cArr[i11];
                    if (c5 >= 'A' && c5 <= 'Z') {
                        z3 = true;
                        break;
                    }
                    i11++;
                }
                zzbm.zzf(!z3, "Cannot call upperCase() on a mixed-case alphabet");
                char[] cArr2 = new char[this.zzf.length];
                while (true) {
                    char[] cArr3 = this.zzf;
                    if (i9 >= cArr3.length) {
                        break;
                    }
                    char c8 = cArr3[i9];
                    if (zzba.zza(c8)) {
                        c8 ^= 32;
                    }
                    cArr2[i9] = (char) c8;
                    i9++;
                }
                zzgb zzgbVar = new zzgb(this.zze.concat(".upperCase()"), cArr2);
                if (!this.zzh || zzgbVar.zzh) {
                    return zzgbVar;
                }
                byte[] bArr = zzgbVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (i7 = 65; i7 <= 90; i7++) {
                    int i12 = i7 | 32;
                    byte[] bArr2 = zzgbVar.zzg;
                    byte b8 = bArr2[i7];
                    byte b10 = bArr2[i12];
                    if (b8 == -1) {
                        bArrCopyOf[i7] = b10;
                    } else {
                        char c10 = (char) i7;
                        char c11 = (char) i12;
                        if (b10 != -1) {
                            throw new IllegalStateException(zzbo.zza("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c10), Character.valueOf(c11)));
                        }
                        bArrCopyOf[i12] = b8;
                    }
                }
                return new zzgb(zzgbVar.zze.concat(".ignoreCase()"), zzgbVar.zzf, bArrCopyOf, true);
            }
            i10++;
        }
    }

    public final boolean zzc(char c5) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    private zzgb(String str, char[] cArr, byte[] bArr, boolean z3) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZzb = zzgh.zzb(length, RoundingMode.UNNECESSARY);
            this.zzb = iZzb;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZzb);
            int i7 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i7;
            this.zzd = iZzb >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i7];
            for (int i9 = 0; i9 < this.zzd; i9++) {
                zArr[zzgh.zza(i9 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = z3;
        } catch (ArithmeticException e2) {
            throw new IllegalArgumentException(AbstractC3879d.k(cArr.length, "Illegal alphabet length "), e2);
        }
    }
}
